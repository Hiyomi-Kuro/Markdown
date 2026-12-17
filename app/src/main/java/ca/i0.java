package ca;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f7164b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(List list) {
        super(null);
        m9.t.e(list, "underlyingPropertyNamesToTypes");
        this.f7163a = list;
        this.f7164b = z8.p0.r(c());
    }

    @Override // ca.q1
    public boolean a(gb.f fVar) {
        m9.t.e(fVar, "name");
        return this.f7164b.containsKey(fVar);
    }

    public List c() {
        return this.f7163a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + c() + ')';
    }
}
