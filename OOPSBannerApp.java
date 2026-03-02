public class OOPSBannerApp {

    // Method to build letter O
    public static String[] buildO() {
        return new String[] {
            String.join("", "  *****  "),
            String.join("", " *     * "),
            String.join("", " *     * "),
            String.join("", " *     * "),
            String.join("", " *     * "),
            String.join("", " *     * "),
            String.join("", "  *****  ")
        };
    }

    // Method to build letter P
    public static String[] buildP() {
        return new String[] {
            String.join("", " ******  "),
            String.join("", " *     * "),
            String.join("", " *     * "),
            String.join("", " ******  "),
            String.join("", " *       "),
            String.join("", " *       "),
            String.join("", " *       ")
        };
    }

    // Method to build letter S
    public static String[] buildS() {
        return new String[] {
            String.join("", "  *****  "),
            String.join("", " *     * "),
            String.join("", " *       "),
            String.join("", "  *****  "),
            String.join("", "       * "),
            String.join("", " *     * "),
            String.join("", "  *****  ")
        };
    }

    public static void main(String[] args) {

        // Build letters
        String[] O1 = buildO();
        String[] O2 = buildO();
        String[] P  = buildP();
        String[] S  = buildS();

        // Declare and initialize banner array in single statement
        String[] banner = {
            O1[0] + " " + O2[0] + " " + P[0] + " " + S[0],
            O1[1] + " " + O2[1] + " " + P[1] + " " + S[1],
            O1[2] + " " + O2[2] + " " + P[2] + " " + S[2],
            O1[3] + " " + O2[3] + " " + P[3] + " " + S[3],
            O1[4] + " " + O2[4] + " " + P[4] + " " + S[4],
            O1[5] + " " + O2[5] + " " + P[5] + " " + S[5],
            O1[6] + " " + O2[6] + " " + P[6] + " " + S[6]
        };

        // Print using enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}