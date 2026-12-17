package androidx.compose.ui.platform;

public final class q implements Runnable {
    public final AndroidComposeView p;
    public q(AndroidComposeView owner) { this.p = owner; }
    @Override public void run() { AndroidComposeView.M(this.p); }
}
