import java.util.Random;
public class Repetition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Use a random number generator, pick three digits from 0-9.
//		Repeatedly pick 3-digit numbers until you have the same number as the original 3.
//		Count how many repetitions you needed to do and print out the result.
		Random rnd=new Random();
		int num1 = rnd.nextInt(0, 10);
		int num2 = rnd.nextInt(0, 10);
		int num3 = rnd.nextInt(0, 10);
		System.out.println(num1+" "+num2+" "+ num3);
		int num44 = 0;
		int num54 = 0;
		int num64 = 0;
		while (num44 != num1 || num54 != num2 || num64 != num3) {
			 num44 = rnd.nextInt(0, 10);
			 num54 = rnd.nextInt(0, 10);
			 num64 = rnd.nextInt(0, 10);
				System.out.println(num44+" "+num54+" "+ num64);
		}
	
	
	
	
	
	
	}

}
