import java.util.Scanner;

public class FahrenheitIntoCelsius {
		    public static void main(String[] args) {
				Scanner sc = new Scanner(System.in);
				System.out.print("Input a degree in Farenheit : ");
				double f = sc.nextDouble();
			    double c = (f - 32) * 5 / 9;
			    System.out.println(f + " degree Fahrenheit is equal to " + c + " in Celcius");
				 
				
				
				
			}
		

	}



