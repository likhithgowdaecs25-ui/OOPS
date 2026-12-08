import java.io.*;

class Genericp<T1, T2>
{
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned)
    {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord()
    {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
    }
}

class Main
{
    public static void main(String args[]) throws IOException
    {
        BufferedReader br = new BufferedReader( new InputStreamReader(System.in));

        Genericp<String, String> p1 = new Genericp<String, String>();

        Genericp<String, String> p2 = new Genericp<String, String>();

        System.out.println("Enter Alphanumeric Patient ID:");
        String id1 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor1 = br.readLine();

        p1.addRecord(id1, doctor1);

        System.out.println("Enter Numeric Patient ID:");
        String id2 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String doctor2 = br.readLine();

        p2.addRecord(id2, doctor2);

        System.out.println("\n--- Patient Records ---");

        p1.displayRecord();
        p2.displayRecord();
    }
}

