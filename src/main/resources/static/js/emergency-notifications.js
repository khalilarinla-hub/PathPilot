import {csrfHeader, csrfToken} from "./util/csrf.js";

class EmergencyNotificationHandler {
    constructor() {
        this.stompClient = null;
        this.caregiverId = window.appContext?.currentUserId;
        console.log("Initializing emergency handler for caregiver:", this.caregiverId);

        if (this.caregiverId) {
            this.initializeWebSocketConnection();
        } else {
            console.log("No caregiver ID found, notifications disabled");
        }
    }

    initializeWebSocketConnection() {
        const socket = new SockJS('/ws');
        this.stompClient = Stomp.over(socket);

        this.stompClient.connect({}, (frame) => {
            console.log('Connected to WebSocket: ' + frame);

            // Subscribe to user-specific emergency alerts
            const userQueue = `/user/${this.caregiverId}/queue/emergencies`;
            console.log('Subscribing to:', userQueue);

            this.stompClient.subscribe(userQueue, (emergency) => {
                console.log('Received emergency on user queue:', emergency);
                this.showEmergencyAlert(JSON.parse(emergency.body));
            });

            // Also subscribe to general topic for debugging
            this.stompClient.subscribe('/topic/emergency', (emergency) => {
                console.log('Received emergency on topic:', emergency);
                this.showEmergencyAlert(JSON.parse(emergency.body));
            });
        }, (error) => {
            console.error('WebSocket connection error:', error);
            // Attempt to reconnect after 5 seconds
            setTimeout(() => this.initializeWebSocketConnection(), 5000);
        });
    }

    showEmergencyAlert(emergency) {
        // Create notification element
        const alertDiv = document.createElement('div');
        alertDiv.className = 'emergency-alert notification-item';
        alertDiv.id = `emergency-${emergency.id}`;
        alertDiv.innerHTML = `
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <div class="emergency-content">
                    <h5><i class="fas fa-exclamation-triangle"></i> EMERGENCY ALERT!</h5>
                    <p><strong>Care Receiver:</strong> ${emergency.careReceiverName || 'Unknown'}</p>
                    <p><strong>Location:</strong> ${emergency.latitude.toFixed(6)}, ${emergency.longitude.toFixed(6)}</p>
                    <p><strong>Time:</strong> ${new Date(emergency.time).toLocaleString()}</p>
                </div>
                <div class="emergency-actions">
                    <button type="button" class="btn btn-danger btn-sm acknowledge-btn" 
                            onclick="emergencyHandler.acknowledgeEmergency(${emergency.id})">
                        <i class="fas fa-check"></i> Acknowledge
                    </button>
                    <button type="button" class="btn btn-outline-light btn-sm ml-2" 
                            onclick="emergencyHandler.viewOnMap(${emergency.latitude}, ${emergency.longitude})">
                        <i class="fas fa-map-marker-alt"></i> View Map
                    </button>
                </div>
                <button type="button" class="close" data-dismiss="alert" aria-label="Close" 
                        onclick="emergencyHandler.removeAlert('emergency-${emergency.id}')">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
        `;

        // Add to notification container
        const container = document.getElementById('emergency-notifications') ||
            document.body.appendChild(this.createNotificationContainer());
        container.insertBefore(alertDiv, container.firstChild);

        // Play alert sound
        this.playAlertSound();

        // Auto-hide after 60 seconds but keep in DOM until acknowledged
        setTimeout(() => {
            if (alertDiv.querySelector('.alert')) {
                alertDiv.querySelector('.alert').classList.remove('alert-danger');
                alertDiv.querySelector('.alert').classList.add('alert-warning');
            }
        }, 60000);
    }

    createNotificationContainer() {
        const container = document.createElement('div');
        container.id = 'emergency-notifications';
        container.className = 'emergency-notifications-container';
        return container;
    }

    playAlertSound() {
        try {
            // Try to play emergency sound
            const audioContext = new (window.AudioContext || window.webkitAudioContext)();
            const oscillator = audioContext.createOscillator();
            const gainNode = audioContext.createGain();

            oscillator.connect(gainNode);
            gainNode.connect(audioContext.destination);

            oscillator.type = 'sine';
            oscillator.frequency.value = 800;
            gainNode.gain.value = 0.3;

            oscillator.start();
            setTimeout(() => {
                oscillator.stop();
            }, 1000);
        } catch (e) {
            console.log('Could not play audio alert:', e);
        }
    }

    acknowledgeEmergency(emergencyId) {
        // Create headers object with CSRF token
        const headers = {
            'Content-Type': 'application/json',
            'X-Requested-With': 'XMLHttpRequest'
        };

        // Add CSRF token if available
        if (csrfHeader && csrfToken) {
            headers[csrfHeader] = csrfToken;
        }

        fetch(`/api/emergencies/${emergencyId}/resolve`, {
            method: 'POST',
            headers: headers,
            credentials: 'same-origin'
        })
            .then(response => {
                if (response.ok) {
                    console.log('Emergency acknowledged:', emergencyId);
                    this.removeAlert(`emergency-${emergencyId}`);
                } else {
                    console.error('Failed to acknowledge emergency. Status:', response.status);
                    return response.text().then(text => {
                        console.error('Error response:', text);
                        throw new Error(`HTTP ${response.status}: ${text}`);
                    });
                }
            })
            .catch(error => {
                console.error('Error acknowledging emergency:', error);
                alert('Failed to acknowledge emergency: ' + error.message);
            });
    }

    removeAlert(alertId) {
        const alertElement = document.getElementById(alertId);
        if (alertElement) {
            alertElement.remove();
        }
    }

    viewOnMap(latitude, longitude) {
        const urlParam = new URLSearchParams(window.location.search);
        const receiverId = urlParam.get('receiverId')
        window.location.href = `/dashboard/map?receiverId=${receiverId}`;
    }
}

// Initialize when page loads
document.addEventListener('DOMContentLoaded', function() {
    // Only initialize if user is logged in
    if (typeof Stomp !== 'undefined' && typeof SockJS !== 'undefined') {
        window.emergencyHandler = new EmergencyNotificationHandler();
    }
});