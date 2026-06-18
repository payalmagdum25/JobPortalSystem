package model;

public class Company {

    private int companyId;
    private String companyName;
    private String email;
    private String password;

    public Company() {
    }

    public Company(String companyName,
                   String email,
                   String password) {

        this.companyName = companyName;
        this.email = email;
        this.password = password;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}