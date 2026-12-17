package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f14140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f14141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f14142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f14143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f14144g;

    public z(int i10, String str) {
        m9.t.e(str, "name");
        this.f14138a = i10;
        this.f14139b = str;
        this.f14143f = new ArrayList(0);
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            ((na.n) it.next()).p();
        }
        this.f14144g = arrayList;
    }

    public final List a() {
        return this.f14143f;
    }

    public final int b() {
        return this.f14138a;
    }

    public final void c(f fVar) {
        this.f14142e = fVar;
    }

    public final void d(int i10) {
        this.f14138a = i10;
    }

    public final void e(v vVar) {
        m9.t.e(vVar, "<set-?>");
        this.f14140c = vVar;
    }

    public final void f(v vVar) {
        this.f14141d = vVar;
    }
}
