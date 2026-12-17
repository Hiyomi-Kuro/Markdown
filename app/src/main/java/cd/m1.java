package cd;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 implements ad.f, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ad.f f7315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f7317c;

    public m1(ad.f fVar) {
        m9.t.e(fVar, "original");
        this.f7315a = fVar;
        this.f7316b = fVar.n() + '?';
        this.f7317c = y0.a(fVar);
    }

    @Override // cd.l
    public Set a() {
        return this.f7317c;
    }

    public final ad.f b() {
        return this.f7315a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m1) && m9.t.a(this.f7315a, ((m1) obj).f7315a);
    }

    @Override // ad.f
    public List getAnnotations() {
        return this.f7315a.getAnnotations();
    }

    public int hashCode() {
        return this.f7315a.hashCode() * 31;
    }

    @Override // ad.f
    public ad.l k() {
        return this.f7315a.k();
    }

    @Override // ad.f
    public boolean m() {
        return this.f7315a.m();
    }

    @Override // ad.f
    public String n() {
        return this.f7316b;
    }

    @Override // ad.f
    public boolean o() {
        return true;
    }

    @Override // ad.f
    public int p(String str) {
        m9.t.e(str, "name");
        return this.f7315a.p(str);
    }

    @Override // ad.f
    public int q() {
        return this.f7315a.q();
    }

    @Override // ad.f
    public String r(int i10) {
        return this.f7315a.r(i10);
    }

    @Override // ad.f
    public List s(int i10) {
        return this.f7315a.s(i10);
    }

    @Override // ad.f
    public ad.f t(int i10) {
        return this.f7315a.t(i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f7315a);
        sb2.append('?');
        return sb2.toString();
    }

    @Override // ad.f
    public boolean u(int i10) {
        return this.f7315a.u(i10);
    }
}
