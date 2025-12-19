import java.util.Scanner;

public class exp6{
	public static int SUM(int n){
	int sum = 0;
	for (int i = 0;i<n+1;i++){
		sum = sum+i;
	}	
return sum;
}






	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number n :");
		int n=sc.nextInt();
		int sum = SUM(n);
		System.out.println("SUM = "+sum);		
		
	}			
}