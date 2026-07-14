public class Circulo extends Figura implements Forma2D,FormaCircular{
    private static final  double  PI = 3.14;
    private double raio;
    private double areaCirc;
    private double perCirc;



    //Construtor
    public Circulo(double x, double y){
        super(x,y);
    }


    //implements FormaCircular
    //GetRaio
    @Override
    public double getRaio(){
        raio = Math.sqrt(Math.pow(getX(),2)+Math.pow(getY(),2));
        return raio;
    }

    //implements Forma 2D
    //area
    @Override
    public double area(){
        areaCirc = PI*Math.pow(getRaio(),2);
        return areaCirc;
    }

    //perimetro
    @Override
    public double perimetro(){
        perCirc = 2*PI*getRaio();
        return perCirc;
    }


}
