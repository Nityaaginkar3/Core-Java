package Armstrong;

public class Armstrong {
	int n = 153, temp = n, sum = 0;{
	while(n>0) {
		int digit = n%10;
		sum += digit*digit*digit;
		n/=10;
	}
	System.out.println(sum == temp? "Armstrong" : "Not Armstrong");

	}

}