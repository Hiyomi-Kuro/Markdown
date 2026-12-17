package x9;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class b implements l9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map f23145p;

    public b(Map map) {
        this.f23145p = map;
    }

    @Override // l9.a
    public Object b() {
        return Integer.valueOf(f.j(this.f23145p));
    }
}
