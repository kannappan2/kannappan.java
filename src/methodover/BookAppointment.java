package methodover;

public class BookAppointment {
    void Appointment(String patientName){
        System.out.println("Patient Name:"+patientName);

    }void Appointment(String doctorName, String date){
        System.out.println("Doctor Name :"+doctorName);
        System.out.println("Date:"+date);
    }

    public static void main(String[] args) {
        BookAppointment obj =new BookAppointment();
        obj.Appointment("Suresh");
        obj.Appointment("Allautheen","12.05.2026");
   }
}
