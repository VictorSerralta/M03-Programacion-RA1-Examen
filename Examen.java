import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        // Problema 1
        /* System.out.println("A quina hora exacta va iniciar la carrera:");
        int hora = sc.nextInt();
        int minuts = sc.nextInt();
        int segons = sc.nextInt();
        System.out.println("Quant temps va trigar la cursa?");
        int horasEmpleades = sc.nextInt();
        int minutsEmpleats = sc.nextInt();
        int segonsEmpleats = sc.nextInt();
        int segonFinal = segons + segonsEmpleats;
        int minutFinal = minuts + minutsEmpleats;
        int horaFinal = hora + horasEmpleades;
        if (segonFinal >= 60) {
            minutFinal = minutFinal + (segonFinal/60);
            segonFinal = segonFinal - 60;
        }
        if (minutFinal >= 60) {
            horaFinal = horaFinal + (minutFinal/60);
            minutFinal = minutFinal - 60;
        }
        System.out.println(horaFinal+":"+minutFinal+":"+segonFinal);
        */


        /* Problema 2
        int Ntemps = sc.nextInt();
        int tempsRapid = 21;
        int tempsLent = 0;
        int tempsMitja = 0;
        int i = 0;
        int rendimentBaix = 0;
        int rendimentExcellent = 0;
        while (Ntemps > 0) {
            if (Ntemps <= 20) {
                System.out.println("Participant " + (i+1) + " te un rendiment excel·lent");
                rendimentExcellent ++;

            } else if (Ntemps <= 30) {
                System.out.println("Participant " + (i+1) + " te un rendiment bo");
            } else if (Ntemps <= 45) {
                System.out.println("Participant " + (i+1) + " te un rendiment normal");
            } else {
                System.out.println("Participant " + (i+1) + " te un rendiment baix");

                rendimentBaix ++;
            }

            if (Ntemps < tempsRapid) {
                tempsRapid = Ntemps;
            }

            if (Ntemps > tempsLent) {
                tempsLent = Ntemps;
            }

            tempsMitja = tempsMitja + Ntemps;
            Ntemps = sc.nextInt();
            i++;
        }
        int tempsMitjaFinal = tempsMitja / i;
        System.out.println("El temps mes rapid: "+ tempsRapid);
        System.out.println("El temps mes lent: " + tempsLent);
        System.out.println("El temps mitja: " +tempsMitjaFinal);
        if (rendimentBaix >= i/2) System.out.println("La cursa s'ha de repetir amb millor preparació");
        if (rendimentExcellent >= i/3) System.out.println("La cursa era massa fàcil");
        */



        // Problema 3
        /*
        int N = sc.nextInt();

        if (N>=5) {
            for (int linea = 0; linea < N; linea++) {
                for (int columnas = 0; columnas < N; columnas++) {
                    if (linea == 0 || linea == N - 1 || columnas == 0 || columnas == N - 1 || columnas == linea || columnas == N - 1 - linea) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }

                System.out.println();
            }

        }
        */


    }
}
