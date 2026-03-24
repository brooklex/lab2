import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DemoPabellónCirugía {
    private List<PabellónCirugía> pabellones;

    public DemoPabellónCirugía() {
        pabellones = new ArrayList<>();
    }

    public void procesa() {
        Scanner scanner = new Scanner(System.in);


        for (int i = 0; i < 6; i++) {
            System.out.println("Ingrese datos para el pabellón " + (i + 1) + ":");

            System.out.print("Número: ");
            int número = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Especialidad: ");
            String especialidad = scanner.nextLine();

            PabellónCirugía pabellón = new PabellónCirugía(número, especialidad);
            pabellones.add(pabellón);
        }


        for (int i = 0; i < pabellones.size(); i++) {
            if (i % 2 == 0) {
                pabellones.get(i).setOcupado(true);
            }
        }


        System.out.println("\nDatos de todos los pabellones:");
        for (PabellónCirugía p : pabellones) {
            System.out.println(p);
        }


        System.out.println("\nBúsqueda de pabellones iguales:");
        boolean encontrados = false;
        for (int i = 0; i < pabellones.size(); i++) {
            for (int j = i + 1; j < pabellones.size(); j++) {
                if (pabellones.get(i).equals(pabellones.get(j))) {
                    System.out.println("Pabellones iguales en posiciones: " + i + " y " + j);
                    encontrados = true;
                }
            }
        }
        if (!encontrados) {
            System.out.println("No hay pabellones iguales.");
        }


    }

    public static void main(String[] args) {
        DemoPabellónCirugía demo = new DemoPabellónCirugía();
        demo.procesa();
    }
}