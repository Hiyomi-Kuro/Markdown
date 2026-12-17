package com.capacitorjs.plugins.clipboard;

import com.android.markdown.browser.BrowserActivity;
import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import d7.b;
import x6.a;
import x6.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@b(name = "Clipboard")
public class ClipboardPlugin extends u0 {
    private a implementation;

    @Override // com.getcapacitor.u0
    public void load() {
        this.implementation = new a(getContext());
    }

    @a1
    public void read(v0 v0Var) {
        x6.b bVarA = this.implementation.a();
        if (bVarA == null) {
            v0Var.q("Unable to read clipboard from the given Context");
            return;
        }
        if (bVarA.b() == null) {
            v0Var.q("There is no data on the clipboard");
            return;
        }
        j0 j0Var = new j0();
        j0Var.j("value", bVarA.b());
        j0Var.j("type", bVarA.a());
        v0Var.x(j0Var);
    }

    @a1
    public void write(v0 v0Var) {
        c cVarB;
        String strN = v0Var.n("string");
        String strN2 = v0Var.n("image");
        String strN3 = v0Var.n(BrowserActivity.EXTRA_URL);
        String strN4 = v0Var.n("label");
        if (strN != null) {
            cVarB = this.implementation.b(strN4, strN, false);
        } else if (strN2 != null) {
            cVarB = this.implementation.b(strN4, strN2, true);
        } else {
            if (strN3 == null) {
                v0Var.q("No data provided");
                return;
            }
            cVarB = this.implementation.b(strN4, strN3, false);
        }
        if (cVarB.b()) {
            v0Var.w();
        } else {
            v0Var.q(cVarB.a());
        }
    }
}
