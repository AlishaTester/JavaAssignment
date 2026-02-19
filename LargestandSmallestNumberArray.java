package STRING_Program;

public class LargestandSmallestNumberArray {
public static void main(String[] args) {
	int a[]=new int[4];
	a[0]=23;
	a[1]=243;
	a[2]=234;
	a[3]=67;
	int min=a[0];
	int max=a[0];
	for (int i=0;i<a.length;i++) {
		if (max<a[i]) {
			max=a[i];
		}
		if (min>a[i]) {
			min=a[i];
		}
	}System.out.println(max);
	System.out.println(min);
}
}
