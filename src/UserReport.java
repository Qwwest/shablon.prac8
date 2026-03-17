import java.util.*;

public class UserReport implements IReport {

    private List<String> data;

    public UserReport() {
        data = new ArrayList<>();
        data.add("User1 - Active");
        data.add("User2 - Inactive");
        data.add("User3 - Active");
    }

    @Override
    public String generate() {
        return String.join("\n", data);
    }
}