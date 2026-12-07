/*
 * Home Inventory Program
 * By Fabian Leon
 * 12/6/26
 */
public class Home {
	// Private variables for home information
	
	private int squareFeet;
	private String address;
	private String city;
	private String state;
	private int zipCode;
	private String modelName;
	private String saleStatus;

	// Constructor for home information
	
	public Home(int squareFeet, String address, String city, String state, int zipCode, String modelName, String saleStatus) {
		
		try {
			
			this.squareFeet = squareFeet;
			this.address = address;
			this.city = city;
			this.state = state;
			this.zipCode = zipCode;
			this.modelName = modelName;
			this.saleStatus = saleStatus;
			
		} catch (Exception e) {
			
			System.out.println("Cant create home: " + e.getMessage());
			
		
		}
	}
	
	// Start a new home 
	
	public String createHome(int squareFeet, String address, String city, String state, int zipCode, String modelName,String saleStatus) {
		
		try {
			
			if (this.address == null || this.address.isEmpty()  ) {
				this.squareFeet = squareFeet;
				this.address = address;
				this.city = city;
				this.state = state;
				this.zipCode = zipCode;
				this.modelName = modelName;
				this.saleStatus = saleStatus;
				
				return "House created";
				
			} else {
				
				return "House exists try another";
				
			}
			
		} catch (Exception e) {
			return "Failed to create home: " + e.getMessage();
				
			}
		}
	
	// Delete existing home
	
	public String deleteHome(String modelName, String address, int zipCode) {
		
		try {
	
			if (this.address != null &&
				!this.address.isEmpty() &&
				this.modelName.equals(modelName) &&
				this.address.equals(address) &&
				this.zipCode == zipCode) {
				
				this.squareFeet = 0;
				this.address = "";
				this.city = "";
				this.state = "";
				this.zipCode = 0;
				this.modelName = "";
				this.saleStatus = "";
				
				return "house deleted";
				
			} else {
				
				return "House not found" ;
					
			}
			
		} catch (Exception e) {
			
			return "Failed to delete home: " + e.getMessage();
			
				}	
			}
	// return stored zip code
	
	public int getHomeZipCode() {
		
		try {
			
			return this.zipCode;
			
		} catch (Exception e) {
			
			System.out.println("Failed to get zip code");
			return 0;
				
		}
	}
	
	//Update home information
	
	public String updateHome(int squareFeet, String address, String city, String state, int zipCode, String modelName,String saleStatus) {
		
	try {
		
		if (this.address != null &&
			!this.address.isEmpty()) {
			
			if (saleStatus.equals ("sold") ||
				saleStatus.equals("available") ||
				saleStatus.equals("under contract")) {
				
				this.squareFeet = squareFeet;
				this.address = address;
				this.city = city;
				this.state = state;
				this.zipCode = zipCode;
				this.modelName = modelName;
				this.saleStatus = saleStatus;
				
				return "House updated";
				
			} else {
				
				return "Invalid sale status";
				
			}
			
		} else {
			
			return "House not found";
			
			}
		
			} catch (Exception e) {
				
				return "Failed to update home: " + e.getMessage();
		}		
	
	}
	
	// List information of home
	
	public String[] listHome() {
		
		try {
			String[] homeInfo = new String[7];
			
			homeInfo[0] = "Square Feet: " + this.squareFeet;
			homeInfo[1] = "Address: " + this.address;
			homeInfo[2] = "City: " + this.city;
			homeInfo[3] = "State: " + this.state;
			homeInfo[4] = "Zip Code: " + this.zipCode;
			homeInfo[5] = "Model Name: " + this.modelName;
			homeInfo[6] = "Sale Status: " + this.saleStatus;
			
			return homeInfo;
			
		} catch (Exception e) {
			
			return new String[] {"Failed to list the home: " + e.getMessage()};
			
		}
	}
			
}
 
