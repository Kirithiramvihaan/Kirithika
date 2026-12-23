package P1;

public class ena {
	
	private  String name; 
	private int number; 
	
	//name 
	
	public  String getname() {
		
		
		return  name;
		
	}
	
	public  void setname(String name) {
		
		this.name=name;
		
		System.out.println(name);
		
	}
	
	

	public static void main(String[] args) {
		ena e = new ena(); 
		e.setname("Ram");

	}

}
