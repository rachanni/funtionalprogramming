package supplier;

import java.util.function.Supplier;

public class GetSixDigitOtp {

	public static void main(String[] args) {
		
//		write a supplier to get randon six digit otp
		
		Supplier<Integer> getSixDigitOtp= () -> {
			
			int otp =0;
			
			 for(int i=0; i<6; i++) {
				 
//			 take proper care while casting
//			 otp = 10 * otp + (int)Math.random()*7;
				 
//				 why you are restricting digit 0 t 6
//				 otp can contain any digit between 0 to 9
//				 otp = 10 * otp + (int)(Math.random()*7);
				 
//				 debug why you are getting 5 digit otp some times?
				 otp = 10 * otp + (int)(Math.random()*10);
			 }
			return otp;
		};
		
		System.out.println(getSixDigitOtp.get());
		System.out.println(getSixDigitOtp.get());
		System.out.println(getSixDigitOtp.get());
		System.out.println(getSixDigitOtp.get());
		System.out.println(getSixDigitOtp.get());
		System.out.println(getSixDigitOtp.get());
	}
}
