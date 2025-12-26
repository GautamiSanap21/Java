import java.util.Scanner;
class TestClass{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		System.out.println("Factorial is: "+ Factorial(num));

	}
	public static int Factorial(int n){
		if((n==0) && (n==1)){
			return 1;
		}
		int f=1;
		for(int i=1;i<=n;i++){
			
			f = f*i;
		}
		return f;	
	}
}