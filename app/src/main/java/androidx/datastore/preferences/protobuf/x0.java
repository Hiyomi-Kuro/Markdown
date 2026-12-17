package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class x0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f4201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f4203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4204d;

    x0(k0 k0Var, String str, Object[] objArr) {
        this.f4201a = k0Var;
        this.f4202b = str;
        this.f4203c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f4204d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f4204d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public boolean a() {
        return (this.f4204d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public k0 b() {
        return this.f4201a;
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public u0 c() {
        int i10 = this.f4204d;
        if ((i10 & 1) != 0) {
            return u0.PROTO2;
        }
        return (i10 & 4) == 4 ? u0.EDITIONS : u0.PROTO3;
    }

    Object[] d() {
        return this.f4203c;
    }

    String e() {
        return this.f4202b;
    }
}
