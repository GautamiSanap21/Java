import java.util.Date;

public class TestVehicle {

	public static void main(String[] args) {
		Vehicle v1 = new Vehicle(01, "kjawg", "2-wheeler", new Date(2022,11,11));
		System.out.println(v1);
		v1.setVehicleID(10);
		v1.getVehicleID();
		System.out.println(v1);

	}

}
