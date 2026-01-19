
// I've explained the code I've written in Readme.md file please review that. 
// Thankyou,
// Asutosh


public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
      
        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];

       
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

       
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "listen";
        String t1 = "silent";
        System.out.println(isAnagram(s1, t1)); 

        String s2 = "rat";
        String t2 = "car";
        System.out.println(isAnagram(s2, t2)); 
    }
}
