package learnTrack.util;

public class IdGenerator {
    public static String generateId(String id) {
        int num = Integer.parseInt(id.substring(1));
        num++;
        return "S" + num;
    }
}
