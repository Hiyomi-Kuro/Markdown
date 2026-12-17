package za;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f24540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f24541c;

    public g(Map map, Map map2, Map map3) {
        m9.t.e(map, "memberAnnotations");
        m9.t.e(map2, "propertyConstants");
        m9.t.e(map3, "annotationParametersDefaultValues");
        this.f24539a = map;
        this.f24540b = map2;
        this.f24541c = map3;
    }

    @Override // za.e.a
    public Map a() {
        return this.f24539a;
    }

    public final Map b() {
        return this.f24541c;
    }

    public final Map c() {
        return this.f24540b;
    }
}
