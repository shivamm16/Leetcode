class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new ArrayDeque<>();
        for(int val : tickets){
            q.offer(val);
        }

        int time = 0;
        while(k != -1){
            if(k != 0 && q.peek() > 1){
                int polled = q.poll();
                polled--;
                k--;
                q.offer(polled);
            }
            else if(k != 0 && q.peek() == 1){
                q.poll();
                k--;
            }
            else if(k == 0 && q.peek() > 1){
                int polled = q.poll();
                polled--;
                q.offer(polled);
                k = q.size() - 1;
            }
            else if(k == 0 && q.peek() == 1){
                k = -1;
            }

            time++;
        }

        return time;
    }
}