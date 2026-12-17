package s0;

import android.view.View;
import androidx.compose.ui.platform.r0;
import j2.w;
import m9.t;
import r1.e0;
import r1.g1;
import r1.__NativeAlias_q1_5573e3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements f {
    private e O;
    private i P;

    public /* synthetic */ b(x.j jVar, boolean z10, float f10, __NativeAlias_q1_5573e3 q1Var, l9.a aVar, m9.k kVar) {
        this(jVar, z10, f10, q1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 u2(b bVar) {
        w.a(bVar);
        return n0.f23721a;
    }

    private final e v2() {
        e eVar = this.O;
        if (eVar != null) {
            t.b(eVar);
            return eVar;
        }
        e eVarC = l.c(l.e((View) j2.i.a(this, r0.k())));
        this.O = eVarC;
        t.b(eVarC);
        return eVarC;
    }

    private final void w2(i iVar) {
        this.P = iVar;
        w.a(this);
    }

    @Override // k1.n.c
    public void N1() {
        e eVar = this.O;
        if (eVar != null) {
            eVar.a(this);
        }
    }

    @Override // s0.k
    public void j2(x.n.b bVar, long j10, float f10) {
        i iVarB = v2().b(this);
        iVarB.b(bVar, l2(), j10, o9.a.b(f10), n2(), ((c) m2().b()).d(), new l9.a() { // from class: s0.a
            @Override // l9.a
            public final Object b() {
                return b.u2(b.this);
            }
        });
        w2(iVarB);
    }

    @Override // s0.k
    public void k2(t1.g gVar) {
        g1 g1VarI = gVar.U0().i();
        i iVar = this.P;
        if (iVar != null) {
            iVar.f(o2(), o9.a.b(p2()), n2(), ((c) m2().b()).d());
            iVar.draw(e0.d(g1VarI));
        }
    }

    @Override // s0.k
    public void r2(x.n.b bVar) {
        i iVar = this.P;
        if (iVar != null) {
            iVar.e();
        }
    }

    @Override // s0.f
    public void u0() {
        w2(null);
    }

    private b(x.j jVar, boolean z10, float f10, __NativeAlias_q1_5573e3 q1Var, l9.a aVar) {
        super(jVar, z10, f10, q1Var, aVar, null);
    }
}
