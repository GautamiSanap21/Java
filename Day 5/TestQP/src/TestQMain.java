import java.util.Scanner;
public class TestQMain {

	public static void main(String[] args) {
		int choice = 0;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("1.To Add new Test /n 2. Display All Tests /n 3. Exit");
			System.out.println("Enter Choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1: 
				boolean status = TestServices.addNewTest();
				if (status) {
					System.out.println("Test Added Successfully...");
				} else {
					System.out.println("Error: Test Not Added");
				}
				break;
				
				
			case 2: 
				TestServices.displayAll();
				break;
				
			case 3: 
				System.out.println("Dhanyawad");
				break;
				
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
		} while (choice!=3);
		
		
	}

}
