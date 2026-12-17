package j2;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_p_bf2635 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator f12557a = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Comparator {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(n0 n0Var, n0 n0Var2) {
            int iG = m9.t.g(n0Var.S(), n0Var2.S());
            return iG != 0 ? iG : m9.t.g(n0Var.hashCode(), n0Var2.hashCode());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            return a((n0) obj, (n0) obj2);
        }
    }

    public static final Comparator a() {
        return f12557a;
    }

}
