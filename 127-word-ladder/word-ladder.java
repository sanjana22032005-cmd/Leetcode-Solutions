class Solution {
    class Pair {
        String word;
        int value;

        Pair(String w, int v) {
            word = w;
            value = v;
        }
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        HashSet<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return 0;
        }

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(beginWord, 1));

        set.remove(beginWord);

        while (!q.isEmpty()) {
            Pair p = q.poll();

            String word = p.word;
            int len = p.value;

            if (word.equals(endWord)) {
                return len;
            }

            char[] arr = word.toCharArray();

            for (int i = 0; i < arr.length; i++) {
                char original = arr[i];

                for (char ch = 'a'; ch <= 'z'; ch++) {
                    if (ch == original) continue;

                    arr[i] = ch;
                    String next = new String(arr);

                    if (set.contains(next)) {
                        q.offer(new Pair(next, len + 1));
                        set.remove(next);
                    }
                }

                arr[i] = original;
            }
        }

        return 0;
    }
}