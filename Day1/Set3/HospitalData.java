package Day1_Set3;

public class HospitalData {

    static Patient[] patients = {

        new Patient(1001, "Arun", 2, "09:05:10", "10:00:00"),
        new Patient(1002, "Bala", 1, "09:10:25", "10:15:00"),
        new Patient(1003, "Kumar", 3, "09:02:15", "10:30:00"),
        new Patient(1004, "Ravi", 1, "09:00:30", "10:45:00"),
        new Patient(1005, "Priya", 2, "09:15:45", "11:00:00"),

        new Patient(1006, "Divya", 3, "09:20:05", "11:15:00"),
        new Patient(1007, "Karthik", 1, "09:12:20", "11:30:00"),
        new Patient(1008, "Meena", 2, "09:25:35", "11:45:00"),
        new Patient(1009, "Suresh", 3, "09:30:10", "12:00:00"),
        new Patient(1010, "Anitha", 2, "09:18:50", "12:15:00"),

        new Patient(1001, "Arun", 2, "09:35:40", "10:00:00"),
        new Patient(1012, "Vijay", 1, "09:40:15", "12:30:00"),
        new Patient(1013, "Ram", 3, "09:45:25", "12:45:00"),
        new Patient(1014, "Geetha", 2, "09:50:30", "13:00:00"),
        new Patient(1015, "Manoj", 1, "09:55:45", "13:15:00"),

        new Patient(1006, "Divya", 3, "10:00:20", "11:15:00"),
        new Patient(1017, "Ajay", 2, "10:05:10", "13:30:00"),
        new Patient(1018, "Nisha", 3, "10:10:35", "13:45:00"),
        new Patient(1019, "Hari", 1, "10:15:25", "14:00:00"),
        new Patient(1020, "Kavya", 2, "10:20:50", "14:15:00"),

        new Patient(1021, "Surya", 3, "10:25:15", "14:30:00"),
        new Patient(1022, "Deepa", 1, "10:30:40", "14:45:00"),
        new Patient(1023, "Mohan", 2, "10:35:20", "15:00:00"),
        new Patient(1024, "Rani", 3, "10:40:30", "15:15:00"),
        new Patient(1025, "Ganesh", 1, "10:45:55", "15:30:00"),

        new Patient(1021, "Surya", 3, "10:50:45", "14:30:00"),
        new Patient(1027, "Swathi", 2, "10:55:15", "15:45:00"),
        new Patient(1028, "Vimal", 3, "11:00:25", "16:00:00"),
        new Patient(1029, "Santhosh", 1, "11:05:35", "16:15:00"),
        new Patient(1030, "Lakshmi", 2, "11:10:50", "16:30:00")
    };

    public static void main(String[] args) {

        System.out.println("Total Appointments: " + patients.length);

        for (Patient p : patients) {
            p.display();
        }
    }
}
Output:
Total Appointments: 30
1001 Arun 2 09:05:10 10:00:00
1002 Bala 1 09:10:25 10:15:00
1003 Kumar 3 09:02:15 10:30:00
1004 Ravi 1 09:00:30 10:45:00
1005 Priya 2 09:15:45 11:00:00
1006 Divya 3 09:20:05 11:15:00
1007 Karthik 1 09:12:20 11:30:00
1008 Meena 2 09:25:35 11:45:00
1009 Suresh 3 09:30:10 12:00:00
1010 Anitha 2 09:18:50 12:15:00
1001 Arun 2 09:35:40 10:00:00
1012 Vijay 1 09:40:15 12:30:00
1013 Ram 3 09:45:25 12:45:00
1014 Geetha 2 09:50:30 13:00:00
1015 Manoj 1 09:55:45 13:15:00
1006 Divya 3 10:00:20 11:15:00
1017 Ajay 2 10:05:10 13:30:00
1018 Nisha 3 10:10:35 13:45:00
1019 Hari 1 10:15:25 14:00:00
1020 Kavya 2 10:20:50 14:15:00
1021 Surya 3 10:25:15 14:30:00
1022 Deepa 1 10:30:40 14:45:00
1023 Mohan 2 10:35:20 15:00:00
1024 Rani 3 10:40:30 15:15:00
1025 Ganesh 1 10:45:55 15:30:00
1021 Surya 3 10:50:45 14:30:00
1027 Swathi 2 10:55:15 15:45:00
1028 Vimal 3 11:00:25 16:00:00
1029 Santhosh 1 11:05:35 16:15:00
1030 Lakshmi 2 11:10:50 16:30:00
