package androidx.compose.ui.platform;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2.k f2906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.g0 f2907b;

    public h4(q2.r rVar, p.m mVar) {
        this.f2906a = rVar.y();
        this.f2907b = new p.g0(rVar.v().size());
        List listV = rVar.v();
        int size = listV.size();
        for (int i10 = 0; i10 < size; i10++) {
            q2.r rVar2 = (q2.r) listV.get(i10);
            if (mVar.a(rVar2.q())) {
                this.f2907b.g(rVar2.q());
            }
        }
    }

    public final p.g0 a() {
        return this.f2907b;
    }

    public final q2.k b() {
        return this.f2906a;
    }
}
