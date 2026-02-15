package array.task2;
import java.util.Scanner;

public class problem2 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number of element :");
		int n = sc. nextInt();
		int [] arr =new int[n];
		int evencount =0;
		int oddcount=0;
		System.out.println("Enter" +n+ " element:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			
			
			
		
		if(arr[i]%2==0) {
			evencount++;
			
		
	}
		else {
			oddcount++;
		}
		}
	
		System.out.println("Even count :" + evencount);
		System.out.println("odd count :" +oddcount);
		sc.close();
		

	}

}
