package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f14048b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14049c = new ArrayList(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f14050d = new ArrayList(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f14051e;

    public j(int i10) {
        this.f14047a = i10;
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((na.n) it.next()).r());
        }
        this.f14051e = arrayList;
    }

    public final List a() {
        return this.f14050d;
    }

    public final List b() {
        return this.f14051e;
    }

    public final int c() {
        return this.f14047a;
    }

    public final List d() {
        return this.f14048b;
    }

    public final List e() {
        return this.f14049c;
    }

    public final void f(int i10) {
        this.f14047a = i10;
    }
}
