package tc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final void a(c9.i iVar, Throwable th) {
        Iterator it = g.a().iterator();
        while (it.hasNext()) {
            try {
                ((oc.g0) it.next()).P(iVar, th);
            } catch (Throwable th2) {
                g.b(oc.h0.b(th, th2));
            }
        }
        try {
            y8.g.a(th, new i(iVar));
        } catch (Throwable unused) {
        }
        g.b(th);
    }
}
