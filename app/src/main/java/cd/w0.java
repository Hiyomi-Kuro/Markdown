package cd;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f7373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y8.o f7374c;

    public w0(final String str, Object obj) {
        m9.t.e(str, "serialName");
        m9.t.e(obj, "objectInstance");
        this.f7372a = obj;
        this.f7373b = z8.u.l();
        this.f7374c = y8.p.b(y8.s.PUBLICATION, new l9.a() { // from class: cd.u0
            @Override // l9.a
            public final Object b() {
                return w0.h(str, w0.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f h(String str, final w0 w0Var) {
        return ad.k.c(str, ad.m.d.f1028a, new ad.f[0], new l9.l() { // from class: cd.v0
            @Override // l9.l
            public final Object m(Object obj) {
                return w0.i(w0Var, (ad.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(w0 w0Var, ad.a aVar) {
        m9.t.e(aVar, "$this$buildSerialDescriptor");
        aVar.h(w0Var.f7373b);
        return y8.n0.f23721a;
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return (ad.f) this.f7374c.getValue();
    }

    @Override // yc.j
    public void d(bd.j jVar, Object obj) {
        m9.t.e(jVar, "encoder");
        m9.t.e(obj, "value");
        jVar.c(a()).a(a());
    }

    @Override // yc.a
    public Object e(bd.h hVar) {
        int iR;
        m9.t.e(hVar, "decoder");
        ad.f fVarA = a();
        bd.d dVarC = hVar.c(fVarA);
        if (dVarC.w() || (iR = dVarC.r(a())) == -1) {
            y8.n0 n0Var = y8.n0.f23721a;
            dVarC.a(fVarA);
            return this.f7372a;
        }
        throw new yc.i("Unexpected index " + iR);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w0(String str, Object obj, Annotation[] annotationArr) {
        this(str, obj);
        m9.t.e(str, "serialName");
        m9.t.e(obj, "objectInstance");
        m9.t.e(annotationArr, "classAnnotations");
        this.f7373b = z8.n.d(annotationArr);
    }
}
