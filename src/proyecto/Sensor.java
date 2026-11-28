package proyecto;

public class Sensor {
    private double distanciaObstaculo;

    public Sensor(double distancia) {
        this.distanciaObstaculo = distancia;
    }

    public double medirDistancia() {
        return distanciaObstaculo;
    }

    public void setDistancia(double nuevaDistancia) {
        this.distanciaObstaculo = nuevaDistancia;
    }

    public void mostrarLectura() {
        System.out.println("Sensor detecta obstaculo a: " + distanciaObstaculo + " metros");
    }
}
