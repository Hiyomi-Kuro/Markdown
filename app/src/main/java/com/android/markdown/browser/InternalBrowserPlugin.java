package com.android.markdown.browser;

import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import d7.b;
import md.obsidian.MainActivity;

/* JADX INFO: loaded from: classes.dex */
@b(name = "InternalBrowser")
public class InternalBrowserPlugin extends u0 {
    @a1
    public void open(v0 v0Var) {
        String strN = v0Var.n(BrowserActivity.EXTRA_URL);
        if (!(getActivity() instanceof MainActivity)) {
            v0Var.q("Browser host is not available");
            return;
        }
        MainActivity activity = (MainActivity) getActivity();
        String url = strN == null ? null : strN.trim();
        activity.runOnUiThread(() -> activity.openBrowser(url));
        v0Var.w();
    }

    @a1
    public void openHome(v0 v0Var) {
        if (getActivity() instanceof MainActivity) {
            MainActivity activity = (MainActivity) getActivity();
            activity.runOnUiThread(activity::openBrowser);
            v0Var.w();
        } else {
            v0Var.q("Browser host is not available");
        }
    }

}
