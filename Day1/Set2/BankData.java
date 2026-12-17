package Day1_Set2;

public class BankData {

    static Transaction[] transactions = {

        new Transaction(1001, "A101", 500, "SHOP", "2026-12-17 09:10:50"),
        new Transaction(1002, "A101", 1200, "MART", "2026-12-17 09:05:00"),
        new Transaction(1003, "A101", 750, "BOOKS", "2026-12-17 09:08:00"),
        new Transaction(1004, "A101", 1500, "CAFE", "2026-12-17 09:05:00"),
        new Transaction(1005, "A105", 300, "FOOD", "2026-12-17 09:12:05"),

        new Transaction(1006, "A106", 2200, "TECH", "2026-12-17 09:12:15"),
        new Transaction(1007, "A107", 450, "SHOP", "2026-12-17 09:13:10"),
        new Transaction(1008, "A108", 950, "MART", "2026-12-17 09:13:20"),
        new Transaction(1009, "A109", 1800, "FOOD", "2026-12-17 09:14:05"),
        new Transaction(1010, "A110", 650, "CAFE", "2026-12-17 09:14:15"),

        new Transaction(1011, "A101", 500, "SHOP", "2026-12-17 09:11:20"),
        new Transaction(1012, "A112", 2500, "TECH", "2026-12-17 09:15:15"),
        new Transaction(1013, "A113", 850, "MART", "2026-12-17 09:16:10"),
        new Transaction(1014, "A114", 100, "CAFE", "2026-12-17 09:16:20"),
        new Transaction(1015, "A115", 3200, "TECH", "2026-12-17 09:17:05"),

        new Transaction(1016, "A106", 2200, "TECH", "2026-12-17 09:13:15"),
        new Transaction(1017, "A117", 1350, "SHOP", "2026-12-17 09:18:10"),
        new Transaction(1018, "A118", 550, "FOOD", "2026-12-17 09:18:20"),
        new Transaction(1019, "A119", 4000, "TECH", "2026-12-17 09:19:05"),
        new Transaction(1020, "A120", 1700, "MART", "2026-12-17 09:19:15"),

        new Transaction(1021, "A121", 2800, "HOME", "2026-12-17 09:20:05"),
        new Transaction(1022, "A122", 900, "SHOP", "2026-12-17 09:20:15"),
        new Transaction(1023, "A123", 600, "CAFE", "2026-12-17 09:21:10"),
        new Transaction(1024, "A124", 1900, "TECH", "2026-12-17 09:21:20"),
        new Transaction(1025, "A125", 350, "FOOD", "2026-12-17 09:22:05"),

        new Transaction(1026, "A121", 2800, "HOME", "2026-12-17 09:20:50"),
        new Transaction(1027, "A127", 4500, "TECH", "2026-12-17 09:23:10"),
        new Transaction(1028, "A128", 1100, "MART", "2026-12-17 09:23:20"),
        new Transaction(1029, "A129", 700, "SHOP", "2026-12-17 09:24:05"),
        new Transaction(1030, "A130", 1600, "HOME", "2026-12-17 09:24:15")
    };

    public static void main(String[] args) {

        System.out.println("Total Transactions: " +
                           transactions.length);

        for (Transaction t : transactions) {
            t.display();
        }
    }
}
Output:

Total Transactions: 30
1001 A101 500.0 SHOP 2026-12-17T09:10:50
1002 A101 1200.0 MART 2026-12-17T09:05
1003 A101 750.0 BOOKS 2026-12-17T09:08
1004 A101 1500.0 CAFE 2026-12-17T09:05
1005 A105 300.0 FOOD 2026-12-17T09:12:05
1006 A106 2200.0 TECH 2026-12-17T09:12:15
1007 A107 450.0 SHOP 2026-12-17T09:13:10
1008 A108 950.0 MART 2026-12-17T09:13:20
1009 A109 1800.0 FOOD 2026-12-17T09:14:05
1010 A110 650.0 CAFE 2026-12-17T09:14:15
1011 A101 500.0 SHOP 2026-12-17T09:11:20
1012 A112 2500.0 TECH 2026-12-17T09:15:15
1013 A113 850.0 MART 2026-12-17T09:16:10
1014 A114 100.0 CAFE 2026-12-17T09:16:20
1015 A115 3200.0 TECH 2026-12-17T09:17:05
1016 A106 2200.0 TECH 2026-12-17T09:13:15
1017 A117 1350.0 SHOP 2026-12-17T09:18:10
1018 A118 550.0 FOOD 2026-12-17T09:18:20
1019 A119 4000.0 TECH 2026-12-17T09:19:05
1020 A120 1700.0 MART 2026-12-17T09:19:15
1021 A121 2800.0 HOME 2026-12-17T09:20:05
1022 A122 900.0 SHOP 2026-12-17T09:20:15
1023 A123 600.0 CAFE 2026-12-17T09:21:10
1024 A124 1900.0 TECH 2026-12-17T09:21:20
1025 A125 350.0 FOOD 2026-12-17T09:22:05
1026 A121 2800.0 HOME 2026-12-17T09:20:50
1027 A127 4500.0 TECH 2026-12-17T09:23:10
1028 A128 1100.0 MART 2026-12-17T09:23:20
1029 A129 700.0 SHOP 2026-12-17T09:24:05
1030 A130 1600.0 HOME 2026-12-17T09:24:15
