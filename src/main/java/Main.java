import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(List.of("flower", "flow", "flight").toArray(new String[0])));
    }

    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String prefix = strs[0];

        for (String str : strs) {
            while (str.indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }
}

