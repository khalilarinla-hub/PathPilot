package kdg.be.pathpilot.dto;

public class CareReceiverDto {
    private String name;
    private String phone;
    private String address;
    private String smartStickSerial;


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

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

    public String getSmartStickSerial() {
        return smartStickSerial;
    }

    public void setSmartStickSerial(String smartStickSerial) {
        this.smartStickSerial = smartStickSerial;
    }
}
