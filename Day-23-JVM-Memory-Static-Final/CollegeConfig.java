public final class CollegeConfig {
    public static final String COLLEGE_CODE = "TGP";   // compile-time constant
    public static final int MAX_CARDS = 5;             // compile-time constant
    public static final int YEAR;                      // static block mein set hoga

    static {
        System.out.println("[CollegeConfig] static block: loading config once");
        YEAR = 2025;
    }

    private CollegeConfig() { }   // utility class: object nahi banega
}
