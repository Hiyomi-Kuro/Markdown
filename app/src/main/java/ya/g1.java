package ya;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1 f23776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f23777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g1 f23779d;

    public g1(r1 r1Var, List list, String str) {
        m9.t.e(list, "parametersInfo");
        this.f23776a = r1Var;
        this.f23777b = list;
        this.f23778c = str;
        g1 g1Var = null;
        if (str != null) {
            r1 r1VarA = r1Var != null ? r1Var.a() : null;
            ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r1 r1Var2 = (r1) it.next();
                arrayList.add(r1Var2 != null ? r1Var2.a() : null);
            }
            g1Var = new g1(r1VarA, arrayList, null);
        }
        this.f23779d = g1Var;
    }

    public final String a() {
        return this.f23778c;
    }

    public final List b() {
        return this.f23777b;
    }

    public final r1 c() {
        return this.f23776a;
    }

    public final g1 d() {
        return this.f23779d;
    }
}
