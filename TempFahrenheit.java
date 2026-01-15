public class TempFahrenheit
{
	public static void main(String [] x)
	{
		double celsius = Double.parseDouble(x[0]);
		double fahrenheit= (double)(celsius*9/5)+32;
		
		System.out.println("Temp in fahrenheit" + fahrenheit);
	}
}