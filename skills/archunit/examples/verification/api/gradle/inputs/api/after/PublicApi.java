package example.api;
public final class PublicApi {
    public final int value = 1;
    private PublicApi() {}
    public static void stable() {}
    private void hide() {}
    public long convert(long n) { return n; }
    public long change(long n) { return n; }
    public int convert(int n) { return n; }
}
