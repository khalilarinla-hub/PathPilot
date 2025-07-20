package kdg.be.pathpilot.dto;

public class CareReceiverDto {
    private String name;
    private String username;
    private String email;
    private String phone;
    private String address;
    private int smartStickId;


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getSmartStickId() { return smartStickId; }
    public void setSmartStickId(int smartStickId) { this.smartStickId = smartStickId; }
}
