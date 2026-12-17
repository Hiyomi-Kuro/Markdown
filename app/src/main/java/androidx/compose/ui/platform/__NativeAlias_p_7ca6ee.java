package androidx.compose.ui.platform;

import android.view.ViewTreeObserver;

public final class __NativeAlias_p_7ca6ee implements ViewTreeObserver.OnTouchModeChangeListener {
    public final AndroidComposeView p;
    public __NativeAlias_p_7ca6ee(AndroidComposeView owner) { this.p = owner; }
    @Override public void onTouchModeChanged(boolean enabled) { AndroidComposeView.K(this.p, enabled); }
}
