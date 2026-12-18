class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        ArrayList<Integer> stack = new ArrayList<>();

        for (int i = 0; i < asteroids.length; i++) {
            int current = asteroids[i];
            boolean destroyed = false;

            while (stack.size() > 0 && current < 0 &&
                   stack.get(stack.size() - 1) > 0) {

                int top = stack.get(stack.size() - 1);

                if (top < -current) {
                    stack.remove(stack.size() - 1);
                } else if (top == -current) {
                    stack.remove(stack.size() - 1);
                    destroyed = true;
                    break;
                } else {
                    destroyed = true;
                    break;
                }
            }

            if (!destroyed) {
                stack.add(current);
            }
        }

        int[] result = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            result[i] = stack.get(i);
        }

        return result;
    }
}