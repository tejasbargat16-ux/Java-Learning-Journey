package com.tejas.modern;

public class SwitchTextBlockDemo {

    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    static String dayType(Day d) {
        return switch (d) {
            case SAT, SUN -> "Weekend";
            case MON, TUE, WED, THU, FRI -> "Weekday";
        };   // enum ke saare constants cover, default ki zaroorat nahi
    }

    static int daysInMonth(int month, boolean leap) {
        return switch (month) {
            case 4, 6, 9, 11 -> 30;
            case 2 -> leap ? 29 : 28;
            default -> 31;
        };
    }

    static String grade(int marks) {
        return switch (marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6, 5, 4 -> "D";
            default -> "F";
        };
    }

    static String describe(int n) {
        return switch (n % 3) {
            case 0 -> "divisible by 3";
            case 1 -> {
                String s = "remainder 1";
                yield s + " (block with yield)";
            }
            default -> "remainder 2";
        };
    }

    public static void main(String[] args) {
        System.out.println("1. dayType: SAT=" + dayType(Day.SAT) + ", WED=" + dayType(Day.WED));
        System.out.println("2. daysInMonth: Feb(leap)=" + daysInMonth(2, true)
                + ", Feb=" + daysInMonth(2, false)
                + ", Apr=" + daysInMonth(4, false)
                + ", Jan=" + daysInMonth(1, false));
        System.out.println("3. grades: 95=" + grade(95) + ", 85=" + grade(85)
                + ", 72=" + grade(72) + ", 45=" + grade(45) + ", 30=" + grade(30));
        System.out.println("4. yield: " + describe(9) + " | " + describe(10) + " | " + describe(11));

        String json = """
                {
                  "name": "Tejas",
                  "course": "Java",
                  "day": 25
                }
                """;
        System.out.println("5. Text block (JSON):");
        System.out.print(json);

        String card = """
                Name  : %s
                Marks : %d
                Grade : %s
                """.formatted("Aarav", 85, grade(85));
        System.out.print("6. formatted():\n" + card);
    }
}