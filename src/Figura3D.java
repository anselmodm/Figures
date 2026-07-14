/**
 * Extend da classe Figura e contem a coordenada Z
 */
public class Figura3D extends Figura {
    double z;

    //Construtor
    public Figura3D(double x,double y,double z){
        super(x,y);
        this.z = z;
    }

    //Gets  e Sets

    public double getZ() {
        return z;
    }

    public void setZ(double z) {
        this.z = z;
    }
}
