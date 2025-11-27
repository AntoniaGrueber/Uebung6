package h1;

public class H1_main {
public static void main(String[] args) {
	int [] a= {2,3,4};
	int [] b= {4,3,2};
	System.out.println(isMirrowArray(a,b));
	
}
	public static boolean isMirrowArray(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		for (int i= 0; i< a.length; i++) {
		if (a[i]!=b[a.length -1 -i]) {
			return false;
		}
		}
		return true;
	
	}
}
