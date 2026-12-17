package l6;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k6.n;
import k6.s;
import k6.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g extends s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f13841j = k6.k.f("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f13842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k6.d f13844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f13845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f13846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f13847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f13848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private n f13850i;

    public g(j jVar, List list) {
        this(jVar, null, k6.d.KEEP, list, null);
    }

    private static boolean i(g gVar, Set set) {
        set.addAll(gVar.c());
        Set setL = l(gVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setL.contains((String) it.next())) {
                return true;
            }
        }
        List listE = gVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator it2 = listE.iterator();
            while (it2.hasNext()) {
                if (i((g) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.c());
        return false;
    }

    public static Set l(g gVar) {
        HashSet hashSet = new HashSet();
        List listE = gVar.e();
        if (listE != null && !listE.isEmpty()) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((g) it.next()).c());
            }
        }
        return hashSet;
    }

    public n a() {
        if (this.f13849h) {
            k6.k.c().h(f13841j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f13846e)), new Throwable[0]);
        } else {
            t6.b bVar = new t6.b(this);
            this.f13842a.r().b(bVar);
            this.f13850i = bVar.d();
        }
        return this.f13850i;
    }

    public k6.d b() {
        return this.f13844c;
    }

    public List c() {
        return this.f13846e;
    }

    public String d() {
        return this.f13843b;
    }

    public List e() {
        return this.f13848g;
    }

    public List f() {
        return this.f13845d;
    }

    public j g() {
        return this.f13842a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f13849h;
    }

    public void k() {
        this.f13849h = true;
    }

    public g(j jVar, String str, k6.d dVar, List list) {
        this(jVar, str, dVar, list, null);
    }

    public g(j jVar, String str, k6.d dVar, List list, List list2) {
        this.f13842a = jVar;
        this.f13843b = str;
        this.f13844c = dVar;
        this.f13845d = list;
        this.f13848g = list2;
        this.f13846e = new ArrayList(list.size());
        this.f13847f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f13847f.addAll(((g) it.next()).f13847f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String strA = ((v) list.get(i10)).a();
            this.f13846e.add(strA);
            this.f13847f.add(strA);
        }
    }
}
