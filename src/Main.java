import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double peso;
        int distancia;
        String tipo;
        int recargoTipo;
        int tarifaBase;
        int recargoDistancia;
        double totalFinal;
        String resumen;

        // 1. Pedir peso
        do {
            System.out.print("Ingrese el peso del paquete: ");
            peso = sc.nextDouble();
        } while (!Ejercicios.validarPeso(peso));

        // 2. Pedir distancia
        System.out.print("Ingrese la distancia en km: ");
        distancia = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // 3. Pedir tipo de envío
        do {
            System.out.print("Ingrese tipo de envío (normal / express / prioritario): ");
            tipo = sc.nextLine();
            recargoTipo = Ejercicios.calcularRecargoTipo(tipo);
        } while (
                !tipo.equalsIgnoreCase("normal") &&
                        !tipo.equalsIgnoreCase("express") &&
                        !tipo.equalsIgnoreCase("prioritario")
        );

        // Cálculos
        tarifaBase = Ejercicios.calcularTarifaBase(peso);
        recargoDistancia = Ejercicios.calcularRecargoDistancia(distancia);

        totalFinal = tarifaBase + recargoDistancia +
                (tarifaBase * recargoTipo / 100.0);

        // 4. Generar resumen
        resumen = Ejercicios.generarResumen(
                tarifaBase,
                recargoDistancia,
                recargoTipo,
                totalFinal
        );

        // 5. Imprimir resumen
        System.out.println(resumen);

        sc.close();
    }
    }
