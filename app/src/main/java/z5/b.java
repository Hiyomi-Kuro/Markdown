package z5;

import android.os.Bundle;
import androidx.lifecycle.n;
import androidx.lifecycle.p;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m9.t;
import y8.c0;
import y8.v;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f24307q = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i f24308p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: z5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0416b implements f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f24309a;

        public C0416b(f fVar) {
            t.e(fVar, "registry");
            this.f24309a = new LinkedHashSet();
            fVar.c("androidx.savedstate.Restarter", this);
        }

        @Override // z5.f.b
        public Bundle a() {
            v[] vVarArr;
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
            Bundle bundleA = z3.d.a((v[]) Arrays.copyOf(vVarArr, vVarArr.length));
            j.d(j.a(bundleA), "classes_to_restore", u.J0(this.f24309a));
            return bundleA;
        }

        public final void b(String str) {
            t.e(str, "className");
            this.f24309a.add(str);
        }
    }

    public b(i iVar) {
        t.e(iVar, "owner");
        this.f24308p = iVar;
    }

    private final void a(String str) {
        try {
            Class<? extends f.a> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(f.a.class);
            t.b(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    t.b(objNewInstance);
                    ((f.a) objNewInstance).a(this.f24308p);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + str, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + str + " wasn't found", e12);
        }
    }

    @Override // androidx.lifecycle.n
    public void i(p pVar, androidx.lifecycle.l.a aVar) {
        t.e(pVar, "source");
        t.e(aVar, "event");
        if (aVar != androidx.lifecycle.l.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        pVar.w().c(this);
        Bundle bundleA = this.f24308p.q().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        List listE = c.e(c.a(bundleA), "classes_to_restore");
        if (listE == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }
}
