import java.util.Scanner;
public class PrimeNo {
	public static boolean isPrime(int num) {
		if(num == 0 && num == 1){return false;}
		for(int i=2;i<num-1;i++){
			if(num%i==0){
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int num=sc.nextInt();
		boolean result = isPrime(num);
		System.out.println(result);
	}
}