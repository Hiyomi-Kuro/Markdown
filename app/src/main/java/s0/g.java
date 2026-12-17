package s0;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f17978a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17979b = new LinkedHashMap();

    public final f a(i iVar) {
        return (f) this.f17979b.get(iVar);
    }

    public final i b(f fVar) {
        return (i) this.f17978a.get(fVar);
    }

    public final void c(f fVar) {
        i iVar = (i) this.f17978a.get(fVar);
        if (iVar != null) {
        }
        this.f17978a.remove(fVar);
    }

    public final void d(f fVar, i iVar) {
        this.f17978a.put(fVar, iVar);
        this.f17979b.put(iVar, fVar);
    }
}
