package whileloop;

public class Armstrong {
		public static void main(String[]args) {
			for(int num=100;num<=10000;num++) {
				//153,370,1634,0,1,371,407
				int temp=num;
				int len=0;
				while(num!=0) {
					len++;
					  num/=10;
				}
				temp = num;
				int sum=0;
				while(num!=0) {
					int last=num%10;
					int pow =1;
					for(int i=1;i<=len;i++) {
					pow=pow*last;
					}
					sum=sum+pow;
					num/=10;
				}
				if(temp==sum) {
					System.out.println(temp+" is a Armstrong number");
				}
				else {
					System.out.println(temp+" is not a Armstrong number");
				}
		}
}
}
			
				
			


		
			


