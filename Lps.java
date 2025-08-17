public class Lps {
    private static String storeString = "";

    public static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void ishelper(String str, int index) {
        if (index == str.length()) {
            return;
        }
        for (int i = index + 1; i <= str.length(); i++) {
            String st = str.substring(index, i);
            if (isPalindrome(st)) {
                if (st.length() > storeString.length()) {
                    storeString = st;
                }
            }
        }
        ishelper(str, index + 1);
    }

    public static void main(String[] args) {
        String str = "babad";
        
        ishelper(str, 0);
        System.out.println("store String: " + storeString);
    }
}
