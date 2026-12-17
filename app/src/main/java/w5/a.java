package w5;

import androidx.room.h;
import c6.f;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends d {
    public a(h hVar) {
        super(hVar);
    }

    protected abstract void g(f fVar, Object obj);

    public final void h(Object obj) {
        f fVarA = a();
        try {
            g(fVarA, obj);
            fVarA.Y();
        } finally {
            f(fVarA);
        }
    }
}
