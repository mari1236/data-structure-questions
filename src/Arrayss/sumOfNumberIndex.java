package Arrayss;

import java.util.ArrayList;

public class sumOfNumberIndex {

	public static void main(String[] args) {
		
		int[] arr= {1,2,3,5,7};
		ArrayList<Integer> a=new ArrayList<>(); 
		int n=arr.length;
		int k=n/2;
		int sum=0;
		int s=12;
		for(int i=0;i<n;i++)
		{
			for(int j=i;j<n;j++)
			{
		
				
				sum=sum+arr[j];
				if(sum==s)
				{
				
					System.out.println("condition are arrived");
					a.add(i);
					a.add(j);
					break;
				}
			
			}
			sum=0;
			
		}
		System.out.println(a);
		
		try {
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		finally {
			
		}

	}

}
