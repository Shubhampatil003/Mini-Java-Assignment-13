import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ElementFreqArrayList {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Integer> arr=new ArrayList<Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++) {
			arr.add(sc.nextInt());
		}
		
		
		for(int i=0;i<arr.size()-1;i++) {
			if(arr.get(i)==0)
				continue;
			int count=1;
			for(int j=i+1;j<arr.size();j++) {
				if(arr.get(i).equals(arr.get(j))) {
					count++;
					arr.set(j,0);
					
				}
				
			}
			
			System.out.println("Frequency of " +  arr.get(i) + " is " + count);
		}

	}

}
