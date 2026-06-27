package ReverseCharArray;

public class WordbyWord {

    public static char[] reverse(char a[], int p1, int p2){
        while(p1<=p2){
            char temp=a[p1];
            a[p1]=a[p2];
            a[p2]=temp;
            p1++;
            p2--;

        }
        return a;
    }
    public static void main(String[] args) {
        char b[]={'i',' ','l','i','k','e',' ','e','a','t','i','n','g',' ','a','p','p','l','e','s'};
        int s=0;
        int e=b.length-1;
        reverse(b,s,e);
         e=0;
        for(int i=0  ;i<b.length;){

            while( e<b.length &&b[e]!=' '){
                e++;
            }
            reverse(b,s,e-1);
            s=e+1;

            e=e+1;
            i=e+1;
        }
        System.out.println( );

        for (char c : b) {
            System.out.print(c);
        }

        // same method in different way
        char[] a ={'i',' ','l','i','k','e',' ','e','a','t','i','n','g',' ','m','a','n','g','o','e','s'};
        int p1=0,p2=0;
        reverse(a,p1,a.length-1);
        
        while(p1!=a.length){
            while( p2<a.length && a[p2]!=' '){
                p2++;
            }

            reverse(a,p1,p2-1);
            if(p2==a.length){
                break;
            }
            p2=p2+1;
            p1=p2;
        }
        System.out.println( );

        for (char c : a) {
            System.out.print(c);
        }

    }
}
