class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map = new HashMap<>();
        for (String s: words) {
            map.put(s, map.getOrDefault(s, 0)+1);
        }

        PriorityQueue<String> pq = new PriorityQueue<>((a,b) -> {
            int byCount = Integer.compare(map.get(a), map.get(b));
            return byCount != 0 ? byCount : b.compareTo(a);
        });

        for (String word: map.keySet()) {
            pq.offer(word);
            if (pq.size() > k) {
                pq.poll();
            }
        }
        List<String> res = new ArrayList<>();
        while (pq.size() > 0) {
            res.add(pq.poll());
        }
        Collections.reverse(res);
        return res;

    }
}
