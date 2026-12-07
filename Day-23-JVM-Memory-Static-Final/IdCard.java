public final class IdCard {
    private static int sequence = 0;      // shared counter

    private final String id;
    private final String name;
    private final String branch;

    public IdCard(String name, String branch) {
        sequence++;
        this.name = name;
        this.branch = branch.intern();    // ek branch = ek shared String object
        this.id = String.format("%s-%s-%d-%03d",
                CollegeConfig.COLLEGE_CODE, this.branch, CollegeConfig.YEAR, sequence);
    }

    public static int getIssuedCount() { return sequence; }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getBranch() { return branch; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + branch;
    }
}
