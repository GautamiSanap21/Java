import java.util.Scanner;
public class TestVehicleArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		do {
			System.out.println("1. add new Vehicle\n2. display all\n3. search by id");
			System.out.println("4. search by owner name\n5.exit\nchoice:");
			choice=sc.nextInt();
			switch(choice) {
			case 1:
				boolean status=VehicleServices.addData();
				if(status) {
					System.out.println("Vehicle added successfuly");
				}else {
					System.out.println("error: Not added");
				}
				
				break;
			case 2:
				VehicleServices.displayAll();
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				sc.close();
				System.out.println("Thank you for visiting....");
				break;
			default:
				System.out.println("wrong choice");
				
			}
			}while(choice!=5);
	}
}
