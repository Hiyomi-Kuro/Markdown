package ac;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import m9.t;
import yb.u1;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f945c;

    public j(k kVar, String... strArr) {
        t.e(kVar, "kind");
        t.e(strArr, "formatParams");
        this.f943a = kVar;
        this.f944b = strArr;
        String strF = b.ERROR_TYPE.f();
        String strF2 = kVar.f();
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        String str = String.format(strF2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        t.d(str, "format(...)");
        String str2 = String.format(strF, Arrays.copyOf(new Object[]{str}, 1));
        t.d(str2, "format(...)");
        this.f945c = str2;
    }

    @Override // yb.u1
    public List a() {
        return u.l();
    }

    @Override // yb.u1
    public u1 b(zb.g gVar) {
        t.e(gVar, "kotlinTypeRefiner");
        return this;
    }

    @Override // yb.u1
    public Collection c() {
        return u.l();
    }

    @Override // yb.u1
    public ca.h d() {
        return l.f983a.h();
    }

    @Override // yb.u1
    public boolean e() {
        return false;
    }

    public final k g() {
        return this.f943a;
    }

    public final String h(int i10) {
        return this.f944b[i10];
    }

    @Override // yb.u1
    public z9.i i() {
        return z9.g.f24364h.a();
    }

    public String toString() {
        return this.f945c;
    }
}
