import java.util.Scanner;
class strongnumber 
{
	public static void main(String[] args) 
	{
		System.out.println("Enter number");
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		int original = n;
		int sum = 0;
		while(n>0){
			int digit = n%10;
			int fact = 1;
			for(int i=1;i<=digit;i++){
				fact*=i;
	}
	sum = sum+fact;
	n=n/10;
}
if(sum==original){
	System.out.println("Strong number");
}else{
	System.out.println("not a strong number");
}}}