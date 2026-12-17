package d0;

import androidx.compose.ui.platform.k4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k4 f8688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j1 f8689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p1.h f8690c;

    public i1(k4 k4Var) {
        this.f8688a = k4Var;
    }

    private final boolean a(int i10) {
        k4 k4Var;
        y2.s.a aVar = y2.s.f23512b;
        if (y2.s.m(i10, aVar.d())) {
            b().p(androidx.compose.ui.focus.d.f2344b.e());
            return true;
        }
        if (y2.s.m(i10, aVar.f())) {
            b().p(androidx.compose.ui.focus.d.f2344b.f());
            return true;
        }
        if (!y2.s.m(i10, aVar.b()) || (k4Var = this.f8688a) == null) {
            return false;
        }
        k4Var.a();
        return true;
    }

    public final p1.h b() {
        p1.h hVar = this.f8690c;
        if (hVar != null) {
            return hVar;
        }
        m9.t.r("focusManager");
        return null;
    }

    public final j1 c() {
        j1 j1Var = this.f8689b;
        if (j1Var != null) {
            return j1Var;
        }
        m9.t.r("keyboardActions");
        return null;
    }

    public final boolean d(int i10) {
        l9.l lVarG;
        y2.s.a aVar = y2.s.f23512b;
        if (y2.s.m(i10, aVar.b())) {
            lVarG = c().b();
        } else if (y2.s.m(i10, aVar.c())) {
            lVarG = c().c();
        } else if (y2.s.m(i10, aVar.d())) {
            lVarG = c().d();
        } else if (y2.s.m(i10, aVar.f())) {
            lVarG = c().e();
        } else if (y2.s.m(i10, aVar.g())) {
            lVarG = c().f();
        } else if (y2.s.m(i10, aVar.h())) {
            lVarG = c().g();
        } else {
            if (!y2.s.m(i10, aVar.a()) && !y2.s.m(i10, aVar.e())) {
                throw new IllegalStateException("invalid ImeAction");
            }
            lVarG = null;
        }
        if (lVarG == null) {
            return a(i10);
        }
        lVarG.m(this);
        return true;
    }

    public final void e(p1.h hVar) {
        this.f8690c = hVar;
    }

    public final void f(j1 j1Var) {
        this.f8689b = j1Var;
    }
}
