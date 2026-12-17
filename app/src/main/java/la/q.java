package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f14074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14075c;

    public q(String str) {
        m9.t.e(str, "name");
        this.f14073a = str;
        this.f14074b = new ArrayList(0);
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            ((na.n) it.next()).d();
        }
        this.f14075c = arrayList;
    }

    public final List a() {
        return this.f14074b;
    }

    public String toString() {
        return this.f14073a;
    }
}
