## Spike 2: *Setting up and configuring infrastructure for a smart stick*

### 1) What problem are we trying to solve?
   We need to deploy the smart stick application on a RedHat server provided on the KdG LAN, making it accessible to users and securely managing data from Arduino devices. The server should host a web application and a PostgreSQL database while ensuring proper security configurations and remote management capabilities.
### 2) Possible solution:
   Set up the RedHat server to host the smart stick web application and PostgreSQL database. Implement a listener service to receive data from Arduino devices and store it in the database. Secure the server by configuring firewalls, caregiver permissions, and systemd services for application management. 
   
### 2.1) Is this solution feasable?
Yes, this solution is feasible. The RedHat server supports the necessary software, including Java OpenJDK 21 and PostgreSQL.
The infrastructure can be set up with standard tools and configurations.
The team has access to the required server and permissions to configure it.

The solution is cost-effective as the infrastructure is already provided.

### 2.2) How much effort does this solution need?
#### Time Estimation:

Around 1 sprint for work and an estimated work of 188 hours.

#### Team Knowledge:

The team has basic knowledge of server configuration, but additional expertise may be needed for advanced PostgreSQL setup and firewall configurations.

### 2.3) Complete documentation of this solution
#### Technical Steps:

- Create a new caregiver account and lock the default team account.

- Install Java OpenJDK 21 using dnf.

- Install and configure PostgreSQL with required settings and users.

- Deploy the web application and configure systemd services.

- Set up the listener service for Arduino data and configure the firewall to allow specific IPs.

- Automate build and deployment processes using scripts and cron jobs.

#### Requirements:

- <b> Hardware: </b> RedHat server with network access.

- <b> Software: </b> OpenJDK 21, PostgreSQL, pgAdmin, systemd, Gradle.

- <b> Tools: </b> SSH access, git for code management, and a networked Arduino device for testing.

- <b> Demonstration: </b> Demonstrate application accessibility at <a> http://[server_ip]/ </a>.

### 3) Alternative solution...
   Host the application and database on a cloud service (e.g., AWS or Azure) instead of the on-premise RedHat server to benefit from cloud scalability and integrated services. 
   
### 3.1) Is this solution feasable?
   Yes, but it requires additional setup and cost for cloud infrastructure. It provides scalability and easier remote management but may be overkill for the current project scale.
   
### 3.2) How much effort does this solution need?
   Time Estimation: Cloud account setup and configuration: 1 day. Deployment and database setup: 2-3 days. Security and access configurations: 1-2 days. Total estimated time: 4-6 days.
   
### 3.3) Complete documentation of this solution

#### Technical Steps:

- Set up a cloud account and configure the necessary services.

- Deploy the web application and database on cloud instances.

- Configure security groups and access permissions.

- Migrate data and application settings from the local server to the cloud.

#### Requirements:

- Cloud account (e.g., AWS, Azure). 
- Cloud instances for hosting the application and database. 
- Internet access and configuration permissions.

