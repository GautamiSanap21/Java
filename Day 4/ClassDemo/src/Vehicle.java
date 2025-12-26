import java.util.Date;

public class Vehicle {
	private int vehicleID;
	private String vehicleOwnerName;
	private String vehicleType;
	private Date vehicleDateOfPurchase;
	
	//Default Constructor
	public Vehicle() {
		vehicleID = 0;
		vehicleOwnerName = null;
		vehicleType = null;
		vehicleDateOfPurchase = null;
	}
	
	//Parameterized Constructor
	public Vehicle(int vid, String name, String type, Date date ) {
		vehicleID = vid;
		vehicleOwnerName = name;
		vehicleType = type;
		vehicleDateOfPurchase = date;
	}
	
	
	//Setter
	public void setVehicleID(int id) {
		vehicleID = id;
	}
	public void setVehicleOwnerName(String name) {
		vehicleOwnerName= name;
	}
	public void setVehicleType(String type) {
		vehicleType = type;
	}
	public void setVehicleDateOfPurchase(Date date) {
		vehicleDateOfPurchase = date;
	}
	
	
	
	//Getter
	public int getVehicleID() {
		return vehicleID;
	}
	public String getVehicleOwnerName() {
		return vehicleOwnerName;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public Date getVehicleDateOfPurchase() {
		return vehicleDateOfPurchase;
	}
	
	public String toString() {
		return "Vehicle ID: "+vehicleID+"Vehicle Owner Nmae: "+vehicleOwnerName+"Type Of Vehicle"+vehicleType+"Date Of Purchase"+vehicleDateOfPurchase;
	}
}
