package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final void a(p pVar, l.b bVar, l.b bVar2) {
        m9.t.e(bVar, "current");
        m9.t.e(bVar2, "next");
        if (bVar == l.b.INITIALIZED && bVar2 == l.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + l.b.CREATED + "' to be moved to '" + bVar2 + "' in component " + pVar).toString());
        }
        l.b bVar3 = l.b.DESTROYED;
        if (bVar != bVar3 || bVar == bVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar3 + "' and cannot be moved to `" + bVar2 + "` in component " + pVar).toString());
    }
}
