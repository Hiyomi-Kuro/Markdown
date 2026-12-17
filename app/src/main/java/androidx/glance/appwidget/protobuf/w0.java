package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class w0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f4916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f4918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4919d;

    w0(j0 j0Var, String str, Object[] objArr) {
        this.f4916a = j0Var;
        this.f4917b = str;
        this.f4918c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f4919d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f4919d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.h0
    public boolean a() {
        return (this.f4919d & 2) == 2;
    }

    @Override // androidx.glance.appwidget.protobuf.h0
    public j0 b() {
        return this.f4916a;
    }

    @Override // androidx.glance.appwidget.protobuf.h0
    public t0 c() {
        int i10 = this.f4919d;
        if ((i10 & 1) != 0) {
            return t0.PROTO2;
        }
        return (i10 & 4) == 4 ? t0.EDITIONS : t0.PROTO3;
    }

    Object[] d() {
        return this.f4918c;
    }

    String e() {
        return this.f4917b;
    }
}
