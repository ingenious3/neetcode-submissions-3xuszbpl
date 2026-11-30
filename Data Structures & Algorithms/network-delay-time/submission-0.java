class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] time : times) {

            int source = time[0];
            int destination = time[1];
            int weight = time[2];

            graph.get(source).add(new int[]{destination, weight});
        }

        int[] dist = new int[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        // Step 3: Create Min Heap
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        pq.offer(new int[]{k, 0});

        // Step 4: Dijkstra's Algorithm
        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int node = current[0];
            int distance = current[1];

            // Skip outdated entries
            if (distance > dist[node]) {
                continue;
            }

            // Explore neighboring nodes
            for (int[] neighbor : graph.get(node)) {

                int nextNode = neighbor[0];
                int weight = neighbor[1];

                int newDistance = distance + weight;

                // Relaxation
                if (newDistance < dist[nextNode]) {

                    dist[nextNode] = newDistance;

                    pq.offer(new int[]{
                        nextNode,
                        newDistance
                    });
                }
            }
        }

        int result = 0;

        for (int i = 1; i <= n; i++) {

            // Some node is unreachable
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            result = Math.max(result, dist[i]);
        }

        return result;

    }
}
