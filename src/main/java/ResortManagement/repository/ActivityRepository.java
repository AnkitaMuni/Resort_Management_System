package ResortManagement.repository;

import ResortManagement.model.Activity;
import java.util.*;

public class ActivityRepository {

    private List<Activity> activities = new ArrayList<>();

    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    public List<Activity> getAllActivities() {
        return activities;
    }
}
