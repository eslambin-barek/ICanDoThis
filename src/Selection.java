import java.util.Scanner;
public class Selection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Read in a number. Calculate the tax based on the following
//		15% on the first $49,020
//		20.5% on the portion over $49,020 up to $98,040
//		26% on the portion over $98,040 up to $151,978
//		29% on the portion over $151,978 up to $216,511
//		33% on the portion over $216,511

//		Example: User enters 220,000. Tax = (0.15*49,020) + (0.205*(98040-49020)) + (0.26*(151978-98040)) + (0.29*(216511-151978)) + (0.33*(220000-216511)) = 7353 + 10049.10 + 14023.88 + 18714.57 + 1151.37 = $51,291.92
		Scanner in = new Scanner(System.in);
		System.out.println("What is your yearly income?");
		double income = in.nextDouble();
		if (income < 49021) {
			double incometaxed = income * 0.85;
			System.out.println("your income after tax is $"+incometaxed +"!");
		}
		if (income < 98041 ) {
			if (income > 49020) {
				double incometaxed = income * 0.795;
				System.out.println("your income after tax is $"+incometaxed +"!");
			}
			if (income < 151979){
				if(income > 98040) {
					double incometaxed = income * 0.74;
					System.out.println("your income after tax is $"+incometaxed +"!");
				}
				
			}
			
		}
		if (income <  216512){
			if(income > 151978) {
				double incometaxed = income * 0.74;
				System.out.println("your income after tax is $"+incometaxed +"!");
			
		
	}

   }
		
		if (income > 216511) {
			double incometaxed = income * 0.66;
			System.out.println("your income after tax is $"+incometaxed +"!");
		}
  }
}