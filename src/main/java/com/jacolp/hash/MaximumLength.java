package com.jacolp.hash;

import java.util.HashMap;

/**
 * <a href="https://leetcode.cn/problems/find-the-maximum-number-of-elements-in-subset">测试链接：子集中元素的最大数量</a>
 */
public class MaximumLength {
    private HashMap<Integer, Integer> map = new HashMap<>();

    public int maximumLength(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, Integer::sum);
        }

        int ans = 0;

        if (map.containsKey(1))
        {
            int oneCounter = map.remove(1);
            ans = oneCounter % 2 == 0 ? oneCounter - 1 : oneCounter;
        }

        for (int cur : map.keySet()) {
            int res = 1;
            while (map.getOrDefault(cur, 0) >= 2) {
                res += 2;
                cur *= cur;
            }
            ans = Math.max(ans, res + (map.containsKey(cur) ? 0 : -2));
        }

        map.clear();
        return ans;
    }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        System.out.println(new MaximumLength().maximumLength(new int[]{5,4,1,2,2}));
        System.out.println(new MaximumLength().maximumLength(new int[]{1,3,2,4}));
        System.out.println(new MaximumLength().maximumLength(new int[]{16,25,25,49,121}));
        System.out.println(new MaximumLength().maximumLength(new int[]{14,14,196,196,38416,38416}));
        System.out.println(new MaximumLength().maximumLength(new int[]{15,15,225,225,50625,50625}));
        System.out.println(new MaximumLength().maximumLength(new int[]{18,18,324,324,104976,104976}));
        System.out.println(new MaximumLength().maximumLength(new int[]{4,36,9,16,1,1,4,121,64,4}));
        System.out.println(new MaximumLength().maximumLength(new int[]{1,1,1,1,1,1,1,1,1,1,2,4,8,16,32,64,128,256,512,1024}));
        System.out.println(System.currentTimeMillis() - start);
    }
}
