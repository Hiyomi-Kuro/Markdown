package f;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import androidx.lifecycle.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import m9.k;
import m9.t;
import m9.v;
import m9.v0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import m9.k;
import m9.t;
import m9.v;
import m9.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements migration.probe.alias.__NativeAliasRootActivityResult.FE {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f9902h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f9903a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f9904b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f9905c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f9906d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Map f9907e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f9908f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f9909g = new Bundle();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f.b f9910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g.a f9911b;

        public a(f.b bVar, g.a aVar) {
            t.e(bVar, "callback");
            t.e(aVar, "contract");
            this.f9910a = bVar;
            this.f9911b = aVar;
        }

        public final f.b a() {
            return this.f9910a;
        }

        public final g.a b() {
            return this.f9911b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {
        public /* synthetic */ b(k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f9912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f9913b;

        public c(l lVar) {
            t.e(lVar, "lifecycle");
            this.f9912a = lVar;
            this.f9913b = new ArrayList();
        }

        public final void a(n nVar) {
            t.e(nVar, "observer");
            this.f9912a.a(nVar);
            this.f9913b.add(nVar);
        }

        public final void b() {
            Iterator it = this.f9913b.iterator();
            while (it.hasNext()) {
                this.f9912a.c((n) it.next());
            }
            this.f9913b.clear();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f9914q = new d();

        d() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer b() {
            return Integer.valueOf(q9.c.f16862p.b(2147418112) + Character.MIN_SUPPLEMENTARY_CODE_POINT);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final Map b(e owner) {
        return owner.f9904b;
    }

    public static final List c(e owner) {
        return owner.f9906d;
    }

    private final void d(int i10, String str) {
        this.f9903a.put(Integer.valueOf(i10), str);
        this.f9904b.put(str, Integer.valueOf(i10));
    }

    private final void g(String str, int i10, Intent intent, a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f9906d.contains(str)) {
            this.f9908f.remove(str);
            this.f9909g.putParcelable(str, new f.a(i10, intent));
        } else {
            aVar.a().a(aVar.b().c(i10, intent));
            this.f9906d.remove(str);
        }
    }

    private final int h() {
        Iterator iterator = kc.k.o(d.f9914q).iterator();
        while (iterator.hasNext()) {
            Number number = (Number) iterator.next();
            if (!this.f9903a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(e eVar, String str, f.b bVar, g.a aVar, p pVar, l.a aVar2) {
        t.e(pVar, "<anonymous parameter 0>");
        t.e(aVar2, "event");
        if (l.a.ON_START != aVar2) {
            if (l.a.ON_STOP == aVar2) {
                eVar.f9907e.remove(str);
                return;
            } else {
                if (l.a.ON_DESTROY == aVar2) {
                    eVar.p(str);
                    return;
                }
                return;
            }
        }
        eVar.f9907e.put(str, new a(bVar, aVar));
        if (eVar.f9908f.containsKey(str)) {
            Object obj = eVar.f9908f.get(str);
            eVar.f9908f.remove(str);
            bVar.a(obj);
        }
        f.a aVar3 = (f.a) z3.c.a(eVar.f9909g, str, f.a.class);
        if (aVar3 != null) {
            eVar.f9909g.remove(str);
            bVar.a(aVar.c(aVar3.b(), aVar3.a()));
        }
    }

    private final void o(String str) {
        if (((Integer) this.f9904b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i10, int i11, Intent intent) {
        String str = (String) this.f9903a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        g(str, i11, intent, (a) this.f9907e.get(str));
        return true;
    }

    public final boolean f(int i10, Object obj) {
        String str = (String) this.f9903a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f9907e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f9909g.remove(str);
            this.f9908f.put(str, obj);
            return true;
        }
        f.b bVarA = aVar.a();
        t.c(bVarA, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f9906d.remove(str)) {
            return true;
        }
        bVarA.a(obj);
        return true;
    }

    public abstract void i(int i10, g.a aVar, Object obj, q3.c cVar);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f9906d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f9909g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f9904b.containsKey(str)) {
                Integer num = (Integer) this.f9904b.remove(str);
                if (!this.f9909g.containsKey(str)) {
                    v0.b(this.f9903a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i10);
            t.d(num2, "rcs[i]");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i10);
            t.d(str2, "keys[i]");
            d(iIntValue, str2);
        }
    }

    public final void k(Bundle bundle) {
        t.e(bundle, "outState");
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f9904b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f9904b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f9906d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f9909g));
    }

    @Override
    public final migration.probe.alias.__NativeAliasRootActivityResult.FC l(String str, p pVar, migration.probe.alias.__NativeAliasRootActivityResult.GA contract, migration.probe.alias.__NativeAliasRootActivityResult.FB callback) {
        return l(str, pVar, (g.a) contract, (f.b) callback);
    }

    public final f.c l(final String str, p pVar, final g.a aVar, final f.b bVar) {
        t.e(str, "key");
        t.e(pVar, "lifecycleOwner");
        t.e(aVar, "contract");
        t.e(bVar, "callback");
        l lVarW = pVar.w();
        if (lVarW.b().f(l.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + pVar + " is attempting to register while current state is " + lVarW.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(str);
        c cVar = (c) this.f9905c.get(str);
        if (cVar == null) {
            cVar = new c(lVarW);
        }
        cVar.a(new n() { // from class: f.d
            @Override // androidx.lifecycle.n
            public final void i(p pVar2, l.a aVar2) {
                e.n(e.this, str, bVar, aVar, pVar2, aVar2);
            }
        });
        this.f9905c.put(str, cVar);
        return new e$e(this, str, aVar);
    }

    public final f.c m(String str, g.a aVar, f.b bVar) {
        t.e(str, "key");
        t.e(aVar, "contract");
        t.e(bVar, "callback");
        o(str);
        this.f9907e.put(str, new a(bVar, aVar));
        if (this.f9908f.containsKey(str)) {
            Object obj = this.f9908f.get(str);
            this.f9908f.remove(str);
            bVar.a(obj);
        }
        f.a aVar2 = (f.a) z3.c.a(this.f9909g, str, f.a.class);
        if (aVar2 != null) {
            this.f9909g.remove(str);
            bVar.a(aVar.c(aVar2.b(), aVar2.a()));
        }
        return new e$f(this, str, aVar);
    }

    public final void p(String str) {
        Integer num;
        t.e(str, "key");
        if (!this.f9906d.contains(str) && (num = (Integer) this.f9904b.remove(str)) != null) {
            this.f9903a.remove(num);
        }
        this.f9907e.remove(str);
        if (this.f9908f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f9908f.get(str));
            this.f9908f.remove(str);
        }
        if (this.f9909g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((f.a) z3.c.a(this.f9909g, str, f.a.class)));
            this.f9909g.remove(str);
        }
        c cVar = (c) this.f9905c.get(str);
        if (cVar != null) {
            cVar.b();
            this.f9905c.remove(str);
        }
    }
}
