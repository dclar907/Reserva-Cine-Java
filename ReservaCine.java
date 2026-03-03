import java.util.Scanner;

public class ReservaCine {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Crear matriz 3x4
        int[][] asientos = new int[3][4];

        System.out.println("Ingrese fila (0 a 2): ");
        int f = teclado.nextInt();

        System.out.println("Ingrese columna (0 a 3): ");
        int c = teclado.nextInt();

        // Verificar que esté dentro del rango
        if (f >= 0 && f < 3 && c >= 0 && c < 4) {
            asientos[f][c] = 1;
        } else {
            System.out.println("Asiento inválido");
        }

        System.out.println("Estado de la sala:");

        // Mostrar matriz con bucles anidados
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }

        teclado.close();
    }
}
 