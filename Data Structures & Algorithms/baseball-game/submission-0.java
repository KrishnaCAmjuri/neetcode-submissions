class Solution {
    public int calPoints(String[] operations) {
        List<Integer> scores = new ArrayList<>();
        for (String op: operations) {
            if (op.equals("+")) {
                if (!scores.isEmpty()) {
                    int score1 = scores.get(scores.size()-1);
                    int current;
                    if (scores.size() >= 2) {
                        current = score1 + scores.get(scores.size()-2);
                    } else {
                        current = score1;
                    }
                    scores.add(current);
                }
            } else if (op.equals("D")) {
                if (!scores.isEmpty()) {
                    scores.add(scores.get(scores.size()-1) * 2);
                }
            } else if (op.equals("C")) {
                if (!scores.isEmpty()) {
                    scores.remove(scores.size()-1);
                }
            } else {
                int score = Integer.parseInt(op);
                scores.add(score);
            }
        }
        int totalScore = 0;
        for (int eachScore: scores) {
            totalScore += eachScore;
        }
        return totalScore;
    }
}