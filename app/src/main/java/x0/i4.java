package x0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j4 f22639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f22640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f22642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap f22644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22647i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i1 f22649k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22650l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22651m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22652n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22653o;

    public i4(j4 j4Var) {
        this.f22639a = j4Var;
        this.f22640b = j4Var.v();
        int iW = j4Var.w();
        this.f22641c = iW;
        this.f22642d = j4Var.x();
        this.f22643e = j4Var.y();
        this.f22647i = iW;
        this.f22648j = -1;
        this.f22649k = new i1();
    }

    private final Object N(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return (iArr[i11 + 1] & 1073741824) != 0 ? this.f22642d[iArr[i11 + 4]] : o.f22761a.a();
    }

    private final Object P(int[] iArr, int i10) {
        if ((iArr[(i10 * 5) + 1] & 536870912) != 0) {
            return this.f22642d[l4.r(iArr, i10)];
        }
        return null;
    }

    private final Object b(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 268435456) != 0 ? this.f22642d[l4.m(iArr, i10)] : o.f22761a.a();
    }

    public final Object A(int i10) {
        return b(this.f22640b, i10);
    }

    public final Object B(int i10) {
        return C(this.f22646h, i10);
    }

    public final Object C(int i10, int i11) {
        int iT = l4.t(this.f22640b, i10);
        int i12 = i10 + 1;
        int i13 = iT + i11;
        return i13 < (i12 < this.f22641c ? this.f22640b[(i12 * 5) + 4] : this.f22643e) ? this.f22642d[i13] : o.f22761a.a();
    }

    public final int D(int i10) {
        return this.f22640b[i10 * 5];
    }

    public final Object E(int i10) {
        return P(this.f22640b, i10);
    }

    public final int F(int i10) {
        return l4.o(this.f22640b, i10);
    }

    public final boolean G(int i10) {
        return (this.f22640b[(i10 * 5) + 1] & 134217728) != 0;
    }

    public final boolean H(int i10) {
        return (this.f22640b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean I() {
        return t() || this.f22646h == this.f22647i;
    }

    public final boolean J() {
        return (this.f22640b[(this.f22646h * 5) + 1] & 1073741824) != 0;
    }

    public final boolean K(int i10) {
        return (this.f22640b[(i10 * 5) + 1] & 1073741824) != 0;
    }

    public final Object L() {
        int i10;
        if (this.f22650l > 0 || (i10 = this.f22651m) >= this.f22652n) {
            this.f22653o = false;
            return o.f22761a.a();
        }
        this.f22653o = true;
        Object[] objArr = this.f22642d;
        this.f22651m = i10 + 1;
        return objArr[i10];
    }

    public final Object M(int i10) {
        int[] iArr = this.f22640b;
        if ((iArr[(i10 * 5) + 1] & 1073741824) != 0) {
            return N(iArr, i10);
        }
        return null;
    }

    public final int O(int i10) {
        return this.f22640b[(i10 * 5) + 1] & 67108863;
    }

    public final int Q(int i10) {
        return this.f22640b[(i10 * 5) + 2];
    }

    public final void R(int i10) {
        if (!(this.f22650l == 0)) {
            y.t("Cannot reposition while in an empty region");
        }
        this.f22646h = i10;
        int i11 = this.f22641c;
        int i12 = i10 < i11 ? this.f22640b[(i10 * 5) + 2] : -1;
        if (i12 != this.f22648j) {
            this.f22648j = i12;
            if (i12 < 0) {
                this.f22647i = i11;
            } else {
                this.f22647i = i12 + l4.o(this.f22640b, i12);
            }
            this.f22651m = 0;
            this.f22652n = 0;
        }
    }

    public final void S(int i10) {
        int iO = l4.o(this.f22640b, i10) + i10;
        int i11 = this.f22646h;
        if (!(i11 >= i10 && i11 <= iO)) {
            y.t("Index " + i10 + " is not a parent of " + i11);
        }
        this.f22648j = i10;
        this.f22647i = iO;
        this.f22651m = 0;
        this.f22652n = 0;
    }

    public final int T() {
        if (!(this.f22650l == 0)) {
            y.t("Cannot skip while in an empty region");
        }
        int[] iArr = this.f22640b;
        int i10 = this.f22646h;
        int i11 = (iArr[(i10 * 5) + 1] & 1073741824) == 0 ? iArr[(i10 * 5) + 1] & 67108863 : 1;
        this.f22646h = i10 + l4.o(iArr, i10);
        return i11;
    }

    public final void U() {
        if (!(this.f22650l == 0)) {
            y.t("Cannot skip the enclosing group while in an empty region");
        }
        this.f22646h = this.f22647i;
        this.f22651m = 0;
        this.f22652n = 0;
    }

    public final int V(int i10) {
        int iT = l4.t(this.f22640b, i10);
        int i11 = i10 + 1;
        return (i11 < this.f22641c ? this.f22640b[(i11 * 5) + 4] : this.f22643e) - iT;
    }

    public final void W() {
        if (this.f22650l <= 0) {
            int i10 = this.f22648j;
            int i11 = this.f22646h;
            if (!(this.f22640b[(i11 * 5) + 2] == i10)) {
                a3.a("Invalid slot table detected");
            }
            HashMap map = this.f22644f;
            if (map != null) {
            }
            i1 i1Var = this.f22649k;
            int i12 = this.f22651m;
            int i13 = this.f22652n;
            if (i12 == 0 && i13 == 0) {
                i1Var.h(-1);
            } else {
                i1Var.h(i12);
            }
            this.f22648j = i11;
            this.f22647i = l4.o(this.f22640b, i11) + i11;
            int i14 = i11 + 1;
            this.f22646h = i14;
            this.f22651m = l4.t(this.f22640b, i11);
            this.f22652n = i11 >= this.f22641c - 1 ? this.f22643e : this.f22640b[(i14 * 5) + 4];
        }
    }

    public final void X() {
        if (this.f22650l <= 0) {
            if (!((this.f22640b[(this.f22646h * 5) + 1] & 1073741824) != 0)) {
                a3.a("Expected a node group");
            }
            W();
        }
    }

    public final b a(int i10) {
        ArrayList arrayListT = this.f22639a.t();
        int iS = l4.s(arrayListT, i10, this.f22641c);
        if (iS >= 0) {
            return (b) arrayListT.get(iS);
        }
        b bVar = new b(i10);
        arrayListT.add(-(iS + 1), bVar);
        return bVar;
    }

    public final void c() {
        this.f22650l++;
    }

    public final void d() {
        this.f22645g = true;
        this.f22639a.j(this, this.f22644f);
        this.f22642d = new Object[0];
    }

    public final boolean e(int i10) {
        return (this.f22640b[(i10 * 5) + 1] & 67108864) != 0;
    }

    public final void f() {
        if (!(this.f22650l > 0)) {
            a3.a("Unbalanced begin/end empty");
        }
        this.f22650l--;
    }

    public final void g() {
        if (this.f22650l == 0) {
            if (!(this.f22646h == this.f22647i)) {
                y.t("endGroup() not called at the end of a group");
            }
            int[] iArr = this.f22640b;
            int i10 = iArr[(this.f22648j * 5) + 2];
            this.f22648j = i10;
            this.f22647i = i10 < 0 ? this.f22641c : l4.o(iArr, i10) + i10;
            int iG = this.f22649k.g();
            if (iG < 0) {
                this.f22651m = 0;
                this.f22652n = 0;
            } else {
                this.f22651m = iG;
                this.f22652n = i10 >= this.f22641c - 1 ? this.f22643e : this.f22640b[((i10 + 1) * 5) + 4];
            }
        }
    }

    public final List h() {
        ArrayList arrayList = new ArrayList();
        if (this.f22650l <= 0) {
            int iO = this.f22646h;
            int i10 = 0;
            while (iO < this.f22647i) {
                int[] iArr = this.f22640b;
                int i11 = iO * 5;
                int i12 = iArr[i11];
                Object objP = P(iArr, iO);
                int i13 = 1;
                int i14 = this.f22640b[i11 + 1];
                if ((1073741824 & i14) == 0) {
                    i13 = i14 & 67108863;
                }
                arrayList.add(new n1(i12, objP, iO, i13, i10));
                iO += l4.o(this.f22640b, iO);
                i10++;
            }
        }
        return arrayList;
    }

    public final boolean i() {
        return this.f22645g;
    }

    public final int j() {
        return this.f22647i;
    }

    public final int k() {
        return this.f22646h;
    }

    public final Object l() {
        int i10 = this.f22646h;
        if (i10 < this.f22647i) {
            return b(this.f22640b, i10);
        }
        return 0;
    }

    public final int m() {
        return this.f22647i;
    }

    public final int n() {
        int i10 = this.f22646h;
        if (i10 < this.f22647i) {
            return this.f22640b[i10 * 5];
        }
        return 0;
    }

    public final Object o() {
        int i10 = this.f22646h;
        if (i10 < this.f22647i) {
            return P(this.f22640b, i10);
        }
        return null;
    }

    public final int p() {
        return l4.o(this.f22640b, this.f22646h);
    }

    public final int q() {
        return this.f22651m - l4.t(this.f22640b, this.f22648j);
    }

    public final boolean r() {
        return this.f22653o;
    }

    public final boolean s() {
        int i10 = this.f22646h;
        return i10 < this.f22647i && (this.f22640b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean t() {
        return this.f22650l > 0;
    }

    public String toString() {
        return "SlotReader(current=" + this.f22646h + ", key=" + n() + ", parent=" + this.f22648j + ", end=" + this.f22647i + ')';
    }

    public final int u() {
        return this.f22648j;
    }

    public final int v() {
        int i10 = this.f22648j;
        if (i10 >= 0) {
            return this.f22640b[(i10 * 5) + 1] & 67108863;
        }
        return 0;
    }

    public final int w() {
        return this.f22652n - this.f22651m;
    }

    public final int x() {
        return this.f22641c;
    }

    public final int y() {
        return this.f22651m - l4.t(this.f22640b, this.f22648j);
    }

    public final j4 z() {
        return this.f22639a;
    }
}
