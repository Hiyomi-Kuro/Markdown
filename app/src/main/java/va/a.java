package va;

import ca.l1;
import java.util.Set;
import m9.t;
import yb.c1;
import yb.g0;
import yb.h2;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h2 f20863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f20864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f20866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f20867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c1 f20868i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h2 h2Var, c cVar, boolean z10, boolean z11, Set set, c1 c1Var) {
        super(h2Var, set, c1Var);
        t.e(h2Var, "howThisTypeIsUsed");
        t.e(cVar, "flexibility");
        this.f20863d = h2Var;
        this.f20864e = cVar;
        this.f20865f = z10;
        this.f20866g = z11;
        this.f20867h = set;
        this.f20868i = c1Var;
    }

    public static /* synthetic */ a f(a aVar, h2 h2Var, c cVar, boolean z10, boolean z11, Set set, c1 c1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            h2Var = aVar.f20863d;
        }
        if ((i10 & 2) != 0) {
            cVar = aVar.f20864e;
        }
        if ((i10 & 4) != 0) {
            z10 = aVar.f20865f;
        }
        if ((i10 & 8) != 0) {
            z11 = aVar.f20866g;
        }
        if ((i10 & 16) != 0) {
            set = aVar.f20867h;
        }
        if ((i10 & 32) != 0) {
            c1Var = aVar.f20868i;
        }
        Set set2 = set;
        c1 c1Var2 = c1Var;
        return aVar.e(h2Var, cVar, z10, z11, set2, c1Var2);
    }

    @Override // yb.g0
    public c1 a() {
        return this.f20868i;
    }

    @Override // yb.g0
    public h2 b() {
        return this.f20863d;
    }

    @Override // yb.g0
    public Set c() {
        return this.f20867h;
    }

    public final a e(h2 h2Var, c cVar, boolean z10, boolean z11, Set set, c1 c1Var) {
        t.e(h2Var, "howThisTypeIsUsed");
        t.e(cVar, "flexibility");
        return new a(h2Var, cVar, z10, z11, set, c1Var);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.a(aVar.a(), a()) && aVar.b() == b() && aVar.f20864e == this.f20864e && aVar.f20865f == this.f20865f && aVar.f20866g == this.f20866g;
    }

    public final c g() {
        return this.f20864e;
    }

    public final boolean h() {
        return this.f20866g;
    }

    @Override // yb.g0
    public int hashCode() {
        c1 c1VarA = a();
        int iHashCode = c1VarA != null ? c1VarA.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f20864e.hashCode();
        int i10 = iHashCode3 + (iHashCode3 * 31) + (this.f20865f ? 1 : 0);
        return i10 + (i10 * 31) + (this.f20866g ? 1 : 0);
    }

    public final boolean i() {
        return this.f20865f;
    }

    public final a j(boolean z10) {
        return f(this, null, null, z10, false, null, null, 59, null);
    }

    public a k(c1 c1Var) {
        return f(this, null, null, false, false, null, c1Var, 31, null);
    }

    public final a l(c cVar) {
        t.e(cVar, "flexibility");
        return f(this, null, cVar, false, false, null, null, 61, null);
    }

    @Override // yb.g0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a d(l1 l1Var) {
        t.e(l1Var, "typeParameter");
        return f(this, null, null, false, false, c() != null ? x0.k(c(), l1Var) : x0.c(l1Var), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f20863d + ", flexibility=" + this.f20864e + ", isRaw=" + this.f20865f + ", isForAnnotationParameter=" + this.f20866g + ", visitedTypeParameters=" + this.f20867h + ", defaultType=" + this.f20868i + ')';
    }

    public /* synthetic */ a(h2 h2Var, c cVar, boolean z10, boolean z11, Set set, c1 c1Var, int i10, m9.k kVar) {
        this(h2Var, (i10 & 2) != 0 ? c.INFLEXIBLE : cVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, (i10 & 32) != 0 ? null : c1Var);
    }
}
