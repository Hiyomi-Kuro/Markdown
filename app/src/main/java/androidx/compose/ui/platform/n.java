package androidx.compose.ui.platform;

import android.view.ViewTreeObserver;

public final class n implements ViewTreeObserver.OnGlobalLayoutListener {
    public final AndroidComposeView p;
    public n(AndroidComposeView owner) { this.p = owner; }
    @Override public void onGlobalLayout() { AndroidComposeView.O(this.p); }
}
