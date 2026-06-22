package com.jacolp.greed;

import java.util.Arrays;

/**
 * <a href="https://leetcode.cn/problems/minimize-maximum-pair-sum-in-array">力扣-P1189 数组中最大数对的最小值</a>
 * <ol>
 *     <li>这题用的是数学贪心</li>
 *     <li>证明：在n个数中，最小值+最大值即为最小的数对和</li>
 *     <li>因此，只需要对数组进行排序，然后取最左边的数和最右边的数，求和，取最大值即可</li>
 * </ol>
 *
 * <p>这道题的最后答案遍历是至少为 O(n) 的复杂度的，所以速度上限取决于排序的复杂度，如果使用基数排序，这里是最快的</p>
 * @author jacolp
 */
public class MinPairSum {
    public int minPairSum(int[] nums) {
        // 获取最大值
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }

        // 创建一个计数数组
        int[] count = new int[max + 1];
        Arrays.fill(count, 0);
        for (int i = 0; i < nums.length; i++) {
            count[nums[i]]++;
        }

        // 给予基数数组做贪心统计
        int ans = 0;
        for (int left = 0, right = max; left <= right;) {
            while (count[left] == 0 && left <= right) {
                left++;
            }

            while (count[right] == 0 && left <= right) {
                right--;
            }

            if (left > right) break;

            ans = Math.max(left + right,  ans);
            count[left]--;
            count[right]--;
        }

        return ans;
    }

    public static void main(String[] args) {
        System.out.println(new MinPairSum().minPairSum(new int[]{3,5,4,2,4,6}));
    }
}
