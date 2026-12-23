package P2;

public class Array {
	
	
	public  static  void  ss() {
		
		//static  -> multi ->2 D -> row & Column 
		
		//row - 2  column - 3 
		
		int  num[][]= { {  10,20,30    } ,  {  40,50,60 }  }; 
		
		
		
		System.out.println(num[0][1]);
		
		System.out.println(num[1][2]);
		
		
		//print the over all values  -> nested for loop 
		
		//row 
		
		for(int i=0;i<2;i++) {
			
			//colum 
			for(int j=0;j<3;j++) {
				
				System.out.print(num[i][j]   +"\t");
				
			}
			
			System.out.println();
			
			
		}
		
		//10   20  30 
	//40  50  60 
		
	}

	public static void main(String[] args) {
		ss(); 
	}

}
