package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u {
    protected u() {
    }

    public final Integer a(u uVar) {
        m9.t.e(uVar, "visibility");
        return b().a(uVar.b());
    }

    public abstract w1 b();

    public abstract String c();

    public final boolean d() {
        return b().c();
    }

    public abstract boolean e(sb.g gVar, q qVar, m mVar, boolean z10);

    public abstract u f();

    public final String toString() {
        return b().toString();
    }
}
