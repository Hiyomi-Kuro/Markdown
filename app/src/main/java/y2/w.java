package y2;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f23535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y8.o f23536b = y8.p.b(y8.s.NONE, new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f4.k0 f23537c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends m9.v implements l9.a {
        a() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InputMethodManager b() {
            Object systemService = w.this.f23535a.getContext().getSystemService("input_method");
            m9.t.c(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public w(View view) {
        this.f23535a = view;
        this.f23537c = new f4.k0(view);
    }

    private final InputMethodManager i() {
        return (InputMethodManager) this.f23536b.getValue();
    }

    @Override // y2.v
    public void a() {
        this.f23537c.a();
    }

    @Override // y2.v
    public boolean b() {
        return i().isActive(this.f23535a);
    }

    @Override // y2.v
    public void c(int i10, ExtractedText extractedText) {
        i().updateExtractedText(this.f23535a, i10, extractedText);
    }

    @Override // y2.v
    public void d(int i10, int i11, int i12, int i13) {
        i().updateSelection(this.f23535a, i10, i11, i12, i13);
    }

    @Override // y2.v
    public void e() {
        i().restartInput(this.f23535a);
    }

    @Override // y2.v
    public void f(CursorAnchorInfo cursorAnchorInfo) {
        i().updateCursorAnchorInfo(this.f23535a, cursorAnchorInfo);
    }

    @Override // y2.v
    public void g() {
        this.f23537c.b();
    }
}
