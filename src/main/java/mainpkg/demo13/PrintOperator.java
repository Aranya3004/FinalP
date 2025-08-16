package mainpkg.demo13;

public class PrintOperator {
    String username;
    String password;

    public PrintOperator(String username, String password) {
        this.username = username;
        this.password = password;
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

    @Override
    public String toString() {
        return "PrintOperator{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
