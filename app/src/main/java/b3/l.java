package b3;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l extends ClickableSpan {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t2.j f6215p;

    public l(t2.j jVar) {
        this.f6215p = jVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.f6215p.a();
    }
}
