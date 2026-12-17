package q2;

import u.__NativeAlias_w_51e698;

import androidx.compose.ui.platform.__NativeAlias_b3_7ca6ee;
import java.util.Iterator;
import java.util.Map;
import p.a1;
import p.b1;
import p.o0;
import p.p0;
import p.z0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements b0, Iterable, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o0 f16697p = z0.b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f16698q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p0 f16699r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f16700s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f16701t;

    public final void A(boolean z10) {
        this.f16700s = z10;
    }

    @Override // q2.b0
    public void e(a0 a0Var, Object obj) {
        if ((obj instanceof a) && j(a0Var)) {
            Object objE = this.f16697p.e(a0Var);
            m9.t.c(objE, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            a aVar = (a) objE;
            o0 o0Var = this.f16697p;
            a aVar2 = (a) obj;
            String strB = aVar2.b();
            if (strB == null) {
                strB = aVar.b();
            }
            y8.i iVarA = aVar2.a();
            if (iVarA == null) {
                iVarA = aVar.a();
            }
            o0Var.x(a0Var, new a(strB, iVarA));
        } else {
            this.f16697p.x(a0Var, obj);
        }
        if (a0Var.a() != null) {
            if (this.f16699r == null) {
                this.f16699r = b1.b();
            }
            p0 p0Var = this.f16699r;
            if (p0Var != null) {
                p0Var.h(a0Var);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return m9.t.a(this.f16697p, kVar.f16697p) && this.f16700s == kVar.f16700s && this.f16701t == kVar.f16701t;
    }

    public final void h(k kVar) {
        char c10;
        if (kVar.f16700s) {
            this.f16700s = true;
        }
        if (kVar.f16701t) {
            this.f16701t = true;
        }
        o0 o0Var = kVar.f16697p;
        Object[] objArr = o0Var.f15416b;
        Object[] objArr2 = o0Var.f15417c;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        a0 a0Var = (a0) obj;
                        if (!this.f16697p.b(a0Var)) {
                            this.f16697p.x(a0Var, obj2);
                        } else if (obj2 instanceof a) {
                            Object objE = this.f16697p.e(a0Var);
                            m9.t.c(objE, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            a aVar = (a) objE;
                            o0 o0Var2 = this.f16697p;
                            String strB = aVar.b();
                            if (strB == null) {
                                strB = ((a) obj2).b();
                            }
                            String str = strB;
                            c10 = '\b';
                            y8.i iVarA = aVar.a();
                            if (iVarA == null) {
                                iVarA = ((a) obj2).a();
                            }
                            o0Var2.x(a0Var, new a(str, iVarA));
                        }
                        c10 = '\b';
                    } else {
                        c10 = '\b';
                    }
                    j10 >>= c10;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public int hashCode() {
        return (((this.f16697p.hashCode() * 31) + __NativeAlias_w_51e698.a(this.f16700s)) * 31) + __NativeAlias_w_51e698.a(this.f16701t);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map mapA = this.f16698q;
        if (mapA == null) {
            mapA = this.f16697p.a();
            this.f16698q = mapA;
        }
        return mapA.entrySet().iterator();
    }

    public final boolean j(a0 a0Var) {
        return this.f16697p.c(a0Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004f A[LOOP:0: B:5:0x0011->B:18:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[SYNTHETIC] */
    public final boolean m() {
        o0 o0Var = this.f16697p;
        Object[] objArr = o0Var.f15416b;
        Object[] objArr2 = o0Var.f15417c;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            if (((a0) obj).c()) {
                                return true;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return false;
    }

    public final k p() {
        k kVar = new k();
        kVar.f16700s = this.f16700s;
        kVar.f16701t = this.f16701t;
        kVar.f16697p.t(this.f16697p);
        return kVar;
    }

    public final Object r(a0 a0Var) {
        Object objE = this.f16697p.e(a0Var);
        if (objE != null) {
            return objE;
        }
        throw new IllegalStateException("Key not present: " + a0Var + " - consider getOrElse or getOrNull");
    }

    public final a1 s() {
        return this.f16699r;
    }

    public final Object t(a0 a0Var, l9.a aVar) {
        Object objE = this.f16697p.e(a0Var);
        return objE == null ? aVar.b() : objE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007b A[DONT_INVERT, PHI: r4
  0x007b: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v5 java.lang.String) binds: [B:12:0x0042, B:19:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x007d A[LOOP:0: B:11:0x0034->B:21:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[EDGE_INSN: B:25:0x0080->B:22:0x0080 BREAK  A[LOOP:0: B:11:0x0034->B:21:0x007d], SYNTHETIC] */
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        if (this.f16700s) {
            sb2.append("");
            sb2.append("mergeDescendants=true");
            str = ", ";
        }
        if (this.f16701t) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        o0 o0Var = this.f16697p;
        Object[] objArr = o0Var.f15416b;
        Object[] objArr2 = o0Var.f15417c;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            sb2.append(str);
                            sb2.append(((a0) obj).b());
                            sb2.append(" : ");
                            sb2.append(obj2);
                            str = ", ";
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return __NativeAlias_b3_7ca6ee.a(this, null) + "{ " + ((Object) sb2) + " }";
    }

    public final Object u(a0 a0Var, l9.a aVar) {
        Object objE = this.f16697p.e(a0Var);
        return objE == null ? aVar.b() : objE;
    }

    public final o0 v() {
        return this.f16697p;
    }

    public final boolean w() {
        return this.f16701t;
    }

    public final boolean x() {
        return this.f16700s;
    }

    public final void y(k kVar) {
        o0 o0Var = kVar.f16697p;
        Object[] objArr = o0Var.f15416b;
        Object[] objArr2 = o0Var.f15417c;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        a0 a0Var = (a0) obj;
                        Object objE = this.f16697p.e(a0Var);
                        m9.t.c(a0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objD = a0Var.d(objE, obj2);
                        if (objD != null) {
                            this.f16697p.x(a0Var, objD);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void z(boolean z10) {
        this.f16701t = z10;
    }
}
