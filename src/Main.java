import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Symptoms for  Patient1 :");
        String symptoms1=sc.nextLine();
        System.out.println("Enter Doctor Type for Patient1: ");
        String docType1=sc.nextLine();

        PatientInterface patient1=new Patient();
        patient1.setSymptoms(symptoms1);
        patient1.setDoctorType(docType1);


        System.out.println("Enter Symptoms for Patient2 :");
        String symptoms2=sc.nextLine();
        System.out.println("Enter Doctor Type for Patient2 : ");
        String docType2=sc.nextLine();


        PatientInterface patient2=new Patient();
        patient2.setSymptoms(symptoms2);
        patient2.setDoctorType(docType2);

        if(patient1.getDoctorType().equals("General")){
           DoctorInterface general=new GeneralDoctor("GN573",500);
            System.out.println("PATIENT 1");
            patient1.setGeneralDoctor(general);
            general.setPatient(patient1);
            general.BookAppointment();
            general.ConsultationFee(patient1.getGeneralDoctor().getConsultationFee());
            System.out.println("Appointment ID:"+ general.getAppointmentId());

        }
        else{
            DoctorInterface special=new SpecialistDoctor("SP12",700);
            System.out.println("PATIENT 1");
            patient1.setSpecialDoctor(special);
            special.setPatient(patient1);
            special.BookAppointment();
            special.ConsultationFee(patient2.getSpecialDoctor().getConsultationFee());
            System.out.println("Appointment ID:"+special.getAppointmentId());
        }

        if(patient2.getDoctorType().equals("General")){
            DoctorInterface general=new GeneralDoctor("GN44",500);
            System.out.println("PATIENT 2");
            general.setPatient(patient2);
            patient2.setGeneralDoctor(general);
            general.BookAppointment();
            general.ConsultationFee(patient2.getGeneralDoctor().getConsultationFee());
            System.out.println("Appointment ID:"+ general.getAppointmentId());

        }
        else{
            DoctorInterface special=new SpecialistDoctor("SP12",700);
            System.out.println("PATIENT 2");
            patient2.setSpecialDoctor(special);
            special.setPatient(patient2);
            special.BookAppointment();
            special.ConsultationFee(patient2.getSpecialDoctor().getConsultationFee());
            System.out.println("Appointment ID:"+special.getAppointmentId());
        }



    }

}