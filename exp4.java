import java.util.Scanner;

public class exp4{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the numbers:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		while(b != 0){
			int temp=b;
			b=a%b;
			a=temp;
		}		
		System.out.println("HCF = "+a);
	}			
}