package tc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19553a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus$volatile");
    private volatile /* synthetic */ Object _consensus$volatile = __NativeAlias_a_d61e33.f19552a;

    private final Object c(Object obj) {
        Object obj2 = f19553a.get(this);
        Object obj3 = __NativeAlias_a_d61e33.f19552a;
        if (obj2 != obj3) {
            return obj2;
        }
        return androidx.concurrent.futures.b.a(f19553a, this, obj3, obj) ? obj : f19553a.get(this);
    }

    @Override // tc.y
    public final Object a(Object obj) {
        Object objC = f19553a.get(this);
        if (objC == __NativeAlias_a_d61e33.f19552a) {
            objC = c(e(obj));
        }
        b(obj, objC);
        return objC;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract Object e(Object obj);
}
