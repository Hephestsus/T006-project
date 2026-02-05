public class main {
    public static void main(String[] args) {
        int run = 0; // atempts counter
        // sorth through from 1 to 6
        for (int a = 1; a <= 6; a++) {
            for (int b = 1; b <= 6; b++) {
                for (int c = 1; c <= 6; c++) {
                    for (int d = 1; d <= 6; d++) {
                        for (int e = 1; e <= 6; e++) {
                            for (int f = 1; f <= 6; f++) {
                                // checking indexes is not repeted
                                if (a != b && a != c && a != d && a != e && a != f &&
                                        b != c && b != d && b != e && b != f &&
                                        c != d && c != e && c != f &&
                                        d != e && d != f &&
                                        e != f) {
                                    run++;
                                    System.out.print("Run " + run + ": ");
                                    System.out.print("[" + a + ", " + b + ", " + c + ", " + d + ", " + e + ", " + f + "] -> ");
                                    // enter the current attempt
                                    // The gravity rule
                                    if (a + b + c != d + e + f) {
                                        System.out.println("FAIL: Gravity");
                                        continue;
                                    }
                                    // The connection rule
                                    if (Math.abs(a - b) == 1 || Math.abs(b - c) == 1 ||
                                            Math.abs(c - d) == 1 || Math.abs(d - e) == 1 ||
                                            Math.abs(e - f) == 1) {
                                        System.out.println("FAIL: Connection");
                                        continue;
                                    }
                                    // The prime rule
                                    if (!isPrime(c) || !isPrime(d)) {
                                        System.out.println("FAIL: Prime");
                                        continue;
                                    }
                                    System.out.println("SUCCESS: ALL RULES PASSED!");
                                    System.out.println("LASERS DEACTIVATED");
                                    System.out.println("FINAL KEY: [" + a + ", " + b + ", " + c + ", " + d + ", " + e + ", " + f + "]");
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    static boolean isPrime(int x) {
        return x == 2 || x == 3 || x == 5;
    }
}

