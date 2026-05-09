/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Models.Enrollment;
import Config.DBConnection;

public class EnrollmentDAO {

    //اضافة سجل
    public void addNewRecord(Enrollment enrollment) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "INSERT INTO enrollment (student_id, course_id, enrollment_date) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, enrollment.getStudentId());
            ps.setString(2, enrollment.getCourseId());
            ps.setString(3, enrollment.getEnrollmentDate());
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //عرض السجلات
    public List<Enrollment> showAllRecords() {
        List<Enrollment> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "SELECT * FROM enrollment";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Enrollment en = new Enrollment();
                en.setStudentId(rs.getInt("student_id"));
                en.setCourseId(rs.getString("course_id"));
                en.setEnrollmentDate(rs.getString("enrollment_date"));
                list.add(en);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    //تحديث
    public void updateRecord(Enrollment enrollment) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "UPDATE enrollment SET enrollment_date = ? WHERE student_id = ? AND course_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, enrollment.getEnrollmentDate());
            ps.setInt(2, enrollment.getStudentId());
            ps.setString(3, enrollment.getCourseId());
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //حذف سجل
    public void deleteRecord(int sId, String cId) {
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "DELETE FROM enrollment WHERE student_id = ? AND course_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, sId);
            ps.setString(2, cId);
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
