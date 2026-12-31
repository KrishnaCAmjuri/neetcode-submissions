class Twitter {

    // Data object for storing userId following another userId
    Map<Integer, Set<Integer>> followersMap;

    // Data object for storing tweetTime, userId that posted the tweet;
    // Index 0 for tweetUserId, Index 1 for tweetId
    List<int[]> tweetList;

    public Twitter() {
        followersMap = new HashMap<>();
        tweetList = new ArrayList<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweetList.add(new int[]{userId, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> followerList = followersMap.getOrDefault(userId, new HashSet<>());

        Set<Integer> userList = new HashSet<>(followerList);
        userList.add(userId);

        List<Integer> result = new ArrayList<>();
        for (int i = tweetList.size()-1; i >=0 ; i--) {
            int[] each = tweetList.get(i);
            if (userList.contains(each[0])) {
                result.add(each[1]);
            }
            if (result.size() == 10) {
                break;
            }
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        Set<Integer> followerList = followersMap.getOrDefault(followerId, new HashSet<>());
        followerList.add(followeeId);
        followersMap.put(followerId, followerList);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followerList = followersMap.getOrDefault(followerId, new HashSet<>());
        followerList.remove(followeeId);
        followersMap.put(followerId, followerList);
    }
}
