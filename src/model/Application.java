package model;

public class Application {

    private int applicationId;
    private int userId;
    private int jobId;
    private String resume;
    private String status;
    private String remarks;

    public Application() {
    }

    public Application(int userId,
                       int jobId,
                       String resume,
                       String status) {

        this.userId = userId;
        this.jobId = jobId;
        this.resume = resume;
        this.status = status;
        this.remarks = "";
    }

    public Application(int userId,
                       int jobId,
                       String resume,
                       String status,
                       String remarks) {

        this.userId = userId;
        this.jobId = jobId;
        this.resume = resume;
        this.status = status;
        this.remarks = remarks;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getUserId() {
        return userId;
    }

    public int getJobId() {
        return jobId;
    }

    public String getResume() {
        return resume;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}