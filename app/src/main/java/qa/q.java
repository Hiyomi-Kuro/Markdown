package qa;

import ca.b1;
import ca.f1;
import ca.s1;
import java.util.List;
import yb.z1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements kb.j {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16985a;

        static {
            int[] iArr = new int[kb.o.i.a.values().length];
            try {
                iArr[kb.o.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f16985a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yb.r0 d(s1 s1Var) {
        return s1Var.getType();
    }

    @Override // kb.j
    public kb.j.a a() {
        return kb.j.a.SUCCESS_ONLY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kb.j
    public kb.j.b b(ca.a aVar, ca.a aVar2, ca.e eVar) {
        m9.t.e(aVar, "superDescriptor");
        m9.t.e(aVar2, "subDescriptor");
        if (aVar2 instanceof sa.e) {
            sa.e eVar2 = (sa.e) aVar2;
            List typeParameters = eVar2.getTypeParameters();
            m9.t.d(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                kb.o.i iVarW = kb.o.w(aVar, aVar2);
                z1 z1Var = null;
                if ((iVarW != null ? iVarW.c() : null) != null) {
                    return kb.j.b.UNKNOWN;
                }
                List listL = eVar2.l();
                m9.t.d(listL, "getValueParameters(...)");
                kc.h hVarH = kc.k.H(z8.u.U(listL), p.f16977p);
                yb.r0 r0VarG = eVar2.g();
                m9.t.b(r0VarG);
                kc.h hVarK = kc.k.K(hVarH, r0VarG);
                b1 b1VarN0 = eVar2.n0();
                java.util.Iterator __nativeProbeIteratorR846 = kc.k.J(hVarK, z8.u.p(b1VarN0 != null ? b1VarN0.getType() : null)).iterator();
                while (__nativeProbeIteratorR846.hasNext()) {
                    yb.r0 r0Var = (yb.r0) __nativeProbeIteratorR846.next();
                    if (!r0Var.R0().isEmpty() && !(r0Var.W0() instanceof va.k)) {
                        return kb.j.b.UNKNOWN;
                    }
                }
                ca.a aVarBuild = (ca.a) aVar.c(new va.i(z1Var, 1, null).c());
                if (aVarBuild == null) {
                    return kb.j.b.UNKNOWN;
                }
                if (aVarBuild instanceof f1) {
                    f1 f1Var = (f1) aVarBuild;
                    List typeParameters2 = f1Var.getTypeParameters();
                    m9.t.d(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        aVarBuild = f1Var.y().n(z8.u.l()).build();
                        m9.t.b(aVarBuild);
                    }
                }
                kb.o.i.a aVarC = kb.o.f13409f.F(aVarBuild, aVar2, false).c();
                m9.t.d(aVarC, "getResult(...)");
                return a.f16985a[aVarC.ordinal()] == 1 ? kb.j.b.OVERRIDABLE : kb.j.b.UNKNOWN;
            }
        }
        return kb.j.b.UNKNOWN;
    }
}
