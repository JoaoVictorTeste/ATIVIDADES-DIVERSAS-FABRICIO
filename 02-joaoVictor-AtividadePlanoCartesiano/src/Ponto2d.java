public class Ponto2d {
    private double x;
    private double y;

    public Ponto2d() {
        this.x = 0;
        this.y = 0;
    }

    public Ponto2d(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Ponto2d(Ponto2d outro) {
        this.x = outro.x;
        this.y = outro.y;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }


    public void mover() {
        this.x = 0;
        this.y = 0;
    }

    public void mover(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void mover(Ponto2d outro) {
        this.x = outro.x;
        this.y = outro.y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    public double distancia(Ponto2d outro) {
        double dx = this.x - outro.x;
        double dy = this.y - outro.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Ponto2d clone() {
        return new Ponto2d(this.x, this.y);
    }
}
