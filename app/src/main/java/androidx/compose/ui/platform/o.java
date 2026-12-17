package androidx.compose.ui.platform;

import android.view.ViewTreeObserver;

public final class o implements ViewTreeObserver.OnScrollChangedListener {
    public final AndroidComposeView a;
    public o(AndroidComposeView owner) { this.a = owner; }
    @Override public void onScrollChanged() { AndroidComposeView.N(this.a); }
}
