package a5;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static p4.i f86g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f88a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AppWidgetManager f89b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y8.o f90c = y8.p.a(new c(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f83d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f84e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p9.c f85f = r4.a.b("GlanceAppWidgetManager", null, null, null, 14, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s4.f.a f87h = s4.i.h("list::Providers");

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f91a = {m9.p0.h(new m9.i0(a.class, "appManagerDataStore", "getAppManagerDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String e(y yVar) {
            String canonicalName = yVar.getClass().getCanonicalName();
            if (canonicalName != null) {
                return canonicalName;
            }
            throw new IllegalArgumentException("no provider name");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(b0 b0Var) {
            String canonicalName = b0Var.getClass().getCanonicalName();
            if (canonicalName != null) {
                return canonicalName;
            }
            throw new IllegalArgumentException("no receiver name");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final p4.i g(Context context) {
            return (p4.i) a0.f85f.a(context, f91a[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final s4.f.a h(String str) {
            return s4.i.g("provider:" + str);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f92t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f93u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Set f94v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, c9.e eVar) {
            super(2, eVar);
            this.f94v = set;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(s4.f fVar, c9.e eVar) {
            return ((b) a(fVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((s4.f) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f94v, eVar);
            bVar.f93u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f92t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            s4.f fVar = (s4.f) this.f93u;
            Set set = (Set) fVar.b(a0.f87h);
            if (set != null) {
                Set set2 = this.f94v;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set) {
                    if (!set2.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    s4.c cVarC = fVar.c();
                    cVarC.i(a0.f87h, z8.x0.h(set, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        cVarC.h(a0.f83d.h((String) it.next()));
                    }
                    return cVarC.d();
                }
            }
            return fVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.a {

        private final a0 q;
        c(a0 outer) {
            super(0);
            this.q = outer;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.i b() {
            return this.q.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f96t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f97u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f98v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f99w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, String str2, c9.e eVar) {
            super(2, eVar);
            this.f98v = str;
            this.f99w = str2;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(s4.f fVar, c9.e eVar) {
            return ((d) a(fVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((s4.f) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = new d(this.f98v, this.f99w, eVar);
            dVar.f97u = obj;
            return dVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f96t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            s4.f fVar = (s4.f) this.f97u;
            s4.c cVarC = fVar.c();
            String str = this.f98v;
            String str2 = this.f99w;
            s4.f.a aVar = a0.f87h;
            Set setD = (Set) fVar.b(a0.f87h);
            if (setD == null) {
                setD = z8.x0.d();
            }
            cVarC.i(aVar, z8.x0.k(setD, str));
            cVarC.i(a0.f83d.h(str), str2);
            return cVarC.d();
        }
    }

    public a0(Context context) {
        this.f88a = context;
        this.f89b = AppWidgetManager.getInstance(context);
    }

    private final p4.i f() {
        return (p4.i) this.f90c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p4.i h() {
        p4.i iVarG;
        a aVar = f83d;
        synchronized (aVar) {
            iVarG = f86g;
            if (iVarG == null) {
                iVarG = aVar.g(this.f88a);
                f86g = iVarG;
            }
        }
        return iVarG;
    }

    public final Object e(c9.e eVar) {
        String packageName = this.f88a.getPackageName();
        List<AppWidgetProviderInfo> installedProviders = this.f89b.getInstalledProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedProviders) {
            if (m9.t.a(((AppWidgetProviderInfo) obj).provider.getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AppWidgetProviderInfo) it.next()).provider.getClassName());
        }
        Object objA = f().a(new b(z8.u.N0(arrayList2), null), eVar);
        return objA == d9.b.f() ? objA : y8.n0.f23721a;
    }

    public final y4.n g(int i10) {
        if (this.f89b.getAppWidgetInfo(i10) != null) {
            return new e(i10);
        }
        throw new IllegalArgumentException("Invalid AppWidget ID.");
    }

    public final Object i(b0 b0Var, y yVar, c9.e eVar) {
        a aVar = f83d;
        Object objA = f().a(new d(aVar.f(b0Var), aVar.e(yVar), null), eVar);
        return objA == d9.b.f() ? objA : y8.n0.f23721a;
    }
}
