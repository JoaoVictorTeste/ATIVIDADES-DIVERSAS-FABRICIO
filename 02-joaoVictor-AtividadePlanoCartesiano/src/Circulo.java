public class Circulo {
    private double raio;
    private Ponto2d centro;

    public Circulo(double raio, Ponto2d centro) {
        this.raio = raio;
        this.centro = new Ponto2d(centro);
    }

    public Circulo(double raio) {
        this.raio = raio;
        this.centro = new Ponto2d();
    }

    public double getRaio() { return raio; }
    public void setRaio(double raio) { this.raio = raio; }

    public Ponto2d getCentro() { return centro; }

    public void inflar() {
        raio += 1;
    }

    public void desinflar() {
        if (raio > 1) {
            raio -= 1;
        } else {
            System.out.println("O raio não pode ficar menor ou igual a zero!");
        }
    }

    public void mover() {
        centro.mover();
    }

    public void mover(double x, double y) {
        centro.mover(x, y);
    }

    public void mover(Ponto2d ponto) {
        centro.mover(ponto);
    }

    public double area() {
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "Círculo [centro=" + centro + ", raio=" + raio + "]";
    }
}