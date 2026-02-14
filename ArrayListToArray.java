import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListToArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter ArrayList Elements :");
		for(int i=0;i<n;i++) {
			arr.add(sc.nextInt());
		}
		
		Integer brr[]=arr.toArray(new Integer[0]);
		
		System.out.println("Array Elements are :");
		for (Integer i : brr) {
			System.out.println(i);
			
		}
	}

}
