package qa;

import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap f16898a;

    public f0(EnumMap enumMap) {
        m9.t.e(enumMap, "defaultQualifiers");
        this.f16898a = enumMap;
    }

    public final w a(c cVar) {
        return (w) this.f16898a.get(cVar);
    }

    public final EnumMap b() {
        return this.f16898a;
    }
}
