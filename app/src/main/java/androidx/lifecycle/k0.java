package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements z5.f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z5.f f4990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f4992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y8.o f4993d;

    public k0(z5.f fVar, final w0 w0Var) {
        m9.t.e(fVar, "savedStateRegistry");
        m9.t.e(w0Var, "viewModelStoreOwner");
        this.f4990a = fVar;
        this.f4993d = y8.p.a(new l9.a() { // from class: androidx.lifecycle.j0
            @Override // l9.a
            public final Object b() {
                return k0.f(w0Var);
            }
        });
    }

    private final l0 d() {
        return (l0) this.f4993d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l0 f(w0 w0Var) {
        return i0.e(w0Var);
    }

    @Override // z5.f.b
    public Bundle a() {
        y8.v[] vVarArr;
        Map mapI = z8.p0.i();
        if (mapI.isEmpty()) {
            vVarArr = new y8.v[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Object entryObject : mapI.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                arrayList.add(y8.c0.a((String) entry.getKey(), entry.getValue()));
            }
            vVarArr = (y8.v[]) arrayList.toArray(new y8.v[0]);
        }
        Bundle bundleA = z3.d.a((y8.v[]) Arrays.copyOf(vVarArr, vVarArr.length));
        Bundle bundleA2 = z5.j.a(bundleA);
        Bundle bundle = this.f4992c;
        if (bundle != null) {
            z5.j.b(bundleA2, bundle);
        }
        for (Object entryObject2 : d().f().entrySet()) {
            Map.Entry entry2 = (Map.Entry) entryObject2;
            String str = (String) entry2.getKey();
            Bundle bundleA3 = ((f0) entry2.getValue()).a().a();
            if (!z5.c.f(z5.c.a(bundleA3))) {
                z5.j.c(bundleA2, str, bundleA3);
            }
        }
        this.f4991b = false;
        return bundleA;
    }

    public final Bundle c(String str) {
        y8.v[] vVarArr;
        m9.t.e(str, "key");
        e();
        Bundle bundle = this.f4992c;
        if (bundle == null || !z5.c.b(z5.c.a(bundle), str)) {
            return null;
        }
        Bundle bundleD = z5.c.d(z5.c.a(bundle), str);
        if (bundleD == null) {
            Map mapI = z8.p0.i();
            if (mapI.isEmpty()) {
                vVarArr = new y8.v[0];
            } else {
                ArrayList arrayList = new ArrayList(mapI.size());
                for (Object entryObject : mapI.entrySet()) {
                    Map.Entry entry = (Map.Entry) entryObject;
                    arrayList.add(y8.c0.a((String) entry.getKey(), entry.getValue()));
                }
                vVarArr = (y8.v[]) arrayList.toArray(new y8.v[0]);
            }
            bundleD = z3.d.a((y8.v[]) Arrays.copyOf(vVarArr, vVarArr.length));
            z5.j.a(bundleD);
        }
        z5.j.e(z5.j.a(bundle), str);
        if (z5.c.f(z5.c.a(bundle))) {
            this.f4992c = null;
        }
        return bundleD;
    }

    public final void e() {
        y8.v[] vVarArr;
        if (this.f4991b) {
            return;
        }
        Bundle bundleA = this.f4990a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Map mapI = z8.p0.i();
        if (mapI.isEmpty()) {
            vVarArr = new y8.v[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Object entryObject : mapI.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                arrayList.add(y8.c0.a((String) entry.getKey(), entry.getValue()));
            }
            vVarArr = (y8.v[]) arrayList.toArray(new y8.v[0]);
        }
        Bundle bundleA2 = z3.d.a((y8.v[]) Arrays.copyOf(vVarArr, vVarArr.length));
        Bundle bundleA3 = z5.j.a(bundleA2);
        Bundle bundle = this.f4992c;
        if (bundle != null) {
            z5.j.b(bundleA3, bundle);
        }
        if (bundleA != null) {
            z5.j.b(bundleA3, bundleA);
        }
        this.f4992c = bundleA2;
        this.f4991b = true;
        d();
    }
}
