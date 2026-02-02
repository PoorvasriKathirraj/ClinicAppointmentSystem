package com.clinic.service;

import java.sql.Date;
import com.clinic.bean.*;
import com.clinic.dao.*;
import com.clinic.util.*;

public class ClinicService {

    PatientDAO pdao = new PatientDAO();
    AppointmentDAO adao = new AppointmentDAO();

    public boolean addNewPatient(Patient p) throws Exception {
        if (p.getPatientID() == null || p.getPatientName().isEmpty())
            throw new ValidationException();

        
        if (pdao.findPatient(p.getPatientID()))
            return false;

        return pdao.insertPatient(p);
    }

    public boolean bookAppointment(String pid, String did, Date d, String time)
            throws Exception {

        if (pid.isEmpty() || did.isEmpty() || time.isEmpty())
            throw new ValidationException();

        if (!pdao.findPatient(pid))
            return false;

        Appointment a = new Appointment();
        a.setAppointmentID(adao.generateAppointmentID());
        a.setPatientID(pid);
        a.setDoctorID(did);
        a.setAppointmentDate(d);
        a.setAppointmentTime(time);
        a.setStatus("ACTIVE");

        return adao.recordAppointment(a);
    }

    public boolean cancelAppointment(int id) throws Exception {
        if (id <= 0)
            throw new ValidationException();
        return adao.cancelAppointment(id);
    }
}

