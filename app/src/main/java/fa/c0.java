package fa;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f10330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f10331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f10332d;

    public c0(List list, Set set, List list2, Set set2) {
        m9.t.e(list, "allDependencies");
        m9.t.e(set, "modulesWhoseInternalsAreVisible");
        m9.t.e(list2, "directExpectedByDependencies");
        m9.t.e(set2, "allExpectedByDependencies");
        this.f10329a = list;
        this.f10330b = set;
        this.f10331c = list2;
        this.f10332d = set2;
    }

    @Override // fa.b0
    public List a() {
        return this.f10329a;
    }

    @Override // fa.b0
    public Set b() {
        return this.f10330b;
    }

    @Override // fa.b0
    public List c() {
        return this.f10331c;
    }
}
