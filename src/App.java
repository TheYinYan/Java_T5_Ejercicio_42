public class App {
    public static void main(String[] args) throws Exception {
        int num = 0;
        boolean correcto = false;
        do {
            num = Integer.parseInt(System.console().readLine("Por favor, introduzca un número entero positivo: "));

            if (num <= 0)
                System.out.println("Introduce un numero mayor que 0");
            else
                correcto = true;

        } while (!correcto);

        for (int i = 0; i < 5; i++) {
            int aux = num + i;
            int j = 2;
            boolean primo = true;
            switch (aux) {
                case 1 -> primo = false;
                case 2 -> primo = true;
                default -> {
                    do {
                        if ((double) aux % j == 0) {
                            primo = false;
                        }
                        j++;
                    } while (primo == true && j < aux / 2);
                }
            }
            System.out.printf("%d%s es primo%n", aux, (primo == true) ? "" : " no");
        }
    }
}
