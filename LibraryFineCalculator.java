public class LibraryFineCalculator 
{
	public static void fine(int days){
		
		double total=0.0;
		if (days==0)
		{
			System.out.println("No Fine");
			return;
		}
		if (days>0 && days<5)
		{
			total=0.40*days;
		}
		else if (days>=6 && days<=10)
		{
			total=0.65*days;
		}
		else{
			total=0.80*days;
		}
		System.out.println("The total fine is Rs."+total);
	}
	
	public static void main(String[] args) 
	{
		int days=20;
		fine(days);
	}
}
