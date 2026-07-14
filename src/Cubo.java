public class Cubo extends Figura3D implements Forma3D{
    private double areaCub;
    private double volumeCub;
    private double aresta;


    //Construtor
    public Cubo(double x,double y,double z){
        super(x,y,z);
    }


    //aresta do cubo
    public double getAresta(){
        aresta = Math.sqrt((Math.pow(getX(),2))+(Math.pow(getY(),2))+(Math.pow(getZ(),2)));
        return aresta;
    }
    //area
    @Override
    public double area() {
        areaCub = 6 * Math.pow(getAresta(),2);
        return areaCub;
    }

    //volume
    @Override
    public double volume(){
        volumeCub = Math.pow(getAresta(),3);
        return volumeCub;
    }
}
