package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a0 f14131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f14132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f14133f;

    public x(int i10, String str, int i11, a0 a0Var) {
        m9.t.e(str, "name");
        m9.t.e(a0Var, "variance");
        this.f14128a = i10;
        this.f14129b = str;
        this.f14130c = i11;
        this.f14131d = a0Var;
        this.f14132e = new ArrayList(1);
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((na.n) it.next()).n());
        }
        this.f14133f = arrayList;
    }

    public final List a() {
        return this.f14133f;
    }

    public final int b() {
        return this.f14128a;
    }

    public final List c() {
        return this.f14132e;
    }

    public final void d(int i10) {
        this.f14128a = i10;
    }
}
