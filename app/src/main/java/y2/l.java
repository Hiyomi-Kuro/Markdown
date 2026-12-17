package y2;

import java.io.IOException;
import java.util.List;
import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private w0 f23480a = new w0(t2.g.f(), v2.f19282b.a(), (v2) null, (m9.k) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f23481b = new m(this.f23480a.i(), this.f23480a.k(), null);

    private final String c(List list, final i iVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error while applying EditCommand batch to buffer (length=" + this.f23481b.h() + ", composition=" + this.f23481b.d() + ", selection=" + ((Object) v2.q(this.f23481b.i())) + "):");
        m9.t.d(sb2, "append(...)");
        sb2.append('\n');
        m9.t.d(sb2, "append(...)");
        z8.f0.i0(list, sb2, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new l9.l() { // from class: y2.k
            @Override // l9.l
            public final Object m(Object obj) {
                return l.d(iVar, l.this, (i) obj);
            }
        }, 0, null);
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(i iVar, l lVar, i iVar2) {
        return (iVar == iVar2 ? " > " : "   ") + lVar.f(iVar2);
    }

    private final String f(i iVar) {
        if (iVar instanceof a) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CommitTextCommand(text.length=");
            a aVar = (a) iVar;
            sb2.append(aVar.c().length());
            sb2.append(", newCursorPosition=");
            sb2.append(aVar.b());
            sb2.append(')');
            return sb2.toString();
        }
        if (iVar instanceof s0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("SetComposingTextCommand(text.length=");
            s0 s0Var = (s0) iVar;
            sb3.append(s0Var.c().length());
            sb3.append(", newCursorPosition=");
            sb3.append(s0Var.b());
            sb3.append(')');
            return sb3.toString();
        }
        if (iVar instanceof r0) {
            return ((r0) iVar).toString();
        }
        if (iVar instanceof g) {
            return ((g) iVar).toString();
        }
        if (iVar instanceof h) {
            return ((h) iVar).toString();
        }
        if (iVar instanceof t0) {
            return ((t0) iVar).toString();
        }
        if (iVar instanceof o) {
            return ((o) iVar).toString();
        }
        if (iVar instanceof f) {
            return ((f) iVar).toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Unknown EditCommand: ");
        String strC = m9.p0.b(iVar.getClass()).c();
        if (strC == null) {
            strC = "{anonymous EditCommand}";
        }
        sb4.append(strC);
        return sb4.toString();
    }

    public final w0 b(List list) {
        i iVar = null;
        int size;
        try {
            size = list.size();
        } catch (Exception e12) {
            throw new RuntimeException(c(list, iVar), e12);
        }
        int i10 = 0;
        i iVar2 = null;
        while (i10 < size) {
            i iVar3;
            try {
                iVar3 = (i) list.get(i10);
            } catch (Exception e11) {
                iVar = iVar2;
                throw new RuntimeException(c(list, iVar), e11);
            }
            try {
                iVar3.a(this.f23481b);
            } catch (Exception e10) {
                iVar = iVar3;
                throw new RuntimeException(c(list, iVar), e10);
            }
            i10++;
            iVar2 = iVar3;
        }
        t2.e eVarS = this.f23481b.s();
        long jI = this.f23481b.i();
        v2 v2VarB = v2.b(jI);
        v2VarB.r();
        v2 v2Var = v2.m(this.f23480a.k()) ? null : v2VarB;
        w0 w0Var = new w0(eVarS, v2Var != null ? v2Var.r() : w2.b(v2.k(jI), v2.l(jI)), this.f23481b.d(), (m9.k) null);
        this.f23480a = w0Var;
        return w0Var;
    }

    public final void e(w0 w0Var, e1 e1Var) {
        boolean zA = m9.t.a(w0Var.j(), this.f23481b.d());
        boolean z10 = true;
        boolean z11 = false;
        if (!m9.t.a(this.f23480a.i().h(), w0Var.i().h())) {
            this.f23481b = new m(w0Var.i(), w0Var.k(), null);
        } else if (v2.g(this.f23480a.k(), w0Var.k())) {
            z10 = false;
        } else {
            this.f23481b.p(v2.l(w0Var.k()), v2.k(w0Var.k()));
            z10 = false;
            z11 = true;
        }
        if (w0Var.j() == null) {
            this.f23481b.a();
        } else if (!v2.h(w0Var.j().r())) {
            this.f23481b.n(v2.l(w0Var.j().r()), v2.k(w0Var.j().r()));
        }
        if (z10 || (!z11 && !zA)) {
            this.f23481b.a();
            w0Var = w0.h(w0Var, null, 0L, null, 3, null);
        }
        w0 w0Var2 = this.f23480a;
        this.f23480a = w0Var;
        if (e1Var != null) {
            e1Var.d(w0Var2, w0Var);
        }
    }

    public final w0 g() {
        return this.f23480a;
    }
}
