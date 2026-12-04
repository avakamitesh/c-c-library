
import java.util.*;

class Pair {
    int element;
    int nextGreater;

    Pair(int element, int nextGreater) {
        this.element = element;
        this.nextGreater = nextGreater;
    }
}

class Solution {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Stack<Integer> stack = new Stack<>();
        ArrayList<Pair> list = new ArrayList<>();

        for (int i = 0; i < nums2.length; i++) {

            while (!stack.isEmpty() && nums2[i] > stack.peek()) {

                int top = stack.pop();

                list.add(new Pair(top, nums2[i]));
            }

            stack.push(nums2[i]);
        }

        while (!stack.isEmpty()) {
            list.add(new Pair(stack.pop(), -1));
        }

        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {

            for (int j = 0; j < list.size(); j++) {

                if (nums1[i] == list.get(j).element) {

                    ans[i] = list.get(j).nextGreater;
                    break;
                }
            }
        }

        return ans;
    }
}
