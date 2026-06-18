import dao.ApplicationDAO;
import dao.CompanyDAO;
import dao.JobDAO;
import dao.UserDAO;
import dao.AdminDAO;

import model.Application;
import model.Company;
import model.Job;
import model.User;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        CompanyDAO companyDAO = new CompanyDAO();
        JobDAO jobDAO = new JobDAO();
        ApplicationDAO applicationDAO = new ApplicationDAO();
        AdminDAO adminDAO = new AdminDAO();

        while (true) {

            System.out.println("\n===== JOB PORTAL SYSTEM =====");
            System.out.println("1. User Register");
            System.out.println("2. User Login");
            System.out.println("3. Company Register");
            System.out.println("4. Company Login");
            System.out.println("5. Post Job");
            System.out.println("6. View Jobs");
            System.out.println("7. Apply Job");
            System.out.println("8. View Applications");
            System.out.println("9. View Users");
            System.out.println("10. View Companies");
            System.out.println("11. Update Application Status");
            System.out.println("12. Search Job");
            System.out.println("13. Delete Job");
            System.out.println("14. Delete User");
            System.out.println("15. Delete Company");
            System.out.println("16. Admin Dashboard");
            System.out.println("17. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email : ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password : ");
                    String password = sc.nextLine();

                    User user = new User(
                            name,
                            email,
                            password
                    );

                    if (userDAO.registerUser(user)) {
                        System.out.println(
                                "User Registered Successfully!"
                        );
                    } else {
                        System.out.println(
                                "Registration Failed!"
                        );
                    }

                    break;

                case 2:

                    System.out.print("Enter Email : ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Enter Password : ");
                    String loginPassword = sc.nextLine();

                    if (userDAO.loginUser(
                            loginEmail,
                            loginPassword)) {

                        System.out.println(
                                "Login Successful!"
                        );

                    } else {

                        System.out.println(
                                "Invalid Credentials!"
                        );
                    }

                    break;

                case 3:

                    System.out.print(
                            "Enter Company Name : ");

                    String companyName =
                            sc.nextLine();

                    System.out.print(
                            "Enter Email : ");

                    String companyEmail =
                            sc.nextLine();

                    System.out.print(
                            "Enter Password : ");

                    String companyPassword =
                            sc.nextLine();

                    Company company =
                            new Company(
                                    companyName,
                                    companyEmail,
                                    companyPassword
                            );

                    if (companyDAO
                            .registerCompany(company)) {

                        System.out.println(
                                "Company Registered Successfully!"
                        );

                    } else {

                        System.out.println(
                                "Registration Failed!"
                        );
                    }

                    break;

                case 4:

                    System.out.print(
                            "Enter Email : ");

                    String compEmail =
                            sc.nextLine();

                    System.out.print(
                            "Enter Password : ");

                    String compPass =
                            sc.nextLine();

                    if (companyDAO.loginCompany(
                            compEmail,
                            compPass)) {

                        System.out.println(
                                "Company Login Successful!"
                        );

                    } else {

                        System.out.println(
                                "Invalid Credentials!"
                        );
                    }

                    break;

                case 5:

                    System.out.print(
                            "Enter Company ID : ");

                    int companyId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Job Title : ");

                    String title =
                            sc.nextLine();

                    System.out.print(
                            "Enter Location : ");

                    String location =
                            sc.nextLine();

                    System.out.print(
                            "Enter Salary : ");

                    double salary =
                            sc.nextDouble();

                    sc.nextLine();

                    System.out.print(
                            "Enter Description : ");

                    String description =
                            sc.nextLine();

                    Job job =
                            new Job(
                                    companyId,
                                    title,
                                    location,
                                    salary,
                                    description
                            );

                    if (jobDAO.postJob(job)) {

                        System.out.println(
                                "Job Posted Successfully!"
                        );

                    } else {

                        System.out.println(
                                "Job Posting Failed!"
                        );
                    }

                    break;

                case 6:

                    jobDAO.viewJobs();

                    break;

                case 7:

                    System.out.print(
                            "Enter User ID : ");

                    int userId =
                            sc.nextInt();

                    System.out.print(
                            "Enter Job ID : ");

                    int jobId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Resume File Name : ");

                    String resume =
                            sc.nextLine();

                    Application application =
                            new Application(
                                    userId,
                                    jobId,
                                    resume,
                                    "Pending"
                            );

                    if (applicationDAO
                            .applyJob(application)) {

                        System.out.println(
                                "Application Submitted!"
                        );

                    } else {

                        System.out.println(
                                "Application Failed!"
                        );
                    }

                    break;

                case 8:

                    applicationDAO.viewApplications();

                    break;

                case 9:

                    userDAO.viewUsers();

                    break;

                case 10:

                    companyDAO.viewCompanies();

                    break;

                case 11:

                    System.out.print(
                            "Application ID : ");

                    int applicationId =
                            sc.nextInt();

                    sc.nextLine();

                    System.out.print(
                            "Enter Status (Selected/Rejected) : ");

                    String status =
                            sc.nextLine();

                    if(applicationDAO.updateStatus(
                            applicationId,
                            status))
                    {
                        System.out.println(
                                "Status Updated Successfully!");
                    }
                    else
                    {
                        System.out.println(
                                "Update Failed!");
                    }

                    break;

                case 12:

                    System.out.print(
                            "Enter Job Title : ");

                    String searchTitle =
                            sc.nextLine();

                    jobDAO.searchJob(
                            searchTitle);

                    break;
                case 13:

                    System.out.print(
                            "Enter Job ID : ");

                    int deleteJobId =
                            sc.nextInt();

                    if(jobDAO.deleteJob(
                            deleteJobId))
                    {
                        System.out.println(
                                "Job Deleted Successfully!");
                    }
                    else
                    {
                        System.out.println(
                                "Deletion Failed!");
                    }

                    break;
                case 14:

                    System.out.print(
                            "Enter User ID : ");

                    int deleteUserId =
                            sc.nextInt();

                    if(userDAO.deleteUser(
                            deleteUserId))
                    {
                        System.out.println(
                                "User Deleted Successfully!");
                    }
                    else
                    {
                        System.out.println(
                                "Deletion Failed!");
                    }

                    break;

                case 15:

                    System.out.print(
                            "Enter Company ID : ");

                    int deleteCompanyId =
                            sc.nextInt();

                    if(companyDAO.deleteCompany(
                            deleteCompanyId))
                    {
                        System.out.println(
                                "Company Deleted Successfully!");
                    }
                    else
                    {
                        System.out.println(
                                "Deletion Failed!");
                    }

                    break;
                case 16:

                    adminDAO.showDashboard();

                    break;
                case 17:

                    System.out.println(
                            "Thank You!");

                    System.exit(0);

                    break;

                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }
        }
    }
}