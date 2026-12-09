
// class Solution {
//     public boolean matchReplacement(String s, String sub, char[][] mappings) {

//         HashMap<Character, Integer> map = new HashMap<>();
//         HashMap<Character, Integer> map1 = new HashMap<>();

//         StringBuilder sb = new StringBuilder(sub);

//         for (int i = 0; i < mappings.length; i++) {

//             char oldChar = mappings[i][0];
//             char newChar = mappings[i][1];

//             for (int j = 0; j < sb.length(); j++) {

//                 if (sb.charAt(j) == oldChar) {
//                     sb.setCharAt(j, newChar);
//                 }
//             }
//         }

//         for (char x : s.toCharArray()) {
//             map.put(x, map.getOrDefault(x, 0) + 1);
//         }

//         for (char y : sb.toString().toCharArray()) {
//             map1.put(y, map1.getOrDefault(y, 0) + 1);
//         }
// for (int i = 0; i < sb.length(); i++) {
//             char ch = sb.charAt(i);

//             if (map.getOrDefault(ch, 0) < map1.getOrDefault(ch, 0)) {
//                 return false;
//             }
//         }

//         return true;
//     }
// }

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        // Store allowed mappings
        for (int i = 0; i < mappings.length; i++) {

            char oldChar = mappings[i][0];
            char newChar = mappings[i][1];

            map.putIfAbsent(oldChar, new HashSet<>());
            map.get(oldChar).add(newChar);
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean flag = true;

            for (int j = 0; j < sub.length(); j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

            
                if (a == b) {
                    continue;
                }

                
                if (!map.containsKey(a) ||
                    !map.get(a).contains(b)) {

                    flag = false;
                    break;
                }
            }

            if (flag) {
                return true;
            }
        }

        return false;
    }
}
