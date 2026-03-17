package ss13_cb2.CallabeStatement;

import ss13_cb2.connectionDB.ConnectionDB;
import ss13_cb2.product.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CallabeStatement {
    public static List<Product> findAll() {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Product>  products = new ArrayList<>();
        try {
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call get_all_students()}");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setStudentID(rs.getInt("student_id"));
                product.setFullName(rs.getString("full_name"));
                product.setDateOfBirth(rs.getDate("date_of_birth"));
                product.setEmail(rs.getString("email"));
                products.add(product);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return  products;
    }
    public static boolean addStudent(Product product) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call add_student(?,?,?)}");
            stmt.setString(1, product.getFullName());
            stmt.setDate(2, new Date(product.getDateOfBirth().getTime()));
            stmt.setString(3, product.getEmail());
            stmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return true;
    }
    public static Product findStudentByID (int studentID) {
        Connection conn = null;
        CallableStatement stmt = null;
        Product product = null;
        try {
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call find_student_by_id(?)}");
            stmt.setInt(1, studentID);
            ResultSet rs = stmt.executeQuery();
            if  (rs.next()) {
                product = new Product();
                product.setStudentID(rs.getInt("student_id"));
                product.setFullName(rs.getString("full_name"));
                product.setDateOfBirth(rs.getDate("date_of_birth"));
                product.setEmail(rs.getString("email"));
            }
        } catch(Exception e) {
            throw new  RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return  product;
    }
    public static boolean updateStudentByID(Product product) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call update_student(?,?,?,?)}");
            stmt.setInt(1, product.getStudentID());
            stmt.setString(2, product.getFullName());
            stmt.setDate(3, new Date(product.getDateOfBirth().getTime()));
            stmt.setString(4, product.getEmail());
            stmt.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }  finally {
            ConnectionDB.closeConnection(conn);
        }
        return true;
    }
    public static boolean deleteStudentByID(Product product) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call delete_student(?)}");
            stmt.setInt(1, product.getStudentID());
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return false;
    }

    // TÌM KIẾM SINH VIÊN THEO TÊN
    public static List<Product> searchStudentByname(String studentName) {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Product>  products = new ArrayList<>();
        try {
            conn =  ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call search_student_by_name(?)}");
            stmt.setString(1, studentName);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setStudentID(rs.getInt("student_id"));
                product.setFullName(rs.getString("full_name"));
                product.setDateOfBirth(rs.getDate("date_of_birth"));
                product.setEmail(rs.getString("email"));
                products.add(product);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return products;
    }

}
