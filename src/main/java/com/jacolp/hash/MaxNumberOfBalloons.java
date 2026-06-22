package com.jacolp.hash;

import java.util.Arrays;

/**
 * 测试连接： <a href="https://leetcode.cn/problems/maximum-number-of-balloons">力扣 1189. “气球” 的最大数量</a>
 * <p>思路：</p>
 * <ol>
 *     <li>统计字符串中每个字符出现的次数</li>
 *     <li>计算最小值</li>
 * </ol>
 * @author jacolp
 */
public class MaxNumberOfBalloons {
    private static final String BALLOON = "balloon";
    private static final int[] COUNT = new int[5];

    private static int getIndex(char c) {
        switch (c) {
            case 'b':
                return 0;
            case 'a':
                return 1;
            case 'l':
                return 2;
            case 'o':
                return 3;
            case 'n':
                return 4;
            default:
                return -1;
        }
    }

    public int maxNumberOfBalloons(String text) {
        Arrays.fill(COUNT, 0);

        for (int i = 0; i < text.length(); i++) {
            int index = getIndex(text.charAt(i));
            if (index != -1) {
                COUNT[index]++;
            }
        }

        // 需要注意下 l 和 o 的数量
        COUNT[getIndex('l')] /= 2;
        COUNT[getIndex('o')] /= 2;

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < COUNT.length; i++) {
            ans = Math.min(ans, COUNT[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(new MaxNumberOfBalloons().maxNumberOfBalloons("leetcode"));
    }
}
