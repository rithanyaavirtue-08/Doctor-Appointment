public interface PatientInterface {
    public String getSymptoms();
    public void setSymptoms(String symptoms);
    public String getDoctorType();
    public void setDoctorType(String doctorType);
    public DoctorInterface getGeneralDoctor();
    public void setGeneralDoctor(DoctorInterface general);
    public DoctorInterface getSpecialDoctor();
    public void setSpecialDoctor(DoctorInterface special);
}
