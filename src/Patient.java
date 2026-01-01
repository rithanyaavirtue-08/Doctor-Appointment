public class Patient implements PatientInterface {
    private String symptoms;//user
    private String doctorType;
    private DoctorInterface general;
    private DoctorInterface special;

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getDoctorType() {
        return doctorType;
    }

    public void setDoctorType(String doctorType) {
        this.doctorType = doctorType;
    }


    public DoctorInterface getGeneralDoctor() {
        return general;
    }

    public void setGeneralDoctor(DoctorInterface general) {
        this.general = general;
    }


    public DoctorInterface getSpecialDoctor() {
        return special;
    }

    public void setSpecialDoctor(DoctorInterface special) {
        this.special = special;
    }
}


