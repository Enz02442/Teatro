import java.util.Scanner;

public class Teatro {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[][] sala = new char[12][12];

        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                sala[i][j] = 'L';
            }
        }

        int escolha = -1;

        while (escolha != 0) {

            System.out.println("1 - Reservar");
            System.out.println("2 - Comprar");
            System.out.println("3 - Mostrar mapa");
            System.out.println("0 - Sair");

            escolha = sc.nextInt();

            if (escolha == 1) {

                System.out.print("Linha: ");
                int l = sc.nextInt();
                System.out.print("Coluna: ");
                int c = sc.nextInt();

                if (sala[l][c] == 'L') {
                    sala[l][c] = 'R';
                    System.out.println("Reservado!");
                }
            }

            if (escolha == 2) {
                System.out.print("Linha: ");
                int l = sc.nextInt();
                System.out.print("Coluna: ");
                int c = sc.nextInt();
                if (sala[l][c] == 'L' || sala[l][c] == 'R') {
                    sala[l][c] = 'X';
                    System.out.println("Comprado!");
                }
            }

            if (escolha == 3) {

                System.out.println("\nMapa:");
                for (int i = 0; i < 12; i++) {
                    for (int j = 0; j < 12; j++) {

                        if (sala[i][j] == 'L')
                            System.out.print("[ ]");
                        if (sala[i][j] == 'R')
                            System.out.print("[R]");
                        if (sala[i][j] == 'X')
                            System.out.print("[X]");
                    }
                    System.out.println();
                }
            }
        }

        sc.close();
    }
}