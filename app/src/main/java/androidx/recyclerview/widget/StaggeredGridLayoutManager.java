package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import g4.k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.y.b {
    private BitSet B;
    private boolean G;
    private boolean H;
    private e I;
    private int J;
    private int[] O;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f5328t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f5329u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    i f5330v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5331w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f5332x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.recyclerview.widget.f f5333y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5327s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f5334z = false;
    boolean A = false;
    int C = -1;
    int D = IntCompanionObject.MIN_VALUE;
    d E = new d();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.V1();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f5339d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5340e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f5341f;

        b() {
            c();
        }

        void a() {
            this.f5337b = this.f5338c ? StaggeredGridLayoutManager.this.f5329u.i() : StaggeredGridLayoutManager.this.f5329u.m();
        }

        void b(int i10) {
            if (this.f5338c) {
                this.f5337b = StaggeredGridLayoutManager.this.f5329u.i() - i10;
            } else {
                this.f5337b = StaggeredGridLayoutManager.this.f5329u.m() + i10;
            }
        }

        void c() {
            this.f5336a = -1;
            this.f5337b = IntCompanionObject.MIN_VALUE;
            this.f5338c = false;
            this.f5339d = false;
            this.f5340e = false;
            int[] iArr = this.f5341f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f5341f;
            if (iArr == null || iArr.length < length) {
                this.f5341f = new int[StaggeredGridLayoutManager.this.f5328t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f5341f[i10] = fVarArr[i10].p(IntCompanionObject.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f5343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f5344f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int e() {
            f fVar = this.f5343e;
            if (fVar == null) {
                return -1;
            }
            return fVar.f5365e;
        }

        public boolean f() {
            return this.f5344f;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f5351p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f5352q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f5353r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int[] f5354s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f5355t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int[] f5356u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        List f5357v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f5358w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f5359x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f5360y;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        void a() {
            this.f5354s = null;
            this.f5353r = 0;
            this.f5351p = -1;
            this.f5352q = -1;
        }

        void b() {
            this.f5354s = null;
            this.f5353r = 0;
            this.f5355t = 0;
            this.f5356u = null;
            this.f5357v = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f5351p);
            parcel.writeInt(this.f5352q);
            parcel.writeInt(this.f5353r);
            if (this.f5353r > 0) {
                parcel.writeIntArray(this.f5354s);
            }
            parcel.writeInt(this.f5355t);
            if (this.f5355t > 0) {
                parcel.writeIntArray(this.f5356u);
            }
            parcel.writeInt(this.f5358w ? 1 : 0);
            parcel.writeInt(this.f5359x ? 1 : 0);
            parcel.writeInt(this.f5360y ? 1 : 0);
            parcel.writeList(this.f5357v);
        }

        e(Parcel parcel) {
            this.f5351p = parcel.readInt();
            this.f5352q = parcel.readInt();
            int i10 = parcel.readInt();
            this.f5353r = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f5354s = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f5355t = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f5356u = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f5358w = parcel.readInt() == 1;
            this.f5359x = parcel.readInt() == 1;
            this.f5360y = parcel.readInt() == 1;
            this.f5357v = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f5353r = eVar.f5353r;
            this.f5351p = eVar.f5351p;
            this.f5352q = eVar.f5352q;
            this.f5354s = eVar.f5354s;
            this.f5355t = eVar.f5355t;
            this.f5356u = eVar.f5356u;
            this.f5358w = eVar.f5358w;
            this.f5359x = eVar.f5359x;
            this.f5360y = eVar.f5360y;
            this.f5357v = eVar.f5357v;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList f5361a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5362b = IntCompanionObject.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5363c = IntCompanionObject.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5364d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f5365e;

        f(int i10) {
            this.f5365e = i10;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f5343e = this;
            this.f5361a.add(view);
            this.f5363c = IntCompanionObject.MIN_VALUE;
            if (this.f5361a.size() == 1) {
                this.f5362b = IntCompanionObject.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f5364d += StaggeredGridLayoutManager.this.f5329u.e(view);
            }
        }

        void b(boolean z10, int i10) {
            int iL = z10 ? l(IntCompanionObject.MIN_VALUE) : p(IntCompanionObject.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iL >= StaggeredGridLayoutManager.this.f5329u.i()) {
                if (z10 || iL <= StaggeredGridLayoutManager.this.f5329u.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iL += i10;
                    }
                    this.f5363c = iL;
                    this.f5362b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList arrayList = this.f5361a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f5363c = StaggeredGridLayoutManager.this.f5329u.d(view);
            if (cVarN.f5344f && (aVarF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && aVarF.f5348q == 1) {
                this.f5363c += aVarF.a(this.f5365e);
            }
        }

        void d() {
            d.a aVarF;
            View view = (View) this.f5361a.get(0);
            c cVarN = n(view);
            this.f5362b = StaggeredGridLayoutManager.this.f5329u.g(view);
            if (cVarN.f5344f && (aVarF = StaggeredGridLayoutManager.this.E.f(cVarN.a())) != null && aVarF.f5348q == -1) {
                this.f5362b -= aVarF.a(this.f5365e);
            }
        }

        void e() {
            this.f5361a.clear();
            q();
            this.f5364d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f5334z ? i(this.f5361a.size() - 1, -1, true) : i(0, this.f5361a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f5334z ? i(0, this.f5361a.size(), true) : i(this.f5361a.size() - 1, -1, true);
        }

        int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iM = StaggeredGridLayoutManager.this.f5329u.m();
            int i12 = StaggeredGridLayoutManager.this.f5329u.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = (View) this.f5361a.get(i10);
                int iG = StaggeredGridLayoutManager.this.f5329u.g(view);
                int iD = StaggeredGridLayoutManager.this.f5329u.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iG >= i12 : iG > i12;
                if (!z12 ? iD > iM : iD >= iM) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iG >= iM && iD <= i12) {
                            return StaggeredGridLayoutManager.this.k0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.k0(view);
                        }
                        if (iG < iM || iD > i12) {
                            return StaggeredGridLayoutManager.this.k0(view);
                        }
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f5364d;
        }

        int k() {
            int i10 = this.f5363c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f5363c;
        }

        int l(int i10) {
            int i11 = this.f5363c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f5361a.size() == 0) {
                return i10;
            }
            c();
            return this.f5363c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f5361a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f5361a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f5334z && staggeredGridLayoutManager.k0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f5334z && staggeredGridLayoutManager2.k0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f5361a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = (View) this.f5361a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f5334z && staggeredGridLayoutManager3.k0(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f5334z && staggeredGridLayoutManager4.k0(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f5362b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f5362b;
        }

        int p(int i10) {
            int i11 = this.f5362b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f5361a.size() == 0) {
                return i10;
            }
            d();
            return this.f5362b;
        }

        void q() {
            this.f5362b = IntCompanionObject.MIN_VALUE;
            this.f5363c = IntCompanionObject.MIN_VALUE;
        }

        void r(int i10) {
            int i11 = this.f5362b;
            if (i11 != Integer.MIN_VALUE) {
                this.f5362b = i11 + i10;
            }
            int i12 = this.f5363c;
            if (i12 != Integer.MIN_VALUE) {
                this.f5363c = i12 + i10;
            }
        }

        void s() {
            int size = this.f5361a.size();
            View view = (View) this.f5361a.remove(size - 1);
            c cVarN = n(view);
            cVarN.f5343e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f5364d -= StaggeredGridLayoutManager.this.f5329u.e(view);
            }
            if (size == 1) {
                this.f5362b = IntCompanionObject.MIN_VALUE;
            }
            this.f5363c = IntCompanionObject.MIN_VALUE;
        }

        void t() {
            View view = (View) this.f5361a.remove(0);
            c cVarN = n(view);
            cVarN.f5343e = null;
            if (this.f5361a.size() == 0) {
                this.f5363c = IntCompanionObject.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f5364d -= StaggeredGridLayoutManager.this.f5329u.e(view);
            }
            this.f5362b = IntCompanionObject.MIN_VALUE;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f5343e = this;
            this.f5361a.add(0, view);
            this.f5362b = IntCompanionObject.MIN_VALUE;
            if (this.f5361a.size() == 1) {
                this.f5363c = IntCompanionObject.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f5364d += StaggeredGridLayoutManager.this.f5329u.e(view);
            }
        }

        void v(int i10) {
            this.f5362b = i10;
            this.f5363c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.o.d dVarL0 = RecyclerView.o.l0(context, attributeSet, i10, i11);
        K2(dVarL0.f5271a);
        M2(dVarL0.f5272b);
        L2(dVarL0.f5273c);
        this.f5333y = new androidx.recyclerview.widget.f();
        d2();
    }

    private boolean A2(int i10) {
        if (this.f5331w == 0) {
            return (i10 == -1) != this.A;
        }
        return ((i10 == -1) == this.A) == w2();
    }

    private void C2(View view) {
        for (int i10 = this.f5327s - 1; i10 >= 0; i10--) {
            this.f5328t[i10].u(view);
        }
    }

    private void D2(RecyclerView.u uVar, androidx.recyclerview.widget.f fVar) {
        int iMin;
        if (!fVar.f5481a || fVar.f5489i) {
            return;
        }
        if (fVar.f5482b == 0) {
            if (fVar.f5485e == -1) {
                E2(uVar, fVar.f5487g);
                return;
            } else {
                F2(uVar, fVar.f5486f);
                return;
            }
        }
        if (fVar.f5485e == -1) {
            int i10 = fVar.f5486f;
            int iP2 = i10 - p2(i10);
            E2(uVar, iP2 < 0 ? fVar.f5487g : fVar.f5487g - Math.min(iP2, fVar.f5482b));
        } else {
            int iQ2 = q2(fVar.f5487g) - fVar.f5487g;
            if (iQ2 < 0) {
                iMin = fVar.f5486f;
            } else {
                iMin = Math.min(iQ2, fVar.f5482b) + fVar.f5486f;
            }
            F2(uVar, iMin);
        }
    }

    private void E2(RecyclerView.u uVar, int i10) {
        for (int iK = K() - 1; iK >= 0; iK--) {
            View viewJ = J(iK);
            if (this.f5329u.g(viewJ) < i10 || this.f5329u.q(viewJ) < i10) {
                return;
            }
            c cVar = (c) viewJ.getLayoutParams();
            if (cVar.f5344f) {
                for (int i11 = 0; i11 < this.f5327s; i11++) {
                    if (this.f5328t[i11].f5361a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f5327s; i12++) {
                    this.f5328t[i12].s();
                }
            } else if (cVar.f5343e.f5361a.size() == 1) {
                return;
            } else {
                cVar.f5343e.s();
            }
            p1(viewJ, uVar);
        }
    }

    private void F2(RecyclerView.u uVar, int i10) {
        while (K() > 0) {
            View viewJ = J(0);
            if (this.f5329u.d(viewJ) > i10 || this.f5329u.p(viewJ) > i10) {
                return;
            }
            c cVar = (c) viewJ.getLayoutParams();
            if (cVar.f5344f) {
                for (int i11 = 0; i11 < this.f5327s; i11++) {
                    if (this.f5328t[i11].f5361a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f5327s; i12++) {
                    this.f5328t[i12].t();
                }
            } else if (cVar.f5343e.f5361a.size() == 1) {
                return;
            } else {
                cVar.f5343e.t();
            }
            p1(viewJ, uVar);
        }
    }

    private void G2() {
        if (this.f5330v.k() == 1073741824) {
            return;
        }
        int iK = K();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iK; i10++) {
            View viewJ = J(i10);
            float fE = this.f5330v.e(viewJ);
            if (fE >= fMax) {
                if (((c) viewJ.getLayoutParams()).f()) {
                    fE = (fE * 1.0f) / this.f5327s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i11 = this.f5332x;
        int iRound = Math.round(fMax * this.f5327s);
        if (this.f5330v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f5330v.n());
        }
        S2(iRound);
        if (this.f5332x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iK; i12++) {
            View viewJ2 = J(i12);
            c cVar = (c) viewJ2.getLayoutParams();
            if (!cVar.f5344f) {
                if (w2() && this.f5331w == 1) {
                    int i13 = this.f5327s;
                    int i14 = cVar.f5343e.f5365e;
                    viewJ2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f5332x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f5343e.f5365e;
                    int i16 = this.f5332x * i15;
                    int i17 = i15 * i11;
                    if (this.f5331w == 1) {
                        viewJ2.offsetLeftAndRight(i16 - i17);
                    } else {
                        viewJ2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    private void H2() {
        if (this.f5331w == 1 || !w2()) {
            this.A = this.f5334z;
        } else {
            this.A = !this.f5334z;
        }
    }

    private void J2(int i10) {
        androidx.recyclerview.widget.f fVar = this.f5333y;
        fVar.f5485e = i10;
        fVar.f5484d = this.A != (i10 == -1) ? -1 : 1;
    }

    private void N2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f5327s; i12++) {
            if (!this.f5328t[i12].f5361a.isEmpty()) {
                T2(this.f5328t[i12], i10, i11);
            }
        }
    }

    private boolean O2(RecyclerView.z zVar, b bVar) {
        bVar.f5336a = this.G ? j2(zVar.b()) : f2(zVar.b());
        bVar.f5337b = IntCompanionObject.MIN_VALUE;
        return true;
    }

    private void P1(View view) {
        for (int i10 = this.f5327s - 1; i10 >= 0; i10--) {
            this.f5328t[i10].a(view);
        }
    }

    private void Q1(b bVar) {
        e eVar = this.I;
        int i10 = eVar.f5353r;
        if (i10 > 0) {
            if (i10 == this.f5327s) {
                for (int i11 = 0; i11 < this.f5327s; i11++) {
                    this.f5328t[i11].e();
                    e eVar2 = this.I;
                    int i12 = eVar2.f5354s[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += eVar2.f5359x ? this.f5329u.i() : this.f5329u.m();
                    }
                    this.f5328t[i11].v(i12);
                }
            } else {
                eVar.b();
                e eVar3 = this.I;
                eVar3.f5351p = eVar3.f5352q;
            }
        }
        e eVar4 = this.I;
        this.H = eVar4.f5360y;
        L2(eVar4.f5358w);
        H2();
        e eVar5 = this.I;
        int i13 = eVar5.f5351p;
        if (i13 != -1) {
            this.C = i13;
            bVar.f5338c = eVar5.f5359x;
        } else {
            bVar.f5338c = this.A;
        }
        if (eVar5.f5355t > 1) {
            d dVar = this.E;
            dVar.f5345a = eVar5.f5356u;
            dVar.f5346b = eVar5.f5357v;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    private void R2(int position, RecyclerView.z state) {
        androidx.recyclerview.widget.f layout = this.f5333y;
        layout.f5482b = 0;
        layout.f5483c = position;
        int startExtra = 0, endExtra = 0;
        if (A0()) {
            int target = state.c();
            if (target != -1) {
                if (this.A == (target < position)) startExtra = this.f5329u.n();
                else endExtra = this.f5329u.n();
            }
        }
        if (N()) {
            layout.f5486f = this.f5329u.m() - endExtra;
            layout.f5487g = this.f5329u.i() + startExtra;
        } else {
            layout.f5487g = this.f5329u.h() + startExtra;
            layout.f5486f = -endExtra;
        }
        layout.f5488h = false;
        layout.f5481a = true;
        layout.f5489i = this.f5329u.k() == 0 && this.f5329u.h() == 0;
    }

    private void T1(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.f5485e == 1) {
            if (cVar.f5344f) {
                P1(view);
                return;
            } else {
                cVar.f5343e.a(view);
                return;
            }
        }
        if (cVar.f5344f) {
            C2(view);
        } else {
            cVar.f5343e.u(view);
        }
    }

    private void T2(f fVar, int i10, int i11) {
        int iJ = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + iJ <= i11) {
                this.B.set(fVar.f5365e, false);
            }
        } else if (fVar.k() - iJ >= i11) {
            this.B.set(fVar.f5365e, false);
        }
    }

    private int U1(int i10) {
        if (K() == 0) {
            return this.A ? 1 : -1;
        }
        return (i10 < m2()) != this.A ? -1 : 1;
    }

    private int U2(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private boolean W1(f fVar) {
        boolean z10;
        if (!this.A) {
            if (fVar.o() > this.f5329u.m()) {
                z10 = fVar.n((View) fVar.f5361a.get(0)).f5344f;
                return !z10;
            }
            return false;
        }
        if (fVar.k() < this.f5329u.i()) {
            ArrayList arrayList = fVar.f5361a;
            z10 = fVar.n((View) arrayList.get(arrayList.size() - 1)).f5344f;
            return !z10;
        }
        return false;
    }

    private int X1(RecyclerView.z zVar) {
        if (K() == 0) {
            return 0;
        }
        return m.a(zVar, this.f5329u, h2(!this.N), g2(!this.N), this, this.N);
    }

    private int Y1(RecyclerView.z zVar) {
        if (K() == 0) {
            return 0;
        }
        return m.b(zVar, this.f5329u, h2(!this.N), g2(!this.N), this, this.N, this.A);
    }

    private int Z1(RecyclerView.z zVar) {
        if (K() == 0) {
            return 0;
        }
        return m.c(zVar, this.f5329u, h2(!this.N), g2(!this.N), this, this.N);
    }

    private int a2(int i10) {
        if (i10 == 1) {
            return (this.f5331w != 1 && w2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f5331w != 1 && w2()) ? -1 : 1;
        }
        if (i10 == 17) {
            if (this.f5331w == 0) {
                return -1;
            }
            return IntCompanionObject.MIN_VALUE;
        }
        if (i10 == 33) {
            if (this.f5331w == 1) {
                return -1;
            }
            return IntCompanionObject.MIN_VALUE;
        }
        if (i10 == 66) {
            if (this.f5331w == 0) {
                return 1;
            }
            return IntCompanionObject.MIN_VALUE;
        }
        if (i10 == 130 && this.f5331w == 1) {
            return 1;
        }
        return IntCompanionObject.MIN_VALUE;
    }

    private d.a b2(int i10) {
        d.a aVar = new d.a();
        aVar.f5349r = new int[this.f5327s];
        for (int i11 = 0; i11 < this.f5327s; i11++) {
            aVar.f5349r[i11] = i10 - this.f5328t[i11].l(i10);
        }
        return aVar;
    }

    private d.a c2(int i10) {
        d.a aVar = new d.a();
        aVar.f5349r = new int[this.f5327s];
        for (int i11 = 0; i11 < this.f5327s; i11++) {
            aVar.f5349r[i11] = this.f5328t[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void d2() {
        this.f5329u = i.b(this, this.f5331w);
        this.f5330v = i.b(this, 1 - this.f5331w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int e2(RecyclerView.u uVar, androidx.recyclerview.widget.f fVar, RecyclerView.z zVar) {
        int i10;
        int iO2;
        f fVarS2;
        int iR2;
        int iE;
        int iM;
        int iE2;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = this;
        var r10 = 0;
        staggeredGridLayoutManager2.B.set(0, staggeredGridLayoutManager2.f5327s, true);
        if (staggeredGridLayoutManager2.f5333y.f5489i) {
            i10 = fVar.f5485e == 1 ? IntCompanionObject.MAX_VALUE : IntCompanionObject.MIN_VALUE;
        } else {
            i10 = fVar.f5485e == 1 ? fVar.f5487g + fVar.f5482b : fVar.f5486f - fVar.f5482b;
        }
        staggeredGridLayoutManager2.N2(fVar.f5485e, i10);
        int i11 = staggeredGridLayoutManager2.A ? staggeredGridLayoutManager2.f5329u.i() : staggeredGridLayoutManager2.f5329u.m();
        boolean z10 = false;
        StaggeredGridLayoutManager staggeredGridLayoutManager3 = staggeredGridLayoutManager2;
        while (fVar.a(zVar) && (staggeredGridLayoutManager3.f5333y.f5489i || !staggeredGridLayoutManager3.B.isEmpty())) {
            View viewB = fVar.b(uVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = staggeredGridLayoutManager3.E.g(iA);
            boolean z11 = iG == -1;
            if (z11) {
                fVarS2 = cVar.f5344f ? staggeredGridLayoutManager3.f5328t[r10] : staggeredGridLayoutManager3.s2(fVar);
                staggeredGridLayoutManager3.E.n(iA, fVarS2);
            } else {
                fVarS2 = staggeredGridLayoutManager3.f5328t[iG];
            }
            f fVar2 = fVarS2;
            cVar.f5343e = fVar2;
            if (fVar.f5485e == 1) {
                staggeredGridLayoutManager3.e(viewB);
            } else {
                staggeredGridLayoutManager3.f(viewB, r10);
            }
            staggeredGridLayoutManager3.y2(viewB, cVar, false);
            if (fVar.f5485e == 1) {
                iE = cVar.f5344f ? staggeredGridLayoutManager3.o2(i11) : fVar2.l(i11);
                iR2 = staggeredGridLayoutManager3.f5329u.e(viewB) + iE;
                if (z11 && cVar.f5344f) {
                    d.a aVarB2 = staggeredGridLayoutManager3.b2(iE);
                    aVarB2.f5348q = -1;
                    aVarB2.f5347p = iA;
                    staggeredGridLayoutManager3.E.a(aVarB2);
                }
            } else {
                iR2 = cVar.f5344f ? staggeredGridLayoutManager3.r2(i11) : fVar2.p(i11);
                iE = iR2 - staggeredGridLayoutManager3.f5329u.e(viewB);
                if (z11 && cVar.f5344f) {
                    d.a aVarC2 = staggeredGridLayoutManager3.c2(iR2);
                    aVarC2.f5348q = 1;
                    aVarC2.f5347p = iA;
                    staggeredGridLayoutManager3.E.a(aVarC2);
                }
            }
            if (cVar.f5344f && fVar.f5484d == -1) {
                if (z11) {
                    staggeredGridLayoutManager3.M = true;
                } else {
                    if (!(fVar.f5485e == 1 ? staggeredGridLayoutManager3.R1() : staggeredGridLayoutManager3.S1())) {
                        d.a aVarF = staggeredGridLayoutManager3.E.f(iA);
                        if (aVarF != null) {
                            aVarF.f5350s = true;
                        }
                        staggeredGridLayoutManager3.M = true;
                    }
                }
            }
            staggeredGridLayoutManager3.T1(viewB, cVar, fVar);
            if (staggeredGridLayoutManager3.w2() && staggeredGridLayoutManager3.f5331w == 1) {
                iE2 = cVar.f5344f ? staggeredGridLayoutManager3.f5330v.i() : staggeredGridLayoutManager3.f5330v.i() - (((staggeredGridLayoutManager3.f5327s - 1) - fVar2.f5365e) * staggeredGridLayoutManager3.f5332x);
                iM = iE2 - staggeredGridLayoutManager3.f5330v.e(viewB);
            } else {
                iM = cVar.f5344f ? staggeredGridLayoutManager3.f5330v.m() : (fVar2.f5365e * staggeredGridLayoutManager3.f5332x) + staggeredGridLayoutManager3.f5330v.m();
                iE2 = staggeredGridLayoutManager3.f5330v.e(viewB) + iM;
            }
            int i12 = iE2;
            int i13 = iM;
            if (staggeredGridLayoutManager3.f5331w == 1) {
                staggeredGridLayoutManager3.C0(viewB, i13, iE, i12, iR2);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager3.C0(viewB, iE, i13, iR2, i12);
                staggeredGridLayoutManager = staggeredGridLayoutManager3;
            }
            if (cVar.f5344f) {
                staggeredGridLayoutManager.N2(staggeredGridLayoutManager.f5333y.f5485e, i10);
            } else {
                staggeredGridLayoutManager.T2(fVar2, staggeredGridLayoutManager.f5333y.f5485e, i10);
            }
            staggeredGridLayoutManager.D2(uVar, staggeredGridLayoutManager.f5333y);
            if (staggeredGridLayoutManager.f5333y.f5488h && viewB.hasFocusable()) {
                if (cVar.f5344f) {
                    staggeredGridLayoutManager.B.clear();
                } else {
                    staggeredGridLayoutManager.B.set(fVar2.f5365e, false);
                }
            }
            z10 = true;
            r10 = 0;
            staggeredGridLayoutManager3 = staggeredGridLayoutManager;
        }
        if (!z10) {
            staggeredGridLayoutManager3.D2(uVar, staggeredGridLayoutManager3.f5333y);
        }
        if (staggeredGridLayoutManager3.f5333y.f5485e == -1) {
            iO2 = staggeredGridLayoutManager3.f5329u.m() - staggeredGridLayoutManager3.r2(staggeredGridLayoutManager3.f5329u.m());
        } else {
            iO2 = staggeredGridLayoutManager3.o2(staggeredGridLayoutManager3.f5329u.i()) - staggeredGridLayoutManager3.f5329u.i();
        }
        if (iO2 > 0) {
            return Math.min(fVar.f5482b, iO2);
        }
        return 0;
    }

    private int f2(int i10) {
        int iK = K();
        for (int i11 = 0; i11 < iK; i11++) {
            int iK0 = k0(J(i11));
            if (iK0 >= 0 && iK0 < i10) {
                return iK0;
            }
        }
        return 0;
    }

    private int j2(int i10) {
        for (int iK = K() - 1; iK >= 0; iK--) {
            int iK0 = k0(J(iK));
            if (iK0 >= 0 && iK0 < i10) {
                return iK0;
            }
        }
        return 0;
    }

    private void k2(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int i10;
        int iO2 = o2(IntCompanionObject.MIN_VALUE);
        if (iO2 != Integer.MIN_VALUE && (i10 = this.f5329u.i() - iO2) > 0) {
            int i11 = i10 - (-I2(-i10, uVar, zVar));
            if (!z10 || i11 <= 0) {
                return;
            }
            this.f5329u.r(i11);
        }
    }

    private void l2(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        int iM;
        int iR2 = r2(IntCompanionObject.MAX_VALUE);
        if (iR2 != Integer.MAX_VALUE && (iM = iR2 - this.f5329u.m()) > 0) {
            int iI2 = iM - I2(iM, uVar, zVar);
            if (!z10 || iI2 <= 0) {
                return;
            }
            this.f5329u.r(-iI2);
        }
    }

    private int o2(int i10) {
        int iL = this.f5328t[0].l(i10);
        for (int i11 = 1; i11 < this.f5327s; i11++) {
            int iL2 = this.f5328t[i11].l(i10);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int p2(int i10) {
        int iP = this.f5328t[0].p(i10);
        for (int i11 = 1; i11 < this.f5327s; i11++) {
            int iP2 = this.f5328t[i11].p(i10);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int q2(int i10) {
        int iL = this.f5328t[0].l(i10);
        for (int i11 = 1; i11 < this.f5327s; i11++) {
            int iL2 = this.f5328t[i11].l(i10);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int r2(int i10) {
        int iP = this.f5328t[0].p(i10);
        for (int i11 = 1; i11 < this.f5327s; i11++) {
            int iP2 = this.f5328t[i11].p(i10);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f s2(androidx.recyclerview.widget.f fVar) {
        int i10;
        int i11;
        int i12;
        if (A2(fVar.f5485e)) {
            i11 = this.f5327s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f5327s;
            i11 = 0;
            i12 = 1;
        }
        f fVar2 = null;
        if (fVar.f5485e == 1) {
            int iM = this.f5329u.m();
            int i13 = IntCompanionObject.MAX_VALUE;
            while (i11 != i10) {
                f fVar3 = this.f5328t[i11];
                int iL = fVar3.l(iM);
                if (iL < i13) {
                    fVar2 = fVar3;
                    i13 = iL;
                }
                i11 += i12;
            }
            return fVar2;
        }
        int i14 = this.f5329u.i();
        int i15 = IntCompanionObject.MIN_VALUE;
        while (i11 != i10) {
            f fVar4 = this.f5328t[i11];
            int iP = fVar4.p(i14);
            if (iP > i15) {
                fVar2 = fVar4;
                i15 = iP;
            }
            i11 += i12;
        }
        return fVar2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void t2(int start, int count, int command) {
        int edge = this.A ? n2() : m2();
        int end;
        int first;
        if (command == 8) {
            end = Math.max(start, count) + 1;
            first = Math.min(start, count);
        } else {
            end = start + count;
            first = start;
        }
        this.E.h(first);
        if (command == 1) {
            this.E.j(start, count);
        } else if (command == 2) {
            this.E.k(start, count);
        } else if (command == 8) {
            this.E.k(start, 1);
            this.E.j(count, 1);
        }
        if (end > edge) {
            int otherEdge = this.A ? m2() : n2();
            if (first <= otherEdge) w1();
        }
    }

    private void x2(View view, int i10, int i11, boolean z10) {
        k(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int iU2 = U2(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int iU3 = U2(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10 ? K1(view, iU2, iU3, cVar) : I1(view, iU2, iU3, cVar)) {
            view.measure(iU2, iU3);
        }
    }

    private void y2(View view, c cVar, boolean z10) {
        if (cVar.f5344f) {
            if (this.f5331w == 1) {
                x2(view, this.J, RecyclerView.o.L(X(), Y(), j0() + e0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
                return;
            } else {
                x2(view, RecyclerView.o.L(r0(), s0(), g0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z10);
                return;
            }
        }
        if (this.f5331w == 1) {
            x2(view, RecyclerView.o.L(this.f5332x, s0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.o.L(X(), Y(), j0() + e0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
        } else {
            x2(view, RecyclerView.o.L(r0(), s0(), g0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.o.L(this.f5332x, Y(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    private void z2(RecyclerView.u uVar, RecyclerView.z zVar, boolean z10) {
        boolean z11 = false;
        e eVar;
        b bVar = this.L;
        if (!(this.I == null && this.C == -1) && zVar.b() == 0) {
            n1(uVar);
            bVar.c();
            return;
        }
        boolean z12 = (bVar.f5340e && this.C == -1 && this.I == null) ? false : true;
        if (z12) {
            bVar.c();
            if (this.I != null) {
                Q1(bVar);
            } else {
                H2();
                bVar.f5338c = this.A;
            }
            Q2(zVar, bVar);
            bVar.f5340e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.f5338c != this.G || w2() != this.H)) {
            this.E.b();
            bVar.f5339d = true;
        }
        if (K() > 0 && ((eVar = this.I) == null || eVar.f5353r < 1)) {
            if (bVar.f5339d) {
                for (int i10 = 0; i10 < this.f5327s; i10++) {
                    this.f5328t[i10].e();
                    int i11 = bVar.f5337b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f5328t[i10].v(i11);
                    }
                }
            } else if (z12 || this.L.f5341f == null) {
                for (int i12 = 0; i12 < this.f5327s; i12++) {
                    this.f5328t[i12].b(this.A, bVar.f5337b);
                }
                this.L.d(this.f5328t);
            } else {
                for (int i13 = 0; i13 < this.f5327s; i13++) {
                    f fVar = this.f5328t[i13];
                    fVar.e();
                    fVar.v(this.L.f5341f[i13]);
                }
            }
        }
        x(uVar);
        this.f5333y.f5481a = false;
        this.M = false;
        S2(this.f5330v.n());
        R2(bVar.f5336a, zVar);
        if (bVar.f5338c) {
            J2(-1);
            e2(uVar, this.f5333y, zVar);
            J2(1);
            androidx.recyclerview.widget.f fVar2 = this.f5333y;
            fVar2.f5483c = bVar.f5336a + fVar2.f5484d;
            e2(uVar, fVar2, zVar);
        } else {
            J2(1);
            e2(uVar, this.f5333y, zVar);
            J2(-1);
            androidx.recyclerview.widget.f fVar3 = this.f5333y;
            fVar3.f5483c = bVar.f5336a + fVar3.f5484d;
            e2(uVar, fVar3, zVar);
        }
        G2();
        if (K() > 0) {
            if (this.A) {
                k2(uVar, zVar, true);
                l2(uVar, zVar, false);
            } else {
                l2(uVar, zVar, true);
                k2(uVar, zVar, false);
            }
        }
        if (z10 && !zVar.e() && this.F != 0 && K() > 0 && (this.M || u2() != null)) {
            r1(this.P);
            z11 = V1();
        }
        if (zVar.e()) {
            this.L.c();
        }
        this.G = bVar.f5338c;
        this.H = w2();
        if (z11) {
            this.L.c();
            z2(uVar, zVar, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void A1(int i10) {
        e eVar = this.I;
        if (eVar != null && eVar.f5351p != i10) {
            eVar.a();
        }
        this.C = i10;
        this.D = IntCompanionObject.MIN_VALUE;
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int B1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        return I2(i10, uVar, zVar);
    }

    void B2(int i10, RecyclerView.z zVar) {
        int iM2;
        int i11;
        if (i10 > 0) {
            iM2 = n2();
            i11 = 1;
        } else {
            iM2 = m2();
            i11 = -1;
        }
        this.f5333y.f5481a = true;
        R2(iM2, zVar);
        J2(i11);
        androidx.recyclerview.widget.f fVar = this.f5333y;
        fVar.f5483c = iM2 + fVar.f5484d;
        fVar.f5482b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p E() {
        return this.f5331w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p F(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void F0(int i10) {
        super.F0(i10);
        for (int i11 = 0; i11 < this.f5327s; i11++) {
            this.f5328t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void F1(Rect rect, int i10, int i11) {
        int iO;
        int iO2;
        int iG0 = g0() + h0();
        int iJ0 = j0() + e0();
        if (this.f5331w == 1) {
            iO2 = RecyclerView.o.o(i11, rect.height() + iJ0, c0());
            iO = RecyclerView.o.o(i10, (this.f5332x * this.f5327s) + iG0, d0());
        } else {
            iO = RecyclerView.o.o(i10, rect.width() + iG0, d0());
            iO2 = RecyclerView.o.o(i11, (this.f5332x * this.f5327s) + iJ0, c0());
        }
        E1(iO, iO2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p G(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G0(int i10) {
        super.G0(i10);
        for (int i11 = 0; i11 < this.f5327s; i11++) {
            this.f5328t[i11].r(i10);
        }
    }

    int I2(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (K() == 0 || i10 == 0) {
            return 0;
        }
        B2(i10, zVar);
        int iE2 = e2(uVar, this.f5333y, zVar);
        if (this.f5333y.f5482b >= iE2) {
            i10 = i10 < 0 ? -iE2 : iE2;
        }
        this.f5329u.r(-i10);
        this.G = this.A;
        androidx.recyclerview.widget.f fVar = this.f5333y;
        fVar.f5482b = 0;
        D2(uVar, fVar);
        return i10;
    }

    public void K2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        h(null);
        if (i10 == this.f5331w) {
            return;
        }
        this.f5331w = i10;
        i iVar = this.f5329u;
        this.f5329u = this.f5330v;
        this.f5330v = iVar;
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L0(RecyclerView recyclerView, RecyclerView.u uVar) {
        super.L0(recyclerView, uVar);
        r1(this.P);
        for (int i10 = 0; i10 < this.f5327s; i10++) {
            this.f5328t[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void L1(RecyclerView recyclerView, RecyclerView.z zVar, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        M1(gVar);
    }

    public void L2(boolean z10) {
        h(null);
        e eVar = this.I;
        if (eVar != null && eVar.f5358w != z10) {
            eVar.f5358w = z10;
        }
        this.f5334z = z10;
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View M0(View view, int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        View viewC;
        View viewM;
        if (K() == 0 || (viewC = C(view)) == null) {
            return null;
        }
        H2();
        int iA2 = a2(i10);
        if (iA2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewC.getLayoutParams();
        boolean z10 = cVar.f5344f;
        f fVar = cVar.f5343e;
        int iN2 = iA2 == 1 ? n2() : m2();
        R2(iN2, zVar);
        J2(iA2);
        androidx.recyclerview.widget.f fVar2 = this.f5333y;
        fVar2.f5483c = fVar2.f5484d + iN2;
        fVar2.f5482b = (int) (this.f5329u.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.f5333y;
        fVar3.f5488h = true;
        fVar3.f5481a = false;
        e2(uVar, fVar3, zVar);
        this.G = this.A;
        if (!z10 && (viewM = fVar.m(iN2, iA2)) != null && viewM != viewC) {
            return viewM;
        }
        if (A2(iA2)) {
            for (int i11 = this.f5327s - 1; i11 >= 0; i11--) {
                View viewM2 = this.f5328t[i11].m(iN2, iA2);
                if (viewM2 != null && viewM2 != viewC) {
                    return viewM2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f5327s; i12++) {
                View viewM3 = this.f5328t[i12].m(iN2, iA2);
                if (viewM3 != null && viewM3 != viewC) {
                    return viewM3;
                }
            }
        }
        boolean z11 = (this.f5334z ^ true) == (iA2 == -1);
        if (!z10) {
            View viewD = D(z11 ? fVar.f() : fVar.g());
            if (viewD != null && viewD != viewC) {
                return viewD;
            }
        }
        if (A2(iA2)) {
            for (int i13 = this.f5327s - 1; i13 >= 0; i13--) {
                if (i13 != fVar.f5365e) {
                    View viewD2 = D(z11 ? this.f5328t[i13].f() : this.f5328t[i13].g());
                    if (viewD2 != null && viewD2 != viewC) {
                        return viewD2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f5327s; i14++) {
                View viewD3 = D(z11 ? this.f5328t[i14].f() : this.f5328t[i14].g());
                if (viewD3 != null && viewD3 != viewC) {
                    return viewD3;
                }
            }
        }
        return null;
    }

    public void M2(int i10) {
        h(null);
        if (i10 != this.f5327s) {
            v2();
            this.f5327s = i10;
            this.B = new BitSet(this.f5327s);
            this.f5328t = new f[this.f5327s];
            for (int i11 = 0; i11 < this.f5327s; i11++) {
                this.f5328t[i11] = new f(i11);
            }
            w1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void N0(AccessibilityEvent accessibilityEvent) {
        super.N0(accessibilityEvent);
        if (K() > 0) {
            View viewH2 = h2(false);
            View viewG2 = g2(false);
            if (viewH2 == null || viewG2 == null) {
                return;
            }
            int iK0 = k0(viewH2);
            int iK1 = k0(viewG2);
            if (iK0 < iK1) {
                accessibilityEvent.setFromIndex(iK0);
                accessibilityEvent.setToIndex(iK1);
            } else {
                accessibilityEvent.setFromIndex(iK1);
                accessibilityEvent.setToIndex(iK0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int O(RecyclerView.u uVar, RecyclerView.z zVar) {
        return this.f5331w == 1 ? this.f5327s : super.O(uVar, zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean O1() {
        return this.I == null;
    }

    boolean P2(RecyclerView.z zVar, b bVar) {
        int i10;
        if (!zVar.e() && (i10 = this.C) != -1) {
            if (i10 >= 0 && i10 < zVar.b()) {
                e eVar = this.I;
                if (eVar == null || eVar.f5351p == -1 || eVar.f5353r < 1) {
                    View viewD = D(this.C);
                    if (viewD != null) {
                        bVar.f5336a = this.A ? n2() : m2();
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f5338c) {
                                bVar.f5337b = (this.f5329u.i() - this.D) - this.f5329u.d(viewD);
                            } else {
                                bVar.f5337b = (this.f5329u.m() + this.D) - this.f5329u.g(viewD);
                            }
                            return true;
                        }
                        if (this.f5329u.e(viewD) > this.f5329u.n()) {
                            bVar.f5337b = bVar.f5338c ? this.f5329u.i() : this.f5329u.m();
                            return true;
                        }
                        int iG = this.f5329u.g(viewD) - this.f5329u.m();
                        if (iG < 0) {
                            bVar.f5337b = -iG;
                            return true;
                        }
                        int i11 = this.f5329u.i() - this.f5329u.d(viewD);
                        if (i11 < 0) {
                            bVar.f5337b = i11;
                            return true;
                        }
                        bVar.f5337b = IntCompanionObject.MIN_VALUE;
                    } else {
                        int i12 = this.C;
                        bVar.f5336a = i12;
                        int i13 = this.D;
                        if (i13 == Integer.MIN_VALUE) {
                            bVar.f5338c = U1(i12) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f5339d = true;
                    }
                } else {
                    bVar.f5337b = IntCompanionObject.MIN_VALUE;
                    bVar.f5336a = this.C;
                }
                return true;
            }
            this.C = -1;
            this.D = IntCompanionObject.MIN_VALUE;
        }
        return false;
    }

    void Q2(RecyclerView.z zVar, b bVar) {
        if (P2(zVar, bVar) || O2(zVar, bVar)) {
            return;
        }
        bVar.a();
        bVar.f5336a = 0;
    }

    boolean R1() {
        int iL = this.f5328t[0].l(IntCompanionObject.MIN_VALUE);
        for (int i10 = 1; i10 < this.f5327s; i10++) {
            if (this.f5328t[i10].l(IntCompanionObject.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void S0(RecyclerView.u uVar, RecyclerView.z zVar, View view, k0 k0Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.R0(view, k0Var);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.f5331w == 0) {
            k0Var.p0(k0.f.a(cVar.e(), cVar.f5344f ? this.f5327s : 1, -1, -1, false, false));
        } else {
            k0Var.p0(k0.f.a(-1, -1, cVar.e(), cVar.f5344f ? this.f5327s : 1, false, false));
        }
    }

    boolean S1() {
        int iP = this.f5328t[0].p(IntCompanionObject.MIN_VALUE);
        for (int i10 = 1; i10 < this.f5327s; i10++) {
            if (this.f5328t[i10].p(IntCompanionObject.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    void S2(int i10) {
        this.f5332x = i10 / this.f5327s;
        this.J = View.MeasureSpec.makeMeasureSpec(i10, this.f5330v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U0(RecyclerView recyclerView, int i10, int i11) {
        t2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView) {
        this.E.b();
        w1();
    }

    boolean V1() {
        int iM2;
        int iN2;
        if (K() == 0 || this.F == 0 || !u0()) {
            return false;
        }
        if (this.A) {
            iM2 = n2();
            iN2 = m2();
        } else {
            iM2 = m2();
            iN2 = n2();
        }
        if (iM2 == 0 && u2() != null) {
            this.E.b();
            x1();
            w1();
            return true;
        }
        if (!this.M) {
            return false;
        }
        int i10 = this.A ? -1 : 1;
        int i11 = iN2 + 1;
        d.a aVarE = this.E.e(iM2, i11, i10, true);
        if (aVarE == null) {
            this.M = false;
            this.E.d(i11);
            return false;
        }
        d.a aVarE2 = this.E.e(iM2, aVarE.f5347p, i10 * (-1), true);
        if (aVarE2 == null) {
            this.E.d(aVarE.f5347p);
        } else {
            this.E.d(aVarE2.f5347p + 1);
        }
        x1();
        w1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView, int i10, int i11, int i12) {
        t2(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i10, int i11) {
        t2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView recyclerView, int i10, int i11, Object obj) {
        t2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView.u uVar, RecyclerView.z zVar) {
        z2(uVar, zVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public PointF b(int i10) {
        int iU1 = U1(i10);
        PointF pointF = new PointF();
        if (iU1 == 0) {
            return null;
        }
        if (this.f5331w == 0) {
            pointF.x = iU1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iU1;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.z zVar) {
        super.b1(zVar);
        this.C = -1;
        this.D = IntCompanionObject.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void f1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.I = (e) parcelable;
            w1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable g1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.I != null) {
            return new e(this.I);
        }
        e eVar = new e();
        eVar.f5358w = this.f5334z;
        eVar.f5359x = this.G;
        eVar.f5360y = this.H;
        d dVar = this.E;
        if (dVar == null || (iArr = dVar.f5345a) == null) {
            eVar.f5355t = 0;
        } else {
            eVar.f5356u = iArr;
            eVar.f5355t = iArr.length;
            eVar.f5357v = dVar.f5346b;
        }
        if (K() <= 0) {
            eVar.f5351p = -1;
            eVar.f5352q = -1;
            eVar.f5353r = 0;
            return eVar;
        }
        eVar.f5351p = this.G ? n2() : m2();
        eVar.f5352q = i2();
        int i10 = this.f5327s;
        eVar.f5353r = i10;
        eVar.f5354s = new int[i10];
        for (int i11 = 0; i11 < this.f5327s; i11++) {
            if (this.G) {
                iP = this.f5328t[i11].l(IntCompanionObject.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f5329u.i();
                    iP -= iM;
                }
            } else {
                iP = this.f5328t[i11].p(IntCompanionObject.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f5329u.m();
                    iP -= iM;
                }
            }
            eVar.f5354s[i11] = iP;
        }
        return eVar;
    }

    View g2(boolean z10) {
        int iM = this.f5329u.m();
        int i10 = this.f5329u.i();
        View view = null;
        for (int iK = K() - 1; iK >= 0; iK--) {
            View viewJ = J(iK);
            int iG = this.f5329u.g(viewJ);
            int iD = this.f5329u.d(viewJ);
            if (iD > iM && iG < i10) {
                if (iD <= i10 || !z10) {
                    return viewJ;
                }
                if (view == null) {
                    view = viewJ;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h(String str) {
        if (this.I == null) {
            super.h(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void h1(int i10) {
        if (i10 == 0) {
            V1();
        }
    }

    View h2(boolean z10) {
        int iM = this.f5329u.m();
        int i10 = this.f5329u.i();
        int iK = K();
        View view = null;
        for (int i11 = 0; i11 < iK; i11++) {
            View viewJ = J(i11);
            int iG = this.f5329u.g(viewJ);
            if (this.f5329u.d(viewJ) > iM && iG < i10) {
                if (iG >= iM || !z10) {
                    return viewJ;
                }
                if (view == null) {
                    view = viewJ;
                }
            }
        }
        return view;
    }

    int i2() {
        View viewG2 = this.A ? g2(true) : h2(true);
        if (viewG2 == null) {
            return -1;
        }
        return k0(viewG2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return this.f5331w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean m() {
        return this.f5331w == 1;
    }

    int m2() {
        if (K() == 0) {
            return 0;
        }
        return k0(J(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean n(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int n0(RecyclerView.u uVar, RecyclerView.z zVar) {
        return this.f5331w == 0 ? this.f5327s : super.n0(uVar, zVar);
    }

    int n2() {
        int iK = K();
        if (iK == 0) {
            return 0;
        }
        return k0(J(iK - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void p(int i10, int i11, RecyclerView.z zVar, RecyclerView.o.c cVar) {
        int iL;
        int iP;
        if (this.f5331w != 0) {
            i10 = i11;
        }
        if (K() == 0 || i10 == 0) {
            return;
        }
        B2(i10, zVar);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.f5327s) {
            this.O = new int[this.f5327s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f5327s; i13++) {
            androidx.recyclerview.widget.f fVar = this.f5333y;
            if (fVar.f5484d == -1) {
                iL = fVar.f5486f;
                iP = this.f5328t[i13].p(iL);
            } else {
                iL = this.f5328t[i13].l(fVar.f5487g);
                iP = this.f5333y.f5487g;
            }
            int i14 = iL - iP;
            if (i14 >= 0) {
                this.O[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.O, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f5333y.a(zVar); i15++) {
            cVar.a(this.f5333y.f5483c, this.O[i15]);
            androidx.recyclerview.widget.f fVar2 = this.f5333y;
            fVar2.f5483c += fVar2.f5484d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.z zVar) {
        return X1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.z zVar) {
        return Y1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.z zVar) {
        return Z1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.z zVar) {
        return X1(zVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    View u2() {
        int count = K();
        int index = count - 1;
        int limit = -1;
        java.util.BitSet unchecked = new java.util.BitSet(this.f5327s);
        unchecked.set(0, this.f5327s);
        boolean descendingSpan = this.f5331w == 1 && w2();
        if (!this.A) {
            index = 0;
            limit = count;
        }
        int step = index < limit ? 1 : -1;
        for (; index != limit; index += step) {
            View current = J(index);
            c params = (c) current.getLayoutParams();
            f span = params.f5343e;
            if (unchecked.get(span.f5365e)) {
                if (W1(span)) return current;
                unchecked.clear(span.f5365e);
            }
            if (params.f5344f) return current;
            int nextIndex = index + step;
            if (nextIndex == limit) continue;
            View next = J(nextIndex);
            int currentEdge = this.A ? this.f5329u.d(current) : this.f5329u.g(current);
            int nextEdge = this.A ? this.f5329u.d(next) : this.f5329u.g(next);
            if (this.A ? currentEdge < nextEdge : currentEdge > nextEdge) return current;
            if (currentEdge == nextEdge) {
                int nextSpan = ((c) next.getLayoutParams()).f5343e.f5365e;
                if ((span.f5365e - nextSpan < 0) != descendingSpan) return current;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.z zVar) {
        return Y1(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean v0() {
        return this.F != 0;
    }

    public void v2() {
        this.E.b();
        w1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.z zVar) {
        return Z1(zVar);
    }

    boolean w2() {
        return a0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z1(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        return I2(i10, uVar, zVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f5345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f5346b;

        d() {
        }

        private int i(int i10) {
            if (this.f5346b == null) {
                return -1;
            }
            a aVarF = f(i10);
            if (aVarF != null) {
                this.f5346b.remove(aVarF);
            }
            int size = this.f5346b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (((a) this.f5346b.get(i11)).f5347p >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = (a) this.f5346b.get(i11);
            this.f5346b.remove(i11);
            return aVar.f5347p;
        }

        private void l(int i10, int i11) {
            List list = this.f5346b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f5346b.get(size);
                int i12 = aVar.f5347p;
                if (i12 >= i10) {
                    aVar.f5347p = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List list = this.f5346b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f5346b.get(size);
                int i13 = aVar.f5347p;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f5346b.remove(size);
                    } else {
                        aVar.f5347p = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f5346b == null) {
                this.f5346b = new ArrayList();
            }
            int size = this.f5346b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = (a) this.f5346b.get(i10);
                if (aVar2.f5347p == aVar.f5347p) {
                    this.f5346b.remove(i10);
                }
                if (aVar2.f5347p >= aVar.f5347p) {
                    this.f5346b.add(i10, aVar);
                    return;
                }
            }
            this.f5346b.add(aVar);
        }

        void b() {
            int[] iArr = this.f5345a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5346b = null;
        }

        void c(int i10) {
            int[] iArr = this.f5345a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f5345a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f5345a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f5345a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List list = this.f5346b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.f5346b.get(size)).f5347p >= i10) {
                        this.f5346b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List list = this.f5346b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = (a) this.f5346b.get(i13);
                int i14 = aVar.f5347p;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f5348q == i12 || (z10 && aVar.f5350s))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List list = this.f5346b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f5346b.get(size);
                if (aVar.f5347p == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f5345a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f5345a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f5345a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f5345a.length;
            }
            int i12 = i11 + 1;
            Arrays.fill(this.f5345a, i10, i12, -1);
            return i12;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f5345a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f5345a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f5345a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f5345a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f5345a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f5345a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f5345a[i10] = fVar.f5365e;
        }

        int o(int i10) {
            int length = this.f5345a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0081a();

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f5347p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f5348q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int[] f5349r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            boolean f5350s;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static class C0081a implements Parcelable.Creator {
                C0081a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f5347p = parcel.readInt();
                this.f5348q = parcel.readInt();
                this.f5350s = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f5349r = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f5349r;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f5347p + ", mGapDir=" + this.f5348q + ", mHasUnwantedGapAfter=" + this.f5350s + ", mGapPerSpan=" + Arrays.toString(this.f5349r) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f5347p);
                parcel.writeInt(this.f5348q);
                parcel.writeInt(this.f5350s ? 1 : 0);
                int[] iArr = this.f5349r;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f5349r);
                }
            }

            a() {
            }
        }
    }
}
