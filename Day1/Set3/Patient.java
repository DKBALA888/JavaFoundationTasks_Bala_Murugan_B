package Day1_Set3;

public class Patient {

    int patientId;
    String name;
    int urgency;
    String arrivalTime;
    String slot;

    public Patient(int patientId, String name, int urgency,
                   String arrivalTime, String slot) {

        this.patientId = patientId;
        this.name = name;
        this.urgency = urgency;
        this.arrivalTime = arrivalTime;
        this.slot = slot;
    }

    public void display() {

        System.out.println(patientId + " " +
                           name + " " +
                           urgency + " " +
                           arrivalTime + " " +
                           slot);
    }
}
