package androidx.appcompat.widget;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1977a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1978b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1979c = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1980d = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1981e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1982f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1983g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1984h = false;

    x0() {
    }

    public int a() {
        return this.f1983g ? this.f1977a : this.f1978b;
    }

    public int b() {
        return this.f1977a;
    }

    public int c() {
        return this.f1978b;
    }

    public int d() {
        return this.f1983g ? this.f1978b : this.f1977a;
    }

    public void e(int i10, int i11) {
        this.f1984h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1981e = i10;
            this.f1977a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1982f = i11;
            this.f1978b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f1983g) {
            return;
        }
        this.f1983g = z10;
        if (!this.f1984h) {
            this.f1977a = this.f1981e;
            this.f1978b = this.f1982f;
            return;
        }
        if (z10) {
            int i10 = this.f1980d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f1981e;
            }
            this.f1977a = i10;
            int i11 = this.f1979c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f1982f;
            }
            this.f1978b = i11;
            return;
        }
        int i12 = this.f1979c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f1981e;
        }
        this.f1977a = i12;
        int i13 = this.f1980d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f1982f;
        }
        this.f1978b = i13;
    }

    public void g(int i10, int i11) {
        this.f1979c = i10;
        this.f1980d = i11;
        this.f1984h = true;
        if (this.f1983g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1977a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1978b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1977a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1978b = i11;
        }
    }
}
