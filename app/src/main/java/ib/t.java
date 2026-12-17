package ib;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
class t extends ib.d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int[] f12089w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f12090q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ib.d f12091r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ib.d f12092s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f12093t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f12094u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12095v;

    /* Source-level stand-in for the compiler's private-access marker type. */
    static abstract class a {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack f12096a;

        private b() {
            this.f12096a = new Stack();
        }

        private b(a marker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        private ib.d b(ib.d dVar, ib.d dVar2) {
            c(dVar);
            c(dVar2);
            ib.d tVar = (ib.d) this.f12096a.pop();
            while (!this.f12096a.isEmpty()) {
                tVar = new t((ib.d) this.f12096a.pop(), tVar);
            }
            return tVar;
        }

        static ib.d a(b builder, ib.d left, ib.d right) {
            return builder.b(left, right);
        }

        private void c(ib.d dVar) {
            if (dVar.u()) {
                e(dVar);
                return;
            }
            if (dVar instanceof t) {
                t tVar = (t) dVar;
                c(tVar.f12091r);
                c(tVar.f12092s);
            } else {
                String strValueOf = String.valueOf(dVar.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        private int d(int i10) {
            int iBinarySearch = Arrays.binarySearch(t.f12089w, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(ib.d dVar) {
            int iD = d(dVar.size());
            int i10 = t.f12089w[iD + 1];
            if (this.f12096a.isEmpty() || ((ib.d) this.f12096a.peek()).size() >= i10) {
                this.f12096a.push(dVar);
                return;
            }
            int i11 = t.f12089w[iD];
            ib.d tVar = (ib.d) this.f12096a.pop();
            while (true) {
                if (this.f12096a.isEmpty() || ((ib.d) this.f12096a.peek()).size() >= i11) {
                    break;
                } else {
                    tVar = new t((ib.d) this.f12096a.pop(), tVar);
                }
            }
            t tVar2 = new t(tVar, dVar);
            while (!this.f12096a.isEmpty()) {
                if (((ib.d) this.f12096a.peek()).size() >= t.f12089w[d(tVar2.size()) + 1]) {
                    break;
                } else {
                    tVar2 = new t((ib.d) this.f12096a.pop(), tVar2);
                }
            }
            this.f12096a.push(tVar2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Stack f12097p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private o f12098q;

        private o b(ib.d dVar) {
            while (dVar instanceof t) {
                t tVar = (t) dVar;
                this.f12097p.push(tVar);
                dVar = tVar.f12091r;
            }
            return (o) dVar;
        }

        private o c() {
            while (!this.f12097p.isEmpty()) {
                o oVarB = b(((t) this.f12097p.pop()).f12092s);
                if (!oVarB.isEmpty()) {
                    return oVarB;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public o next() {
            o oVar = this.f12098q;
            if (oVar == null) {
                throw new NoSuchElementException();
            }
            this.f12098q = c();
            return oVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12098q != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(ib.d dVar) {
            this.f12097p = new Stack();
            this.f12098q = b(dVar);
        }

        private c(ib.d dVar, a marker) {
            this(dVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class d implements ib.d.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final c f12099p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ib.d.a f12100q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f12101r;

        @Override // ib.d.a
        public byte a() {
            if (!this.f12100q.hasNext()) {
                this.f12100q = this.f12099p.next().iterator();
            }
            this.f12101r--;
            return this.f12100q.a();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12101r > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private d() {
            c cVar = new c(t.this);
            this.f12099p = cVar;
            this.f12100q = cVar.next().iterator();
            this.f12101r = t.this.size();
        }

        private d(a marker) {
            this();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.valueOf(IntCompanionObject.MAX_VALUE));
        f12089w = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f12089w;
            if (i13 >= iArr.length) {
                break;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    static ib.d I(ib.d dVar, ib.d dVar2) {
        t tVar = dVar instanceof t ? (t) dVar : null;
        if (dVar2.size() == 0) {
            return dVar;
        }
        if (dVar.size() == 0) {
            return dVar2;
        }
        int size = dVar.size() + dVar2.size();
        if (size < 128) {
            return J(dVar, dVar2);
        }
        if (tVar != null && tVar.f12092s.size() + dVar2.size() < 128) {
            return new t(tVar.f12091r, J(tVar.f12092s, dVar2));
        }
        if (tVar == null || tVar.f12091r.t() <= tVar.f12092s.t() || tVar.t() <= dVar2.t()) {
            return size >= f12089w[Math.max(dVar.t(), dVar2.t()) + 1] ? new t(dVar, dVar2) : new b().b(dVar, dVar2);
        }
        return new t(tVar.f12091r, new t(tVar.f12092s, dVar2));
    }

    static ib.d F(t value) { return value.f12091r; }

    static ib.d G(t value) { return value.f12092s; }

    static int[] H() { return f12089w; }

    private static o J(ib.d dVar, ib.d dVar2) {
        int size = dVar.size();
        int size2 = dVar2.size();
        byte[] bArr = new byte[size + size2];
        dVar.r(bArr, 0, 0, size);
        dVar2.r(bArr, 0, size, size2);
        return new o(bArr);
    }

    private boolean K(ib.d dVar) {
        c cVar = new c(this);
        o oVar = (o) cVar.next();
        c cVar2 = new c(dVar);
        o oVar2 = (o) cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = oVar.size() - i10;
            int size2 = oVar2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? oVar.F(oVar2, i11, iMin) : oVar2.F(oVar, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f12090q;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                oVar = (o) cVar.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
            if (iMin == size2) {
                oVar2 = (o) cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    @Override // ib.d
    public String B(String str) throws java.io.UnsupportedEncodingException {
        return new String(A(), str);
    }

    @Override // ib.d
    void E(OutputStream outputStream, int i10, int i11) throws java.io.IOException {
        int i12 = i10 + i11;
        int i13 = this.f12093t;
        if (i12 <= i13) {
            this.f12091r.E(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.f12092s.E(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.f12091r.E(outputStream, i10, i14);
            this.f12092s.E(outputStream, 0, i11 - i14);
        }
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public ib.d.a iterator() {
        return new d();
    }

    public boolean equals(Object obj) {
        int iZ;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ib.d)) {
            return false;
        }
        ib.d dVar = (ib.d) obj;
        if (this.f12090q != dVar.size()) {
            return false;
        }
        if (this.f12090q == 0) {
            return true;
        }
        if (this.f12095v == 0 || (iZ = dVar.z()) == 0 || this.f12095v == iZ) {
            return K(dVar);
        }
        return false;
    }

    public int hashCode() {
        int iX = this.f12095v;
        if (iX == 0) {
            int i10 = this.f12090q;
            iX = x(i10, 0, i10);
            if (iX == 0) {
                iX = 1;
            }
            this.f12095v = iX;
        }
        return iX;
    }

    @Override // ib.d
    protected void s(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f12093t;
        if (i13 <= i14) {
            this.f12091r.s(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f12092s.s(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f12091r.s(bArr, i10, i11, i15);
            this.f12092s.s(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // ib.d
    public int size() {
        return this.f12090q;
    }

    @Override // ib.d
    protected int t() {
        return this.f12094u;
    }

    @Override // ib.d
    protected boolean u() {
        return this.f12090q >= f12089w[this.f12094u];
    }

    @Override // ib.d
    public boolean v() {
        int iY = this.f12091r.y(0, 0, this.f12093t);
        ib.d dVar = this.f12092s;
        return dVar.y(iY, 0, dVar.size()) == 0;
    }

    @Override // ib.d
    protected int x(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f12093t;
        if (i13 <= i14) {
            return this.f12091r.x(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f12092s.x(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f12092s.x(this.f12091r.x(i10, i11, i15), 0, i12 - i15);
    }

    @Override // ib.d
    protected int y(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f12093t;
        if (i13 <= i14) {
            return this.f12091r.y(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f12092s.y(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f12092s.y(this.f12091r.y(i10, i11, i15), 0, i12 - i15);
    }

    @Override // ib.d
    protected int z() {
        return this.f12095v;
    }

    private t(ib.d dVar, ib.d dVar2) {
        this.f12095v = 0;
        this.f12091r = dVar;
        this.f12092s = dVar2;
        int size = dVar.size();
        this.f12093t = size;
        this.f12090q = size + dVar2.size();
        this.f12094u = Math.max(dVar.t(), dVar2.t()) + 1;
    }

    private t(ib.d dVar, ib.d dVar2, a marker) {
        this(dVar, dVar2);
    }
}
