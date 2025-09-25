package academy.prog;

import java.util.ArrayList;
import java.util.List;



public class JsonMessages {
    private final List<Message> list = new ArrayList<>();
    private int newIndex;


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
            //list.add(sourceList.get(i));

            if (to != null) {
                if (to.equalsIgnoreCase(myLogin)) {
                    list.add(m);
                    continue;
                }
            }

            if (from != null) {
                if (from.equalsIgnoreCase(myLogin)) {
                    list.add(m);
                    continue;
                }
            }
        }
    }
}