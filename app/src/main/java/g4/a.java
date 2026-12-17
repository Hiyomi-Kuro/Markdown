package g4;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f10676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k0 f10677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f10678r;

    public a(int i10, k0 k0Var, int i11) {
        this.f10676p = i10;
        this.f10677q = k0Var;
        this.f10678r = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f10676p);
        this.f10677q.b0(this.f10678r, bundle);
    }
}
