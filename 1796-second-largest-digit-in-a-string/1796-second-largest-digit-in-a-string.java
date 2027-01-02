class Solution {
    public int secondHighest(String s) {
      int lar = -1;
        int sec = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int d = ch - '0';
                if (d > lar) {
                    sec = lar;
                    lar = d;
                } else if (d < lar && d > sec) {
                    sec = d;
                }
            }
        }

        return sec;
    }
}