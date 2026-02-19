package STRING_Program;

public class DuplicataeNumberinArray {
public static void main(String[] args) {
	int a[]=new int[5];
	a[0]=2;
	a[1]=2;
	a[2]=3;
	a[3]=4;
	a[4]=3;
	for (int i=0;i<a.length;i++) {
        boolean isDuplicate = false;
		for(int j=i+1;j<a.length;j++) {
			if (a[j]==a[i]) {
				isDuplicate = true;
			//	System.out.println(a[j]);
			}
		} if (isDuplicate==false) {
            System.out.print(a[i] + " ");
        }
	}
}
}
