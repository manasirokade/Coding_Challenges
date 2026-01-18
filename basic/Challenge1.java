package basic;

	import java.util.Scanner;
	public class Challenge1 {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			// input size array
			int N = sc.nextInt();
			int X = sc.nextInt();
			
			 int[] arr = new int[N];
		        for (int i = 0; i < N; i++) {
		            arr[i] = sc.nextInt();
		        }

		        boolean found = false;
		        for (int i = 0; i < N; i++) {
		            if (arr[i] == X) {
		                found = true;
		                break;
		            }
		        }
		        //result
		        if (found) {
		            System.out.println("Found");
		        } else {
		            System.out.println("Not Found");
		        }
			
	        sc.close();
	    }
	}


