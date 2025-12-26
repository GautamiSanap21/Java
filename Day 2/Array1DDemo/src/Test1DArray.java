import java.util.Scanner;
public class Test1DArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the Array");
		int n = sc.nextInt();
		int arr[] = new int[n];
		SourceFunction.acceptData(arr);
		SourceFunction.displayData(arr);
		int sum = SourceFunction.addData(arr);
		System.out.println("The addition is: "+sum);
		int min = SourceFunction.findMin( arr);
		System.out.println("The Minimum number from array is: "+min);
		int max = SourceFunction.findMax( arr);
		System.out.println("The Maximum number from array is: "+max);
		boolean iskeyfound = SourceFunction.findKey(arr);
		if (iskeyfound) {
			System.out.println("Key is found");
		} else {
			System.out.println("Key is not-found");
		}
		int occurrence = SourceFunction.findAllOccurrences(arr);
		System.out.println("The element Occured "+ occurrence + " times");
		

		
		

		sc.close();
	}
	
	

}
