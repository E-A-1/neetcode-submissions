class Solution {
    List<String> result;
    Map<String, String> map;
    public List<String> letterCombinations(String digits) {
        result = new ArrayList<>();
        map = new HashMap<>();
        map.put("2", "abc");
        map.put("3", "def");
        map.put("4", "ghi");
        map.put("5", "jkl");
        map.put("6", "mno");
        map.put("7", "pqrs");
        map.put("8", "tuv");
        map.put("9", "wxyz");
        if (digits.isEmpty()) {
            return result;
        }
        bactrack(0, new StringBuilder(), digits);
        return result;
    }

    private void bactrack(int i, StringBuilder sb, String digits) {
        if (i == digits.length()) {
            result.add(sb.toString());
            return;
        }

        for (char a: map.get(String.valueOf(digits.charAt(i))).toCharArray()) {
            bactrack(i+1, sb.append(a), digits);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
