package w1;

import java.util.List;
import m9.t;
import r1.d1;
import r1.l3;
import r1.x3;
import r1.y3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s extends p {
    private final float A;
    private final float B;
    private final float C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f22029p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f22030q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f22031r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d1 f22032s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f22033t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d1 f22034u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float f22035v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float f22036w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f22037x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f22038y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float f22039z;

    public /* synthetic */ s(String str, List list, int i10, d1 d1Var, float f10, d1 d1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, m9.k kVar) {
        this(str, list, i10, d1Var, f10, d1Var2, f11, f12, i11, i12, f13, f14, f15, f16);
    }

    public final d1 e() {
        return this.f22032s;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s.class == obj.getClass()) {
            s sVar = (s) obj;
            return t.a(this.f22029p, sVar.f22029p) && t.a(this.f22032s, sVar.f22032s) && this.f22033t == sVar.f22033t && t.a(this.f22034u, sVar.f22034u) && this.f22035v == sVar.f22035v && this.f22036w == sVar.f22036w && x3.e(this.f22037x, sVar.f22037x) && y3.e(this.f22038y, sVar.f22038y) && this.f22039z == sVar.f22039z && this.A == sVar.A && this.B == sVar.B && this.C == sVar.C && l3.d(this.f22031r, sVar.f22031r) && t.a(this.f22030q, sVar.f22030q);
        }
        return false;
    }

    public final float h() {
        return this.f22033t;
    }

    public int hashCode() {
        int iHashCode = ((this.f22029p.hashCode() * 31) + this.f22030q.hashCode()) * 31;
        d1 d1Var = this.f22032s;
        int iHashCode2 = (((iHashCode + (d1Var != null ? d1Var.hashCode() : 0)) * 31) + Float.floatToIntBits(this.f22033t)) * 31;
        d1 d1Var2 = this.f22034u;
        return ((((((((((((((((((iHashCode2 + (d1Var2 != null ? d1Var2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.f22035v)) * 31) + Float.floatToIntBits(this.f22036w)) * 31) + x3.f(this.f22037x)) * 31) + y3.f(this.f22038y)) * 31) + Float.floatToIntBits(this.f22039z)) * 31) + Float.floatToIntBits(this.A)) * 31) + Float.floatToIntBits(this.B)) * 31) + Float.floatToIntBits(this.C)) * 31) + l3.e(this.f22031r);
    }

    public final String j() {
        return this.f22029p;
    }

    public final List m() {
        return this.f22030q;
    }

    public final int p() {
        return this.f22031r;
    }

    public final d1 r() {
        return this.f22034u;
    }

    public final float s() {
        return this.f22035v;
    }

    public final int t() {
        return this.f22037x;
    }

    public final int u() {
        return this.f22038y;
    }

    public final float v() {
        return this.f22039z;
    }

    public final float w() {
        return this.f22036w;
    }

    public final float x() {
        return this.B;
    }

    public final float y() {
        return this.C;
    }

    public final float z() {
        return this.A;
    }

    private s(String str, List list, int i10, d1 d1Var, float f10, d1 d1Var2, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16) {
        super(null);
        this.f22029p = str;
        this.f22030q = list;
        this.f22031r = i10;
        this.f22032s = d1Var;
        this.f22033t = f10;
        this.f22034u = d1Var2;
        this.f22035v = f11;
        this.f22036w = f12;
        this.f22037x = i11;
        this.f22038y = i12;
        this.f22039z = f13;
        this.A = f14;
        this.B = f15;
        this.C = f16;
    }
}
