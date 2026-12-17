package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9876c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar, boolean z10) {
        super(tVar);
        m9.t.e(tVar, "writer");
        this.f9876c = z10;
    }

    @Override // ed.h
    public void e(byte b10) {
        boolean z10 = this.f9876c;
        String strJ = y8.d0.j(y8.d0.f(b10));
        if (z10) {
            n(strJ);
        } else {
            k(strJ);
        }
    }

    @Override // ed.h
    public void i(int i10) {
        boolean z10 = this.f9876c;
        String string = Long.toString(((long) y8.f0.f(i10)) & 4294967295L, 10);
        if (z10) {
            n(string);
        } else {
            k(string);
        }
    }

    @Override // ed.h
    public void j(long j10) {
        boolean z10 = this.f9876c;
        long jF = y8.h0.f(j10);
        if (z10) {
            n(n.a(jF, 10));
        } else {
            k(n.a(jF, 10));
        }
    }

    @Override // ed.h
    public void l(short s10) {
        boolean z10 = this.f9876c;
        String strJ = y8.k0.j(y8.k0.f(s10));
        if (z10) {
            n(strJ);
        } else {
            k(strJ);
        }
    }
}
