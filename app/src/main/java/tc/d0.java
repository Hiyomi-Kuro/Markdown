package tc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d0 {
    public static Object a(Object obj) {
        return obj;
    }

    public static final c0 b(Object obj) {
        if (obj == c.a()) {
            throw new IllegalStateException("Does not contain segment");
        }
        m9.t.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (c0) obj;
    }

    public static final boolean c(Object obj) {
        return obj == c.a();
    }
}
