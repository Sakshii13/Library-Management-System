package library;

public abstract class User {

	
	protected String name;
	protected String email;
	protected String phonenumber;
	protected IOOperation[] operations;
	
	
	
	
	     public User() {}
	     
	     
	     public User(String name) {
	    	 this.name = name;
	    	 
	     }
	     
	        public User(String name,String email,String phonenumber) {
	        	this.name = name; 
	        	this.email = email;
	        	this.phonenumber = phonenumber;
	        	
	        }
	     
	
	
	       public String getName()
	      {
		   return name;
		   
	       }
	        public String getEmail() {
	        	
	        	return email;
	        }
	        
	        
            public String getPhoneNumber() {
	        	
	        	return phonenumber;
	        }
            
            @Override
            public abstract String toString();

            public abstract void menu(Database database, User user);
        }
	

