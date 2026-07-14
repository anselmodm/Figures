public class Esfera extends Figura3D implements Forma3D,FormaCircular{
    private static final  double  PI = 3.14;
    private double raio;
    private double areaEsf;
    private double volumeEsf;

    //Construtor
    public Esfera (double x, double y,double z){
        super(x,y,z);
    }


    //implements FormaCircular
    @Override
    public double getRaio(){
        raio = Math.sqrt(Math.pow(getX(),2)+Math.pow(getY(),2)+Math.pow(getZ(),2));
        return raio;
    }

    // implements Forma3D
    //Area
    @Override
    public double area(){
        areaEsf = 4*PI*Math.pow(getRaio(),2);
        return areaEsf;
    }

    //Volume
    @Override
    public double volume(){
        volumeEsf = ((4.0/3.0)*PI*Math.pow(getRaio(),3));
        return volumeEsf;
    }

}
