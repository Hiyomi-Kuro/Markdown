package x9;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class c implements l9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class f23146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f23147q;

    public c(Class cls, Map map) {
        this.f23146p = cls;
        this.f23147q = map;
    }

    @Override // l9.a
    public Object b() {
        return f.d(this.f23146p, this.f23147q);
    }
}
