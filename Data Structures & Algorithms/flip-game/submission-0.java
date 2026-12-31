class Solution {
    public List<String> generatePossibleNextMoves(String currentState) {
        int n = currentState.length();
        List<String> result = new ArrayList<>();
        int index = currentState.indexOf("++");
        while (index != -1) {
            result.add(currentState.substring(0, index) + "--" + currentState.substring(index+2));
            index = currentState.indexOf("++", index+1);
        }
        return result;
    }
}
