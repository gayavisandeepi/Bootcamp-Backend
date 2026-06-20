package com.noobdev.labtask2.controller;

import com.noobdev.labtask2.model.Appointment;
import com.noobdev.labtask2.model.Status;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    private List<Appointment> appointmentList = new ArrayList<>();

    public AppointmentController(List<Appointment> appointments) {
        this.appointmentList.add(new Appointment(1,"Kamal","Tharaka"));
    }

    @GetMapping
    public ResponseEntity<List<Appointment>> getAppointmentList() {
        return new ResponseEntity<>(appointmentList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable int id){
        for(Appointment appointment : appointmentList){
            if(appointment.getId() == id){
                return new ResponseEntity<>(appointment,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Appointment> getAppointmentByStatus(@PathVariable Status status){
        for(Appointment appointment : appointmentList){
            if(appointment.getStatus() == status){
                return new ResponseEntity<>(appointment,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment newAppointment){
        if(newAppointment.getPatientName() == null || newAppointment.getPatientName().isEmpty() || newAppointment.getDoctorName() == null || newAppointment.getDoctorName().isEmpty()){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        appointmentList.add(newAppointment);
        return new ResponseEntity<>(newAppointment,HttpStatus.CREATED);
    }

    public boolean isValidStatus(String status){
        try {
            Status.valueOf(status);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable int id,@RequestBody Appointment appointmentNewData){

        for(Appointment appointment : appointmentList){
            if(appointment.getId() == id){

                if(appointment.getStatus() != Status.CANCEL && isValidStatus(appointmentNewData.getStatus().toString())){
                    appointment.setStatus(appointmentNewData.getStatus());
                    if(appointmentNewData.getPatientName() != null && !appointmentNewData.getPatientName().isEmpty()) {
                        appointment.setPatientName(appointmentNewData.getPatientName());
                    }
                    if(appointmentNewData.getDoctorName() != null && !appointmentNewData.getDoctorName().isEmpty()){
                        appointment.setDoctorName(appointmentNewData.getDoctorName());
                    }
                }
                else{
                    return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
                }

                return new ResponseEntity<>(appointment,HttpStatus.CREATED);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

//    @PutMapping("/cancel/{id}")
//    public ResponseEntity<Appointment> cancelAppointment(@PathVariable int id){
//
//        for(Appointment appointment : appointmentList){
//            if(appointment.getId() == id){
//                if(appointment.getStatus() == Status.NEW){
//                    appointment.setStatus(Status.CANCEL);
//                    return new ResponseEntity<>(appointment,HttpStatus.CREATED);
//                }
//                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//            }
//        }
//
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }
}
