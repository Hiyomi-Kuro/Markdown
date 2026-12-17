package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface m extends c9.e {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public static /* synthetic */ boolean a(m mVar, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return mVar.Q(th);
        }
    }

    void B(f0 f0Var, Object obj);

    void H(Object obj, l9.l lVar);

    Object J(Throwable th);

    boolean Q(Throwable th);

    Object W(Object obj, Object obj2, l9.l lVar);

    void Y(Object obj);

    boolean f();

    void h(l9.l lVar);
}
