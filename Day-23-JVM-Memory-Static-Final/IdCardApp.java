public class IdCardApp {
    public static void main(String[] args) {
        System.out.println("===== COLLEGE ID CARD GENERATOR =====");
        System.out.println("College code: " + CollegeConfig.COLLEGE_CODE);
        System.out.println("Max cards    : " + CollegeConfig.MAX_CARDS);
        System.out.println("(CollegeConfig static block has NOT run yet: both are compile-time constants)");

        CardRegistry registry = CardRegistry.getInstance();

        System.out.println("\n--- Issuing cards ---");
        System.out.println(registry.issue("Aarav", "ECE"));
        System.out.println(registry.issue("Diya", "CSE"));
        System.out.println(registry.issue("Kabir", new String("ECE")));
        System.out.println(registry.issue("Meera", "MECH"));
        System.out.println(registry.issue("Rohan", "CSE"));
        try {
            registry.issue("Isha", "ECE");
        } catch (IllegalStateException ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        System.out.println("\n--- Lookup ---");
        registry.find("TGP-CSE-2025-002")
                .ifPresent(c -> System.out.println("Found: " + c));
        System.out.println("Missing: " + registry.find("TGP-XXX-2025-999").isPresent());

        System.out.println("\n--- Static & Singleton checks ---");
        System.out.println("Cards issued (static counter): " + IdCard.getIssuedCount());
        System.out.println("Same registry instance: " + (registry == CardRegistry.getInstance()));

        System.out.println("\n--- String Pool (intern) ---");
        IdCard[] cards = registry.all().toArray(new IdCard[0]);
        System.out.println("Aarav & Kabir branch same object: "
                + (cards[0].getBranch() == cards[2].getBranch()));
        String raw = new String("ECE");
        System.out.println("new String(\"ECE\") == stored branch: "
                + (raw == cards[0].getBranch()));
    }
}
