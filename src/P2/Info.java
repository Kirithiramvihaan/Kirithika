package P2;

import java.util.Scanner;

public class Info {
	
	
	public static  void add() {
		
	
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size");
		
		int size  = sc.nextInt(); 
		
		//half dimond 
		
		for(int i=1;i<size;i++) {
			
			for(int j=1;j<size-1;j++) {
				
				System.out.print(" ");
				
			}
			
			//odd start print 
			for(int j=1;j<=(2*i-1);j++) {
				
				System.out.print("*");
			}
			
			System.out.println();
		}
		
		
		//lower half 
		for(int  i=size-1; i>=1;i--) {
			
			for(int j=1;j<size-1;j++) {
				
				System.out.print(" ");
				
			}
			for(int j=1;j<=(2*i-1);j++) {
				
				System.out.print("*");
			}
			
			System.out.println();
		}
		
		sc.close();
		
		
	}

	public static void main(String[] args) {
		
		add();
	
		
		
	}

}
