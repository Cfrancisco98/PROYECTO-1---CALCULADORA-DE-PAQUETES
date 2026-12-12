
public class Paquete {

    // Atributos privados
    private double pesoFisico;
    private double largo;
    private double ancho;
    private double alto;
    private double distancia;

    // Constructor
    public Paquete(double pesoFisico, double largo,
                   double ancho, double alto, double distancia) {

        setPesoFisico(pesoFisico);
        setLargo(largo);
        setAncho(ancho);
        setAlto(alto);
        setDistancia(distancia);
    }

    // Métodos SET con validaciones
    public void setPesoFisico(double pesoFisico) {
        if (pesoFisico <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }
        this.pesoFisico = pesoFisico;
    }

    public void setLargo(double largo) {
        if (largo <= 0) {
            throw new IllegalArgumentException("El largo debe ser mayor que cero.");
        }
        this.largo = largo;
    }

    public void setAncho(double ancho) {
        if (ancho <= 0) {
            throw new IllegalArgumentException("El ancho debe ser mayor que cero.");
        }
        this.ancho = ancho;
    }

    public void setAlto(double alto) {
        if (alto <= 0) {
            throw new IllegalArgumentException("El alto debe ser mayor que cero.");
        }
        this.alto = alto;
    }

    public void setDistancia(double distancia) {
        if (distancia <= 0) {
            throw new IllegalArgumentException("La distancia debe ser mayor que cero.");
        }
        this.distancia = distancia;
    }

    // Métodos GET
    public double getPesoFisico() {
        return pesoFisico;
    }

    public double getLargo() {
        return largo;
    }

    public double getAncho() {
        return ancho;
    }

    public double getAlto() {
        return alto;
    }

    public double getDistancia() {
        return distancia;
    }

    // Calcular peso volumétrico
    public double calcularPesoVolumetrico() {
        return (largo * ancho * alto) / 5000;
    }

    // Determinar peso que se utilizará para cobrar
    public double calcularPesoFinal() {
        return Math.max(pesoFisico, calcularPesoVolumetrico());
    }

    // Calcular costo del envío
    public double calcularCosto(double tarifaKg, double tarifaKm) {

        if (tarifaKg <= 0 || tarifaKm <= 0) {
            throw new IllegalArgumentException("Las tarifas deben ser mayores que cero.");
        }

        return (calcularPesoFinal() * tarifaKg) + (distancia * tarifaKm);
    }
}
