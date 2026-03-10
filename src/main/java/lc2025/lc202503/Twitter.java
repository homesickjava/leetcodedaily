package lc2025.lc202503;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

class Twitter {

    Map<Integer, List<Integer>> usersFanceMap;
    Map<Integer, List<Integer>> userFollowMap;
    Map<Integer, List<PostTweet>> postTweetMap;
    Map<Integer, List<PostTweet>> newestFeedMap;
    AtomicLong postTime;

    public Twitter () {
        usersFanceMap = new HashMap<>();
        userFollowMap = new HashMap<>();
        postTweetMap = new HashMap<>();
        newestFeedMap = new HashMap<>();
        postTime = new AtomicLong(System.nanoTime());
    }

    // 发推文（时间复杂度O(1)）
    public void postTweet(int userId, int tweetId) {
        //自己发推
        PostTweet twitter = new PostTweet(tweetId, postTime.getAndIncrement());
        List<PostTweet> postTweets = postTweetMap.getOrDefault(userId, new ArrayList<>());
        postTweets.add(0, twitter);
        //发给自己的tweet
        List<PostTweet> userTweet = newestFeedMap.getOrDefault(userId, new ArrayList<>(10));
        userTweet.add(0, twitter);
        //获取所有粉丝
        List<Integer> fances = usersFanceMap.get(userId);
        if (fances != null && !fances.isEmpty()) {
            for (int fan : fances) {
                List<PostTweet> newestFeed = newestFeedMap.getOrDefault(fan, new ArrayList<>(10));
                newestFeed.add(0, twitter);
            }
        }
    }

    // 获取最新10条推文（时间复杂度O(NlogK)）
    public List<Integer> getNewsFeed(int userId) {
        List<PostTweet> newestFeed = newestFeedMap.get(userId);
        List<Integer> res = new ArrayList<>();
        if (newestFeed != null && !newestFeed.isEmpty()) {
            for (PostTweet pt : newestFeed) {
                res.add(pt.tweetId);
            }
        }
        return res;
    }

    // 关注用户（时间复杂度O(1)）
    public void follow(int fanceId, int userId) {
        List<Integer> fanceList = usersFanceMap.getOrDefault(userId, new ArrayList<>());
        fanceList.add(fanceId);
        List<Integer> followList = userFollowMap.getOrDefault(fanceId, new ArrayList<>());
        followList.add(userId);
        List<PostTweet> newestFeed = newestFeedMap.get(fanceId);
        List<PostTweet> userFeed = newestFeedMap.get(userId);
        if (newestFeed != null && !newestFeed.isEmpty() && userFeed != null && !userFeed.isEmpty()) {
            PriorityQueue<PostTweet> pq = new PriorityQueue<>((a, b) -> b.compare(a, b));
            pq.addAll(newestFeed);
            pq.addAll(userFeed);
            newestFeed.clear();
            while (!pq.isEmpty() && newestFeed.size() < 10) {
                newestFeed.add(pq.poll());
            }
        }
    }

    // 取消关注（时间复杂度O(1)）
    public void unfollow(int fanceId, int userId) {
        List<Integer> fanceList = usersFanceMap.getOrDefault(userId, new ArrayList<>());
        fanceList.remove((Object)fanceId);
        List<Integer> followList = userFollowMap.getOrDefault(fanceId, new ArrayList<>());
        followList.remove((Object)userId);
        List<PostTweet> newestFeed = newestFeedMap.get(fanceId);
        List<PostTweet> newlist = new ArrayList<>();
        if (newestFeed != null && !newestFeed.isEmpty()) {
            for (PostTweet pt : newestFeed) {
                if (pt.tweetId != userId)
                    newlist.add(pt);
            }
        }
        newestFeed = null;
        newestFeedMap.put(fanceId, newlist);
    }

}

class PostTweet implements Comparator{
    int tweetId;
    long postTime;

    public PostTweet(int tweetId, long postTime) {
        this.tweetId = tweetId;
        this.postTime = postTime;
    }

    @Override
    public int compare(Object o1, Object o2) {
        return (int) (((PostTweet)o2).postTime - ((PostTweet)o1).postTime);
    }
}