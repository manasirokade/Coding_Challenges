package basic;

	import java.util.Scanner;
	public class Challenge4 {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			int N = sc.nextInt();
			int[] arr = new int[N];
			
			for(int i = 0; i < N; i++) {
				arr[i] = sc.nextInt();
			}
			
			 for (int i = 0; i < N; i++) {
		            if (arr[i] < 0) {
		                arr[i] = 0;
		            }
		        }

		        for (int i = 0; i < N; i++) {
		            System.out.print(arr[i] + " ");
		        }
			sc.close();
		}

	}


