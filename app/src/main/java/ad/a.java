package ad;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f996g;

    public a(String str) {
        t.e(str, "serialName");
        this.f990a = str;
        this.f991b = u.l();
        this.f992c = new ArrayList();
        this.f993d = new HashSet();
        this.f994e = new ArrayList();
        this.f995f = new ArrayList();
        this.f996g = new ArrayList();
    }

    public static /* synthetic */ void b(a aVar, String str, f fVar, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = u.l();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        aVar.a(str, fVar, list, z10);
    }

    public final void a(String str, f fVar, List list, boolean z10) {
        t.e(str, "elementName");
        t.e(fVar, "descriptor");
        t.e(list, "annotations");
        if (this.f993d.add(str)) {
            this.f992c.add(str);
            this.f994e.add(fVar);
            this.f995f.add(list);
            this.f996g.add(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered in " + this.f990a).toString());
    }

    public final List c() {
        return this.f991b;
    }

    public final List d() {
        return this.f995f;
    }

    public final List e() {
        return this.f994e;
    }

    public final List f() {
        return this.f992c;
    }

    public final List g() {
        return this.f996g;
    }

    public final void h(List list) {
        t.e(list, "<set-?>");
        this.f991b = list;
    }
}
