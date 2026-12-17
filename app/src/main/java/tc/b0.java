package tc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class b0 extends oc.a implements e9.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c9.e f19554s;

    public b0(c9.i iVar, c9.e eVar) {
        super(iVar, true, true);
        this.f19554s = eVar;
    }

    @Override // oc.x1
    protected final boolean B0() {
        return true;
    }

    @Override // oc.x1
    protected void C(Object obj) {
        k.c(d9.b.c(this.f19554s), oc.d0.a(obj, this.f19554s), null, 2, null);
    }

    @Override // oc.a
    protected void d1(Object obj) {
        c9.e eVar = this.f19554s;
        eVar.o(oc.d0.a(obj, eVar));
    }

    @Override // e9.e
    public final e9.e g() {
        c9.e eVar = this.f19554s;
        if (eVar instanceof e9.e) {
            return (e9.e) eVar;
        }
        return null;
    }
}
