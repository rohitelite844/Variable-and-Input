import java.util.Scanner;
public class Demo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Input the value of inch : ");	
		int i = sc.nextInt();
		double m = i*0.0254;
		System.out.println(i+" inch is "+m+" meters ");

	}

}
