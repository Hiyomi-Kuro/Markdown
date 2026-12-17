package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f14082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f14083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f14084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f14085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f14086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f14087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f14088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private k f14089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f14090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f14091m;

    public s(int i10, String str) {
        m9.t.e(str, "name");
        this.f14079a = i10;
        this.f14080b = str;
        this.f14081c = new ArrayList(0);
        this.f14083e = new ArrayList(0);
        this.f14084f = new ArrayList(0);
        this.f14085g = new ArrayList();
        this.f14086h = new ArrayList();
        this.f14088j = new ArrayList(0);
        this.f14090l = new ArrayList(0);
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((na.n) it.next()).k());
        }
        this.f14091m = arrayList;
    }

    public final List a() {
        return this.f14090l;
    }

    public final List b() {
        return this.f14086h;
    }

    public final List c() {
        return this.f14083e;
    }

    public final List d() {
        return this.f14091m;
    }

    public final int e() {
        return this.f14079a;
    }

    public final List f() {
        return this.f14081c;
    }

    public final List g() {
        return this.f14085g;
    }

    public final List h() {
        return this.f14088j;
    }

    public final void i(k kVar) {
        this.f14089k = kVar;
    }

    public final void j(int i10) {
        this.f14079a = i10;
    }

    public final void k(v vVar) {
        this.f14082d = vVar;
    }

    public final void l(v vVar) {
        m9.t.e(vVar, "<set-?>");
        this.f14087i = vVar;
    }
}
