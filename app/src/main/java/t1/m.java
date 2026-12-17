package t1;

import m9.t;
import r1.k3;
import r1.x3;
import r1.y3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f19100e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f19101f = x3.f17229a.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f19102g = y3.f17237a.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f19104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19106d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return m.f19101f;
        }

        private a() {
        }
    }

    public /* synthetic */ m(float f10, float f11, int i10, int i11, k3 k3Var, m9.k kVar) {
        this(f10, f11, i10, i11, k3Var);
    }

    public final int b() {
        return this.f19105c;
    }

    public final int c() {
        return this.f19106d;
    }

    public final float d() {
        return this.f19104b;
    }

    public final k3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f19103a == mVar.f19103a && this.f19104b == mVar.f19104b && x3.e(this.f19105c, mVar.f19105c) && y3.e(this.f19106d, mVar.f19106d) && t.a(null, null);
    }

    public final float f() {
        return this.f19103a;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.f19103a) * 31) + Float.floatToIntBits(this.f19104b)) * 31) + x3.f(this.f19105c)) * 31) + y3.f(this.f19106d)) * 31;
    }

    public String toString() {
        return "Stroke(width=" + this.f19103a + ", miter=" + this.f19104b + ", cap=" + ((Object) x3.g(this.f19105c)) + ", join=" + ((Object) y3.g(this.f19106d)) + ", pathEffect=" + ((Object) null) + ')';
    }

    public /* synthetic */ m(float f10, float f11, int i10, int i11, k3 k3Var, int i12, m9.k kVar) {
        this((i12 & 1) != 0 ? 0.0f : f10, (i12 & 2) != 0 ? 4.0f : f11, (i12 & 4) != 0 ? f19101f : i10, (i12 & 8) != 0 ? f19102g : i11, (i12 & 16) != 0 ? null : k3Var, null);
    }

    private m(float f10, float f11, int i10, int i11, k3 k3Var) {
        super(null);
        this.f19103a = f10;
        this.f19104b = f11;
        this.f19105c = i10;
        this.f19106d = i11;
    }
}
