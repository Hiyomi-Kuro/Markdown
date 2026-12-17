package s5;

import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final q0 a(t0.c cVar, t9.c cVar2, a aVar) {
        t.e(cVar, "factory");
        t.e(cVar2, "modelClass");
        t.e(aVar, "extras");
        try {
            try {
                return cVar.c(cVar2, aVar);
            } catch (AbstractMethodError unused) {
                return cVar.a(k9.a.b(cVar2));
            }
        } catch (AbstractMethodError unused2) {
            return cVar.b(k9.a.b(cVar2), aVar);
        }
    }
}
