public abstract class Doctor implements DoctorInterface {
    private String appointmentId;
    private int consultationFee;
    private PatientInterface patient;

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(int consultationFee) {
        this.consultationFee = consultationFee;
    }
    public void BookAppointment(){
        System.out.println("Appointment Booked for:"+ patient.getSymptoms());

    }
    public void ConsultationFee(int Fee){

        System.out.println("Consultation Fee:"+Fee);

    }
    public PatientInterface getPatient() {
        return patient;
    }

    public void setPatient(PatientInterface patient) {
        this.patient = patient;
    }
}
