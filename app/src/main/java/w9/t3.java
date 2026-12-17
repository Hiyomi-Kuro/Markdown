package w9;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t3 f22333a = new t3();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22334a;

        static {
            int[] iArr = new int[t9.j.a.values().length];
            try {
                iArr[t9.j.a.INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t9.j.a.CONTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t9.j.a.EXTENSION_RECEIVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[t9.j.a.VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22334a = iArr;
        }
    }

    private t3() {
    }

    private final void A(StringBuilder sb2, List list, boolean z10) throws IOException {
        StringBuilder sb3;
        if (list.isEmpty()) {
            sb3 = sb2;
        } else {
            sb3 = sb2;
            z8.f0.h0(list, sb3, (124 & 2) != 0 ? ", " : null, (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        if (z10) {
            sb3.append("?");
        }
    }

    private final void g(StringBuilder sb2, t9.b bVar) throws IOException {
        List listA = u9.c.a(bVar);
        if (listA.isEmpty()) {
            return;
        }
        z8.f0.h0(listA, sb2, (124 & 2) != 0 ? ", " : null, (124 & 4) != 0 ? "" : "context(", (124 & 8) == 0 ? ") " : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : n3.f22281p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence h(t9.j jVar) {
        m9.t.e(jVar, "parameter");
        StringBuilder sb2 = new StringBuilder();
        String name = jVar.getName();
        if (name == null) {
            name = "_";
        }
        sb2.append(name);
        sb2.append(": ");
        sb2.append(jVar.getType());
        return sb2.toString();
    }

    private final void i(StringBuilder sb2, String str) {
        gb.f fVarL = gb.f.l(str);
        m9.t.d(fVarL, "identifier(...)");
        sb2.append(jb.j0.c(fVarL));
    }

    private final StringBuilder j(StringBuilder sb2, t9.j jVar) {
        sb2.append(y(jVar.getType()));
        sb2.append(".");
        m9.t.d(sb2, "append(...)");
        return sb2;
    }

    private final void k(StringBuilder sb2, t9.b bVar) {
        m9.t.c(bVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KCallableImpl<*>");
        List listX = ((c0) bVar).X();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            t9.j jVar = (t9.j) obj;
            if (jVar.k() == t9.j.a.INSTANCE || jVar.k() == t9.j.a.EXTENSION_RECEIVER) {
                arrayList.add(obj);
            }
        }
        t9.j jVar2 = (t9.j) z8.u.e0(arrayList, 0);
        if (jVar2 != null) {
            f22333a.j(sb2, jVar2);
        }
        t9.j jVar3 = (t9.j) z8.u.e0(arrayList, 1);
        if (jVar3 != null) {
            t3 t3Var = f22333a;
            sb2.append("(");
            m9.t.d(sb2, "append(...)");
            t3Var.j(sb2, jVar3).append(")");
        }
    }

    private final gb.d l(w9.a aVar, t9.c cVar) {
        if (aVar.h()) {
            return z9.o.a.f24438c;
        }
        String strB = cVar.b();
        if (strB == null) {
            return null;
        }
        gb.d dVar = new gb.d(strB);
        if (!aVar.e()) {
            return dVar;
        }
        gb.c cVarP = ba.c.f6289a.p(dVar);
        if (cVarP != null) {
            return cVarP.i();
        }
        return null;
    }

    private final String m(t9.b bVar) {
        if (bVar instanceof t9.k) {
            return w((t9.k) bVar);
        }
        if (bVar instanceof t9.f) {
            return q((t9.f) bVar);
        }
        throw new IllegalStateException(("Illegal callable: " + bVar).toString());
    }

    private final String n(String str, String str2) {
        if (m9.t.a(str, lc.p.I(str2, "?", "", false, 4, null))) {
            return lc.p.I(str2, "?", "!", false, 4, null);
        }
        if (lc.p.A(str2, "?", false, 2, null)) {
            if (m9.t.a(str + '?', str2)) {
                return str + '!';
            }
        }
        if (m9.t.a('(' + str + ")?", str2)) {
            return '(' + str + ")!";
        }
        String strE = jb.j0.e(str, str2, new r3(str), new s3(str), null, 16, null);
        if (strE != null) {
            return strE;
        }
        return '(' + str + ".." + str2 + ')';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(String str) {
        String str2 = z9.o.D.a() + '.';
        if (!lc.p.O(str, str2, false, 2, null)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(String str) {
        String str2 = z9.o.B.a() + '.';
        if (!lc.p.O(str, str2, false, 2, null)) {
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence r(t9.j jVar) {
        m9.t.e(jVar, "it");
        return f22333a.y(jVar.getType());
    }

    private final void s(StringBuilder sb2, t9.o oVar) throws IOException {
        if (oVar.g()) {
            sb2.append("(");
        }
        z8.f0.h0(z8.u.Y(oVar.d(), 1), sb2, (124 & 2) != 0 ? ", " : null, (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ") -> " : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        sb2.append(z8.u.m0(oVar.d()));
        if (oVar.g()) {
            sb2.append(")?");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence u(t9.j jVar) {
        m9.t.e(jVar, "it");
        return f22333a.y(jVar.getType());
    }

    private final void x(StringBuilder sb2, t9.c cVar, gb.d dVar, List list, boolean z10) throws IOException {
        StringBuilder sb3;
        if (cVar.getTypeParameters().size() >= list.size() || k9.a.b(cVar).getDeclaringClass() == null) {
            sb3 = sb2;
            sb3.append(jb.j0.b(dVar));
        } else {
            Class<?> declaringClass = k9.a.b(cVar).getDeclaringClass();
            m9.t.d(declaringClass, "getDeclaringClass(...)");
            sb3 = sb2;
            x(sb3, k9.a.e(declaringClass), dVar.g(), z8.u.X(list, cVar.getTypeParameters().size()), false);
            sb3.append(".");
            sb3.append(jb.j0.c(dVar.j()));
        }
        A(sb3, z8.u.D0(list, cVar.getTypeParameters().size()), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence z(gb.f fVar) {
        m9.t.e(fVar, "it");
        return jb.j0.c(fVar);
    }

    public final <T extends Throwable> String q(t9.f fVar) throws T {
        try {
            m9.t.e(fVar, "function");
            StringBuilder sb2 = new StringBuilder();
            t3 t3Var = f22333a;
            t3Var.g(sb2, fVar);
            sb2.append("fun ");
            t3Var.k(sb2, fVar);
            t3Var.i(sb2, fVar.getName());
            z8.f0.h0(u9.c.c(fVar), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : o3.f22286p);
            sb2.append(": ");
            sb2.append(t3Var.y(fVar.g()));
            return sb2.toString();
        } catch (IOException failure) {
            throw (T) failure;
        }
    }    public final String t(t9.f fVar) throws IOException {
        m9.t.e(fVar, "lambda");
        StringBuilder sb2 = new StringBuilder();
        t9.j jVarB = u9.c.b(fVar);
        if (jVarB != null) {
            sb2.append(f22333a.y(jVarB.getType()));
            sb2.append(".");
        }
        z8.f0.h0(u9.c.c(fVar), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : p3.f22301p);
        sb2.append(" -> ");
        sb2.append(f22333a.y(fVar.g()));
        return sb2.toString();
    }

    public final String v(t9.j jVar) {
        m9.t.e(jVar, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int i10 = a.f22334a[jVar.k().ordinal()];
        if (i10 == 1) {
            sb2.append("instance parameter");
        } else if (i10 == 2) {
            sb2.append("context parameter " + jVar.getName());
        } else if (i10 == 3) {
            sb2.append("extension receiver parameter");
        } else {
            if (i10 != 4) {
                throw new y8.t();
            }
            sb2.append("parameter #" + jVar.getIndex() + ' ' + jVar.getName());
        }
        sb2.append(" of ");
        sb2.append(f22333a.m(((e2) jVar).h()));
        return sb2.toString();
    }

    public final <T extends Throwable> String w(t9.k kVar) throws T {
        try {
            m9.t.e(kVar, "property");
            StringBuilder sb2 = new StringBuilder();
            t3 t3Var = f22333a;
            t3Var.g(sb2, kVar);
            sb2.append(kVar instanceof t9.g ? "var " : "val ");
            t3Var.k(sb2, kVar);
            t3Var.i(sb2, kVar.getName());
            sb2.append(": ");
            sb2.append(t3Var.y(kVar.g()));
            return sb2.toString();
        } catch (IOException failure) {
            throw (T) failure;
        }
    }    public final <T extends Throwable> String y(t9.o oVar) throws T {
        try {
            m9.t.e(oVar, "type");
            w9.a aVar = (w9.a) oVar;
            w9.a aVarI = aVar.i();
            w9.a aVarJ = aVar.j();
            if (aVarI != null && aVarJ != null) {
                return n(y(aVarI), y(aVarJ));
            }
            StringBuilder sb2 = new StringBuilder();
            t9.o oVarB = aVar.b();
            if (oVarB != null) {
                sb2.append(oVarB);
                sb2.append(" /* = ");
            }
            t9.d dVarF = oVar.f();
            if (dVarF instanceof t9.p) {
                f22333a.i(sb2, ((t9.p) dVarF).getName());
                if (oVar.g()) {
                    sb2.append("?");
                } else if (((w9.a) oVar).c()) {
                    sb2.append(" & Any");
                }
            } else if (dVarF instanceof t9.c) {
                t3 t3Var = f22333a;
                t9.c cVar = (t9.c) dVarF;
                gb.d dVarL = t3Var.l((w9.a) oVar, cVar);
                if (dVarL == null) {
                    dVarL = new gb.d(v9.b.a(cVar));
                }
                if (!z9.h.r(dVarL) || oVar.d().contains(t9.q.f19464c.c())) {
                    t3Var.x(sb2, cVar, dVarL, oVar.d(), oVar.g());
                } else {
                    t3Var.s(sb2, oVar);
                }
            } else if (dVarF instanceof y2) {
                z8.f0.h0(((y2) dVarF).e().e(), sb2, (124 & 2) != 0 ? ", " : ".", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : q3.f22317p);
                f22333a.A(sb2, oVar.d(), oVar.g());
            } else {
                sb2.append("???");
            }
            if (((w9.a) oVar).b() != null) {
                sb2.append(" */");
            }
            return sb2.toString();
        } catch (IOException failure) {
            throw (T) failure;
        }
    }
}
