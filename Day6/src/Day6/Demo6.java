package Day6;

public class Demo6 {
public static void main(String[]args) {
	int []numbers= {2,3,4,5,6,7,1};
	int target=7;
	int start=0;
	int sum=0;
	int minilength=numbers.length;
	for(int end=0;end<numbers.length;end++) {
		sum=sum+numbers[end];
		while(sum>=target) {
		int length=end-start+1;
		if (length<minilength) {
			minilength=length;
		}
		sum=sum-numbers[start];
		start++;
	}}
	System.out.println("smallest window length="+minilength);
}
}
