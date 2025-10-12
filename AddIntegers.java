import java.util.Scanner;
public class AddIntegers {


		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the number between 0 to 1000 : ");
			int i = sc.nextInt();
			
			int a=i%10;
			int b=i/10;
			int c=b%10;
			int d=b/10;
			int e=i%10;
			System.out.println("The Sum of all "+i+" is "+(a+c+d));
			
			
		
		}
}
