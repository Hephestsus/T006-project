public class main {

    public static void main(String[] args) {

        int run = 0;
        int safe = 0;
        int argument = 0;

        System.out.println("Scanning movie theater seating arrangements...");
        System.out.println("---------------------------------------------");

        for (int a = 1; a <= 4; a++) {
            for (int b = 1; b <= 4; b++) {
                for (int c = 1; c <= 4; c++) {
                    for (int d = 1; d <= 4; d++) {

                        if (a != b && a != c && a != d &&
                                b != c && b != d &&
                                c != d) {

                            run++;

                            int[] seats = {a, b, c, d};

                            int pos1 = 0;
                            int pos2 = 0;

                            for (int i = 0; i < 4; i++) {
                                if (seats[i] == 1) pos1 = i;
                                if (seats[i] == 2) pos2 = i;
                            }

                            System.out.print("Run " + run + ": ");
                            System.out.print("[" + a + ", " + b + ", " + c + ", " + d + "] -> ");

                            if (Math.abs(pos1 - pos2) == 1) {
                                System.out.println("ARGUMENT! (Alice & Bob next to each other)");
                                argument++;
                            } else {
                                System.out.println("SAFE (Alice & Bob separated)");
                                safe++;
                            }
                        }
                    }
                }
            }
        }

        System.out.println("---------------------------------------------");
        System.out.println("SEARCH COMPLETE.");
        System.out.println("Total possible arrangements: " + run);
        System.out.println("Total safe arrangements: " + safe);
        System.out.println("Total arguments prevented: " + safe);
    }
}
