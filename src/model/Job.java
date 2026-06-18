package model;

public class Job {

    private int jobId;
    private int companyId;
    private String title;
    private String location;
    private double salary;
    private String description;

    public Job() {
    }

    public Job(int companyId,
               String title,
               String location,
               double salary,
               String description) {

        this.companyId = companyId;
        this.title = title;
        this.location = location;
        this.salary = salary;
        this.description = description;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public double getSalary() {
        return salary;
    }

    public String getDescription() {
        return description;
    }
}