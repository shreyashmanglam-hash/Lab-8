import java.util.Arrays;
public class SH {
    public static void main(String[] args) {
        // i) Converting case of a string
        String name = "SHREYASH";
        if (name.equals(name.toLowerCase())) {
            System.out.println(name.toUpperCase());
        } else if (name.equals(name.toUpperCase())) {
            System.out.println(name.toLowerCase());
        }
        // ii) Reversing a string
        // a) Without using a function
        char[] arr = name.toCharArray();
        int left = 0;
        int right = name.length() - 1;
        char temp;
        while (left < right) {
            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        String reversed = new String(arr);
        System.out.println(reversed);
        // b) Using pre-defined function
        String rev = new StringBuilder(name).reverse().toString();
        System.out.println(rev);

        // iii) Comparing strings
        String s1 = "Hitman";
        String s2 = "hitman";
        int r = s1.compareTo(s2);
        if (r == 0) {
            System.out.println("Equal");
        } else {
            System.out.println("Not equal");
        }

        // iv) Inserting one string into another string
        String n1 = "I alone";
        String n2 = " am the honoured one";
        int pos = 7;
        String insert = new StringBuilder(n1).insert(pos, n2).toString();
        System.out.println(insert);
// v) Converting a string to upper & lower case
        String a1 = "Shreyash Manglam";
        String lowerc = a1.toLowerCase();
        String upper = a1.toUpperCase();
        System.out.println(lowerc);
        System.out.println(upper);

        // vi) Checking presence of a character in a string and at which position
        String str = "Barry Bonds";
        char[] brr = str.toCharArray();
        char c = 'r';
        int x = str.length() - 1;
        int d = 0;
        for (int i = 0; i <= x; i++) {
            if (c == brr[i]) {
                System.out.println("Found at: " + i);
            } else {
                d++;
            }
        }
        if (d == x + 1) {
            System.out.println("Not found");
        }
        int loc = str.indexOf(c);

        // int loc = str.indexOf(c);
        // System.out.println(loc);

        // vii) Checking pallindrome

        String a2 = "Jon";
        a2 = a2.toLowerCase();
        char[] jrr = a2.toCharArray();
        int z = a2.length() - 1;
        int y = 0;
        int o = 0;
        while (y < z) {
            if (jrr[y] == jrr[z]) {

            } else {
                System.out.println("Not a pallindrome");
                o++;
                break;
            }
            y++;
            z--;
        }
        if (o == 0) {
            System.out.println("Pallindrome");
        }

        // viii) Check number of word, vowel & consonant in a string
        String check = "Stars shine upon the hour of our meeting";
        check = check.toLowerCase();
        x = check.length();
        int count = 0;
        int cv = 0;
        char[] crr = check.toCharArray();
        for (int i = 0; i < x; i++) {
            if (crr[i] == 'a' || crr[i] == 'e' || crr[i] == 'i' || crr[i] == 'o' || crr[i] == 'u') {
                count++;
            }
            if (crr[i] == ' ') {
                cv++;
            }
        }
        System.out.println("No of vowels: " + count);
        System.out.println("No of consonants: " + (x - count - cv));
        int word = 0;
        int b = 0;
        for (int i = 0; i < x; i++) {
            if (crr[i] == ' ') {
                b++;
                if (b == 1) {
                    word++;
                }
            }
            if (crr[i] != ' ') {
                b = 0;
            }
        }
        System.out.println("Words: " +(word+1));
    }
}





