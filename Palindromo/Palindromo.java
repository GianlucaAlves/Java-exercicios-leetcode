package Palindromo;
class Palindromo {
    public static void main(String[] args) {
        Palindromo p = new Palindromo();
        System.out.println(p.isPalindrome(121));
    }

     public boolean isPalindrome(int x) {
       int rev = 0;
       int temp = x;

       if(x < 0) return false;

       while(temp > 0){
            int digito = temp % 10;
            rev = (rev*10) + digito;
            temp = temp/10;
       }
       if(rev==x){
            return true;
       }else{
            return false;
       }
    }
}
