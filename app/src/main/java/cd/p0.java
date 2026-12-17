package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p0 extends u1 {
    protected abstract String c0(String str, String str2);

    protected String d0(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return fVar.r(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.u1
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final String X(ad.f fVar, int i10) {
        m9.t.e(fVar, "<this>");
        return f0(d0(fVar, i10));
    }

    protected final String f0(String str) {
        m9.t.e(str, "nestedName");
        String str2 = (String) W();
        if (str2 == null) {
            str2 = "";
        }
        return c0(str2, str);
    }

    protected final String g0() {
        return Y().isEmpty() ? "$" : z8.u.k0(Y(), ".", "$.", null, 0, null, null, 60, null);
    }
}
