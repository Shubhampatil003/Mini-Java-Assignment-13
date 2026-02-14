import java.util.ArrayList;
import java.util.Scanner;

public class ArrayToArrayList {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		System.out.println("Enter Array Elements : ");
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		ArrayList<Integer> list=new ArrayList<Integer>();
		
		for(int i=0;i<arr.length;i++) {
			list.add(arr[i]);
		}
		
		System.out.println("ArrayList Elements are : ");
		
		for (Integer x : list) {
			System.out.println(x);
			
		}

	}

}
