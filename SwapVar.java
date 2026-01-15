public class SwapVar
{
	public static void main(String [] x)
	{
		int a= Integer.parseInt(x[0]);
		int b= Integer.parseInt(x[1]);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("Swapping Variable are");
		System.out.println("A after swapping:" +a);
		System.out.println("B after swapping:" +b);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>java SwapVar 10 20
Swapping Variable are
A after swapping:20
B after swapping:10