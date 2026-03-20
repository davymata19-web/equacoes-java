import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
	double a,b,y,c,x;
	double x1 = 0;
	double x2 = 0;
	
	System.out.println ("===CALCULADORA DE EQUACAO===");
	
	System.out.println ("DIGITE O VALOR DE A: ");
	a = scanner.nextDouble();
	
	System.out.println("DIGITE O VALOR DE B: ");
	b = scanner.nextDouble();
	
	System.out.println("DIGITE O VALOR DE C (DIGITE 0 PARA EQUACAO DE PRIMEIRO GRAU)");
	c = scanner.nextDouble();
	
	if (c != 0){
	    y= (b*b) - 4*a*c;
	    
	    if (y>0){
	    x1= ((-b)+y)/2*a;
	     x2= ((-b)-y)/2*a;
	    } else {
	        System.out.println("RAIZ NAO EXISTE");
	    }
	     System.out.println("RAIZ 1: " + x1);
	     System.out.println("RAIZ 2: "+ x2);
	} else if (c == 0){
	    x= (-b)/a;
	    System.out.println("RESULTADO: "+ x);
	} else {
	    System.out.println("ERRO");
	}
		scanner.close();
	}
}