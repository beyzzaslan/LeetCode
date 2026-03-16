class Solution {

    public int[] twoSum(int[] nums, int target) {

        // İlk elemanı seç
        for (int i = 0; i < nums.length; i++) {

            // i'den sonraki elemanları kontrol et
            for (int j = i + 1; j < nums.length; j++) {

                // Eğer toplam target ise
                if (nums[i] + nums[j] == target) {

                    // indexleri döndür
                    return new int[]{i, j};
                }
            }
        }

        // Normalde buraya gelmez (çünkü soru 1 çözüm var diyor)
        return new int[]{};
    }
}
















