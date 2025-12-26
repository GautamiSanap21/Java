import java.util.Scanner;

public class SourceFunction {

	
	
	
	public static void acceptData(int arr[]) {
		Scanner sc1 = new Scanner(System.in);
		for (int i = 0; i < arr.length; i++) {
			System.out.println("Enter Data to store in array: ");
			arr[i] = sc1.nextInt();			
		}
	}
	
	
	public static void displayData(int arr[]) {
		System.out.println("Data from array: ");
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);			
		}
	}
	
	
	public static int addData( int arr[]) {
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		return sum;
	}
	
	public static int findMin( int arr[]) {
		int min = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (min>arr[i]) {
				min = arr[i];
			} 
		}
		return min;
	}
	
	public static int findMax( int arr[]) {
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (max<arr[i]) {
				max = arr[i];
			} 
		}
		return max;
	}
	
	public static boolean findKey( int arr[]) {
		Scanner sc2 = new Scanner(System.in);
		System.out.print("Enter key to search in array: ");
		int key = sc2.nextInt();
		for (int i = 0; i < arr.length; i++) {
			if (key == arr[i]) {
				return true;
			}
		}
		return false;
		
	}
	
	
	public static int findAllOccurrences( int arr[]) {
		Scanner sc2 = new Scanner(System.in);
		System.out.print("Enter key to find it occurrence in array: ");
		int key = sc2.nextInt();
		int cnt = 0;
		for (int i = 0; i < arr.length; i++) {
			if (key == arr[i]) {
				cnt++;
			}
		}
		return cnt;
		
	}
	
	
	public static int findNMax( int arr[]) {
		Scanner sc2 = new Scanner(System.in);
		System.out.print("Enter number to find max on that position");
		int nth = sc2.nextInt();
		
		
	}

	
}
