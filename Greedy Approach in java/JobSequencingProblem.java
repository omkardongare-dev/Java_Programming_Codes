// Job sequencing problem
// given an array of job where every job has a deadline and profit if the job is finished before the deadline.
// it is also given that every job takes a single unite of time, so the minimum possible deadline for an job is 1.
// maximize the total profit if only one job can be schedule at a time.
// job A=4,20 job B=1,10 job C=1,40 job D=1,30

import java.util.*;

public class JobSequencingProblem {

    public static void main(String[] args) {

        char job[] = {'A', 'B', 'C', 'D'};
        int deadline[] = {4, 1, 1, 1};
        int profit[] = {20, 10, 40, 30};
        int n = job.length;

        // Sort jobs by profit (descending)
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (profit[i] < profit[j]) {
                    int tp = profit[i]; profit[i] = profit[j]; profit[j] = tp;
                    int td = deadline[i]; deadline[i] = deadline[j]; deadline[j] = td;
                    char tj = job[i]; job[i] = job[j]; job[j] = tj;
                }
            }
        }

        boolean slot[] = new boolean[5]; // max deadline = 4
        char result[] = new char[5];
        int totalProfit = 0;

        // Job scheduling
        for (int i = 0; i < n; i++) {
            for (int j = deadline[i]; j > 0; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    result[j] = job[i];
                    totalProfit += profit[i];
                    break;
                }
            }
        }

        // Output
        System.out.print("Jobs done: ");
        for (int i = 1; i <= 4; i++) {
            if (slot[i]) {
                System.out.print(result[i] + " ");
            }
        }

        System.out.println("\nTotal Profit = " + totalProfit);
    }
}