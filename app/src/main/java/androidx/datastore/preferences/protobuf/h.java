package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h implements y0 {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f3999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4002d = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4003a;

        static {
            int[] iArr = new int[l1.b.values().length];
            f4003a = iArr;
            try {
                iArr[l1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4003a[l1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4003a[l1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4003a[l1.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4003a[l1.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4003a[l1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4003a[l1.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4003a[l1.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4003a[l1.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4003a[l1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4003a[l1.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4003a[l1.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4003a[l1.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4003a[l1.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f4003a[l1.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f4003a[l1.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f4003a[l1.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private h(g gVar) {
        g gVar2 = (g) u.b(gVar, "input");
        this.f3999a = gVar2;
        gVar2.f3979d = this;
    }

    public static h O(g gVar) {
        h hVar = gVar.f3979d;
        return hVar != null ? hVar : new h(gVar);
    }

    private void P(Object obj, z0 z0Var, m mVar) {
        int i10 = this.f4001c;
        this.f4001c = l1.c(l1.a(this.f4000b), 4);
        try {
            z0Var.h(obj, this, mVar);
            if (this.f4000b != this.f4001c) {
                throw v.h();
            }
            this.f4001c = i10;
        } catch (Throwable th) {
            this.f4001c = i10;
            throw __r977Rethrow(th);
        }
    }

    private void Q(Object obj, z0 z0Var, m mVar) throws java.io.IOException {
        int iD = this.f3999a.D();
        g gVar = this.f3999a;
        if (gVar.f3976a >= gVar.f3977b) {
            throw v.i();
        }
        int iM = gVar.m(iD);
        this.f3999a.f3976a++;
        z0Var.h(obj, this, mVar);
        this.f3999a.a(0);
        g gVar2 = this.f3999a;
        gVar2.f3976a--;
        gVar2.l(iM);
    }

    private Object R(l1.b bVar, Class cls, m mVar) throws java.io.IOException {
        switch (a.f4003a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(h());
            case 2:
                return z();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(p());
            case 5:
                return Integer.valueOf(g());
            case 6:
                return Long.valueOf(c());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(B());
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return Long.valueOf(G());
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return U(cls, mVar);
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return Integer.valueOf(D());
            case 12:
                return Long.valueOf(i());
            case 13:
                return Integer.valueOf(s());
            case 14:
                return Long.valueOf(t());
            case 15:
                return H();
            case 16:
                return Integer.valueOf(k());
            case 17:
                return Long.valueOf(b());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private Object S(z0 z0Var, m mVar) {
        Object objF = z0Var.f();
        P(objF, z0Var, mVar);
        z0Var.b(objF);
        return objF;
    }

    private Object T(z0 z0Var, m mVar) throws java.io.IOException {
        Object objF = z0Var.f();
        Q(objF, z0Var, mVar);
        z0Var.b(objF);
        return objF;
    }

    private void W(int i10) throws v {
        if (this.f3999a.e() != i10) {
            throw v.m();
        }
    }

    private void X(int i10) throws v.a {
        if (l1.b(this.f4000b) != i10) {
            throw v.e();
        }
    }

    private void Y(int i10) throws v {
        if ((i10 & 3) != 0) {
            throw v.h();
        }
    }

    private void Z(int i10) throws v {
        if ((i10 & 7) != 0) {
            throw v.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void A(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 2) {
            int iD = this.f3999a.D();
            Y(iD);
            int iE = this.f3999a.e() + iD;
            do {
                list.add(Float.valueOf(this.f3999a.t()));
            } while (this.f3999a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw v.e();
        }
        do {
            list.add(Float.valueOf(this.f3999a.t()));
            if (this.f3999a.f()) {
                return;
            } else {
                iC = this.f3999a.C();
            }
        } while (iC == this.f4000b);
        this.f4002d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int B() throws java.io.IOException {
        X(0);
        return this.f3999a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public boolean C() throws java.io.IOException {
        int i10;
        if (this.f3999a.f() || (i10 = this.f4000b) == this.f4001c) {
            return false;
        }
        return this.f3999a.F(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int D() throws java.io.IOException {
        X(5);
        return this.f3999a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void E(List list) throws java.io.IOException {
        int iC;
        if (l1.b(this.f4000b) != 2) {
            throw v.e();
        }
        do {
            list.add(z());
            if (this.f3999a.f()) {
                return;
            } else {
                iC = this.f3999a.C();
            }
        } while (iC == this.f4000b);
        this.f4002d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void F(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 1) {
            do {
                list.add(Double.valueOf(this.f3999a.p()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iD = this.f3999a.D();
        Z(iD);
        int iE = this.f3999a.e() + iD;
        do {
            list.add(Double.valueOf(this.f3999a.p()));
        } while (this.f3999a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public long G() throws java.io.IOException {
        X(0);
        return this.f3999a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public String H() throws java.io.IOException {
        X(2);
        return this.f3999a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void I(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f3999a.s()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iD = this.f3999a.D();
        Z(iD);
        int iE = this.f3999a.e() + iD;
        do {
            list.add(Long.valueOf(this.f3999a.s()));
        } while (this.f3999a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void J(Object obj, z0 z0Var, m mVar) throws java.io.IOException {
        X(2);
        Q(obj, z0Var, mVar);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void K(Map map, d0.a aVar, m mVar) throws java.io.IOException {
        X(2);
        int iM = this.f3999a.m(this.f3999a.D());
        Object objR = aVar.f3958b;
        Object objR2 = aVar.f3960d;
        while (true) {
            try {
                int iW = w();
                if (iW == Integer.MAX_VALUE || this.f3999a.f()) {
                    break;
                }
                if (iW == 1) {
                    objR = R(aVar.f3957a, null, null);
                } else if (iW != 2) {
                    try {
                        if (!C()) {
                            throw new v("Unable to parse map entry.");
                        }
                    } catch (v.a unused) {
                        if (!C()) {
                            throw new v("Unable to parse map entry.");
                        }
                    }
                } else {
                    objR2 = R(aVar.f3959c, aVar.f3960d.getClass(), mVar);
                }
            } catch (Throwable th) {
                this.f3999a.l(iM);
                throw __r977Rethrow(th);
            }
        }
        map.put(objR, objR2);
        this.f3999a.l(iM);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void L(Object obj, z0 z0Var, m mVar) throws v.a {
        X(3);
        P(obj, z0Var, mVar);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void M(List list, z0 z0Var, m mVar) throws java.io.IOException {
        int iC;
        if (l1.b(this.f4000b) != 3) {
            throw v.e();
        }
        int i10 = this.f4000b;
        do {
            list.add(S(z0Var, mVar));
            if (this.f3999a.f() || this.f4002d != 0) {
                return;
            } else {
                iC = this.f3999a.C();
            }
        } while (iC == i10);
        this.f4002d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void N(List list, z0 z0Var, m mVar) throws java.io.IOException {
        int iC;
        if (l1.b(this.f4000b) != 2) {
            throw v.e();
        }
        int i10 = this.f4000b;
        do {
            list.add(T(z0Var, mVar));
            if (this.f3999a.f() || this.f4002d != 0) {
                return;
            } else {
                iC = this.f3999a.C();
            }
        } while (iC == i10);
        this.f4002d = iC;
    }

    public Object U(Class cls, m mVar) throws java.io.IOException {
        X(2);
        return T(v0.a().c(cls), mVar);
    }

    public void V(List list, boolean z10) throws java.io.IOException {
        int iC;
        if (l1.b(this.f4000b) != 2) {
            throw v.e();
        }
        do {
            list.add(z10 ? H() : v());
            if (this.f3999a.f()) {
                return;
            } else {
                iC = this.f3999a.C();
            }
        } while (iC == this.f4000b);
        this.f4002d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void a(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3999a.y()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Integer.valueOf(this.f3999a.y()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public long b() throws java.io.IOException {
        X(0);
        return this.f3999a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public long c() throws java.io.IOException {
        X(1);
        return this.f3999a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void d(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 2) {
            int iD = this.f3999a.D();
            Y(iD);
            int iE = this.f3999a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f3999a.w()));
            } while (this.f3999a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw v.e();
        }
        do {
            list.add(Integer.valueOf(this.f3999a.w()));
            if (this.f3999a.f()) {
                return;
            } else {
                iC = this.f3999a.C();
            }
        } while (iC == this.f4000b);
        this.f4002d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void e(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3999a.z()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Long.valueOf(this.f3999a.z()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void f(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3999a.D()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Integer.valueOf(this.f3999a.D()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int g() throws java.io.IOException {
        X(5);
        return this.f3999a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public boolean h() throws java.io.IOException {
        X(0);
        return this.f3999a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public long i() throws java.io.IOException {
        X(1);
        return this.f3999a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void j(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3999a.E()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Long.valueOf(this.f3999a.E()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int k() throws java.io.IOException {
        X(0);
        return this.f3999a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void l(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f3999a.v()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Long.valueOf(this.f3999a.v()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void m(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f3999a.x()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iD = this.f3999a.D();
        Z(iD);
        int iE = this.f3999a.e() + iD;
        do {
            list.add(Long.valueOf(this.f3999a.x()));
        } while (this.f3999a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void n(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3999a.u()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Integer.valueOf(this.f3999a.u()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void o(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f3999a.q()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Integer.valueOf(this.f3999a.q()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int p() throws java.io.IOException {
        X(0);
        return this.f3999a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int q() {
        return this.f4000b;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void r(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 2) {
            int iD = this.f3999a.D();
            Y(iD);
            int iE = this.f3999a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f3999a.r()));
            } while (this.f3999a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw v.e();
        }
        do {
            list.add(Integer.valueOf(this.f3999a.r()));
            if (this.f3999a.f()) {
                return;
            } else {
                iC = this.f3999a.C();
            }
        } while (iC == this.f4000b);
        this.f4002d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public double readDouble() throws java.io.IOException {
        X(1);
        return this.f3999a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public float readFloat() throws java.io.IOException {
        X(5);
        return this.f3999a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int s() throws java.io.IOException {
        X(0);
        return this.f3999a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public long t() throws java.io.IOException {
        X(0);
        return this.f3999a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void u(List list) throws java.io.IOException {
        int iC;
        int iB = l1.b(this.f4000b);
        if (iB == 0) {
            do {
                list.add(Boolean.valueOf(this.f3999a.n()));
                if (this.f3999a.f()) {
                    return;
                } else {
                    iC = this.f3999a.C();
                }
            } while (iC == this.f4000b);
            this.f4002d = iC;
            return;
        }
        if (iB != 2) {
            throw v.e();
        }
        int iE = this.f3999a.e() + this.f3999a.D();
        do {
            list.add(Boolean.valueOf(this.f3999a.n()));
        } while (this.f3999a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public String v() throws java.io.IOException {
        X(2);
        return this.f3999a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public int w() throws java.io.IOException {
        int i10 = this.f4002d;
        if (i10 != 0) {
            this.f4000b = i10;
            this.f4002d = 0;
        } else {
            this.f4000b = this.f3999a.C();
        }
        int i11 = this.f4000b;
        return (i11 == 0 || i11 == this.f4001c) ? IntCompanionObject.MAX_VALUE : l1.a(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void x(List list) throws java.io.IOException {
        V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public void y(List list) throws java.io.IOException {
        V(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.y0
    public f z() throws java.io.IOException {
        X(2);
        return this.f3999a.o();
    }
}
