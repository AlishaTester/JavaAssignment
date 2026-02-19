package assignmentFolder;

public class assignment110 {
public static void main(String[] args) {
	//widning &narrowing-byte,short,int,long,float,double
		byte s=-4;
		short h=s;
		System.out.println(h);
		short j=807;
		int l=j;
		System.out.println(l);
		
		int a=20;
		//long b=a;//implicite may
		long b=(long)a;//explicite way
		System.out.println(b);//widning
		long m=23422l;
		float c=(float)m;
		float v=234.545f;
		double z=v;
		System.out.println(z);
		//narrowing
		
}
}
