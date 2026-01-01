public class GeneralDoctor extends Doctor implements GeneralDoctorInterface {

    GeneralDoctor(String AppointmentId,int ConsultationFee){
        this.setAppointmentId(AppointmentId);
        this.setConsultationFee(ConsultationFee);
    }


}
