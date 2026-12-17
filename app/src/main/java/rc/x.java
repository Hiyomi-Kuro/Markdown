package rc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends sc.d<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17566a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c9.e f17567b;

    @Override // sc.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(v vVar) {
        if (this.f17566a >= 0) {
            return false;
        }
        this.f17566a = vVar.Z();
        return true;
    }

    @Override // sc.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c9.e[] b(v vVar) {
        long j10 = this.f17566a;
        this.f17566a = -1L;
        this.f17567b = null;
        return vVar.Y(j10);
    }
}
