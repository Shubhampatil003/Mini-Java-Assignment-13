import java.util.ArrayList;
import java.util.Scanner;

public class CompareArrayList {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("No. of Elements in 1st ArrayList : ");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			arr.add(sc.nextInt());
		}
		
		ArrayList<Integer> brr=new ArrayList<Integer>();
		
		System.out.println("No. of Elements in 2nd ArrayList : ");
		int m=sc.nextInt();
		
		for(int i=0;i<m;i++) {
			brr.add(sc.nextInt());
		}
		
		if(arr.equals(brr)) {
			System.out.println("ArrayLists are Equal !!");
		}
		else
			System.out.println("ArrayLists are Not Equal !!");

	}

}
