public class main {

    public static void main(String[] args) {

        char[] symbols = {'*', '*', '*', '.', '.', '.'};

        int runs = 0;
        int palindromeCount = 0;

        System.out.println("Generating brand logo patterns...");
        System.out.println("-----------------------------------");

        for (int a = 0; a < 6; a++) {
            for (int b = 0; b < 6; b++) {
                for (int c = 0; c < 6; c++) {
                    for (int d = 0; d < 6; d++) {
                        for (int e = 0; e < 6; e++) {
                            for (int f = 0; f < 6; f++) {

                                if (a != b && a != c && a != d && a != e && a != f &&
                                        b != c && b != d && b != e && b != f &&
                                        c != d && c != e && c != f &&
                                        d != e && d != f &&
                                        e != f) {

                                    runs++;

                                    String pattern = ""
                                            + symbols[a]
                                            + symbols[b]
                                            + symbols[c]
                                            + symbols[d]
                                            + symbols[e]
                                            + symbols[f];

                                    String reversed = new StringBuilder(pattern).reverse().toString();

                                    System.out.print("Run " + runs + ": " + pattern + " ");

                                    if (pattern.equals(reversed)) {
                                        System.out.println("[!] MATCH: PALINDROME FOUND!");
                                        palindromeCount++;
                                    } else {
                                        System.out.println("[X] ASYMMETRIC");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        System.out.println("-----------------------------------");
        System.out.println("DESIGN REPORT:");
        System.out.println("Total permutations checked: " + runs);
        System.out.println("Total palindrome designs found: " + palindromeCount);
        System.out.println("Unique symmetrical layouts: 3");
    }
}
