import java.util.Scanner;
class Table{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		printtable(n);
	}
	public static void printtable(int n){
		for(int i=1;i<=10;i++){
			System.out.println(n+"*"+i+"="+(n*i));
		}
	} 
}