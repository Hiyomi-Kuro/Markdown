package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.y.b {
    int A;
    int B;
    private boolean C;
    d D;
    final a E;
    private final b F;
    private int G;
    private int[] H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f5137s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f5138t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f5139u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5140v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5141w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f5142x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5143y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f5144z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f5145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f5148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5149e;

        a() {
            e();
        }

        void a() {
            this.f5147c = this.f5148d ? this.f5145a.i() : this.f5145a.m();
        }

        public void b(View view, int i10) {
            if (this.f5148d) {
                this.f5147c = this.f5145a.d(view) + this.f5145a.o();
            } else {
                this.f5147c = this.f5145a.g(view);
            }
            this.f5146b = i10;
        }

        public void c(View view, int i10) {
            int iO = this.f5145a.o();
            if (iO >= 0) {
                b(view, i10);
                return;
            }
            this.f5146b = i10;
            if (this.f5148d) {
                int i11 = (this.f5145a.i() - iO) - this.f5145a.d(view);
                this.f5147c = this.f5145a.i() - i11;
                if (i11 > 0) {
                    int iE = this.f5147c - this.f5145a.e(view);
                    int iM = this.f5145a.m();
                    int iMin = iE - (iM + Math.min(this.f5145a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f5147c += Math.min(i11, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f5145a.g(view);
            int iM2 = iG - this.f5145a.m();
            this.f5147c = iG;
            if (iM2 > 0) {
                int i12 = (this.f5145a.i() - Math.min(0, (this.f5145a.i() - iO) - this.f5145a.d(view))) - (iG + this.f5145a.e(view));
                if (i12 < 0) {
                    this.f5147c -= Math.min(iM2, -i12);
                }
            }
        }

        boolean d(View view, RecyclerView.z zVar) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return !pVar.c() && pVar.a() >= 0 && pVar.a() < zVar.b();
        }

        void e() {
            this.f5146b = -1;
            this.f5147c = IntCompanionObject.MIN_VALUE;
            this.f5148d = false;
            this.f5149e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f5146b + ", mCoordinate=" + this.f5147c + ", mLayoutFromEnd=" + this.f5148d + ", mValid=" + this.f5149e + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5153d;

        protected b() {
        }

        void a() {
            this.f5150a = 0;
            this.f5151b = false;
            this.f5152c = false;
            this.f5153d = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5156c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5157d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5158e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f5159f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f5160g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f5164k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f5166m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f5154a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f5161h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f5162i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f5163j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f5165l = null;

        c() {
        }

        private View e() {
            int size = this.f5165l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = ((RecyclerView.c0) this.f5165l.get(i10)).f5217a;
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                if (!pVar.c() && this.f5157d == pVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.f5157d = -1;
            } else {
                this.f5157d = ((RecyclerView.p) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.z zVar) {
            int i10 = this.f5157d;
            return i10 >= 0 && i10 < zVar.b();
        }

        View d(RecyclerView.u uVar) {
            if (this.f5165l != null) {
                return e();
            }
            View viewO = uVar.o(this.f5157d);
            this.f5157d += this.f5158e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f5165l.size();
            View view2 = null;
            int i10 = IntCompanionObject.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = ((RecyclerView.c0) this.f5165l.get(i11)).f5217a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (iA = (pVar.a() - this.f5157d) * this.f5158e) >= 0 && iA < i10) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iA;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f5167p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f5168q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f5169r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        boolean a() {
            return this.f5167p >= 0;
        }

        void b() {
            this.f5167p = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f5167p);
            parcel.writeInt(this.f5168q);
            parcel.writeInt(this.f5169r ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f5167p = parcel.readInt();
            this.f5168q = parcel.readInt();
            this.f5169r = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f5167p = dVar.f5167p;
            this.f5168q = dVar.f5168q;
            this.f5169r = dVar.f5169r;
        }
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.f5137s = 1;
        this.f5141w = false;
        this.f5142x = false;
        this.f5143y = false;
        this.f5144z = true;
        this.A = -1;
        this.B = IntCompanionObject.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        F2(i10);
        G2(z10);
    }

    private void A2(RecyclerView.u uVar, int i10, int i11) {
        int iK = K();
        if (i10 < 0) {
            return;
        }
        int iH = (this.f5139u.h() - i10) + i11;
        if (this.f5142x) {
            for (int i12 = 0; i12 < iK; i12++) {
                View viewJ = J(i12);
                if (this.f5139u.g(viewJ) < iH || this.f5139u.q(viewJ) < iH) {
                    z2(uVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iK - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewJ2 = J(i14);
            if (this.f5139u.g(viewJ2) < iH || this.f5139u.q(viewJ2) < iH) {
                z2(uVar, i13, i14);
                return;
            }
        }
    }

    private void B2(RecyclerView.u uVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iK = K();
        if (!this.f5142x) {
            for (int i13 = 0; i13 < iK; i13++) {
                View viewJ = J(i13);
                if (this.f5139u.d(viewJ) > i12 || this.f5139u.p(viewJ) > i12) {
                    z2(uVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iK - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewJ2 = J(i15);
            if (this.f5139u.d(viewJ2) > i12 || this.f5139u.p(viewJ2) > i12) {
                z2(uVar, i14, i15);
                return;
            }
        }
    }

    private void D2() {
        if (this.f5137s == 1 || !t2()) {
            this.f5142x = this.f5141w;
        } else {
            this.f5142x = !this.f5141w;
        }
    }

    private boolean I2(RecyclerView.u uVar, RecyclerView.z zVar, a aVar) {
        if (K() == 0) {
            return false;
        }
        View viewW = W();
        if (viewW != null && aVar.d(viewW, zVar)) {
            aVar.c(viewW, k0(viewW));
            return true;
        }
        if (this.f5140v != this.f5143y) {
            return false;
        }
        View viewL2 = aVar.f5148d ? l2(uVar, zVar) : m2(uVar, zVar);
        if (viewL2 == null) {
            return false;
        }
        aVar.b(viewL2, k0(viewL2));
        if (!zVar.e() && O1() && (this.f5139u.g(viewL2) >= this.f5139u.i() || this.f5139u.d(viewL2) < this.f5139u.m())) {
            aVar.f5147c = aVar.f5148d ? this.f5139u.i() : this.f5139u.m();
        }
        return true;
    }

    private boolean J2(RecyclerView.z zVar, a aVar) {
        int i10;
        if (!zVar.e() && (i10 = this.A) != -1) {
            if (i10 >= 0 && i10 < zVar.b()) {
                aVar.f5146b = this.A;
                d dVar = this.D;
                if (dVar != null && dVar.a()) {
                    boolean z10 = this.D.f5169r;
                    aVar.f5148d = z10;
                    if (z10) {
                        aVar.f5147c = this.f5139u.i() - this.D.f5168q;
                    } else {
                        aVar.f5147c = this.f5139u.m() + this.D.f5168q;
                    }
                    return true;
                }
                if (this.B != Integer.MIN_VALUE) {
                    boolean z11 = this.f5142x;
                    aVar.f5148d = z11;
                    if (z11) {
                        aVar.f5147c = this.f5139u.i() - this.B;
                    } else {
                        aVar.f5147c = this.f5139u.m() + this.B;
                    }
                    return true;
                }
                View viewD = D(this.A);
                if (viewD == null) {
                    if (K() > 0) {
                        aVar.f5148d = (this.A < k0(J(0))) == this.f5142x;
                    }
                    aVar.a();
                } else {
                    if (this.f5139u.e(viewD) > this.f5139u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f5139u.g(viewD) - this.f5139u.m() < 0) {
                        aVar.f5147c = this.f5139u.m();
                        aVar.f5148d = false;
                        return true;
                    }
                    if (this.f5139u.i() - this.f5139u.d(viewD) < 0) {
                        aVar.f5147c = this.f5139u.i();
                        aVar.f5148d = true;
                        return true;
                    }
                    aVar.f5147c = aVar.f5148d ? this.f5139u.d(viewD) + this.f5139u.o() : this.f5139u.g(viewD);
                }
                return true;
            }
            this.A = -1;
            this.B = IntCompanionObject.MIN_VALUE;
        }
        return false;
    }

    private void K2(RecyclerView.u uVar, RecyclerView.z zVar, a aVar) {
        if (J2(zVar, aVar) || I2(uVar, zVar, aVar)) {
            return;
        }
        aVar.a();
        aVar.f5146b = this.f5143y ? zVar.b() - 1 : 0;
    }

    private void L2(int i10, int i11, boolean z10, RecyclerView.z zVar) {
        int iM;
        this.f5138t.f5166m = C2();
        this.f5138t.f5159f = i10;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        P1(zVar, iArr);
        int iMax = Math.max(0, this.H[0]);
        int iMax2 = Math.max(0, this.H[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f5138t;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f5161h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f5162i = iMax;
        if (z11) {
            cVar.f5161h = i12 + this.f5139u.j();
            View viewP2 = p2();
            c cVar2 = this.f5138t;
            cVar2.f5158e = this.f5142x ? -1 : 1;
            int iK0 = k0(viewP2);
            c cVar3 = this.f5138t;
            cVar2.f5157d = iK0 + cVar3.f5158e;
            cVar3.f5155b = this.f5139u.d(viewP2);
            iM = this.f5139u.d(viewP2) - this.f5139u.i();
        } else {
            View viewQ2 = q2();
            this.f5138t.f5161h += this.f5139u.m();
            c cVar4 = this.f5138t;
            cVar4.f5158e = this.f5142x ? 1 : -1;
            int iK1 = k0(viewQ2);
            c cVar5 = this.f5138t;
            cVar4.f5157d = iK1 + cVar5.f5158e;
            cVar5.f5155b = this.f5139u.g(viewQ2);
            iM = (-this.f5139u.g(viewQ2)) + this.f5139u.m();
        }
        c cVar6 = this.f5138t;
        cVar6.f5156c = i11;
        if (z10) {
            cVar6.f5156c = i11 - iM;
        }
        cVar6.f5160g = iM;
    }

    private void M2(int i10, int i11) {
        this.f5138t.f5156c = this.f5139u.i() - i11;
        c cVar = this.f5138t;
        cVar.f5158e = this.f5142x ? -1 : 1;
        cVar.f5157d = i10;
        cVar.f5159f = 1;
        cVar.f5155b = i11;
        cVar.f5160g = IntCompanionObject.MIN_VALUE;
    }

    private void N2(a aVar) {
        M2(aVar.f5146b, aVar.f5147c);
    }

    private void O2(int i10, int i11) {
        this.f5138t.f5156c = i11 - this.f5139u.m();
        c cVar = this.f5138t;
        cVar.f5157d = i10;
        cVar.f5158e = this.f5142x ? 1 : -1;
        cVar.f5159f = -1;
        cVar.f5155b = i11;
        cVar.f5160g = IntCompanionObject.MIN_VALUE;
    }

    private void P2(a aVar) {
        O2(aVar.f5146b, aVar.f5147c);
    }

    private int R1(RecyclerView.z zVar) {
        if (K() == 0) {
            return 0;
        }
        W1();
        return m.a(zVar, this.f5139u, b2(!this.f5144z, true), a2(!this.f5144z, true), this, this.f5144z);
    }

    private int S1(RecyclerView.z zVar) {
        if (K() == 0) {
            return 0;
        }
        W1();
        return m.b(zVar, this.f5139u, b2(!this.f5144z, true), a2(!this.f5144z, true), this, this.f5144z, this.f5142x);
    }

    private int T1(RecyclerView.z zVar) {
        if (K() == 0) {
            return 0;
        }
        W1();
        return m.c(zVar, this.f5139u, b2(!this.f5144z, true), a2(!this.f5144z, true), this, this.f5144z);
    }

    private View Y1() {
        return g2(0, K());
    }

    private View Z1(RecyclerView.u uVar, RecyclerView.z zVar) {
        return k2(uVar, zVar, 0, K(), zVar.b());
    }

    private View d2() {
        return g2(K() - 1, -1);
    }

    private View e2(RecyclerView.u uVar, RecyclerView.z zVar) {
        return k2(uVar, zVar, K() - 1, -1, zVar.b());
    }

    private View i2() {
        return this.f5142x ? Y1() : d2();
    }

    private View j2() {
        return this.f5142x ? d2() : Y1();
    }

    private View l2(RecyclerView.u uVar, RecyclerView.z zVar) {
        return this.f5142x ? Z1(uVar, zVar) : e2(uVar, zVar);
    }

    private View m2(RecyclerView.u uVar, RecyclerView.z zVar) {
        return this.f5142x ? e2(uVar, zVar) : Z1(uVar, zVar);
    }

    private int n2(int i10, RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int i11;
        int i12 = this.f5139u.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -E2(-i12, uVar, zVar);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.f5139u.i() - i14) <= 0) {
            return i13;
        }
        this.f5139u.r(i11);
        return i11 + i13;
    }

    private int o2(int i10, RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iM;
        int iM2 = i10 - this.f5139u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i11 = -E2(iM2, uVar, zVar);
        int i12 = i10 + i11;
        if (!z10 || (iM = i12 - this.f5139u.m()) <= 0) {
            return i11;
        }
        this.f5139u.r(-iM);
        return i11 - iM;
    }

    private View p2() {
        return J(this.f5142x ? 0 : K() - 1);
    }

    private View q2() {
        return J(this.f5142x ? K() - 1 : 0);
    }

    private void w2(RecyclerView.u uVar, RecyclerView.z zVar, int i10, int i11) {
        if (!zVar.g() || K() == 0 || zVar.e() || !O1()) {
            return;
        }
        List listK = uVar.k();
        int size = listK.size();
        int iK0 = k0(J(0));
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.c0 c0Var = (RecyclerView.c0) listK.get(i12);
            if (!c0Var.v()) {
                if ((c0Var.m() < iK0) != this.f5142x) {
                    iE += this.f5139u.e(c0Var.f5217a);
                } else {
                    iE2 += this.f5139u.e(c0Var.f5217a);
                }
            }
        }
        this.f5138t.f5165l = listK;
        if (iE > 0) {
            O2(k0(q2()), i10);
            c cVar = this.f5138t;
            cVar.f5161h = iE;
            cVar.f5156c = 0;
            cVar.a();
            X1(uVar, this.f5138t, zVar, false);
        }
        if (iE2 > 0) {
            M2(k0(p2()), i11);
            c cVar2 = this.f5138t;
            cVar2.f5161h = iE2;
            cVar2.f5156c = 0;
            cVar2.a();
            X1(uVar, this.f5138t, zVar, false);
        }
        this.f5138t.f5165l = null;
    }

    private void y2(RecyclerView.u uVar, c cVar) {
        if (!cVar.f5154a || cVar.f5166m) {
            return;
        }
        int i10 = cVar.f5160g;
        int i11 = cVar.f5162i;
        if (cVar.f5159f == -1) {
            A2(uVar, i10, i11);
        } else {
            B2(uVar, i10, i11);
        }
    }

    private void z2(RecyclerView.u uVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                q1(i10, uVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                q1(i12, uVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void A1(int i10) {
        this.A = i10;
        this.B = IntCompanionObject.MIN_VALUE;
        d dVar = this.D;
        if (dVar != null) {
            dVar.b();
        }
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int B1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f5137s == 0) {
            return 0;
        }
        return E2(i10, uVar, zVar);
    }

    boolean C2() {
        return this.f5139u.k() == 0 && this.f5139u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View D(int i10) {
        int iK = K();
        if (iK == 0) {
            return null;
        }
        int iK0 = i10 - k0(J(0));
        if (iK0 >= 0 && iK0 < iK) {
            View viewJ = J(iK0);
            if (k0(viewJ) == i10) {
                return viewJ;
            }
        }
        return super.D(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return new RecyclerView.p(-2, -2);
    }

    int E2(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (K() == 0 || i10 == 0) {
            return 0;
        }
        W1();
        this.f5138t.f5154a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        L2(i11, iAbs, true, zVar);
        c cVar = this.f5138t;
        int iX1 = cVar.f5160g + X1(uVar, cVar, zVar, false);
        if (iX1 < 0) {
            return 0;
        }
        if (iAbs > iX1) {
            i10 = i11 * iX1;
        }
        this.f5139u.r(-i10);
        this.f5138t.f5164k = i10;
        return i10;
    }

    public void F2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        h(null);
        if (i10 != this.f5137s || this.f5139u == null) {
            i iVarB = i.b(this, i10);
            this.f5139u = iVarB;
            this.E.f5145a = iVarB;
            this.f5137s = i10;
            w1();
        }
    }

    public void G2(boolean z10) {
        h(null);
        if (z10 == this.f5141w) {
            return;
        }
        this.f5141w = z10;
        w1();
    }

    public void H2(boolean z10) {
        h(null);
        if (this.f5143y == z10) {
            return;
        }
        this.f5143y = z10;
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    boolean J1() {
        return (Y() == 1073741824 || s0() == 1073741824 || !t0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L0(RecyclerView recyclerView, RecyclerView.u uVar) {
        super.L0(recyclerView, uVar);
        if (this.C) {
            n1(uVar);
            uVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L1(RecyclerView recyclerView, RecyclerView.z zVar, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        M1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View M0(View view, int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        int iU1;
        D2();
        if (K() == 0 || (iU1 = U1(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        W1();
        L2(iU1, (int) (this.f5139u.n() * 0.33333334f), false, zVar);
        c cVar = this.f5138t;
        cVar.f5160g = IntCompanionObject.MIN_VALUE;
        cVar.f5154a = false;
        X1(uVar, cVar, zVar, true);
        View viewJ2 = iU1 == -1 ? j2() : i2();
        View viewQ2 = iU1 == -1 ? q2() : p2();
        if (!viewQ2.hasFocusable()) {
            return viewJ2;
        }
        if (viewJ2 == null) {
            return null;
        }
        return viewQ2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void N0(AccessibilityEvent accessibilityEvent) {
        super.N0(accessibilityEvent);
        if (K() > 0) {
            accessibilityEvent.setFromIndex(c2());
            accessibilityEvent.setToIndex(f2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean O1() {
        return this.D == null && this.f5140v == this.f5143y;
    }

    protected void P1(RecyclerView.z zVar, int[] iArr) {
        int i10;
        int iR2 = r2(zVar);
        if (this.f5138t.f5159f == -1) {
            i10 = 0;
        } else {
            i10 = iR2;
            iR2 = 0;
        }
        iArr[0] = iR2;
        iArr[1] = i10;
    }

    void Q1(RecyclerView.z zVar, c cVar, RecyclerView.o.c cVar2) {
        int i10 = cVar.f5157d;
        if (i10 < 0 || i10 >= zVar.b()) {
            return;
        }
        cVar2.a(i10, Math.max(0, cVar.f5160g));
    }

    int U1(int i10) {
        if (i10 == 1) {
            return (this.f5137s != 1 && t2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f5137s != 1 && t2()) ? -1 : 1;
        }
        if (i10 == 17) {
            if (this.f5137s == 0) {
                return -1;
            }
            return IntCompanionObject.MIN_VALUE;
        }
        if (i10 == 33) {
            if (this.f5137s == 1) {
                return -1;
            }
            return IntCompanionObject.MIN_VALUE;
        }
        if (i10 == 66) {
            if (this.f5137s == 0) {
                return 1;
            }
            return IntCompanionObject.MIN_VALUE;
        }
        if (i10 == 130 && this.f5137s == 1) {
            return 1;
        }
        return IntCompanionObject.MIN_VALUE;
    }

    c V1() {
        return new c();
    }

    void W1() {
        if (this.f5138t == null) {
            this.f5138t = V1();
        }
    }

    int X1(RecyclerView.u uVar, c cVar, RecyclerView.z zVar, boolean z10) {
        int i10 = cVar.f5156c;
        int i11 = cVar.f5160g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f5160g = i11 + i10;
            }
            y2(uVar, cVar);
        }
        int i12 = cVar.f5156c + cVar.f5161h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.f5166m && i12 <= 0) || !cVar.c(zVar)) {
                break;
            }
            bVar.a();
            v2(uVar, zVar, cVar, bVar);
            if (!bVar.f5151b) {
                cVar.f5155b += bVar.f5150a * cVar.f5159f;
                if (!bVar.f5152c || cVar.f5165l != null || !zVar.e()) {
                    int i13 = cVar.f5156c;
                    int i14 = bVar.f5150a;
                    cVar.f5156c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f5160g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f5150a;
                    cVar.f5160g = i16;
                    int i17 = cVar.f5156c;
                    if (i17 < 0) {
                        cVar.f5160g = i16 + i17;
                    }
                    y2(uVar, cVar);
                }
                if (z10 && bVar.f5153d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f5156c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView.u uVar, RecyclerView.z zVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iN2;
        int i14;
        View viewD;
        int iG;
        int i15;
        int i16 = -1;
        if (!(this.D == null && this.A == -1) && zVar.b() == 0) {
            n1(uVar);
            return;
        }
        d dVar = this.D;
        if (dVar != null && dVar.a()) {
            this.A = this.D.f5167p;
        }
        W1();
        this.f5138t.f5154a = false;
        D2();
        View viewW = W();
        a aVar = this.E;
        if (!aVar.f5149e || this.A != -1 || this.D != null) {
            aVar.e();
            a aVar2 = this.E;
            aVar2.f5148d = this.f5142x ^ this.f5143y;
            K2(uVar, zVar, aVar2);
            this.E.f5149e = true;
        } else if (viewW != null && (this.f5139u.g(viewW) >= this.f5139u.i() || this.f5139u.d(viewW) <= this.f5139u.m())) {
            this.E.c(viewW, k0(viewW));
        }
        c cVar = this.f5138t;
        cVar.f5159f = cVar.f5164k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        P1(zVar, iArr);
        int iMax = Math.max(0, this.H[0]) + this.f5139u.m();
        int iMax2 = Math.max(0, this.H[1]) + this.f5139u.j();
        if (zVar.e() && (i14 = this.A) != -1 && this.B != Integer.MIN_VALUE && (viewD = D(i14)) != null) {
            if (this.f5142x) {
                i15 = this.f5139u.i() - this.f5139u.d(viewD);
                iG = this.B;
            } else {
                iG = this.f5139u.g(viewD) - this.f5139u.m();
                i15 = this.B;
            }
            int i17 = i15 - iG;
            if (i17 > 0) {
                iMax += i17;
            } else {
                iMax2 -= i17;
            }
        }
        a aVar3 = this.E;
        if (!aVar3.f5148d ? !this.f5142x : this.f5142x) {
            i16 = 1;
        }
        x2(uVar, zVar, aVar3, i16);
        x(uVar);
        this.f5138t.f5166m = C2();
        this.f5138t.f5163j = zVar.e();
        this.f5138t.f5162i = 0;
        a aVar4 = this.E;
        if (aVar4.f5148d) {
            P2(aVar4);
            c cVar2 = this.f5138t;
            cVar2.f5161h = iMax;
            X1(uVar, cVar2, zVar, false);
            c cVar3 = this.f5138t;
            i11 = cVar3.f5155b;
            int i18 = cVar3.f5157d;
            int i19 = cVar3.f5156c;
            if (i19 > 0) {
                iMax2 += i19;
            }
            N2(this.E);
            c cVar4 = this.f5138t;
            cVar4.f5161h = iMax2;
            cVar4.f5157d += cVar4.f5158e;
            X1(uVar, cVar4, zVar, false);
            c cVar5 = this.f5138t;
            i10 = cVar5.f5155b;
            int i20 = cVar5.f5156c;
            if (i20 > 0) {
                O2(i18, i11);
                c cVar6 = this.f5138t;
                cVar6.f5161h = i20;
                X1(uVar, cVar6, zVar, false);
                i11 = this.f5138t.f5155b;
            }
        } else {
            N2(aVar4);
            c cVar7 = this.f5138t;
            cVar7.f5161h = iMax2;
            X1(uVar, cVar7, zVar, false);
            c cVar8 = this.f5138t;
            i10 = cVar8.f5155b;
            int i21 = cVar8.f5157d;
            int i22 = cVar8.f5156c;
            if (i22 > 0) {
                iMax += i22;
            }
            P2(this.E);
            c cVar9 = this.f5138t;
            cVar9.f5161h = iMax;
            cVar9.f5157d += cVar9.f5158e;
            X1(uVar, cVar9, zVar, false);
            c cVar10 = this.f5138t;
            i11 = cVar10.f5155b;
            int i23 = cVar10.f5156c;
            if (i23 > 0) {
                M2(i21, i10);
                c cVar11 = this.f5138t;
                cVar11.f5161h = i23;
                X1(uVar, cVar11, zVar, false);
                i10 = this.f5138t.f5155b;
            }
        }
        if (K() > 0) {
            if (this.f5142x ^ this.f5143y) {
                int iN3 = n2(i10, uVar, zVar, true);
                i12 = i11 + iN3;
                i13 = i10 + iN3;
                iN2 = o2(i12, uVar, zVar, false);
            } else {
                int iO2 = o2(i11, uVar, zVar, true);
                i12 = i11 + iO2;
                i13 = i10 + iO2;
                iN2 = n2(i13, uVar, zVar, false);
            }
            i11 = i12 + iN2;
            i10 = i13 + iN2;
        }
        w2(uVar, zVar, i11, i10);
        if (zVar.e()) {
            this.E.e();
        } else {
            this.f5139u.s();
        }
        this.f5140v = this.f5143y;
    }

    View a2(boolean z10, boolean z11) {
        return this.f5142x ? h2(0, K(), z10, z11) : h2(K() - 1, -1, z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public PointF b(int i10) {
        if (K() == 0) {
            return null;
        }
        int i11 = (i10 < k0(J(0))) != this.f5142x ? -1 : 1;
        return this.f5137s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.z zVar) {
        super.b1(zVar);
        this.D = null;
        this.A = -1;
        this.B = IntCompanionObject.MIN_VALUE;
        this.E.e();
    }

    View b2(boolean z10, boolean z11) {
        return this.f5142x ? h2(K() - 1, -1, z10, z11) : h2(0, K(), z10, z11);
    }

    public int c2() {
        View viewH2 = h2(0, K(), false, true);
        if (viewH2 == null) {
            return -1;
        }
        return k0(viewH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.D = (d) parcelable;
            w1();
        }
    }

    public int f2() {
        View viewH2 = h2(K() - 1, -1, false, true);
        if (viewH2 == null) {
            return -1;
        }
        return k0(viewH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable g1() {
        if (this.D != null) {
            return new d(this.D);
        }
        d dVar = new d();
        if (K() <= 0) {
            dVar.b();
            return dVar;
        }
        W1();
        boolean z10 = this.f5140v ^ this.f5142x;
        dVar.f5169r = z10;
        if (z10) {
            View viewP2 = p2();
            dVar.f5168q = this.f5139u.i() - this.f5139u.d(viewP2);
            dVar.f5167p = k0(viewP2);
            return dVar;
        }
        View viewQ2 = q2();
        dVar.f5167p = k0(viewQ2);
        dVar.f5168q = this.f5139u.g(viewQ2) - this.f5139u.m();
        return dVar;
    }

    View g2(int i10, int i11) {
        int i12;
        int i13;
        W1();
        if (i11 <= i10 && i11 >= i10) {
            return J(i10);
        }
        if (this.f5139u.g(J(i10)) < this.f5139u.m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f5137s == 0 ? this.f5255e.a(i10, i11, i12, i13) : this.f5256f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h(String str) {
        if (this.D == null) {
            super.h(str);
        }
    }

    View h2(int i10, int i11, boolean z10, boolean z11) {
        W1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f5137s == 0 ? this.f5255e.a(i10, i11, i12, i13) : this.f5256f.a(i10, i11, i12, i13);
    }

    View k2(RecyclerView.u uVar, RecyclerView.z zVar, int i10, int i11, int i12) {
        W1();
        int iM = this.f5139u.m();
        int i13 = this.f5139u.i();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View viewJ = J(i10);
            int iK0 = k0(viewJ);
            if (iK0 >= 0 && iK0 < i12) {
                if (((RecyclerView.p) viewJ.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewJ;
                    }
                } else {
                    if (this.f5139u.g(viewJ) < i13 && this.f5139u.d(viewJ) >= iM) {
                        return viewJ;
                    }
                    if (view == null) {
                        view = viewJ;
                    }
                }
            }
            i10 += i14;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return this.f5137s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m() {
        return this.f5137s == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void p(int i10, int i11, RecyclerView.z zVar, RecyclerView.o.c cVar) {
        if (this.f5137s != 0) {
            i10 = i11;
        }
        if (K() == 0 || i10 == 0) {
            return;
        }
        W1();
        L2(i10 > 0 ? 1 : -1, Math.abs(i10), true, zVar);
        Q1(zVar, this.f5138t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void q(int i10, RecyclerView.o.c cVar) {
        boolean z10;
        int i11;
        d dVar = this.D;
        if (dVar == null || !dVar.a()) {
            D2();
            z10 = this.f5142x;
            i11 = this.A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            d dVar2 = this.D;
            z10 = dVar2.f5169r;
            i11 = dVar2.f5167p;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.z zVar) {
        return R1(zVar);
    }

    protected int r2(RecyclerView.z zVar) {
        if (zVar.d()) {
            return this.f5139u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.z zVar) {
        return S1(zVar);
    }

    public int s2() {
        return this.f5137s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.z zVar) {
        return T1(zVar);
    }

    protected boolean t2() {
        return a0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.z zVar) {
        return R1(zVar);
    }

    public boolean u2() {
        return this.f5144z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.z zVar) {
        return S1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean v0() {
        return true;
    }

    void v2(RecyclerView.u uVar, RecyclerView.z zVar, c cVar, b bVar) {
        int iF;
        int i10;
        int i11;
        int i12;
        int iG0;
        int iF2;
        int i13;
        int i14;
        View viewD = cVar.d(uVar);
        if (viewD == null) {
            bVar.f5151b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) viewD.getLayoutParams();
        if (cVar.f5165l == null) {
            if (this.f5142x == (cVar.f5159f == -1)) {
                e(viewD);
            } else {
                f(viewD, 0);
            }
        } else {
            if (this.f5142x == (cVar.f5159f == -1)) {
                c(viewD);
            } else {
                d(viewD, 0);
            }
        }
        D0(viewD, 0, 0);
        bVar.f5150a = this.f5139u.e(viewD);
        if (this.f5137s == 1) {
            if (t2()) {
                iF2 = r0() - h0();
                iG0 = iF2 - this.f5139u.f(viewD);
            } else {
                iG0 = g0();
                iF2 = this.f5139u.f(viewD) + iG0;
            }
            if (cVar.f5159f == -1) {
                i14 = cVar.f5155b;
                i13 = i14 - bVar.f5150a;
            } else {
                i13 = cVar.f5155b;
                i14 = bVar.f5150a + i13;
            }
            int i15 = iG0;
            i12 = i13;
            i11 = i15;
            iF = i14;
            i10 = iF2;
        } else {
            int iJ0 = j0();
            iF = this.f5139u.f(viewD) + iJ0;
            if (cVar.f5159f == -1) {
                int i16 = cVar.f5155b;
                i11 = i16 - bVar.f5150a;
                i10 = i16;
            } else {
                int i17 = cVar.f5155b;
                i10 = bVar.f5150a + i17;
                i11 = i17;
            }
            i12 = iJ0;
        }
        C0(viewD, i11, i12, i10, iF);
        if (pVar.c() || pVar.b()) {
            bVar.f5152c = true;
        }
        bVar.f5153d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.z zVar) {
        return T1(zVar);
    }

    void x2(RecyclerView.u uVar, RecyclerView.z zVar, a aVar, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (this.f5137s == 1) {
            return 0;
        }
        return E2(i10, uVar, zVar);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f5137s = 1;
        this.f5141w = false;
        this.f5142x = false;
        this.f5143y = false;
        this.f5144z = true;
        this.A = -1;
        this.B = IntCompanionObject.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.o.d dVarL0 = RecyclerView.o.l0(context, attributeSet, i10, i11);
        F2(dVarL0.f5271a);
        G2(dVarL0.f5273c);
        H2(dVarL0.f5274d);
    }
}
