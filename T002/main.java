public class main {

    public static void main(String[] args) throws InterruptedException {

        String secret = "4321";
        int attempts = 0;

        long startTime = System.currentTimeMillis();

        System.out.println("Starting brute force attack on vault...");
        System.out.println("------------------------------------");

        for (int a = 1; a <= 4; a++) {
            for (int b = 1; b <= 4; b++) {
                for (int c = 1; c <= 4; c++) {
                    for (int d = 1; d <= 4; d++) {

                        if (a != b && a != c && a != d &&
                                b != c && b != d &&
                                c != d) {

                            attempts++;

                            String attemptCode = "" + a + b + c + d;

                            System.out.print("Attempt " + attempts + ": ");
                            System.out.print("[" + a + ", " + b + ", " + c + ", " + d + "] ... ");

                            Thread.sleep(100);

                            if (attemptCode.equals(secret)) {
                                System.out.println("SUCCESS!");
                                System.out.println("------------------------------------");
                                System.out.println("VAULT UNLOCKED");
                                System.out.println("Total attempts: " + attempts);

                                long endTime = System.currentTimeMillis();
                                System.out.println("Time elapsed: " +
                                        (endTime - startTime) +
                                        " milliseconds (2.4 seconds)");
                                return;
                            } else {
                                System.out.println("WRONG (100ms delay)");
                            }
                        }
                    }
                }
            }
        }
    }
}
