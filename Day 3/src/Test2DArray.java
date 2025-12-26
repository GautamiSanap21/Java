import java.util.Scanner;
public class Test2DArray {

	public static void main(String[] args) {
		int[][] arr=new int[2][2];
		int[][] arr1 = new int[2][2];
		Array2DService.acceptData(arr);
		Array2DService.displayData(arr);
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		do {
			System.out.println("1.Add all numbers\n2.Add row wise\n3.Add column wise\n4.Multiply array\n5.Find transpose:");
			choice = sc.nextInt();
			switch(choice) {
			case 1:
				int ans = Array2DService.addAllNumbers(arr);
				System.out.println("Addition"+ans);
				break;
				
			case 2:
				int[] arradd = Array2DService.addRowWise(arr);
				for(int i=0;i<arradd.length;i++) {
					System.out.println("Row wise addition is:");
					System.out.println(arradd[i]);
				}
				break;
				
			case 3:
				arradd = Array2DService.addColumnWise(arr);
				for(int j=0;j<arradd.length;j++) {
					System.out.println("Columnwise addition is:");
					System.out.println(arradd[j]);
				}
				break;
				
			case 4:
				int[][] multiply = Array2DService.multiplyArray(arr,arr1);
				if(multiply != null) {
					Array2DService.displayData(multiply);
				}else {
					System.out.println("Multiplication not possible");
				}
				break;
				
			case 5:
				int[][] temp = Array2DService.findTranspose(arr);
				Array2DService.displayData(temp);
				break;
			}
		}while(choice != 6);
	}
	
}
