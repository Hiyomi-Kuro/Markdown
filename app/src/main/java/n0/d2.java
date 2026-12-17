package n0;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f14590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y8.o f14591b = y8.p.b(y8.s.NONE, new l9.a() { // from class: n0.c2
        @Override // l9.a
        public final Object b() {
            return d2.i(d2.this);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f4.k0 f14592c;

    public d2(View view) {
        this.f14590a = view;
        this.f14592c = new f4.k0(view);
    }

    private final InputMethodManager h() {
        return (InputMethodManager) this.f14591b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputMethodManager i(d2 d2Var) {
        Object systemService = d2Var.f14590a.getContext().getSystemService("input_method");
        m9.t.c(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    @Override // n0.b2
    public boolean b() {
        return h().isActive(this.f14590a);
    }

    @Override // n0.b2
    public void c(int i10, ExtractedText extractedText) {
        h().updateExtractedText(this.f14590a, i10, extractedText);
    }

    @Override // n0.b2
    public void d(int i10, int i11, int i12, int i13) {
        h().updateSelection(this.f14590a, i10, i11, i12, i13);
    }

    @Override // n0.b2
    public void e() {
        h().restartInput(this.f14590a);
    }

    @Override // n0.b2
    public void f(CursorAnchorInfo cursorAnchorInfo) {
        h().updateCursorAnchorInfo(this.f14590a, cursorAnchorInfo);
    }

    @Override // n0.b2
    public void g() {
        if (Build.VERSION.SDK_INT >= 34) {
            h.f14626a.a(h(), this.f14590a);
        }
    }
}
