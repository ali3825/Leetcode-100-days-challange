class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, new StringBuilder(), 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder str,
                           int open, int close, int max) {

        if (str.length() == max * 2) {
            result.add(str.toString());
            return;
        }

        if (open < max) {
            str.append('(');
            backtrack(result, str, open + 1, close, max);
            str.deleteCharAt(str.length() - 1);
        }

        if (close < open) {
            str.append(')');
            backtrack(result, str, open, close + 1, max);
            str.deleteCharAt(str.length() - 1);
        }
    }
}