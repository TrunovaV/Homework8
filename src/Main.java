//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        System.out.println("Задача 1, 2");

        int[] nomber = new int[3];
        nomber[0] = 1;
        nomber[1] = 2;
        nomber[2] = 3;
        for (int index = 0; index < nomber.length; index++) {
            if (index == nomber.length - 1) {
                System.out.println(nomber[index]);
                break;
            }
            System.out.print(nomber[index] + ", ");
        }

        double[] nomber1 = {1.57, 7.654, 9.986};
        for (int index = 0; index < nomber1.length; index++) {
            if (index == nomber1.length - 1) {
                System.out.println(nomber1[index]);
                break;
            }
            System.out.print(nomber1[index] + ", ");
        }

        int [] nomber2 = {2, 4, 8, 16, 32};
        for (int index = 0; index < nomber2.length; index++) {
            if (index == nomber2.length - 1) {
                System.out.println(nomber2[index]);
                break;
            }
            System.out.print(nomber2[index] + ", ");

        }

        System.out.println("Задача 3");

        for (int index = nomber.length -1 ; index >= 0; index--) {
            if (index == 0) {
                System.out.println(nomber[index]);
                break;
            }
            System.out.print(nomber[index] + ", ");
        }
        for (int index = nomber1.length -1 ; index >= 0; index--) {
            if (index == 0) {
                System.out.println(nomber1[index]);
                break;
            }
            System.out.print(nomber1[index] + ", ");
        }
        for (int index = nomber2.length -1 ; index >= 0; index--) {
            if (index == 0) {
                System.out.println(nomber2[index]);
                break;
            }
            System.out.print(nomber2[index] + ", ");
        }

        System.out.println("Задача 4");
        for (int index = 0; index < nomber.length; index++) {
            if (nomber[index] % 2 != 0) {
                nomber[index]++;
            }
            if (index == nomber.length - 1) {
                System.out.println(nomber[index]);
                break;
            }
            System.out.print(nomber[index] + ", ");
        }

    }
}