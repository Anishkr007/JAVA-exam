import java.util.*;

class Main{

    public static boolean isstr(String s){
        int left = 0;
        int right = s.length() - 1;

        while (left <= right){
            char a = s.charAt(left);
            char b = s.charAt(right);

            if (!((a=='0' && b=='0') ||
                  (a=='1' && b=='1') ||
                  (a=='6' && b=='9') ||
                  (a=='8' && b=='8') ||
                  (a=='9' && b=='6'))) {

                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        if(isstr(s)){
            System.out.print("YES");
        }
        else{
            System.out.print("NO");
        }
    }
}
