
import java.util.LinkedList;
import java.util.Scanner;

public class Main {

    static Scanner inp = new Scanner(System.in);
    static LinkedList<Pnt> PntLinkedList = new LinkedList<>();

    public static void main(String[] args) {

        boolean youwantcontinue = true;
        int p;
        Main.PntLinkedList.add(new Pnt(0, 0, "o"));
        while (youwantcontinue == true) {
            creatPnt();
            for (int i = 0; i < Pnt.numberofpoints; i++) {
                PntLinkedList.get(i).affichPnt();
            }
            System.out.println("Enter 0 to exit: ");
            p = inp.nextInt();
            inp.nextLine(); // consume newline after nextInt
            if (p == 0) {
                youwantcontinue = false;
            }
        }
    }

    static public boolean checknameRepeated(String Name) {
        boolean lkito = false;
        for (int i = 0; i < Pnt.numberofpoints; i++) {
            if (PntLinkedList.get(i).getName().equals(Name)) {
                System.out.println("The name you entred is alredy tacken by another Point .");
                lkito = true;
                break;
            }
        }
        return lkito;
    }

    static public void creatPnt() {
        int a;
        int b;
        String NAme;
        do {
            System.out.println("Enter the name of your Point:");
            NAme = Main.inp.nextLine();
        } while (checknameRepeated(NAme));

        System.out.println("Enter the X of your Point:");
        a = Main.inp.nextInt();

        System.out.println("Enter the Y of your Point:");
        b = Main.inp.nextInt();
        inp.nextLine(); // consume newline after nextInt

        Main.PntLinkedList.add(new Pnt(a, b, NAme));
    }

}
