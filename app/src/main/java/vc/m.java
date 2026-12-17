package vc;

import oc.f0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class m extends f0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final m f20946r = new m();

    private m() {
    }

    @Override // oc.f0
    public void a0(c9.i iVar, Runnable runnable) {
        vc.c.f20927x.f0(runnable, l.f20945h, false);
    }

    @Override // oc.f0
    public void b0(c9.i iVar, Runnable runnable) {
        vc.c.f20927x.f0(runnable, l.f20945h, true);
    }

    @Override // oc.f0
    public f0 d0(int i10) {
        tc.n.a(i10);
        return i10 >= l.f20941d ? this : super.d0(i10);
    }
}
