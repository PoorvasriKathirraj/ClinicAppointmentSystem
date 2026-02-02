package com.clinic.dao;

import java.sql.*;
import com.clinic.bean.Patient;
import com.clinic.util.DBUtil;

public class PatientDAO {

    public boolean findPatient(String patientID) throws Exception {

        Connection con = DBUtil.getDBConnection();
        String sql = "SELECT 1 FROM PATIENT_TBL WHERE PATIENT_ID = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, patientID);

        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next();

        rs.close();
        ps.close();
        con.close();
        return exists;
    }

    public boolean insertPatient(Patient p) throws Exception {

        Connection con = DBUtil.getDBConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO PATIENT_TBL VALUES (?,?,?,?,?)");

        ps.setString(1, p.getPatientID());
        ps.setString(2, p.getPatientName());
        ps.setInt(3, p.getAge());
        ps.setString(4, p.getGender());
        ps.setString(5, p.getPhone());

        int r = ps.executeUpdate();
        ps.close();
        con.close();
        return r > 0;
    }
}

