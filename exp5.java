import java.util.Scanner;

public class exp5{
	
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the number of elements:");
	int n=sc.nextInt();
	int arr[] = new int[n];

	System.out.println("enter the array elements :");
	for(int i=0;i<n;i++){
		arr[i] = sc.nextInt();
	}
	System.out.println("\nthe array elements are in the order: ");
	for(int j=0;j<n;j++){
		System.out.print(arr[j]);
	}

	System.out.println("the array elements in the reverse order: ");
	for(int j=n-1;j>=0;j--){
		System.out.print(arr[j]);
	}

}
}