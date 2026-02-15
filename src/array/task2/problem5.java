package array.task2;
import java.util.Scanner;

public class problem5 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number of element");
		int n = sc.nextInt();
		int[] arr = new int[n];
		int[] newArr =new int[n];
		System.out.println("Enter" +n+ "element:");
		for(int i= 0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		 for(int i = 0; i < n; i++) {
	            newArr[i] = arr[i];
	        }
		
		System.out.println("Element copied to new array:");
		for(int i = 0; i<n; i++) {
			System.out.println(newArr[i]+ "");
		}
		sc.close();
		

	}

}
