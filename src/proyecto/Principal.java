package proyecto;
import java.util.Scanner;
public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaAntiChoque sistema = new SistemaAntiChoque();

        System.out.println("=== SISTEMA ANTI-CHOQUE ===");
        System.out.print("Modelo del carro: ");
        String modelo = sc.nextLine();
        System.out.print("Velocidad en km/h (ej: 60): ");
        double vel = Double.parseDouble(sc.nextLine());
        System.out.print("Distancia al obstaculo en metros (ej: 20): ");
        double dist = Double.parseDouble(sc.nextLine());

        Carro miCarro = new Carro(modelo, vel);
        Sensor miSensor = new Sensor(dist);

        miCarro.mostrarEstado();
        miSensor.mostrarLectura();

        sistema.calcularChoque(miCarro, miSensor);
        sistema.actuar(miCarro, miSensor);

        miCarro.mostrarEstado();
        sc.close();
    }
}
