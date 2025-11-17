public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Por favor, introduzca la altura de la figura: "));
        if (altura >= 3 && altura % 2 != 0) {
            for (int i = 0; i < altura / 2; i++) {
                for (int j = 0; j < 6 + i; j++) {
                    if (j == i || j == 5 + i) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
            for (int i = altura / 2 + 1; i > 0; i--) {
                for (int j = 1; j < 6 + i; j++) {
                    if (j == i || j == 5 + i) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        } else {
            System.out.println("La altura no es correcta, debe ser un número impar mayor o igual que 3.");
        }

    }
}
