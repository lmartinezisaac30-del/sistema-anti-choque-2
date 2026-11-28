package proyecto;

public class SistemaAntiChoque {
    public boolean calcularChoque(Carro carro, Sensor sensor) {
        double velocidad = carro.getVelocidadMs();
        double distancia = sensor.medirDistancia();
        double friccion = 0.7;
        double gravedad = 9.81;
        double distanciaFrenado = (velocidad * velocidad) / (2 * friccion * gravedad);
        double distanciaSegura = distanciaFrenado + 2.0;

        System.out.println("\n--- CALCULO ANTI-CHOQUE ---");
        System.out.println("Velocidad: " + carro.getVelocidad() + " km/h (" + String.format("%.2f", velocidad) + " m/s)");
        System.out.println("Distancia al obstaculo: " + distancia + " m");
        System.out.println("Distancia que necesitas para frenar: " + String.format("%.2f", distanciaFrenado) + " m");
        System.out.println("Distancia segura (con margen): " + String.format("%.2f", distanciaSegura) + " m");

        if (distancia <= distanciaSegura) {
            System.out.println("RESULTADO: ¡PELIGRO! SI VAS A CHOCAR");
            return true;
        } else if (distancia <= distanciaSegura + 10) {
            System.out.println("RESULTADO: PRECAUCION - Te estas acercando");
            return false;
        } else {
            System.out.println("RESULTADO: SEGURO - Puedes seguir");
            return false;
        }
    }

    public void actuar(Carro carro, Sensor sensor) {
        double velocidad = carro.getVelocidadMs();
        double distancia = sensor.medirDistancia();
        double distanciaFrenado = (velocidad * velocidad) / (2 * 0.7 * 9.81);
        double distanciaSegura = distanciaFrenado + 2.0;

        if (distancia <= distanciaSegura) {
            carro.frenar();
        } else if (distancia <= distanciaSegura + 10) {
            carro.reducirVelocidad();
        } else {
            System.out.println(">> Todo bien, sigue manejando.");
        }
    }
}
