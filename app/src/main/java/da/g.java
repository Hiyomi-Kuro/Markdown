package da;

import ca.h0;
import m9.t;
import mb.x;
import y8.c0;
import y8.v;
import yb.c1;
import yb.m2;
import yb.r0;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gb.f f9343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gb.f f9344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gb.f f9345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gb.f f9346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gb.f f9347e;

    static {
        gb.f fVarL = gb.f.l("message");
        t.d(fVarL, "identifier(...)");
        f9343a = fVarL;
        gb.f fVarL2 = gb.f.l("replaceWith");
        t.d(fVarL2, "identifier(...)");
        f9344b = fVarL2;
        gb.f fVarL3 = gb.f.l("level");
        t.d(fVarL3, "identifier(...)");
        f9345c = fVarL3;
        gb.f fVarL4 = gb.f.l("expression");
        t.d(fVarL4, "identifier(...)");
        f9346d = fVarL4;
        gb.f fVarL5 = gb.f.l("imports");
        t.d(fVarL5, "identifier(...)");
        f9347e = fVarL5;
    }

    public static final c b(z9.i iVar, String str, String str2, String str3, boolean z10) {
        t.e(iVar, "<this>");
        t.e(str, "message");
        t.e(str2, "replaceWith");
        t.e(str3, "level");
        l lVar = new l(iVar, z9.o.a.B, p0.l(c0.a(f9346d, new x(str2)), c0.a(f9347e, new mb.b(u.l(), new f(iVar)))), false, 8, null);
        gb.c cVar = z9.o.a.f24482y;
        v vVarA = c0.a(f9343a, new x(str));
        v vVarA2 = c0.a(f9344b, new mb.a(lVar));
        gb.f fVar = f9345c;
        gb.b bVarC = gb.b.f10911d.c(z9.o.a.A);
        gb.f fVarL = gb.f.l(str3);
        t.d(fVarL, "identifier(...)");
        return new l(iVar, cVar, p0.l(vVarA, vVarA2, c0.a(fVar, new mb.k(bVarC, fVarL))), z10);
    }

    public static /* synthetic */ c c(z9.i iVar, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return b(iVar, str, str2, str3, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 d(z9.i iVar, h0 h0Var) {
        t.e(h0Var, "module");
        c1 c1VarM = h0Var.i().m(m2.INVARIANT, iVar.X());
        t.d(c1VarM, "getArrayType(...)");
        return c1VarM;
    }
}
