package academy.prog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class JsonMessages {
    private final List<Message> list = new ArrayList<>();
    private int newIndex;

    public JsonMessages() {
    }

    public JsonMessages(int newIndex) {
        this.newIndex = newIndex;
    }

    public int getNewIndex() {
        return newIndex;
    }

    public JsonMessages(List<Message> sourceList, int fromIndex, String myLogin) {
        int size = sourceList.size();
        this.newIndex = size;
        int start = Math.max(0, Math.min(fromIndex, size));

        for (int i = start; i < size; i++) {
            Message m = sourceList.get(i);
            String to = m.getTo();
            String from = m.getFrom();

            boolean shouldInclude = false;

            if (to == null || to.trim().isEmpty()) {
                shouldInclude = true;
            } else if (to.equalsIgnoreCase(myLogin)) {
                shouldInclude = true;
            }
             else if (from != null && from.equalsIgnoreCase(myLogin)) {
                shouldInclude = true;
            }

            if (shouldInclude) {
                list.add(m);
            }
        }
    }

    public List<Message> getList() {
        return Collections.unmodifiableList(list);
    }

    public void setNewIndex(int newIndex) {
        this.newIndex = newIndex;
    }
}
