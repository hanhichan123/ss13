package ss13_cb2.main;

import ss13_cb2.CallabeStatement.CallabeStatement;
import ss13_cb2.product.Product;

import java.util.List;
import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("************MENU************");
            System.out.println("1. Hiển thị danh sách sinh viên.");
            System.out.println("2. Thêm mới sinh viên.");
            System.out.println("3. Sửa sinh viên.");
            System.out.println("4. Xóa sinh viên.");
            System.out.println("5. Tìm kiếm sinh viên.");
            System.out.println("6. Thoát");
            System.out.println("Nhập lựa chọn của bạn ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    displayData();
                    break;
                case 2:
                    addStudents(sc);
                    break;
                case 3:
                    updateStudents(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    searchStudent(sc);
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Vui lòng nhập từ 1 - 6");
            }
        } while (true);
    }
    public static void displayData() {
        List<Product> products = CallabeStatement.findAll();
        System.out.println("Danh sách sinh viên là : ");
        for (Product p : products) {
            System.out.println(p);
        }
    }
    public static void addStudents(Scanner sc) {
        System.out.println("Nhập vào thông tin sinh viên : ");
        Product product =  new Product();
        product.inputData(sc);
        if (CallabeStatement.addStudent(product)) {
            System.out.println("Thêm mới thành công : ");
        } else {
            System.err.println("Thêm mới không thành công !!! ");
        }
    }
    public static void updateStudents(Scanner sc) {
        System.out.println("Nhập vào ID sinh viên cần sửa : ");
        int studentID = Integer.parseInt(sc.nextLine());

        Product product = CallabeStatement.findStudentByID(studentID);
        if (product!= null) {
            System.out.println("Nhập thông tin mới của sinh viên : ");
            product.inputData(sc);
            if (CallabeStatement.updateStudentByID(product)) {
                System.out.println("Cập nhật thành công ");
            } else {
                System.err.println("Cập nhật thất bại !");
            }
        } else {
            System.err.println("Không tìm thấy ID cần sửa !");
        }
    }
    public static void deleteStudent(Scanner sc) {
        System.out.println("Nhập vào ID của sinh viên cần xóa : ");
        int studentID = Integer.parseInt(sc.nextLine());
        Product product = CallabeStatement.findStudentByID(studentID);
        if(product != null) {
            if(CallabeStatement.deleteStudentByID(product)) {
                System.out.println("Xóa sinh viên thành công ");
            } else {
                System.err.println("Xóa thất bại !!!");
            }
        }
        else {
            System.err.println("Không tìm thấy ID cần xóa !");
        }
    }
    public static void searchStudent (Scanner sc) {
        System.out.println("Nhập vào tên sinh viên cần tìm : ");
        String studentName =  sc.nextLine();
        List<Product> products = CallabeStatement.searchStudentByname(studentName);
        System.out.println("Có :" + products.size() + " sinh viên có tên là : " + studentName);
        System.out.println("---------------------------------------");
        for (Product p : products) {
            System.out.println(p);
        }
    }

}
