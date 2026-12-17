package g1;

import java.util.Arrays;
import m9.t;
import x0.a4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f implements o, a4 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private k f10648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f10649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f10650r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f10651s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Object[] f10652t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g.a f10653u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final l9.a f10654v = new l9.a() { // from class: g1.e
        @Override // l9.a
        public final Object b() {
            return f.i(f.this);
        }
    };

    public f(k kVar, g gVar, String str, Object obj, Object[] objArr) {
        this.f10648p = kVar;
        this.f10649q = gVar;
        this.f10650r = str;
        this.f10651s = obj;
        this.f10652t = objArr;
    }

    private final void d() {
        g gVar = this.f10649q;
        if (this.f10653u == null) {
            if (gVar != null) {
                d.h(gVar, this.f10654v.b());
                this.f10653u = gVar.d(this.f10650r, this.f10654v);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("entry(" + this.f10653u + ") is not null").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object i(f fVar) {
        k kVar = fVar.f10648p;
        Object obj = fVar.f10651s;
        if (obj != null) {
            return kVar.b(fVar, obj);
        }
        throw new IllegalArgumentException("Value should be initialized");
    }

    @Override // g1.o
    public boolean a(Object obj) {
        g gVar = this.f10649q;
        return gVar == null || gVar.a(obj);
    }

    public final Object c(Object[] objArr) {
        if (Arrays.equals(objArr, this.f10652t)) {
            return this.f10651s;
        }
        return null;
    }

    @Override // x0.a4
    public void e() {
        g.a aVar = this.f10653u;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void f(k kVar, g gVar, String str, Object obj, Object[] objArr) {
        boolean z10;
        boolean z11 = true;
        if (this.f10649q != gVar) {
            this.f10649q = gVar;
            z10 = true;
        } else {
            z10 = false;
        }
        if (t.a(this.f10650r, str)) {
            z11 = z10;
        } else {
            this.f10650r = str;
        }
        this.f10648p = kVar;
        this.f10651s = obj;
        this.f10652t = objArr;
        g.a aVar = this.f10653u;
        if (aVar == null || !z11) {
            return;
        }
        if (aVar != null) {
            aVar.a();
        }
        this.f10653u = null;
        d();
    }

    @Override // x0.a4
    public void g() {
        g.a aVar = this.f10653u;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // x0.a4
    public void h() {
        d();
    }
}
