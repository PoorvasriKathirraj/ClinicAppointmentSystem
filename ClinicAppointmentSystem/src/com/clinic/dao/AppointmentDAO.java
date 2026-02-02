package com.clinic.dao;

import java.sql.*;
import com.clinic.bean.Appointment;
import com.clinic.util.DBUtil;

public class AppointmentDAO {

    public int generateAppointmentID() throws Exception {
        Connection con = DBUtil.getDBConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT APPOINTMENT_SEQ.NEXTVAL FROM DUAL");
        rs.next();
        int id = rs.getInt(1);
        rs.close();
        st.close();
        con.close();
        return id;
    }

    public boolean recordAppointment(Appointment a) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO APPOINTMENT_TBL VALUES (?,?,?,?,?,?)");

        ps.setInt(1, a.getAppointmentID());
        ps.setString(2, a.getPatientID());
        ps.setString(3, a.getDoctorID());
        ps.setDate(4, a.getAppointmentDate());
        ps.setString(5, a.getAppointmentTime());
        ps.setString(6, a.getStatus());

        int r = ps.executeUpdate();
        ps.close();
        con.close();
        return r > 0;
    }

    public boolean cancelAppointment(int id) throws Exception {
        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps = con.prepareStatement(
                "UPDATE APPOINTMENT_TBL SET STATUS='CANCELLED' WHERE APPOINTMENT_ID=?");

        ps.setInt(1, id);
        int r = ps.executeUpdate();
        ps.close();
        con.close();
        return r > 0;
    }
}

