import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ActivitySelectionMain {
    public static void main(String[] args) {
        String file_path = args[0];
        try {
            BufferedReader file_reader = new BufferedReader(new FileReader(file_path));
            int num_of_activities = Integer.parseInt(file_reader.readLine());
            ArrayList<Activity> activities = new ArrayList<>(num_of_activities + 1);
            Activity dummy_activity = new Activity();
            dummy_activity.setStartTime(0);
            dummy_activity.setFinishTime(0);
            dummy_activity.setWeight(0);
            activities.add(dummy_activity);

            // theta(n)
            for (int i = 0; i < num_of_activities; i++) {
                String[] line = file_reader.readLine().split(" ");
                Activity activity = new Activity();
                activity.setStartTime(Integer.parseInt(line[0]));
                activity.setFinishTime(Integer.parseInt(line[1]));
                activity.setWeight(Integer.parseInt(line[2]));
                activities.add(activity);
            }

            ActivitySelection activitySelection = new ActivitySelection();
            int weight = activitySelection.activitySelection(activities);

            file_reader.close();

            File input_file = new File(file_path);
            String parent_path = input_file.getParent();
            String file_name = input_file.getName();
            int dot_index = file_name.lastIndexOf('.');
            if (dot_index > 0) {
                file_name = file_name.substring(0, dot_index);
            }
            FileWriter file;
            if (parent_path != null)
                file = new FileWriter(parent_path + File.separator + file_name + "_21011505.out", true);
            else
                file = new FileWriter(file_name + "_21011505.out", true);

            file.append(String.valueOf(weight));
            file.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
