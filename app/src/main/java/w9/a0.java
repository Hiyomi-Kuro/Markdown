package w9;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class a0 implements l9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f22127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22128q;

    public a0(List list, int i10) {
        this.f22127p = list;
        this.f22128q = i10;
    }

    @Override // l9.a
    public Object b() {
        return c0.y(this.f22127p, this.f22128q);
    }
}
