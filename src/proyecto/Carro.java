package proyecto;

public class Carro {
    private String modelo;
    private double velocidad;
    private double velocidadMs;
    private boolean estaFrenando;

    public Carro(String modelo, double velocidadKmh) {
        this.modelo = modelo;
        this.velocidad = velocidadKmh;
        this.velocidadMs = velocidadKmh / 3.6;
        this.estaFrenando = false;
    }

    public void frenar() {
        this.estaFrenando = true;
        this.velocidad = 0;
        this.velocidadMs = 0;
        System.out.println("!!! FRENADO DE EMERGENCIA ACTIVADO !!!");
        System.out.println("El carro se detuvo para evitar el choque.");
    }

    public void reducirVelocidad() {
        this.velocidad = velocidad * 0.5;
        this.velocidadMs = velocidad / 3.6;
        System.out.println(">> Alerta: Reduciendo velocidad a " + velocidad + " km/h");
    }

    public void mostrarEstado() {
        System.out.println("Carro: " + modelo + " | Velocidad: " + velocidad + " km/h | Frenando: " + estaFrenando);
    }

    public double getVelocidadMs() { return velocidadMs; }
    public double getVelocidad() { return velocidad; }
}
