import java.util.Scanner;


public class Array2DService {
	public static void acceptData(int[][] arr) {
//		int[][] arr1 = new int[2][2]; 
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.println("Enter data for rom "+i+"column"+j );
				arr[i][j] = sc.nextInt();
			}
		}
	}
	
	public static void displayData(int[][] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.println(arr[i][j]+"\t");
			}
		}
	}
	
	
	public static int addAllNumbers(int[][] arr) {
		int sum=0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				sum += arr[i][j];
			}
		}
		return sum;
	}
	
	
	public static int[] addRowWise(int[][] arr) {
		int[] temp = new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			temp[i] = 0;
			for (int j = 0; j < arr[i].length; j++) {
				temp[i] += arr[i][j];
			}
		}
		return temp;
	}
	
	
	public static int[] addColumnWise(int[][] arr) {
		int[] temp = new int[arr[0].length];
		for (int i = 0; i < arr[0].length; i++) {
			temp[i] = 0;
			for (int j = 0; j < arr.length; j++) {
				temp[i] += arr[j][i];
			}
		}
		return temp;
	}

	
	public static int[][] multiplyArray(int[][] arr,int[][] arr1){
		int[][] temp=new int[arr.length][arr[0].length];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				for(int k=0;k<arr[0].length;k++) {
					temp[i][j] += arr[i][k]*arr1[k][j];
				}
			}
		}
		return temp;
	}
	
	
	public static int[][] findTranspose(int[][] arr){
		if(arr.length == arr[0].length) {
			int[][] temp = new int[arr.length][arr[0].length];
			for(int i=0;i<arr.length;i++) {
				for (int j = 0; j < arr[0].length; j++) {
					temp[i][j] = arr[j][i];
				}
			}
			return temp;
		}
		return null;
	}
}
