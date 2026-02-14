import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicateHashset {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> list=new ArrayList<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter Elements :");
		for(int i=0;i<n;i++) {
			list.add(sc.nextInt());
		}
		
		HashSet<Integer> hs=new HashSet<Integer>();
		
		for(int i=0;i<n;i++) {
			hs.add(list.get(i));
		}
		
		System.out.println("Unique Elements :");
		for (Integer x : hs) {
			System.out.println(x);
			
		}
		
		

	}

}
