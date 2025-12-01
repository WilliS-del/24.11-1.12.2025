package h1;

public class H1_main {
	public static void main(String[] args) {
		int[] myArray = {1,2,3,4,5,6};
		int b = myArray.length;
		int [] c;
		c = new int[b];
		int i = 0;
		while (i+1 <= b) {
		c [i]=myArray[b-1-i];
		i++;
		}
		int k = 0;
		while (k+1 <= b) {
		myArray[k]=c[k];
		k++;
		}
		int j = 0;
		while (j+1 <= b) {
			System.out.println(c[j]);
		j++;
		}
		System.out.println(b);
	}
}
