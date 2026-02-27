public class Palindrome {
    public static boolean isPalindrome(String text){
        int left = 0;
        int right = text.length()-1;
        while(left < right){

            if(!Character.isLetter(text.charAt(left))){
                left++;
            } else if(!Character.isLetter(text.charAt(right))){
                right--;
            } else{
                if(Character.toLowerCase(text.charAt(left))!=Character.toLowerCase(text.charAt(right))){
                    return false;
                }
                left++;
                right--;
            }

        }
        return true;
    }
    public static void main(String args[]){
        String text = "ABC3s2CB79A";
        System.out.println("a".length());
        System.out.println("".length());
        System.out.println(isPalindrome(text));
        System.out.println(isPalindromeWithStrReverseMethod(text));
    }
    public static boolean isPalindromeWithStrReverseMethod(String text){
        if(text == null){
            return false;
        }
        String cleanText = text.replaceAll("[^a-zA-Z]","");
        String reverseText = new StringBuilder(cleanText).reverse().toString();
        return cleanText.equalsIgnoreCase(reverseText);
    }
}
