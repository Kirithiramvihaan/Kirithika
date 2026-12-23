package P1;

public class Infoget  extends Data {
	
	
	
	public  void loan (int interest) {
		
		System.out.println(interest);
		
		
	}

	
	public  void  add() {
		
		
		System.out.println("add");
	}
	
	public static void main(String[] args) {
		
		Data  d = new Infoget();   // calling methos or virtual method 
		d.loan(20);
		
		
		Infoget  i = new Infoget(); 
		i.add();

	}

}
