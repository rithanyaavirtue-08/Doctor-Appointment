public class SpecialistDoctor extends Doctor implements SpecialistDoctorInterface {
    SpecialistDoctor(String appointmentId,int fee){
      this.setAppointmentId(appointmentId);
      this.setConsultationFee(fee);
    }


}