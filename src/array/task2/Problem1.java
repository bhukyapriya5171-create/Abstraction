package array.task2;
import java.util.Scanner;

public class Problem1 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number of element");
		int n= sc.nextInt();
		int[] arr=new int[n];
		int sum=0;
		System.out.println("Enter" +n+"Elements:");
		for(int i=0;i<n;i++) {
			arr[i]= sc.nextInt();
			sum = sum + arr[i];
		}
		System.out.println("sum of element =" +sum);
		sc.close();
		
		

	}

}
