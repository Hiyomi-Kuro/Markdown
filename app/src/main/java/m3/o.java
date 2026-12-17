package m3;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static int f14333g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f14335b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f14337d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f14334a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f14336c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList f14338e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14339f = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference f14340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f14342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f14343d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f14344e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f14345f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f14346g;

        public a(l3.e eVar, i3.d dVar, int i10) {
            this.f14340a = new WeakReference(eVar);
            this.f14341b = dVar.x(eVar.O);
            this.f14342c = dVar.x(eVar.P);
            this.f14343d = dVar.x(eVar.Q);
            this.f14344e = dVar.x(eVar.R);
            this.f14345f = dVar.x(eVar.S);
            this.f14346g = i10;
        }
    }

    public o(int i10) {
        int i11 = f14333g;
        f14333g = i11 + 1;
        this.f14335b = i11;
        this.f14337d = i10;
    }

    private String e() {
        int i10 = this.f14337d;
        if (i10 == 0) {
            return "Horizontal";
        }
        if (i10 == 1) {
            return "Vertical";
        }
        return i10 == 2 ? "Both" : "Unknown";
    }

    private int j(i3.d dVar, ArrayList arrayList, int i10) {
        int iX;
        int iX2;
        l3.f fVar = (l3.f) ((l3.e) arrayList.get(0)).K();
        dVar.D();
        fVar.g(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((l3.e) arrayList.get(i11)).g(dVar, false);
        }
        if (i10 == 0 && fVar.W0 > 0) {
            l3.b.b(fVar, dVar, arrayList, 0);
        }
        if (i10 == 1 && fVar.X0 > 0) {
            l3.b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.z();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f14338e = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f14338e.add(new a((l3.e) arrayList.get(i12), dVar, i10));
        }
        if (i10 == 0) {
            iX = dVar.x(fVar.O);
            iX2 = dVar.x(fVar.Q);
            dVar.D();
        } else {
            iX = dVar.x(fVar.P);
            iX2 = dVar.x(fVar.R);
            dVar.D();
        }
        return iX2 - iX;
    }

    public boolean a(l3.e eVar) {
        if (this.f14334a.contains(eVar)) {
            return false;
        }
        this.f14334a.add(eVar);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.f14334a.size();
        if (this.f14339f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                o oVar = (o) arrayList.get(i10);
                if (this.f14339f == oVar.f14335b) {
                    g(this.f14337d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f14335b;
    }

    public int d() {
        return this.f14337d;
    }

    public int f(i3.d dVar, int i10) {
        if (this.f14334a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f14334a, i10);
    }

    public void g(int i10, o oVar) {
        for (l3.e eVar : (java.lang.Iterable<l3.e>) this.f14334a) {
            oVar.a(eVar);
            if (i10 == 0) {
                eVar.I0 = oVar.c();
            } else {
                eVar.J0 = oVar.c();
            }
        }
        this.f14339f = oVar.f14335b;
    }

    public void h(boolean z10) {
        this.f14336c = z10;
    }

    public void i(int i10) {
        this.f14337d = i10;
    }

    public String toString() {
        String str = e() + " [" + this.f14335b + "] <";
        Iterator it = this.f14334a.iterator();
        while (it.hasNext()) {
            str = str + " " + ((l3.e) it.next()).t();
        }
        return str + " >";
    }
}
