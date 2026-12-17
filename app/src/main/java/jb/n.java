package jb;

import ca.k1;
import ca.s1;
import y8.n0;
import yb.a2;
import yb.r0;
import z8.x0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f12988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f12989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f12990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f12991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f12992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f12993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f12994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f12995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f12996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f12997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final n f12998l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: jb.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class C0241a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f12999a;

            static {
                int[] iArr = new int[ca.f.values().length];
                try {
                    iArr[ca.f.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ca.f.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ca.f.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ca.f.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ca.f.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ca.f.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f12999a = iArr;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final String a(ca.i iVar) {
            m9.t.e(iVar, "classifier");
            if (iVar instanceof k1) {
                return "typealias";
            }
            if (!(iVar instanceof ca.e)) {
                throw new AssertionError("Unexpected classifier: " + iVar);
            }
            ca.e eVar = (ca.e) iVar;
            if (eVar.E()) {
                return "companion object";
            }
            switch (C0241a.f12999a[eVar.k().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new y8.t();
            }
        }

        public final n b(l9.l lVar) {
            m9.t.e(lVar, "changeOptions");
            b0 b0Var = new b0();
            lVar.m(b0Var);
            b0Var.q0();
            return new w(b0Var);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f13000a = new a();

            private a() {
            }

            @Override // jb.n.b
            public void a(s1 s1Var, int i10, int i11, StringBuilder sb2) {
                m9.t.e(s1Var, "parameter");
                m9.t.e(sb2, "builder");
                if (i10 != i11 - 1) {
                    sb2.append(", ");
                }
            }

            @Override // jb.n.b
            public void b(int i10, StringBuilder sb2) {
                m9.t.e(sb2, "builder");
                sb2.append("(");
            }

            @Override // jb.n.b
            public void c(s1 s1Var, int i10, int i11, StringBuilder sb2) {
                m9.t.e(s1Var, "parameter");
                m9.t.e(sb2, "builder");
            }

            @Override // jb.n.b
            public void d(int i10, StringBuilder sb2) {
                m9.t.e(sb2, "builder");
                sb2.append(")");
            }
        }

        void a(s1 s1Var, int i10, int i11, StringBuilder sb2);

        void b(int i10, StringBuilder sb2);

        void c(s1 s1Var, int i10, int i11, StringBuilder sb2);

        void d(int i10, StringBuilder sb2);
    }

    static {
        a aVar = new a(null);
        f12987a = aVar;
        f12988b = aVar.b(c.f12953p);
        f12989c = aVar.b(e.f12958p);
        f12990d = aVar.b(f.f12964p);
        f12991e = aVar.b(g.f12970p);
        f12992f = aVar.b(h.f12976p);
        f12993g = aVar.b(i.f12981p);
        f12994h = aVar.b(j.f12983p);
        f12995i = aVar.b(k.f12984p);
        f12996j = aVar.b(l.f12985p);
        f12997k = aVar.b(m.f12986p);
        f12998l = aVar.b(d.f12956p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 A(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.d(x0.d());
        return n0.f23721a;
    }

    public static /* synthetic */ String O(n nVar, da.c cVar, da.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        return nVar.N(cVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 q(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.e(false);
        yVar.d(x0.d());
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 r(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.e(false);
        yVar.d(x0.d());
        yVar.h(true);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 s(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.e(false);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 t(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.d(x0.d());
        yVar.g(jb.b.C0240b.f12924a);
        yVar.l(f0.ONLY_NON_SYNTHESIZED);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 u(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.i(true);
        yVar.g(jb.b.a.f12923a);
        yVar.d(x.f13019s);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 v(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.d(x.f13018r);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 w(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.d(x.f13019s);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 x(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.a(h0.HTML);
        yVar.d(x.f13019s);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 y(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.e(false);
        yVar.d(x0.d());
        yVar.g(jb.b.C0240b.f12924a);
        yVar.p(true);
        yVar.l(f0.NONE);
        yVar.k(true);
        yVar.j(true);
        yVar.h(true);
        yVar.c(true);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 z(y yVar) {
        m9.t.e(yVar, "$this$withOptions");
        yVar.g(jb.b.C0240b.f12924a);
        yVar.l(f0.ONLY_NON_SYNTHESIZED);
        return n0.f23721a;
    }

    public abstract String M(ca.m mVar) throws IOException;

    public abstract String N(da.c cVar, da.e eVar);

    public abstract String P(String str, String str2, z9.i iVar);

    public abstract String Q(gb.d dVar);

    public abstract String R(gb.f fVar, boolean z10);

    public abstract <T extends Throwable> String S(r0 r0Var) throws T;

    public abstract String T(a2 a2Var) throws IOException;

    public final n U(l9.l lVar) {
        m9.t.e(lVar, "changeOptions");
        m9.t.c(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        b0 b0VarS = ((w) this).N0().s();
        lVar.m(b0VarS);
        b0VarS.q0();
        return new w(b0VarS);
    }
}
