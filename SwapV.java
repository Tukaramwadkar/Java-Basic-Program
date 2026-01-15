public class SwapV
{
	public static void main(String [] x)
	{
		int a=Integer.parseInt(x[0]);
		int b=Integer.parseInt(x[1]);
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		System.out.println("Output after swapping");
		System.out.println("swapping variable:" +a);
		System.out.println("swapping variable:" +b);
	}
}

//output
C:\Program Files\Java\jdk-21\bin>javac SwapV.java

C:\Program Files\Java\jdk-21\bin>java SwapV 10 15
Output after swapping
swapping variable:15
swapping variable:10
