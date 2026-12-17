package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j3 {
    public static final t9.c a(ClassLoader classLoader, String str) {
        m9.t.e(classLoader, "<this>");
        m9.t.e(str, "name");
        Class clsO = y3.o(classLoader, b(str), 0, 2, null);
        if (clsO != null) {
            return k9.a.e(clsO);
        }
        return null;
    }

    public static final gb.b b(String str) {
        m9.t.e(str, "<this>");
        boolean zO = lc.p.O(str, ".", false, 2, null);
        if (zO) {
            str = str.substring(1);
            m9.t.d(str, "substring(...)");
        }
        return new gb.b(new gb.c(lc.p.H(lc.p.K0(str, '/', ""), '/', '.', false, 4, null)), new gb.c(lc.p.E0(str, '/', null, 2, null)), zO);
    }

    public static final String c(String str) {
        m9.t.e(str, "<this>");
        if (!lc.p.O(str, ".", false, 2, null)) {
            return lc.p.E0(lc.p.E0(str, '/', null, 2, null), '.', null, 2, null);
        }
        throw new IllegalArgumentException(("Local class is not supported: " + str).toString());
    }
}
