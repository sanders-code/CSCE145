// written by Myya Sanders
import java.util.Scanner;

public class Triangles {
	public static void main(String[] args) {
		Scanner k= new Scanner (System.in);
		System.out.println("Enter a positve number");
		int size = k.nextInt();
		
		
		for(int i = 1; i <= size; i++)     // growing
		{
			for(int j = 1; j <= i; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	
		
		for(int i = size - 1; i >= 1; i--)    // shrinking
		{
			for(int j = 1; j <= i; j++)
			{
				System.out.print("*");
			}
			System.out.println();
			
		}
		
		k.close();

	}

}
