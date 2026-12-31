class Solution {
    public String simplifyPath(String path) {
        String[] folders = path.split("/");
        Stack<String> folderStack = new Stack<>();
        for (String eachFolder: folders) {
            if (!eachFolder.isEmpty()) {
                if (eachFolder.equals("..")) {
                    if (!folderStack.isEmpty()) {
                        folderStack.pop();
                    }
                } else if (!eachFolder.equals(".")) {
                    folderStack.push(eachFolder);
                }
            }
        }
        StringBuilder modifiedPath = new StringBuilder();
        while (!folderStack.isEmpty()) {
            modifiedPath.insert(0, "/" + folderStack.pop());
        }
        if (modifiedPath.isEmpty()) {
            modifiedPath.append("/");
        }
        return modifiedPath.toString();
    }
}