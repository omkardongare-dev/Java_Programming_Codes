// Stock Span Problem in Stack
// values : 100,80,60,70,60,85,100

import java.util.Stack;

public class StockSpanProblem {

    public static void stockSpan(int prices[], int span[]) {
        Stack<Integer> s = new Stack<>();

        span[0] = 1;
        s.push(0);

        for (int i = 1; i < prices.length; i++) {
            int currPrice = prices[i];

            // pop while current price is higher
            while (!s.isEmpty() && currPrice >= prices[s.peek()]) {
                s.pop();
            }

            // calculate span
            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - s.peek();
            }

            // push index
            s.push(i);
        }
    }

    public static void main(String[] args) {
        int prices[] = {100, 80, 60, 70, 60, 85, 100};
        int span[] = new int[prices.length];

        stockSpan(prices, span);

        for (int i = 0; i < span.length; i++) {
            System.out.print(span[i] + " ");
        }
    }
}