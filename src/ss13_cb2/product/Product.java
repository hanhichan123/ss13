package ss13_cb2.product;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Product {
    private int studentID;
    private String fullName;
    private Date DateOfBirth;
    private String email;

    public Product() {
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getDateOfBirth() {
        return DateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        DateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Product(int studentID, String fullName, Date dateOfBirth, String email) {
        this.studentID = studentID;
        this.fullName = fullName;
        DateOfBirth = dateOfBirth;
        this.email = email;

    }
    public void inputData(Scanner sc ) {
        System.out.println("Nhập vào tên sinh viên : ");
        this.fullName =  sc.nextLine();
        System.out.println("Nhập và ngày sinh (dd/MM/yyyy)");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            this.DateOfBirth = sdf.parse(sc.nextLine());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Nhập vào địa chỉ Email : ");
        this.email = sc.nextLine();

    }
    @Override
    public String toString() {
        return
                "ID : " + studentID +
                ", Fullname : '" + fullName + '\'' +
                ", DateOfBirth : " + DateOfBirth +
                ", Email : '" + email + '\'' ;
    }
}
