package kdg.be.pathpilot.dto;

public class UserDto {
    private String username;
    private String password;
    private String fullname;
    private Long productId;

    public UserDto(String username, String password, String fullname,Long productId) {
        super();
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.productId =productId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    @Override
    public String toString() {
        return "UserDto [username=" + username + ", password=" + password + ", fullname=" + fullname + "]";
    }
}
