public class Ejercicios {

    public static boolean validarPeso(double peso){
        boolean verficacion;
        if (peso > 0){
            verficacion = true;
        }else {
            verficacion = false;
        }
        return verficacion;
    }

    public static int calcularTarifaBase(double peso){
        int precio = 0;
        if (peso >= 0 && peso <= 1 ){
            precio = 5;
        }else if (peso > 1 && peso <= 5){
            precio = 10;
        } else if (peso > 5 && peso <= 20) {
            precio = 20;
        } else if (peso > 20 && peso <= 50) {
            precio = 50;
        }
        return precio;
    }

    public static int calcularRecargoDistancia (int km){
        int precioDistancia = 0;
        if (km < 10){
            precioDistancia = 0;
        } else if (km >= 10 && km <= 50) {
            precioDistancia = 5;
        }else if (km > 50 && km < 200){
            precioDistancia = 15;
        }else if (km == 200){
            precioDistancia = 30;
        }
        return precioDistancia;
    }

    public static int calcularRecargoTipo(String tipo) {
        int recargo;

        switch (tipo.toLowerCase()) {
            case "normal":
                recargo = 0;
                break;
            case "express":
                recargo = 15;
                break;
            case "prioritario":
                recargo = 30;
                break;
            default:
                System.out.println("Tipo de envío no válido");
                recargo = 0;
        }

        return recargo;
    }

    public static String generarResumen(
            double tarifaBase,
            double recargoDistancia,
            int recargoTipo,
            double totalFinal
    ) {
        String resumen = "";

        resumen += "===== RESUMEN DEL ENVIO =====\n";
        resumen += "Tarifa base: $" + tarifaBase + "\n";
        resumen += "Recargo por distancia: $" + recargoDistancia + "\n";
        resumen += "Recargo por tipo: " + recargoTipo + "%\n";
        resumen += "Total final: $" + totalFinal + "\n";

        return resumen;
    }


}
