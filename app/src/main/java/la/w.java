package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f14123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f14124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f14125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f14126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f14127h;

    public w(int i10, String str) {
        m9.t.e(str, "name");
        this.f14120a = i10;
        this.f14121b = str;
        this.f14122c = new ArrayList(0);
        this.f14125f = new ArrayList(0);
        this.f14126g = new ArrayList(0);
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            ((na.n) it.next()).b();
        }
        this.f14127h = arrayList;
    }

    public final List a() {
        return this.f14125f;
    }

    public final int b() {
        return this.f14120a;
    }

    public final List c() {
        return this.f14122c;
    }

    public final List d() {
        return this.f14126g;
    }

    public final void e(v vVar) {
        m9.t.e(vVar, "<set-?>");
        this.f14124e = vVar;
    }

    public final void f(int i10) {
        this.f14120a = i10;
    }

    public final void g(v vVar) {
        m9.t.e(vVar, "<set-?>");
        this.f14123d = vVar;
    }
}
