package b6;

import android.os.Bundle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import androidx.lifecycle.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import m9.k;
import m9.t;
import y8.c0;
import y8.n0;
import y8.v;
import z3.d;
import z5.f;
import z5.i;
import z5.j;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f6251i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f6252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.a f6253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f6255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bundle f6257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6259h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public b(i iVar, l9.a aVar) {
        t.e(iVar, "owner");
        t.e(aVar, "onAttach");
        this.f6252a = iVar;
        this.f6253b = aVar;
        this.f6254c = new c();
        this.f6255d = new LinkedHashMap();
        this.f6259h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, p pVar, l.a aVar) {
        t.e(pVar, "<unused var>");
        t.e(aVar, "event");
        if (aVar == l.a.ON_START) {
            bVar.f6259h = true;
        } else if (aVar == l.a.ON_STOP) {
            bVar.f6259h = false;
        }
    }

    public final Bundle c(String str) {
        t.e(str, "key");
        if (!this.f6258g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f6257f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA = z5.c.a(bundle);
        Bundle bundleC = z5.c.b(bundleA, str) ? z5.c.c(bundleA, str) : null;
        j.e(j.a(bundle), str);
        if (z5.c.f(z5.c.a(bundle))) {
            this.f6257f = null;
        }
        return bundleC;
    }

    public final f.b d(String str) {
        f.b bVar;
        t.e(str, "key");
        synchronized (this.f6254c) {
            Iterator it = this.f6255d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                f.b bVar2 = (f.b) entry.getValue();
                if (t.a(str2, str)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean e() {
        return this.f6259h;
    }

    public final void f() {
        if (this.f6252a.w().b() != l.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f6256e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f6253b.b();
        this.f6252a.w().a(new n() { // from class: b6.a
            @Override // androidx.lifecycle.n
            public final void i(p pVar, l.a aVar) {
                b.g(b.this, pVar, aVar);
            }
        });
        this.f6256e = true;
    }

    public final void h(Bundle bundle) {
        if (!this.f6256e) {
            f();
        }
        if (this.f6252a.w().b().f(l.b.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f6252a.w().b()).toString());
        }
        if (this.f6258g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleC = null;
        if (bundle != null) {
            Bundle bundleA = z5.c.a(bundle);
            if (z5.c.b(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleC = z5.c.c(bundleA, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f6257f = bundleC;
        this.f6258g = true;
    }

    public final void i(Bundle bundle) {
        v[] vVarArr;
        t.e(bundle, "outBundle");
        Map mapI = p0.i();
        if (mapI.isEmpty()) {
            vVarArr = new v[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Object entryObject : mapI.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                arrayList.add(c0.a((String) entry.getKey(), entry.getValue()));
            }
            vVarArr = (v[]) arrayList.toArray(new v[0]);
        }
        Bundle bundleA = d.a((v[]) Arrays.copyOf(vVarArr, vVarArr.length));
        Bundle bundleA2 = j.a(bundleA);
        Bundle bundle2 = this.f6257f;
        if (bundle2 != null) {
            j.b(bundleA2, bundle2);
        }
        synchronized (this.f6254c) {
            try {
                for (Object entryObject2 : this.f6255d.entrySet()) {
                    Map.Entry entry2 = (Map.Entry) entryObject2;
                    j.c(bundleA2, (String) entry2.getKey(), ((f.b) entry2.getValue()).a());
                }
                n0 n0Var = n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z5.c.f(z5.c.a(bundleA))) {
            return;
        }
        j.c(j.a(bundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }

    public final void j(String str, f.b bVar) {
        t.e(str, "key");
        t.e(bVar, "provider");
        synchronized (this.f6254c) {
            if (this.f6255d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f6255d.put(str, bVar);
            n0 n0Var = n0.f23721a;
        }
    }

    public final void k(String str) {
        t.e(str, "key");
        synchronized (this.f6254c) {
        }
    }
}
