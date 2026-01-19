 
 # Description:

### Write a function to determine if two provided strings are anagrams of each other.

### An anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.

Full code 

```java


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


```

1. Defining Function for anagram

```java
public static boolean isAnagram(String s, String t)
```

2. checking the string lengths of two  to verify if they are the same length or not. If not then they are not anagram so if it fails we'll not have to check further.

```java 
if (s.length() != t.length()) {
    return false;
}

```

3. creating frequency of array and counting the characters. 
putting the alphabet in array[] and counting how many times the array comes in in string.
```java
   int[] freq = new int[26];

       
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

```

4. checking the frequency if a string is anagram then if one string has how many a b then string b also has to have same number of a and b.

```java 

for (int count : freq) {
    if (count != 0) {
        return false;
    }
}

```

5. if it's anagram then returning true.

```java

return true;

```


6. this is the main method where we give the string value to check with each other.

```java

public static void main(String[] args) {
    String s1 = "listen";
    String t1 = "silent";
    System.out.println(isAnagram(s1, t1)); // Output: true

    String s2 = "rat";
    String t2 = "car";
    System.out.println(isAnagram(s2, t2)); // Output: false
}

```

##

## The time complexity is 0(n) where n is the length of strings.

## The space complexity is 0(1) because the array size is fixed at 26.

# Running code 

![alt text](img/code.jpg)


# Output

![alt text](img/output.jpg)