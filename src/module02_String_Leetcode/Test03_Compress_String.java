package module02_String_Leetcode;

public class Test03_Compress_String {


    static void main() {

        String str = "aaaabbcddd";

        int i=0;
        int j=0;
        String ans ="";

        while(j<str.length()){
                  if(str.charAt(i)==str.charAt(j)){
                     j++;
                  }else{
                      ans = ans+str.charAt(i);
                      int len =j-i;
                      if(len>1){
                          ans = ans +len;
                      }

                      i=j; // i ko leao j pe
                  }


        }
        ans = ans+str.charAt(i);
        int len =j-i;
        if(len>1){
            ans = ans +len;
        }


        System.out.println(ans+" ");
    }
}
