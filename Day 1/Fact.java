import java.util.Scanner;
class Fact{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter A number: ");
int num = sc.nextInt();
Fact f1 = new Fact();

System.out.print(f1.calcFact(num));
}
public int calcFact(int n){
	if(n == 0 && n == 1){
	return 1;
		}
	else{
int fact = 1;
	for(int i = 1; i<=n; i++){
	fact *= i;
	}
	return fact;
     }
   }
 }