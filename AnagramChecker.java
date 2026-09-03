public class AnagramChecker {
    public static boolean isAnagram(String str1, String str2) {
        // If lengths are different, they cannot be anagrams
        if (str1 == null || str2 == null || str1.length() != str2.length()) {
            return false;
        }

        // 256 covers all standard ASCII characters
        int[] charCounts = new int[256];

        // Track frequencies in a single loop
        for (int i = 0; i < str1.length(); i++) {
            charCounts[str1.charAt(i)]++;
            charCounts[str2.charAt(i)]--;
        }

        // If any value is not zero, the strings are not anagrams
        for (int count : charCounts) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        if (isAnagram(s1, s2)) {
            System.out.println("\"" + s1 + "\" and \"" + s2 + "\" → Anagrams");
        } else {
            System.out.println("\"" + s1 + "\" and \"" + s2 + "\" → Not Anagrams");
        }
    }
}
