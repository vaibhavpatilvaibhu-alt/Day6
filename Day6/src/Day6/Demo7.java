
	package Day6;
	public class Demo7 {
	    public static void main(String[] args) {
	        int[] numbers = {2, 3, 4, 5, 6,8, 1};
	        int target = 7;
	        int minilength = numbers.length + 1;
	        for (int i = 0; i < numbers.length; i++) {
	            int sum = 0;
	            for (int j = i; j < numbers.length; j++) {
	                sum = sum + numbers[j];
	                if (sum >= target) {
	                    int length = j - i + 1;
	                    if (length < minilength) {
	                        minilength = length;
	                    }
	                    break;
	                }
	            }
	        }
	        System.out.println("Smallest window length = " + minilength);
	    }
	}

