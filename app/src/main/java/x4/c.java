package x4;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import m9.k;
import m9.t;
import z8.p0;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f23095a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0393c f23096b = C0393c.f23108d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
    }

    /* JADX INFO: renamed from: x4.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0393c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f23107c = new a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0393c f23108d = new C0393c(x0.d(), null, p0.i());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f23109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f23110b;

        /* JADX INFO: renamed from: x4.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(k kVar) {
                this();
            }

            private a() {
            }
        }

        public C0393c(Set set, b bVar, Map map) {
            t.e(set, "flags");
            t.e(map, "allowedViolations");
            this.f23109a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object entryObject : map.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f23110b = linkedHashMap;
        }

        public final Set a() {
            return this.f23109a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.f23110b;
        }
    }

    private c() {
    }

    private final C0393c b(androidx.fragment.app.i iVar) {
        while (iVar != null) {
            if (iVar.Z()) {
                q qVarG = iVar.G();
                t.d(qVarG, "declaringFragment.parentFragmentManager");
                if (qVarG.y0() != null) {
                    C0393c c0393cY0 = qVarG.y0();
                    t.b(c0393cY0);
                    return c0393cY0;
                }
            }
            iVar = iVar.F();
        }
        return f23096b;
    }

    private final void c(C0393c c0393c, final g gVar) {
        androidx.fragment.app.i iVarA = gVar.a();
        final String name = iVarA.getClass().getName();
        if (c0393c.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, gVar);
        }
        c0393c.b();
        if (c0393c.a().contains(a.PENALTY_DEATH)) {
            k(iVarA, new Runnable() { // from class: x4.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.d(name, gVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, g gVar) {
        t.e(gVar, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, gVar);
        throw gVar;
    }

    private final void e(g gVar) {
        if (q.F0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + gVar.a().getClass().getName(), gVar);
        }
    }

    public static final void f(androidx.fragment.app.i iVar, String str) {
        t.e(iVar, "fragment");
        t.e(str, "previousFragmentId");
        x4.a aVar = new x4.a(iVar, str);
        c cVar = f23095a;
        cVar.e(aVar);
        C0393c c0393cB = cVar.b(iVar);
        if (c0393cB.a().contains(a.DETECT_FRAGMENT_REUSE) && cVar.l(c0393cB, iVar.getClass(), aVar.getClass())) {
            cVar.c(c0393cB, aVar);
        }
    }

    public static final void g(androidx.fragment.app.i iVar, ViewGroup viewGroup) {
        t.e(iVar, "fragment");
        d dVar = new d(iVar, viewGroup);
        c cVar = f23095a;
        cVar.e(dVar);
        C0393c c0393cB = cVar.b(iVar);
        if (c0393cB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && cVar.l(c0393cB, iVar.getClass(), dVar.getClass())) {
            cVar.c(c0393cB, dVar);
        }
    }

    public static final void h(androidx.fragment.app.i iVar) {
        t.e(iVar, "fragment");
        e eVar = new e(iVar);
        c cVar = f23095a;
        cVar.e(eVar);
        C0393c c0393cB = cVar.b(iVar);
        if (c0393cB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.l(c0393cB, iVar.getClass(), eVar.getClass())) {
            cVar.c(c0393cB, eVar);
        }
    }

    public static final void i(androidx.fragment.app.i iVar, ViewGroup viewGroup) {
        t.e(iVar, "fragment");
        t.e(viewGroup, "container");
        h hVar = new h(iVar, viewGroup);
        c cVar = f23095a;
        cVar.e(hVar);
        C0393c c0393cB = cVar.b(iVar);
        if (c0393cB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && cVar.l(c0393cB, iVar.getClass(), hVar.getClass())) {
            cVar.c(c0393cB, hVar);
        }
    }

    public static final void j(androidx.fragment.app.i iVar, androidx.fragment.app.i iVar2, int i10) {
        t.e(iVar, "fragment");
        t.e(iVar2, "expectedParentFragment");
        i iVar3 = new i(iVar, iVar2, i10);
        c cVar = f23095a;
        cVar.e(iVar3);
        C0393c c0393cB = cVar.b(iVar);
        if (c0393cB.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && cVar.l(c0393cB, iVar.getClass(), iVar3.getClass())) {
            cVar.c(c0393cB, iVar3);
        }
    }

    private final void k(androidx.fragment.app.i iVar, Runnable runnable) {
        if (!iVar.Z()) {
            runnable.run();
            return;
        }
        Handler handlerM = iVar.G().s0().m();
        t.d(handlerM, "fragment.parentFragmentManager.host.handler");
        if (t.a(handlerM.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerM.post(runnable);
        }
    }

    private final boolean l(C0393c c0393c, Class cls, Class cls2) {
        Set set = (Set) c0393c.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (t.a(cls2.getSuperclass(), g.class) || !u.V(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
