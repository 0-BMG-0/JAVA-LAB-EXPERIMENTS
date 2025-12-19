import java.util.Scanner;

public class exp3{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number of elements:");
		int n=sc.nextInt();
		for(int i=0;i<n-1;i++){
			System.out.print("*");}
			for(int j=0;j<n;j++){
				System.out.print("*");	
				System.out.println(" ");	
		}		
	}			
}