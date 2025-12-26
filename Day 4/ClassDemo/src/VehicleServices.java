import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class VehicleServices {
	static Vehicle[] vehicles = new Vehicle[100]; 
	static int cnt = 0;
	static {
		vehicles[0] = new Vehicle(01, "Abc", "2-wheeler", new Date(2002,11,11));
		vehicles[1] = new Vehicle(02, "Def", "4-wheeler", new Date(2005,3,23));
		vehicles[2] = new Vehicle(03, "Ghi", "4-wheeler", new Date(2000,6,12));
		cnt = 3;
	}
	
	public static boolean addData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Vehicle ID");
		int vehicleID = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name of Owner");
		String vehicleOwnerName = sc.nextLine();
		System.out.println("Enter Type Of Vehicle");
		String vehicleType = sc.nextLine();
		System.out.println("Enter Date of Purchase(yyyy/mm/dd)");
		String vehicleDateOfPurchase = sc.next();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		Date vDate = null;
		try {
			vDate = sdf.parse(vehicleDateOfPurchase);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		Vehicle v1 = new Vehicle(vehicleID, vehicleOwnerName, vehicleType, vDate);
		if (cnt == 100) {
			return false;
		} else {
			vehicles[cnt] = v1;
		}
		cnt++;
		return true;
	}
	
	public static void displayAll() {
		/*for(Student s:studarr) {
			if(s==null)
				break;
			else
				System.out.println(s);
		}*/
		for(int i=0;i<cnt;i++) {
			System.out.println(vehicles[i]);
		}
	}
	
}	
