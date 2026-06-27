package com.jacolp.hash;

import java.util.HashMap;

/**
 * <a href="https://leetcode.cn/problems/find-the-maximum-number-of-elements-in-subset">测试链接：子集中元素的最大数量</a>
 */
public class My_MaximumLength {
    private HashMap<Integer, Integer> map = new HashMap<>();
    private int max = 0, min = Integer.MAX_VALUE;

    /**
     * 递归尝试找子集
     * @param cur 当前节点
     * @return 最长子集长度
     */
    private int dfs(int cur) {
        if (cur > max || cur < min) return 0;    // 越界剪枝
        if (cur != 1 && !map.containsKey(cur)) return 0;
        if (map.get(cur) >= 2) {
            map.put(cur, map.get(cur) - 2); // 递归
            int res = dfs(cur * cur);
            map.put(cur, map.get(cur) + 2); // 回溯
            return res == 0 ? 1 : res + 2;
        } else if (map.get(cur) == 1) {
            return 1;
        } else {
            return 0;
        }
    }

    public int maximumLength(int[] nums) {
        max = 0;
        min = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            map.merge(nums[i], 1, Integer::sum);
            max = Math.max(max, nums[i]);   // 找出最大值
            min = Math.min(min, nums[i]);   // 找出最小值
        }

        int ans = 1;
        for (int i = min; i * i <= max; i++) {
//            if (isPrime(i)) {
                ans = Math.max(ans, dfs(i));
//            }
        }

        map.clear();
        return ans;
    }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        System.out.println(new My_MaximumLength().maximumLength(new int[]{5,4,1,2,2}));
        System.out.println(new My_MaximumLength().maximumLength(new int[]{1,3,2,4}));
        System.out.println(new My_MaximumLength().maximumLength(new int[]{16,25,25,49,121}));
        System.out.println(new My_MaximumLength().maximumLength(new int[]{14,14,196,196,38416,38416}));
        System.out.println(new My_MaximumLength().maximumLength(new int[]{15,15,225,225,50625,50625}));
        System.out.println(new My_MaximumLength().maximumLength(new int[]{18,18,324,324,104976,104976}));
        System.out.println(new My_MaximumLength().maximumLength(new int[]{4,36,9,16,1,1,4,121,64,4}));
        System.out.println(new My_MaximumLength().maximumLength(new int[]{1,1,1,1,1,1,1,1,1,1,2,4,8,16,32,64,128,256,512,1024}));
        System.out.println(System.currentTimeMillis() - start);
    }
}
