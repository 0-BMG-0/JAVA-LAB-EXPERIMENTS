import java.util.Scanner;

public class fib{
	public static void fibonacci(int n){
	int a=0;
	int b=1;

	int arr[]=new int[n];
	arr[0]=0;
	for(int i=1;i<n;i++){
		int c = a+b;
		arr[i]=c;
		a=b;
		b=c;
	}
	System.out.println("the fibonacci elements are : ");
	for(int j=0;j<n;j++){
		System.out.println(arr[j]);
	}

}

	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number n :");
		int n=sc.nextInt();
		fibonacci(n);
		//System.out.println("fibonacci = "+fact);		
		
	}			
}