package h2;

public class H2_main {
	public static void main(String[] args) {
		int n=23432, digits=2;
		int [] a = {0,0,0,0,0,0,0,0,0};
		int l=1;
		digits=0;
		while (l <= n) {
		digits++;
		l=l*10;
		} 
		if (n==0) {
			digits++;
		}
		int k=0;
		while (k <= digits) {
		a[8-k]=n%10;
		n=n/10;
		k++;
		} 
		int j = 0;
		while (j+1 <= 9) {
			System.out.println(a[j]);
		j++;
		}
		System.out.println(digits);
	}
}
