package e;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f9519a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f9520b;

    public final void a(b bVar) {
        t.e(bVar, "listener");
        Context context = this.f9520b;
        if (context != null) {
            bVar.a(context);
        }
        this.f9519a.add(bVar);
    }

    public final void b() {
        this.f9520b = null;
    }

    public final void c(Context context) {
        t.e(context, "context");
        this.f9520b = context;
        Iterator it = this.f9519a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }
}
