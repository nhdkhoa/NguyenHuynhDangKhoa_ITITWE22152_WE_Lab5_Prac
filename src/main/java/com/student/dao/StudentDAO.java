package com.student.dao;

import com.student.model.Student;
import java.sql.*;
import java.util.ArrayList; import java.util.List;

public class StudentDAO {
    private static final String URL  =
      "jdbc:mysql://localhost:3306/student_management"
    + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "Kiran2k4@";  
    
    static {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) { throw new RuntimeException(e); }
    }
    private Connection getConn() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private Student map(ResultSet rs) throws SQLException {
        return new Student(
          rs.getInt("id"),
          rs.getString("student_code"),
          rs.getString("full_name"),
          rs.getString("email"),
          rs.getString("major"),
          rs.getTimestamp("created_at")
        );
    }

    public List<Student> getAll() {
        String sql = "SELECT * FROM students ORDER BY id DESC";
        List<Student> list = new ArrayList<>();
        try (Connection c=getConn(); PreparedStatement ps=c.prepareStatement(sql);
             ResultSet rs=ps.executeQuery()){
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Student getById(int id){
        String sql="SELECT * FROM students WHERE id=?";
        try (Connection c=getConn(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setInt(1,id);
            try(ResultSet rs=ps.executeQuery()){ if(rs.next()) return map(rs); }
        } catch(SQLException e){ e.printStackTrace(); }
        return null;
    }

    public boolean insert(Student s){
        String sql="INSERT INTO students(student_code,full_name,email,major) VALUES (?,?,?,?)";
        try(Connection c=getConn(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,s.getStudentCode());
            ps.setString(2,s.getFullName());
            ps.setString(3,s.getEmail());
            ps.setString(4,s.getMajor());
            return ps.executeUpdate()>0;
        }catch(SQLException e){ e.printStackTrace(); return false; }
    }

    public boolean update(Student s){
        String sql="UPDATE students SET full_name=?,email=?,major=? WHERE id=?";
        try(Connection c=getConn(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,s.getFullName());
            ps.setString(2,s.getEmail());
            ps.setString(3,s.getMajor());
            ps.setInt(4,s.getId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){ e.printStackTrace(); return false; }
    }

    public boolean delete(int id){
        String sql="DELETE FROM students WHERE id=?";
        try(Connection c=getConn(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setInt(1,id);
            return ps.executeUpdate()>0;
        }catch(SQLException e){ e.printStackTrace(); return false; }
    }
}
