import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class AtSignExercise {
    /**
     * Returns a new mutable list of the values containing {@code @}, in input order.
     * For each matching value, removes every {@code @} before the last one and
     * replaces everything after the last one with {@code ...}.
     *
     * @param values the strings to process
     * @return the filtered and masked values
     * @throws NullPointerException if the input list or any of its elements is null
     */
    public static List<String> maskAfterLastAtSign(List<String> values) {
        Objects.requireNonNull(values, "values must not be null");
        List<String> result = new ArrayList<>();

        for (String value : values) {
            Objects.requireNonNull(value, "values must not contain null elements");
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
