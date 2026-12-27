import java.util.ArrayList;
import java.util.Collections;

public class ActivitySelection {
    public int activitySelection(ArrayList<Activity> activities) {
        // O(nlogn)
        Collections.sort(activities,
                (activity1, activity2) -> Integer.compare(activity1.getFinishTime(), activity2.getFinishTime()));

        int n = activities.size();
        // note: n is number of activities +1 (for dummy activity)
        // weights[i] is the maximum weight of mutually-compatible set of activities starts after i
        int[] weights = new int[n];
        weights[n - 1] = 0;

        // Theta(n^2)
        return activitySelectionAux(activities, weights, n - 2);
    }

    private int activitySelectionAux(ArrayList<Activity> activities, int[] weights, int k) {
        for (int i = k; i >= 0; i--) {
            int q = 0;
            for (int j = i + 1; j < activities.size(); j++) {
                if (activities.get(j).getStartTime() >= activities.get(i).getFinishTime()) {
                    q = Math.max(q, weights[j] + activities.get(j).getWeight());
                }
            }
            weights[i] = q;
        }
        return weights[0];
    }
}
