package Day6;

public class Demo10 {
public static void main(String[]args) {
	int[]expence= {100,200,300,400,500};
	int[]prefixsum=new int[expence.length];
	prefixsum[0]=expence[0];
	for(int i=1;i<expence.length;i++) {
		prefixsum[i]=prefixsum[i-1]+expence[i];
	}
	int sum=prefixsum[4]-prefixsum[0];
	System.out.println("Total Spent=$"+sum);
}
}
