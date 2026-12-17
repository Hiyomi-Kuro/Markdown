package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f14114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14115c = new ArrayList(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f14116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v f14117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f14118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f14119g;

    public v(int i10) {
        this.f14113a = i10;
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((na.n) it.next()).e());
        }
        this.f14119g = arrayList;
    }

    public final List a() {
        return this.f14115c;
    }

    public final h b() {
        h hVar = this.f14114b;
        if (hVar != null) {
            return hVar;
        }
        m9.t.r("classifier");
        return null;
    }

    public final List c() {
        return this.f14119g;
    }

    public final int d() {
        return this.f14113a;
    }

    public final void e(v vVar) {
        this.f14116d = vVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m9.t.a(v.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        m9.t.c(obj, "null cannot be cast to non-null type kotlin.metadata.KmType");
        v vVar = (v) obj;
        return this.f14113a == vVar.f14113a && m9.t.a(b(), vVar.b()) && m9.t.a(this.f14115c, vVar.f14115c) && m9.t.a(this.f14117e, vVar.f14117e) && m9.t.a(this.f14116d, vVar.f14116d) && m9.t.a(this.f14118f, vVar.f14118f) && m9.t.a(this.f14119g, vVar.f14119g);
    }

    public final void f(h hVar) {
        m9.t.e(hVar, "<set-?>");
        this.f14114b = hVar;
    }

    public final void g(int i10) {
        this.f14113a = i10;
    }

    public final void h(r rVar) {
        this.f14118f = rVar;
    }

    public int hashCode() {
        return (((this.f14113a * 31) + b().hashCode()) * 31) + this.f14115c.hashCode();
    }

    public final void i(v vVar) {
        this.f14117e = vVar;
    }
}
