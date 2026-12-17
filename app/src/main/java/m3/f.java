package m3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f14298d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f14300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14301g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f14295a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14296b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14297c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f14299e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f14302h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f14303i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14304j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List f14305k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List f14306l = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f14298d = pVar;
    }

    @Override // m3.d
    public void a(d dVar) {
        Iterator it = this.f14306l.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f14304j) {
                return;
            }
        }
        this.f14297c = true;
        d dVar2 = this.f14295a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f14296b) {
            this.f14298d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : (java.lang.Iterable<f>) this.f14306l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f14304j) {
            g gVar = this.f14303i;
            if (gVar != null) {
                if (!gVar.f14304j) {
                    return;
                } else {
                    this.f14300f = this.f14302h * gVar.f14301g;
                }
            }
            d(fVar.f14301g + this.f14300f);
        }
        d dVar3 = this.f14295a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f14305k.add(dVar);
        if (this.f14304j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f14306l.clear();
        this.f14305k.clear();
        this.f14304j = false;
        this.f14301g = 0;
        this.f14297c = false;
        this.f14296b = false;
    }

    public void d(int i10) {
        if (this.f14304j) {
            return;
        }
        this.f14304j = true;
        this.f14301g = i10;
        for (d dVar : (java.lang.Iterable<d>) this.f14305k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f14298d.f14349b.t());
        sb2.append(":");
        sb2.append(this.f14299e);
        sb2.append("(");
        sb2.append(this.f14304j ? Integer.valueOf(this.f14301g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f14306l.size());
        sb2.append(":d=");
        sb2.append(this.f14305k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
