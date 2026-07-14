public class Retangulo extends Figura implements Forma2D {
    public Retangulo(double x, double y){
        super(x,y);
    }
    double area;
    double perimetro;

    //area
    @Override
    public double area(){
         area = getX() * getY();
        return area;
    }

    //perimetro
    @Override
    public double perimetro(){
         perimetro = 2*(getX()+getY());
        return perimetro;
    }
}
