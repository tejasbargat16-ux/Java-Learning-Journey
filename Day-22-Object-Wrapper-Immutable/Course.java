import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Course {
    private final String title;
    private final List<String> topics;

    public Course(String title, List<String> topics) {
        this.title = title;
        // defensive copy + read-only wrapper
        this.topics = Collections.unmodifiableList(new ArrayList<>(topics));
    }

    public String getTitle() { return title; }

    public List<String> getTopics() { return topics; }   // already unmodifiable

    // "Change" = naya object
    public Course withTopic(String topic) {
        List<String> copy = new ArrayList<>(topics);
        copy.add(topic);
        return new Course(title, copy);
    }

    @Override
    public String toString() {
        return title + topics;
    }
}
