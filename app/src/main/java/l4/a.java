package l4;

import android.view.View;
import f4.z0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f13794a = d.f13798b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f13795b = d.f13797a;

    public static final void a(View view, b bVar) {
        t.e(view, "<this>");
        t.e(bVar, "listener");
        b(view).a(bVar);
    }

    private static final c b(View view) {
        int i10 = f13794a;
        c cVar = (c) view.getTag(i10);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        view.setTag(i10, cVar2);
        return cVar2;
    }

    public static final boolean c(View view) {
        t.e(view, "<this>");
        Object tag = view.getTag(f13795b);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean d(View view) {
        t.e(view, "<this>");
        java.util.Iterator __nativeProbeIteratorR846 = z0.a(view).iterator();
        while (__nativeProbeIteratorR846.hasNext()) {
            Object obj = __nativeProbeIteratorR846.next();
            if ((obj instanceof View) && c((View) obj)) {
                return true;
            }
        }
        return false;
    }

    public static final void e(View view, b bVar) {
        t.e(view, "<this>");
        t.e(bVar, "listener");
        b(view).b(bVar);
    }
}
