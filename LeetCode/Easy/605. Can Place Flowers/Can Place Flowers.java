class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0) return true; // 1. n이 0일 때 처리

        int idx = 0; // 2. 0번 칸부터 마지막 칸까지 다 돌기
        while (idx < flowerbed.length) {
            boolean emptyLeft = (idx == 0) || (flowerbed[idx - 1] == 0);
            boolean emptyRight = (idx == flowerbed.length - 1) || (flowerbed[idx + 1] == 0);

            if (flowerbed[idx] == 0 && emptyLeft && emptyRight) {
                flowerbed[idx] = 1; // 3. 현재 칸(idx)에 먼저 심기!
                n--;
                if (n == 0) return true;
                idx += 2; // 방금 심었으니 바로 옆 칸(idx+1)은 어차피 못 심어서 2칸 점프!
            } else {
                idx++;
            }
        }
        return false;
    }
}