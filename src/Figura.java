/**
 * Contem as coordenadas da posição da figura x,y
 */
public class Figura {
    private double x;
    private double y;


    //Contrutor
    public Figura(double x, double y){
        this.x = x;
        this.y = y;
    }

    //Getter's and Setter's


    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}