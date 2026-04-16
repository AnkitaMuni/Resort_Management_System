package ResortManagement.service;

import ResortManagement.model.Activity;
import ResortManagement.repository.ActivityRepository;
import java.util.*;

public class ActivityService {

    private ActivityRepository repo;

    public ActivityService(ActivityRepository repo) {
        this.repo = repo;
    }

    public List<Activity> getAllActivities() {
        return repo.getAllActivities();
    }
}
