
import java.util.*;

 class Desorting {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); 
		while (t-- > 0) {
			long n = scanner.nextLong(); 
			long[] arr = new long[(int) n];
			for (int i = 0; i < n; i++) {
				arr[i] = scanner.nextLong(); 
			}
			long op=Long.MAX_VALUE;
			for(int i=0;i<n-1;i++){
				if(arr[i]<=arr[i+1]){
					long df=arr[i+1]-arr[i];
					op=Math.min(df/2+1,op);}
else{
	op=0;break;
}
				}
				System.out.println(op);


			}
    
}}
