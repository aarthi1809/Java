import java.util.Arrays;

public class Id5 {

    public static void initWorkerIds(String[] workerIds, String prefix) {

        if (workerIds.length < 10000) {

            Arrays.setAll(workerIds,
                i -> prefix + String.format("%03d", i));

        } else {

            Arrays.parallelSetAll(workerIds,
                i -> prefix + String.format("%03d", i));
        }
    }

    public static void main(String[] args) {

        String[] workerIds = new String[5];

        String prefix = "worker-";

        initWorkerIds(workerIds, prefix);

        Arrays.stream(workerIds).forEach(System.out::println);
    }
}