package Jay;

public class Customer {
 
		
		private String name;
	    private int number;
	    
	    public Customer(String name, int number) {
	        this.name = name;
	        this.number = number;
	    }
	    
	    public String getName() {
	        return name;
	    }
	    
	    public int getNumber() {
	        return number;
	    }
	    public String toString() {
	        return "Customer #" + number + " - " + name;
	    }
	}

