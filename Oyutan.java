import java.util.Scanner;

public class Oyutan {

    public static Integer utgaAvah(Scanner sc, String msg, int min, int max) {

        while (true) {
            System.out.print(msg);

            if (sc.hasNextInt()) {
                int utga = sc.nextInt();

                if (utga == -1) {
                    return null;
                }

                if (utga >= min && utga <= max) {
                    return utga;
                }

                System.out.println("Buruu utga! Dahin oruulna uu.");

            } else {
                System.out.println("Too oruulna uu!");
                sc.next();
            }
        }
    }

    public static void golchBodoh(Scanner sc) {

        Integer n = utgaAvah(sc,
                "нийт хэдэн хичээлийн дүн оруулах вэ ? ", 1, 250);

        if (n == null) {
            System.out.println("зогссон.");
            return;
        }

        double niilber = 0;
        int niitCredit = 0;
        int oruulsanHicheel = 0;

        for (int i = 1; i <= n; i++) {

            System.out.println("\n" + i + "-р хичээл");

            Integer dun = utgaAvah(sc,
                    "дүн оруул (0-100.   //,//  '-1' дарвал гарна): ", 0, 100);

            if (dun == null) {
                break;
            }

            Integer credit = utgaAvah(sc,
                    "кредит  ('-1' дарвал цэс рүү гарна ): ", 1, 5);

            if (credit == null) {
                break;
            }

            double golch;

            if (dun >= 96) {
                golch = 4.0;
            } else if (dun >= 91) {
                golch = 3.7;
            } else if (dun >= 88) {
                golch = 3.4;
            } else if (dun >= 84) {
                golch = 3.0;
            } else if (dun >= 81) {
                golch = 2.7;
            } else if (dun >= 78) {
                golch = 2.4;
            } else if (dun >= 74) {
                golch = 2.0;
            } else if (dun >= 71) {
                golch = 1.7;
            } else if (dun >= 68) {
                golch = 1.3;
            } else if (dun >= 64) {
                golch = 1.0;
            } else if (dun >= 60) {
                golch = 0.7;
            } else {
                golch = 0;
            }

            niilber += golch * credit;
            niitCredit += credit;
            oruulsanHicheel++;

        }

        System.out.println("\n.         Гарсан үр дүн танилцуулгаа");

        System.out.println("Оруулсан хичэээл: " + oruulsanHicheel);

        if (oruulsanHicheel == 0 || niitCredit == 0) {
            System.out.println("Golch bodoh bolomjgui!");
            return;
        }

        double GPA = niilber / niitCredit;

        System.out.printf(" голч : %.2f\n", GPA);
        System.out.println(" нийт кредит : " + niitCredit);
    }
}