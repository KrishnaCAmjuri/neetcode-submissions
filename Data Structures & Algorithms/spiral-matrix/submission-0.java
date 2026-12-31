class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
         List<Integer> result = new ArrayList<>();
        int maxRows = matrix.length;
        if (maxRows == 0) {
            return result;
        }

        int topBoundary = 0, bottomBoundary = maxRows, leftBoundary = 0, rightBoundary = matrix[0].length;

        while (topBoundary < bottomBoundary && leftBoundary < rightBoundary) {
            for (int i = leftBoundary; i < rightBoundary; i++) {
                result.add(matrix[topBoundary][i]);
            }
            topBoundary++;
            for (int i = topBoundary; i < bottomBoundary; i++) {
                result.add(matrix[i][rightBoundary-1]);
            }
            rightBoundary--;
            if (!(leftBoundary < rightBoundary && topBoundary < bottomBoundary)) {
                break;
            }
            for (int i = rightBoundary-1; i >= leftBoundary; i--) {
                result.add(matrix[bottomBoundary-1][i]);
            }
            bottomBoundary--;
            for (int i = bottomBoundary-1; i >= topBoundary; i--) {
                result.add(matrix[i][leftBoundary]);
            }
            leftBoundary++;
        }

        return result;
    }
}
