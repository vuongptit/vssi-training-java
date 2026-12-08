import java.util.ArrayList;
import java.util.Arrays;

public class AtSignExercise {
    public static ArrayList<String> maskAfterLastAtSign(ArrayList<String> values) {
        ArrayList<String> result = new ArrayList<>();

        for (String value : values) {
            int lastAtIndex = value.lastIndexOf('@');
            if (lastAtIndex >= 0) {
                String prefix = value.substring(0, lastAtIndex).replace("@", "");
                result.add(prefix + "@...");
            }
        }

        return result;
    }

    public static void main(String[] args) {
        ArrayList<String> values = new ArrayList<>(Arrays.asList(
                "Java",
                "JavaCore",
                "List",
                "ArrayList",
                "tran.the.dung@vsi-international.com",
                "dungtt@gmail.com",
                "d@ung@vsi-international.com",
                "VietSoftw@re@vsi-international.com",
                "@@@gmail.com"
        ));

        for (String value : maskAfterLastAtSign(values)) {
            System.out.println(value);
        }
    }
}
