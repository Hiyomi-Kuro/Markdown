package qa;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f16902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f16903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f16904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y8.o f16905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f16906e;

    public h0(p0 p0Var, p0 p0Var2, Map map) {
        m9.t.e(p0Var, "globalLevel");
        m9.t.e(map, "userDefinedLevelForSpecificAnnotation");
        this.f16902a = p0Var;
        this.f16903b = p0Var2;
        this.f16904c = map;
        this.f16905d = y8.p.a(new g0(this));
        p0 p0Var3 = p0.IGNORE;
        this.f16906e = p0Var == p0Var3 && p0Var2 == p0Var3 && map.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] b(h0 h0Var) {
        List listC = z8.u.c();
        listC.add(h0Var.f16902a.f());
        p0 p0Var = h0Var.f16903b;
        if (p0Var != null) {
            listC.add("under-migration:" + p0Var.f());
        }
        for (Object entryObject : h0Var.f16904c.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            listC.add(new StringBuilder().append('@').append(entry.getKey()).append(':').append(((p0) entry.getValue()).f()).toString());
        }
        return (String[]) z8.u.a(listC).toArray(new String[0]);
    }

    public final p0 c() {
        return this.f16902a;
    }

    public final p0 d() {
        return this.f16903b;
    }

    public final Map e() {
        return this.f16904c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f16902a == h0Var.f16902a && this.f16903b == h0Var.f16903b && m9.t.a(this.f16904c, h0Var.f16904c);
    }

    public final boolean f() {
        return this.f16906e;
    }

    public int hashCode() {
        int iHashCode = this.f16902a.hashCode() * 31;
        p0 p0Var = this.f16903b;
        return ((iHashCode + (p0Var == null ? 0 : p0Var.hashCode())) * 31) + this.f16904c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f16902a + ", migrationLevel=" + this.f16903b + ", userDefinedLevelForSpecificAnnotation=" + this.f16904c + ')';
    }

    public /* synthetic */ h0(p0 p0Var, p0 p0Var2, Map map, int i10, m9.k kVar) {
        this(p0Var, (i10 & 2) != 0 ? null : p0Var2, (i10 & 4) != 0 ? z8.p0.i() : map);
    }
}
