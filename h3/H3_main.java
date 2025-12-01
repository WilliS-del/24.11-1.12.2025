package h3;

public class H3_main {
	public static void main(String[] args) {
		int[][] einheiten = { {50000,20000,10000,5000,2000,1000,500,200,100,50,20,10,5,2,1},
				{0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}};
int imput =89556;
int m = imput;
int n=0;
while (m >= 1 ) {
	if (m >= (einheiten[0][n]) ) {
	m=m-einheiten[0][n];
	einheiten[1][n]=einheiten[1][n]+1;
	} else n=n+1;
}
int j = 0;
	while (j+1 <= 15) {
		System.out.println(einheiten[1][j]);
	j++;
	}
	}
}
