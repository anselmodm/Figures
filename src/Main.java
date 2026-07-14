import java.util.Scanner;

//@ADM_07JUN2026 Exercicio Módulo 1: JAVA. Tema 8 - Tarefa2: Figuras
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Introduza o valor de X: ");
        double X = in.nextDouble();
        System.out.println("Introduza o valor de Y: ");
        double  Y = in.nextDouble();
        System.out.println("Introduza o valor de Z: ");
        double  Z = in.nextDouble();

        //Valores de X Y Z
        System.out.println("***** Valores inseridos ******* ");
        System.out.println("X: "+X);
        System.out.println("Y: "+Y);
        System.out.println("Z: "+Z);

        //System.out.println("***** Retangulo ******* ");
        //retangulo
        System.out.println("\n***** Retangulo ******* ");
        Retangulo r1 = new Retangulo(X,Y);
        System.out.println("Área do retângulo: "+r1.area());
        System.out.println("Perimetro do retângulo: "+r1.perimetro());

        //Cubo
        System.out.println("\n***** Cubo ******* ");
        Cubo c1 = new Cubo(X, Y, Z);
        System.out.println("Área do cubo: "+c1.area());
        System.out.println("Volume do cubo: "+c1.volume());
        System.out.println("Aresta do cubo: "+c1.getAresta());

        //Circulo
        System.out.println("\n***** Circulo ******* ");
        Circulo cl1 = new Circulo(X,Y);
        System.out.println("Área do circulo: "+cl1.area());
        System.out.println("Perimetro do circulo: "+cl1.perimetro());
        System.out.println("Raio do circulo: "+cl1.getRaio());

        //Esfera
        System.out.println("\n***** Esfera ******* ");
        Esfera e1 = new Esfera(X,Y,Z);
        System.out.println("Área da esfera: "+e1.area());
        System.out.println("Volume da esfera: "+e1.volume());
        System.out.println("Raio da esfera: "+e1.getRaio());
    }
}