package k8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n extends j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ t f13352q;

    n(t tVar) {
        this.f13352q = tVar;
    }

    @Override // k8.j
    public final void a() {
        t tVar = this.f13352q;
        if (t.d(tVar) != null) {
            t.f(tVar).d("Unbind from service.", new Object[0]);
            t tVar2 = this.f13352q;
            t.a(tVar2).unbindService(t.b(tVar2));
            t.j(this.f13352q, false);
            t.k(this.f13352q, null);
            t.i(this.f13352q, null);
        }
        this.f13352q.t();
    }
}
