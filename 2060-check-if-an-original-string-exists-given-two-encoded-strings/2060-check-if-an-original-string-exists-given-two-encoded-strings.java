import java.util.*;

class Solution {
    private String s1, s2;
    private Set<String> visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        visited = new HashSet<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Case 1: Digits in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3; k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        // Case 2: Digits in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3; k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        // Case 3: Extra characters represented by s1
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }

        // Case 4: Extra characters represented by s2
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Case 5: Both characters match
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}