package com.capacitorjs.plugins.browser;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import com.android.markdown.browser.BrowserActivity;
import com.getcapacitor.a1;
import com.getcapacitor.l0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import h7.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b(name = "Browser")
public class BrowserPlugin extends u0 {
    private static BrowserControllerActivity browserControllerActivityInstance;
    public static c browserControllerListener;
    private b implementation;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$open$0(Uri uri, Integer num, v0 v0Var, BrowserControllerActivity browserControllerActivity) {
        browserControllerActivity.a(this.implementation, uri, num);
        browserControllerActivityInstance = browserControllerActivity;
        v0Var.w();
    }

    public static void setBrowserControllerListener(c cVar) {
        browserControllerListener = cVar;
        if (cVar == null) {
            browserControllerActivityInstance = null;
        }
    }

    @a1
    public void close(v0 v0Var) {
        if (browserControllerActivityInstance != null) {
            browserControllerActivityInstance = null;
            Intent intent = new Intent(getContext(), (Class<?>) BrowserControllerActivity.class);
            intent.putExtra("close", true);
            getContext().startActivity(intent);
        }
        v0Var.w();
    }

    @Override // com.getcapacitor.u0
    protected void handleOnPause() {
        this.implementation.j();
    }

    @Override // com.getcapacitor.u0
    protected void handleOnResume() {
        if (this.implementation.d()) {
            return;
        }
        l0.d(getLogTag(), "Error binding to custom tabs service", null);
    }

    @Override // com.getcapacitor.u0
    public void load() {
        b bVar = new b(getContext());
        this.implementation = bVar;
        bVar.i(new b.c() { // from class: com.capacitorjs.plugins.browser.e
            @Override // com.capacitorjs.plugins.browser.b.c
            public final void a(int i10) {
                BrowserPlugin.this.onBrowserEvent(i10);
            }
        });
    }

    void onBrowserEvent(int i10) {
        if (i10 == 1) {
            notifyListeners("browserPageLoaded", null);
        } else {
            if (i10 != 2) {
                return;
            }
            notifyListeners("browserFinished", null);
        }
    }

    @a1
    public void open(final v0 v0Var) {
        Integer numValueOf;
        String strN = v0Var.n(BrowserActivity.EXTRA_URL);
        if (strN == null) {
            v0Var.q("Must provide a URL to open");
            return;
        }
        if (strN.isEmpty()) {
            v0Var.q("URL must not be empty");
            return;
        }
        try {
            final Uri uri = Uri.parse(strN);
            String strN2 = v0Var.n("toolbarColor");
            if (strN2 != null) {
                try {
                    numValueOf = Integer.valueOf(g.a(strN2));
                } catch (IllegalArgumentException unused) {
                    l0.d(getLogTag(), "Invalid color provided for toolbarColor. Using default", null);
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            final Integer toolbarColor = numValueOf;
            try {
                Intent intent = new Intent(getContext(), (Class<?>) BrowserControllerActivity.class);
                intent.addFlags(67108864);
                intent.addFlags(268435456);
                getContext().startActivity(intent);
                setBrowserControllerListener(new c() { // from class: com.capacitorjs.plugins.browser.d
                    @Override // com.capacitorjs.plugins.browser.c
                    public final void a(BrowserControllerActivity browserControllerActivity) {
                        BrowserPlugin.this.lambda$open$0(uri, toolbarColor, v0Var, browserControllerActivity);
                    }
                });
            } catch (ActivityNotFoundException e10) {
                l0.d(getLogTag(), e10.getLocalizedMessage(), null);
                v0Var.q("Unable to display URL");
            }
        } catch (Exception e11) {
            v0Var.q(e11.getLocalizedMessage());
        }
    }
}
