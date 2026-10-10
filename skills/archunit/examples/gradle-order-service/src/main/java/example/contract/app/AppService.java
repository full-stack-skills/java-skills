package example.contract.app;
public class AppService {
    public static void cancelTask() { example.contract.domain.Aggregate.cancel(); }
}
