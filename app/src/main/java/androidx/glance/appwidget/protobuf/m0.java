package androidx.glance.appwidget.protobuf;

import java.util.Spliterator;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import sun.misc.Unsafe;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m0 implements y0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f4806r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f4807s = h1.A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f4808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f4809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j0 f4812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final t0 f4815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f4817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f4818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final o0 f4820m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final y f4821n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e1 f4822o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final n f4823p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e0 f4824q;

    private m0(int[] iArr, Object[] objArr, int i10, int i11, j0 j0Var, t0 t0Var, boolean z10, int[] iArr2, int i12, int i13, o0 o0Var, y yVar, e1 e1Var, n nVar, e0 e0Var) {
        this.f4808a = iArr;
        this.f4809b = objArr;
        this.f4810c = i10;
        this.f4811d = i11;
        this.f4814g = j0Var instanceof t;
        this.f4815h = t0Var;
        this.f4813f = nVar != null && nVar.e(j0Var);
        this.f4816i = z10;
        this.f4817j = iArr2;
        this.f4818k = i12;
        this.f4819l = i13;
        this.f4820m = o0Var;
        this.f4821n = yVar;
        this.f4822o = e1Var;
        this.f4823p = nVar;
        this.f4812e = j0Var;
        this.f4824q = e0Var;
    }

    private boolean A(Object obj, int i10, int i11) {
        if (this.f4824q.h(h1.z(obj, R(i10))).isEmpty()) {
            return true;
        }
        this.f4824q.c(r(i11));
        throw null;
    }

    private static boolean B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof t) {
            return ((t) obj).C();
        }
        return true;
    }

    private boolean C(Object obj, Object obj2, int i10) {
        long jY = Y(i10) & 1048575;
        return h1.w(obj, jY) == h1.w(obj2, jY);
    }

    private boolean D(Object obj, int i10, int i11) {
        return h1.w(obj, (long) (Y(i11) & 1048575)) == i10;
    }

    private static boolean E(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static long F(Object obj, long j10) {
        return h1.x(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:245:0x0703 A[Catch: all -> 0x0727, TRY_LEAVE, TryCatch #4 {all -> 0x0727, blocks: (B:243:0x06fd, B:245:0x0703), top: B:284:0x06fd }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0710 A[LOOP:2: B:248:0x070c->B:250:0x0710, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x072a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0742 A[LOOP:3: B:264:0x073e->B:266:0x0742, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:276:0x0767 A[LOOP:4: B:274:0x0763->B:276:0x0767, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:278:0x077b  */
    /* JADX WARN: Code duplicated, block: B:298:0x072d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x073b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0709 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:? A[RETURN, SYNTHETIC] */
    private void G(e1 e1Var, n nVar, Object obj, x0 x0Var, m mVar) {
        Throwable th = null;
        e1 e1Var2 = e1Var;
        Object obj2 = null;
        int i10;
        Object objO;
        m0 m0Var = this;
        n nVar2;
        Object objB;
        Object obj3;
        m mVar2;
        int i11 = 0;
        Object objO2 = null;
        int i12;
        m0 m0Var2;
        x0 x0Var2;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        m0 m0Var3 = this;
        m mVar3 = mVar;
        Object objG = null;
        while (Boolean.TRUE.booleanValue()) {
            try {
                int iW = x0Var.w();
                int iX = m0Var3.X(iW);
                if (iX >= 0) {
                    e1Var2 = e1Var;
                    Object obj8 = obj;
                    m mVar4 = mVar3;
                    obj3 = objG;
                    x0 x0Var3 = x0Var;
                    try {
                        int iK0 = m0Var3.k0(iX);
                        try {
                            switch (j0(iK0)) {
                                case 0:
                                    e1Var = e1Var2;
                                    h1.K(obj8, R(iK0), x0Var3.readDouble());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 1:
                                    e1Var = e1Var2;
                                    h1.L(obj8, R(iK0), x0Var3.readFloat());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 2:
                                    e1Var = e1Var2;
                                    h1.N(obj8, R(iK0), x0Var3.G());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 3:
                                    e1Var = e1Var2;
                                    h1.N(obj8, R(iK0), x0Var3.b());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 4:
                                    e1Var = e1Var2;
                                    h1.M(obj8, R(iK0), x0Var3.B());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 5:
                                    e1Var = e1Var2;
                                    h1.N(obj8, R(iK0), x0Var3.c());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 6:
                                    e1Var = e1Var2;
                                    h1.M(obj8, R(iK0), x0Var3.g());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 7:
                                    e1Var = e1Var2;
                                    h1.E(obj8, R(iK0), x0Var3.h());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 8:
                                    e1Var = e1Var2;
                                    m0Var3.<v.a>b0(obj8, iK0, x0Var3);
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                                    e1Var = e1Var2;
                                    j0 j0Var = (j0) m0Var3.L(obj8, iX);
                                    x0Var3.N(j0Var, m0Var3.s(iX), mVar4);
                                    m0Var3.h0(obj8, iX, j0Var);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                                    e1Var = e1Var2;
                                    h1.O(obj8, R(iK0), x0Var3.z());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                                    e1Var = e1Var2;
                                    h1.M(obj8, R(iK0), x0Var3.k());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 12:
                                    e1Var = e1Var2;
                                    int iP = x0Var3.p();
                                    m0Var3.q(iX);
                                    h1.M(obj8, R(iK0), iP);
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 13:
                                    e1Var = e1Var2;
                                    h1.M(obj8, R(iK0), x0Var3.D());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 14:
                                    e1Var = e1Var2;
                                    h1.N(obj8, R(iK0), x0Var3.i());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 15:
                                    e1Var = e1Var2;
                                    h1.M(obj8, R(iK0), x0Var3.s());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 16:
                                    e1Var = e1Var2;
                                    h1.N(obj8, R(iK0), x0Var3.t());
                                    m0Var3.e0(obj8, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 17:
                                    e1Var = e1Var2;
                                    j0 j0Var2 = (j0) m0Var3.L(obj8, iX);
                                    x0Var3.M(j0Var2, m0Var3.s(iX), mVar4);
                                    m0Var3.h0(obj8, iX, j0Var2);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 18:
                                    e1Var = e1Var2;
                                    x0Var3.F(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 19:
                                    e1Var = e1Var2;
                                    x0Var3.A(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 20:
                                    e1Var = e1Var2;
                                    x0Var3.l(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 21:
                                    e1Var = e1Var2;
                                    x0Var3.j(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 22:
                                    e1Var = e1Var2;
                                    x0Var3.n(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 23:
                                    e1Var = e1Var2;
                                    x0Var3.I(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 24:
                                    e1Var = e1Var2;
                                    x0Var3.r(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 25:
                                    e1Var = e1Var2;
                                    x0Var3.u(m0Var3.f4821n.c(obj8, R(iK0)));
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 26:
                                    obj2 = obj8;
                                    e1Var = e1Var2;
                                    try {
                                        m0Var3.<v.a>c0(obj2, iK0, x0Var3);
                                        objG = obj3;
                                    } catch (v.a unused) {
                                        objG = obj3;
                                        try {
                                            if (!e1Var.q(x0Var3)) {
                                                e1Var2 = e1Var;
                                                if (objG == null) {
                                                    try {
                                                        objG = e1Var2.<v.a>f(obj2);
                                                    } catch (Throwable caughtThrowable1) {
                                                        th = caughtThrowable1;
                                                    }
                                                }
                                                if (!e1Var2.m(objG, x0Var3, 0)) {
                                                    objO2 = objG;
                                                    for (i11 = m0Var3.f4818k; i11 < m0Var3.f4819l; i11++) {
                                                        objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                        e1Var2 = e1Var;
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                }
                                                mVar3 = mVar4;
                                                break;
                                            } else if (!x0Var3.C()) {
                                                i12 = m0Var3.f4818k;
                                                objO2 = objG;
                                                while (i12 < m0Var3.f4819l) {
                                                    e1 e1Var3 = e1Var;
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var3, obj);
                                                    i12++;
                                                    e1Var = e1Var3;
                                                }
                                                e1Var2 = e1Var;
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            e1Var2.o(obj2, objO2);
                                            return;
                                        } catch (Throwable caughtThrowable2) {
                                            th = caughtThrowable2;
                                            e1Var2 = e1Var;
                                        }
                                    }
                                    mVar3 = mVar4;
                                    break;
                                case 27:
                                    m0 m0Var4 = m0Var3;
                                    obj2 = obj8;
                                    e1Var = e1Var2;
                                    try {
                                        m0Var3 = m0Var4;
                                        try {
                                            try {
                                                m0Var3.<v.a>a0(obj2, iK0, x0Var3, m0Var4.s(iX), mVar);
                                                mVar4 = mVar;
                                                objG = obj3;
                                            } catch (v.a unused2) {
                                                mVar4 = mVar;
                                                objG = obj3;
                                                if (!e1Var.q(x0Var3)) {
                                                    e1Var2 = e1Var;
                                                    if (objG == null) {
                                                        objG = e1Var2.<v.a>f(obj2);
                                                    }
                                                    if (!e1Var2.m(objG, x0Var3, 0)) {
                                                        objO2 = objG;
                                                        while (i11 < m0Var3.f4819l) {
                                                            objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                            e1Var2 = e1Var;
                                                        }
                                                        if (objO2 == null) {
                                                            return;
                                                        }
                                                    }
                                                    mVar3 = mVar4;
                                                    break;
                                                } else if (!x0Var3.C()) {
                                                    i12 = m0Var3.f4818k;
                                                    objO2 = objG;
                                                    while (i12 < m0Var3.f4819l) {
                                                        e1 e1Var4 = e1Var;
                                                        objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var4, obj);
                                                        i12++;
                                                        e1Var = e1Var4;
                                                    }
                                                    e1Var2 = e1Var;
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                }
                                                e1Var2.o(obj2, objO2);
                                                return;
                                            }
                                            mVar3 = mVar4;
                                        } catch (Throwable caughtThrowable3) {
                                            th = caughtThrowable3;
                                            e1Var2 = e1Var;
                                            objG = obj3;
                                            i10 = m0Var3.f4818k;
                                            objO = objG;
                                            while (i10 < m0Var3.f4819l) {
                                                objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                                e1Var2 = e1Var;
                                                i10++;
                                                m0Var3 = this;
                                            }
                                            if (objO != null) {
                                                e1Var2.o(obj2, objO);
                                            }
                                            m0.<v.a>sneakyThrow(th);
                                            return;
                                        }
                                    } catch (v.a unused3) {
                                        m0Var3 = m0Var4;
                                        x0Var3 = x0Var3;
                                        mVar4 = mVar;
                                        objG = obj3;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else {
                                            if (!x0Var3.C()) {
                                                i12 = m0Var3.f4818k;
                                                objO2 = objG;
                                                while (i12 < m0Var3.f4819l) {
                                                    e1 e1Var5 = e1Var;
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var5, obj);
                                                    i12++;
                                                    e1Var = e1Var5;
                                                }
                                                e1Var2 = e1Var;
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        }
                                    }
                                    break;
                                case 28:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    e1Var = e1Var2;
                                    x0Var2.E(m0Var2.f4821n.c(obj8, R(iK0)));
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 29:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj2 = obj8;
                                    e1Var = e1Var2;
                                    try {
                                        try {
                                            x0Var2.f(m0Var2.f4821n.c(obj2, R(iK0)));
                                            m0Var3 = m0Var2;
                                            mVar4 = mVar;
                                            objG = obj3;
                                        } catch (Throwable caughtThrowable4) {
                                            th = caughtThrowable4;
                                            m0Var3 = m0Var2;
                                            e1Var2 = e1Var;
                                            objG = obj3;
                                            i10 = m0Var3.f4818k;
                                            objO = objG;
                                            while (i10 < m0Var3.f4819l) {
                                                objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                                e1Var2 = e1Var;
                                                i10++;
                                                m0Var3 = this;
                                            }
                                            if (objO != null) {
                                                e1Var2.o(obj2, objO);
                                            }
                                            m0.<v.a>sneakyThrow(th);
                                            return;
                                        }
                                    } catch (v.a unused4) {
                                        m0Var3 = m0Var2;
                                        objG = obj3;
                                        x0Var3 = x0Var2;
                                        mVar4 = mVar;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var6 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var6, obj);
                                                i12++;
                                                e1Var = e1Var6;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    }
                                    mVar3 = mVar4;
                                    break;
                                case 30 /* 30 */:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj2 = obj8;
                                    try {
                                        List listC = m0Var2.f4821n.c(obj2, R(iK0));
                                        x0Var2.o(listC);
                                        m0Var2.q(iX);
                                        obj4 = obj2;
                                        objG = obj3;
                                        e1Var2 = e1Var;
                                        try {
                                            objG = a1.<v.a>z(obj4, iW, listC, null, objG, e1Var2);
                                            e1Var = e1Var2;
                                            m0Var3 = m0Var2;
                                            mVar4 = mVar;
                                        } catch (v.a unused5) {
                                            e1Var = e1Var2;
                                            obj2 = obj4;
                                            m0Var3 = m0Var2;
                                            x0Var3 = x0Var2;
                                            mVar4 = mVar;
                                            if (!e1Var.q(x0Var3)) {
                                                e1Var2 = e1Var;
                                                if (objG == null) {
                                                    objG = e1Var2.<v.a>f(obj2);
                                                }
                                                if (!e1Var2.m(objG, x0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < m0Var3.f4819l) {
                                                        objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                        e1Var2 = e1Var;
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                }
                                                mVar3 = mVar4;
                                                break;
                                            } else if (!x0Var3.C()) {
                                                i12 = m0Var3.f4818k;
                                                objO2 = objG;
                                                while (i12 < m0Var3.f4819l) {
                                                    e1 e1Var7 = e1Var;
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var7, obj);
                                                    i12++;
                                                    e1Var = e1Var7;
                                                }
                                                e1Var2 = e1Var;
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            e1Var2.o(obj2, objO2);
                                            return;
                                        } catch (Throwable caughtThrowable5) {
                                            th = caughtThrowable5;
                                            obj2 = obj4;
                                            m0Var3 = m0Var2;
                                        }
                                    } catch (v.a unused6) {
                                        e1Var = e1Var;
                                        obj3 = obj3;
                                        m0Var3 = m0Var2;
                                        objG = obj3;
                                        x0Var3 = x0Var2;
                                        mVar4 = mVar;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var8 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var8, obj);
                                                i12++;
                                                e1Var = e1Var8;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    } catch (Throwable caughtThrowable6) {
                                        th = caughtThrowable6;
                                        e1Var = e1Var;
                                        obj3 = obj3;
                                        m0Var3 = m0Var2;
                                        e1Var2 = e1Var;
                                        objG = obj3;
                                    }
                                    mVar3 = mVar4;
                                    break;
                                case 31:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.d(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 32:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.m(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 33:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.a(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 34:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.e(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 35:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.F(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 36:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.A(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 37:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.l(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 38:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.j(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 39:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.n(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 40:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.I(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 41:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.r(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 42:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj5 = obj3;
                                    x0Var2.u(m0Var2.f4821n.c(obj8, R(iK0)));
                                    e1Var = e1Var;
                                    obj3 = obj5;
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 43:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj2 = obj8;
                                    obj5 = obj3;
                                    try {
                                        x0Var2.f(m0Var2.f4821n.c(obj2, R(iK0)));
                                        e1Var = e1Var;
                                        obj3 = obj5;
                                        m0Var3 = m0Var2;
                                        mVar4 = mVar;
                                        objG = obj3;
                                    } catch (v.a unused7) {
                                        objG = obj5;
                                        m0Var3 = m0Var2;
                                        x0Var3 = x0Var2;
                                        mVar4 = mVar;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var9 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var9, obj);
                                                i12++;
                                                e1Var = e1Var9;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    } catch (Throwable caughtThrowable7) {
                                        th = caughtThrowable7;
                                        objG = obj5;
                                        m0Var3 = m0Var2;
                                        e1Var2 = e1Var;
                                        i10 = m0Var3.f4818k;
                                        objO = objG;
                                        while (i10 < m0Var3.f4819l) {
                                            objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                            e1Var2 = e1Var;
                                            i10++;
                                            m0Var3 = this;
                                        }
                                        if (objO != null) {
                                            e1Var2.o(obj2, objO);
                                        }
                                        m0.<RuntimeException>sneakyThrow(th);
                                        return;
                                    }
                                    mVar3 = mVar4;
                                    break;
                                case 44:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj4 = obj8;
                                    try {
                                        List listC2 = m0Var2.f4821n.c(obj4, R(iK0));
                                        x0Var2.o(listC2);
                                        m0Var2.q(iX);
                                        objG = obj3;
                                        try {
                                            objG = a1.<v.a>z(obj4, iW, listC2, null, objG, e1Var2);
                                            e1Var = e1Var;
                                            m0Var3 = m0Var2;
                                            mVar4 = mVar;
                                        } catch (v.a unused8) {
                                            e1Var = e1Var;
                                            obj2 = obj4;
                                            m0Var3 = m0Var2;
                                            x0Var3 = x0Var2;
                                            mVar4 = mVar;
                                            if (!e1Var.q(x0Var3)) {
                                                e1Var2 = e1Var;
                                                if (objG == null) {
                                                    objG = e1Var2.<v.a>f(obj2);
                                                }
                                                if (!e1Var2.m(objG, x0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < m0Var3.f4819l) {
                                                        objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                        e1Var2 = e1Var;
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                }
                                                mVar3 = mVar4;
                                                break;
                                            } else if (!x0Var3.C()) {
                                                i12 = m0Var3.f4818k;
                                                objO2 = objG;
                                                while (i12 < m0Var3.f4819l) {
                                                    e1 e1Var10 = e1Var;
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var10, obj);
                                                    i12++;
                                                    e1Var = e1Var10;
                                                }
                                                e1Var2 = e1Var;
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            e1Var2.o(obj2, objO2);
                                            return;
                                        } catch (Throwable caughtThrowable8) {
                                            th = caughtThrowable8;
                                            obj2 = obj4;
                                            m0Var3 = m0Var2;
                                            e1Var2 = e1Var;
                                            i10 = m0Var3.f4818k;
                                            objO = objG;
                                            while (i10 < m0Var3.f4819l) {
                                                objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                                e1Var2 = e1Var;
                                                i10++;
                                                m0Var3 = this;
                                            }
                                            if (objO != null) {
                                                e1Var2.o(obj2, objO);
                                            }
                                            m0.<RuntimeException>sneakyThrow(th);
                                            return;
                                        }
                                    } catch (v.a unused9) {
                                        obj5 = obj3;
                                        obj2 = obj4;
                                        objG = obj5;
                                        m0Var3 = m0Var2;
                                        x0Var3 = x0Var2;
                                        mVar4 = mVar;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var11 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var11, obj);
                                                i12++;
                                                e1Var = e1Var11;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    } catch (Throwable caughtThrowable9) {
                                        th = caughtThrowable9;
                                        obj2 = obj4;
                                        obj5 = obj3;
                                        objG = obj5;
                                        m0Var3 = m0Var2;
                                        e1Var2 = e1Var;
                                        i10 = m0Var3.f4818k;
                                        objO = objG;
                                        while (i10 < m0Var3.f4819l) {
                                            objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                            e1Var2 = e1Var;
                                            i10++;
                                            m0Var3 = this;
                                        }
                                        if (objO != null) {
                                            e1Var2.o(obj2, objO);
                                        }
                                        m0.<RuntimeException>sneakyThrow(th);
                                        return;
                                    }
                                    mVar3 = mVar4;
                                    break;
                                case 45:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj6 = obj8;
                                    e1Var = e1Var2;
                                    x0Var2.d(m0Var2.f4821n.c(obj6, R(iK0)));
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 46:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj6 = obj8;
                                    e1Var = e1Var2;
                                    x0Var2.m(m0Var2.f4821n.c(obj6, R(iK0)));
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 47:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj6 = obj8;
                                    e1Var = e1Var2;
                                    x0Var2.a(m0Var2.f4821n.c(obj6, R(iK0)));
                                    m0Var3 = m0Var2;
                                    mVar4 = mVar;
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 48:
                                    m0Var2 = m0Var3;
                                    x0Var2 = x0Var3;
                                    obj6 = obj8;
                                    e1Var = e1Var2;
                                    try {
                                        x0Var2.e(m0Var2.f4821n.c(obj6, R(iK0)));
                                        m0Var3 = m0Var2;
                                        mVar4 = mVar;
                                        objG = obj3;
                                    } catch (v.a unused10) {
                                        obj2 = obj6;
                                        m0Var3 = m0Var2;
                                        objG = obj3;
                                        x0Var3 = x0Var2;
                                        mVar4 = mVar;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var12 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var12, obj);
                                                i12++;
                                                e1Var = e1Var12;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    } catch (Throwable caughtThrowable10) {
                                        th = caughtThrowable10;
                                        obj2 = obj6;
                                        m0Var3 = m0Var2;
                                        e1Var2 = e1Var;
                                        objG = obj3;
                                        i10 = m0Var3.f4818k;
                                        objO = objG;
                                        while (i10 < m0Var3.f4819l) {
                                            objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                            e1Var2 = e1Var;
                                            i10++;
                                            m0Var3 = this;
                                        }
                                        if (objO != null) {
                                            e1Var2.o(obj2, objO);
                                        }
                                        m0.<RuntimeException>sneakyThrow(th);
                                        return;
                                    }
                                    mVar3 = mVar4;
                                    break;
                                case 49:
                                    e1Var = e1Var2;
                                    try {
                                        obj2 = obj;
                                        try {
                                            m0Var3.<v.a>Z(obj2, R(iK0), x0Var, m0Var3.s(iX), mVar);
                                            m0Var2 = m0Var3;
                                            obj6 = obj2;
                                            x0Var2 = x0Var;
                                            m0Var3 = m0Var2;
                                            mVar4 = mVar;
                                            objG = obj3;
                                        } catch (v.a unused11) {
                                            mVar4 = mVar;
                                            x0Var3 = x0Var;
                                            objG = obj3;
                                            if (!e1Var.q(x0Var3)) {
                                                e1Var2 = e1Var;
                                                if (objG == null) {
                                                    objG = e1Var2.<v.a>f(obj2);
                                                }
                                                if (!e1Var2.m(objG, x0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < m0Var3.f4819l) {
                                                        objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                        e1Var2 = e1Var;
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                }
                                                mVar3 = mVar4;
                                                break;
                                            } else if (!x0Var3.C()) {
                                                i12 = m0Var3.f4818k;
                                                objO2 = objG;
                                                while (i12 < m0Var3.f4819l) {
                                                    e1 e1Var13 = e1Var;
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var13, obj);
                                                    i12++;
                                                    e1Var = e1Var13;
                                                }
                                                e1Var2 = e1Var;
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            e1Var2.o(obj2, objO2);
                                            return;
                                        } catch (Throwable caughtThrowable11) {
                                            th = caughtThrowable11;
                                            m0Var2 = m0Var3;
                                            m0Var3 = m0Var2;
                                            e1Var2 = e1Var;
                                            objG = obj3;
                                            i10 = m0Var3.f4818k;
                                            objO = objG;
                                            while (i10 < m0Var3.f4819l) {
                                                objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                                e1Var2 = e1Var;
                                                i10++;
                                                m0Var3 = this;
                                            }
                                            if (objO != null) {
                                                e1Var2.o(obj2, objO);
                                            }
                                            m0.<RuntimeException>sneakyThrow(th);
                                            return;
                                        }
                                        mVar3 = mVar4;
                                    } catch (Throwable caughtThrowable12) {
                                        th = caughtThrowable12;
                                        m0Var2 = m0Var3;
                                        obj6 = obj;
                                        obj2 = obj6;
                                        m0Var3 = m0Var2;
                                        e1Var2 = e1Var;
                                        objG = obj3;
                                        i10 = m0Var3.f4818k;
                                        objO = objG;
                                        while (i10 < m0Var3.f4819l) {
                                            objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                            e1Var2 = e1Var;
                                            i10++;
                                            m0Var3 = this;
                                        }
                                        if (objO != null) {
                                            e1Var2.o(obj2, objO);
                                        }
                                        m0.<RuntimeException>sneakyThrow(th);
                                        return;
                                    }
                                    break;
                                case 50:
                                    e1Var = e1Var2;
                                    try {
                                        try {
                                            m0Var3.<v.a>H(obj8, iX, m0Var3.r(iX), mVar4, x0Var);
                                            mVar4 = mVar;
                                            objG = obj3;
                                        } catch (Throwable caughtThrowable13) {
                                            th = caughtThrowable13;
                                            obj2 = obj;
                                            e1Var2 = e1Var;
                                            objG = obj3;
                                            i10 = m0Var3.f4818k;
                                            objO = objG;
                                            while (i10 < m0Var3.f4819l) {
                                                objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                                e1Var2 = e1Var;
                                                i10++;
                                                m0Var3 = this;
                                            }
                                            if (objO != null) {
                                                e1Var2.o(obj2, objO);
                                            }
                                            m0.<v.a>sneakyThrow(th);
                                            return;
                                        }
                                    } catch (v.a unused12) {
                                        obj2 = obj;
                                        x0Var3 = x0Var;
                                        mVar4 = mVar;
                                        objG = obj3;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var14 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var14, obj);
                                                i12++;
                                                e1Var = e1Var14;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    }
                                    mVar3 = mVar4;
                                    break;
                                case 51:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Double.valueOf(x0Var3.readDouble()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 52:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Float.valueOf(x0Var3.readFloat()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 53:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Long.valueOf(x0Var3.G()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 54:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Long.valueOf(x0Var3.b()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 55:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Integer.valueOf(x0Var3.B()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 56:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Long.valueOf(x0Var3.c()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 57:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Integer.valueOf(x0Var3.g()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 58:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Boolean.valueOf(x0Var3.h()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 59:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    m0Var3.<v.a>b0(obj7, iK0, x0Var3);
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 60:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    j0 j0Var3 = (j0) m0Var3.M(obj7, iW, iX);
                                    x0Var3.N(j0Var3, m0Var3.s(iX), mVar4);
                                    m0Var3.i0(obj7, iW, iX, j0Var3);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 61:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), x0Var3.z());
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 62:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Integer.valueOf(x0Var3.k()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 63:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    int iP2 = x0Var3.p();
                                    m0Var3.q(iX);
                                    h1.O(obj7, R(iK0), Integer.valueOf(iP2));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 64:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Integer.valueOf(x0Var3.D()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 65:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Long.valueOf(x0Var3.i()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 66:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Integer.valueOf(x0Var3.s()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 67:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    h1.O(obj7, R(iK0), Long.valueOf(x0Var3.t()));
                                    m0Var3.f0(obj7, iW, iX);
                                    objG = obj3;
                                    mVar3 = mVar4;
                                    break;
                                case 68:
                                    e1Var = e1Var2;
                                    obj7 = obj8;
                                    try {
                                        j0 j0Var4 = (j0) m0Var3.M(obj7, iW, iX);
                                        x0Var3.M(j0Var4, m0Var3.s(iX), mVar4);
                                        m0Var3.i0(obj7, iW, iX, j0Var4);
                                        objG = obj3;
                                    } catch (v.a unused13) {
                                        obj2 = obj7;
                                        objG = obj3;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var15 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var15, obj);
                                                i12++;
                                                e1Var = e1Var15;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    } catch (Throwable caughtThrowable14) {
                                        th = caughtThrowable14;
                                        obj2 = obj7;
                                        e1Var2 = e1Var;
                                        objG = obj3;
                                        i10 = m0Var3.f4818k;
                                        objO = objG;
                                        while (i10 < m0Var3.f4819l) {
                                            objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                            e1Var2 = e1Var;
                                            i10++;
                                            m0Var3 = this;
                                        }
                                        if (objO != null) {
                                            e1Var2.o(obj2, objO);
                                        }
                                        m0.<RuntimeException>sneakyThrow(th);
                                        return;
                                    }
                                    mVar3 = mVar4;
                                    break;
                                default:
                                    if (obj3 == null) {
                                        try {
                                            objG = e1Var2.<v.a>f(obj8);
                                        } catch (v.a unused14) {
                                            obj2 = obj8;
                                            objG = obj3;
                                            e1Var = e1Var2;
                                            if (!e1Var.q(x0Var3)) {
                                                e1Var2 = e1Var;
                                                if (objG == null) {
                                                    objG = e1Var2.<v.a>f(obj2);
                                                }
                                                if (!e1Var2.m(objG, x0Var3, 0)) {
                                                    objO2 = objG;
                                                    while (i11 < m0Var3.f4819l) {
                                                        objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                        e1Var2 = e1Var;
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                }
                                                mVar3 = mVar4;
                                                break;
                                            } else {
                                                if (!x0Var3.C()) {
                                                    i12 = m0Var3.f4818k;
                                                    objO2 = objG;
                                                    while (i12 < m0Var3.f4819l) {
                                                        e1 e1Var16 = e1Var;
                                                        objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var16, obj);
                                                        i12++;
                                                        e1Var = e1Var16;
                                                    }
                                                    e1Var2 = e1Var;
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                }
                                                mVar3 = mVar4;
                                                break;
                                            }
                                        }
                                    } else {
                                        objG = obj3;
                                    }
                                    try {
                                        if (!e1Var2.m(objG, x0Var3, 0)) {
                                            int i13 = m0Var3.f4818k;
                                            Object objO3 = objG;
                                            while (i13 < m0Var3.f4819l) {
                                                Object obj9 = obj8;
                                                objO3 = m0Var3.o(obj9, m0Var3.f4817j[i13], objO3, e1Var, obj);
                                                i13++;
                                                obj8 = obj9;
                                                e1Var2 = e1Var;
                                            }
                                            Object obj10 = obj8;
                                            e1 e1Var17 = e1Var2;
                                            if (objO3 != null) {
                                                e1Var17.o(obj10, objO3);
                                                return;
                                            }
                                            return;
                                        }
                                        e1Var = e1Var2;
                                        mVar3 = mVar4;
                                    } catch (v.a unused15) {
                                        e1Var = e1Var2;
                                        obj2 = obj8;
                                        if (!e1Var.q(x0Var3)) {
                                            e1Var2 = e1Var;
                                            if (objG == null) {
                                                objG = e1Var2.<v.a>f(obj2);
                                            }
                                            if (!e1Var2.m(objG, x0Var3, 0)) {
                                                objO2 = objG;
                                                while (i11 < m0Var3.f4819l) {
                                                    objO2 = m0Var3.o(obj2, m0Var3.f4817j[i11], objO2, e1Var, obj);
                                                    e1Var2 = e1Var;
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                            }
                                            mVar3 = mVar4;
                                            break;
                                        } else if (!x0Var3.C()) {
                                            i12 = m0Var3.f4818k;
                                            objO2 = objG;
                                            while (i12 < m0Var3.f4819l) {
                                                e1 e1Var18 = e1Var;
                                                objO2 = m0Var3.o(obj2, m0Var3.f4817j[i12], objO2, e1Var18, obj);
                                                i12++;
                                                e1Var = e1Var18;
                                            }
                                            e1Var2 = e1Var;
                                            if (objO2 == null) {
                                                return;
                                            }
                                        }
                                        e1Var2.o(obj2, objO2);
                                        return;
                                    } catch (Throwable caughtThrowable15) {
                                        th = caughtThrowable15;
                                        e1Var = e1Var2;
                                        obj2 = obj8;
                                        e1Var2 = e1Var;
                                        i10 = m0Var3.f4818k;
                                        objO = objG;
                                        while (i10 < m0Var3.f4819l) {
                                            objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                            e1Var2 = e1Var;
                                            i10++;
                                            m0Var3 = this;
                                        }
                                        if (objO != null) {
                                            e1Var2.o(obj2, objO);
                                        }
                                        m0.<RuntimeException>sneakyThrow(th);
                                        return;
                                    }
                                    break;
                            }
                        } catch (v.a unused16) {
                            obj2 = obj8;
                            e1Var = e1Var2;
                        } catch (Throwable caughtThrowable16) {
                            th = caughtThrowable16;
                            obj2 = obj8;
                        }
                    } catch (Throwable caughtThrowable17) {
                        th = caughtThrowable17;
                        obj2 = obj8;
                    }
                } else {
                    if (iW == Integer.MAX_VALUE) {
                        int i14 = m0Var3.f4818k;
                        Object objO4 = objG;
                        while (i14 < m0Var3.f4819l) {
                            objO4 = m0Var3.o(obj, m0Var3.f4817j[i14], objO4, e1Var, obj);
                            i14++;
                            m0Var3 = m0Var3;
                        }
                        if (objO4 != null) {
                            e1Var.o(obj, objO4);
                        }
                        return;
                    }
                    e1Var2 = e1Var;
                    m0Var = m0Var3;
                    try {
                        if (m0Var.f4813f) {
                            nVar2 = nVar;
                            objB = nVar2.b(mVar3, m0Var.f4812e, iW);
                        } else {
                            nVar2 = nVar;
                            objB = null;
                        }
                        if (objB != null) {
                            Object obj11 = objG;
                            try {
                                try {
                                    objG = nVar2.g(obj, x0Var, objB, mVar3, nVar.d(obj), obj11, e1Var);
                                    mVar2 = mVar3;
                                    mVar3 = mVar2;
                                    m0Var3 = m0Var;
                                } catch (Throwable caughtThrowable18) {
                                    th = caughtThrowable18;
                                    obj2 = obj;
                                    obj3 = obj11;
                                    e1Var2 = e1Var;
                                    m0Var3 = m0Var;
                                    objG = obj3;
                                    i10 = m0Var3.f4818k;
                                    objO = objG;
                                    while (i10 < m0Var3.f4819l) {
                                        objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                        e1Var2 = e1Var;
                                        i10++;
                                        m0Var3 = this;
                                    }
                                    if (objO != null) {
                                        e1Var2.o(obj2, objO);
                                    }
                                    m0.<RuntimeException>sneakyThrow(th);
                                    return;
                                }
                            } catch (Throwable caughtThrowable19) {
                                th = caughtThrowable19;
                                obj2 = obj;
                                obj3 = obj11;
                                e1Var2 = e1Var;
                            }
                        } else {
                            obj2 = obj;
                            mVar2 = mVar3;
                            obj3 = objG;
                            try {
                                if (e1Var2.q(x0Var)) {
                                    try {
                                        if (x0Var.C()) {
                                            mVar3 = mVar2;
                                            m0Var3 = m0Var;
                                            objG = obj3;
                                        } else {
                                            objG = obj3;
                                        }
                                    } catch (Throwable caughtThrowable20) {
                                        th = caughtThrowable20;
                                        m0Var3 = m0Var;
                                        objG = obj3;
                                        i10 = m0Var3.f4818k;
                                        objO = objG;
                                        while (i10 < m0Var3.f4819l) {
                                            objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                                            e1Var2 = e1Var;
                                            i10++;
                                            m0Var3 = this;
                                        }
                                        if (objO != null) {
                                            e1Var2.o(obj2, objO);
                                        }
                                        m0.<RuntimeException>sneakyThrow(th);
                                        return;
                                    }
                                } else {
                                    objG = obj3 == null ? e1Var2.<v.a>f(obj2) : obj3;
                                    try {
                                        if (!e1Var2.m(objG, x0Var, 0)) {
                                        }
                                        mVar3 = mVar2;
                                        m0Var3 = m0Var;
                                    } catch (Throwable caughtThrowable21) {
                                        th = caughtThrowable21;
                                        m0Var3 = m0Var;
                                    }
                                }
                            } catch (Throwable caughtThrowable22) {
                                th = caughtThrowable22;
                                m0Var3 = m0Var;
                                objG = obj3;
                            }
                        }
                    } catch (Throwable caughtThrowable23) {
                        th = caughtThrowable23;
                        m0Var3 = m0Var;
                        obj2 = obj;
                    }
                }
            } catch (Throwable caughtThrowable24) {
                th = caughtThrowable24;
                e1Var2 = e1Var;
                obj2 = obj;
            }
            i10 = m0Var3.f4818k;
            objO = objG;
            while (i10 < m0Var3.f4819l) {
                objO = m0Var3.o(obj2, m0Var3.f4817j[i10], objO, e1Var, obj);
                e1Var2 = e1Var;
                i10++;
                m0Var3 = this;
            }
            if (objO != null) {
                e1Var2.o(obj2, objO);
            }
            m0.<RuntimeException>sneakyThrow(th);
            return;
        }
        int i15 = m0Var.f4818k;
        Object objO5 = objG;
        while (i15 < m0Var.f4819l) {
            m0 m0Var5 = m0Var;
            objO5 = m0Var5.o(obj2, m0Var.f4817j[i15], objO5, e1Var, obj);
            e1Var2 = e1Var;
            i15++;
            m0Var = m0Var5;
        }
        if (objO5 != null) {
            e1Var2.o(obj2, objO5);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    private final <T extends java.io.IOException> void H(Object obj, int i10, Object obj2, m mVar, x0 x0Var) throws T {
        long jR = R(k0(i10));
        Object objZ = h1.z(obj, jR);
        if (objZ == null) {
            objZ = this.f4824q.e(obj2);
            h1.O(obj, jR, objZ);
        } else if (this.f4824q.g(objZ)) {
            Object objE = this.f4824q.e(obj2);
            this.f4824q.a(objE, objZ);
            h1.O(obj, jR, objE);
            objZ = objE;
        }
        Map mapD = this.f4824q.d(objZ);
        this.f4824q.c(obj2);
        x0Var.<T>J(mapD, null, mVar);
    
    }

    private void I(Object obj, Object obj2, int i10) {
        if (w(obj2, i10)) {
            long jR = R(k0(i10));
            Unsafe unsafe = f4807s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i10) + " is present but null: " + obj2);
            }
            y0 y0VarS = s(i10);
            if (!w(obj, i10)) {
                if (B(object)) {
                    Object objF = y0VarS.f();
                    y0VarS.a(objF, object);
                    unsafe.putObject(obj, jR, objF);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                e0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objF2 = y0VarS.f();
                y0VarS.a(objF2, object2);
                unsafe.putObject(obj, jR, objF2);
                object2 = objF2;
            }
            y0VarS.a(object2, object);
        }
    }

    private void J(Object obj, Object obj2, int i10) {
        int iQ = Q(i10);
        if (D(obj2, iQ, i10)) {
            long jR = R(k0(i10));
            Unsafe unsafe = f4807s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i10) + " is present but null: " + obj2);
            }
            y0 y0VarS = s(i10);
            if (!D(obj, iQ, i10)) {
                if (B(object)) {
                    Object objF = y0VarS.f();
                    y0VarS.a(objF, object);
                    unsafe.putObject(obj, jR, objF);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                f0(obj, iQ, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objF2 = y0VarS.f();
                y0VarS.a(objF2, object2);
                unsafe.putObject(obj, jR, objF2);
                object2 = objF2;
            }
            y0VarS.a(object2, object);
        }
    }

    private void K(Object obj, Object obj2, int i10) {
        int iK0 = k0(i10);
        long jR = R(iK0);
        int iQ = Q(i10);
        switch (j0(iK0)) {
            case 0:
                if (w(obj2, i10)) {
                    h1.K(obj, jR, h1.u(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 1:
                if (w(obj2, i10)) {
                    h1.L(obj, jR, h1.v(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 2:
                if (w(obj2, i10)) {
                    h1.N(obj, jR, h1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 3:
                if (w(obj2, i10)) {
                    h1.N(obj, jR, h1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 4:
                if (w(obj2, i10)) {
                    h1.M(obj, jR, h1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 5:
                if (w(obj2, i10)) {
                    h1.N(obj, jR, h1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 6:
                if (w(obj2, i10)) {
                    h1.M(obj, jR, h1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 7:
                if (w(obj2, i10)) {
                    h1.E(obj, jR, h1.p(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 8:
                if (w(obj2, i10)) {
                    h1.O(obj, jR, h1.z(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                I(obj, obj2, i10);
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                if (w(obj2, i10)) {
                    h1.O(obj, jR, h1.z(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                if (w(obj2, i10)) {
                    h1.M(obj, jR, h1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 12:
                if (w(obj2, i10)) {
                    h1.M(obj, jR, h1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 13:
                if (w(obj2, i10)) {
                    h1.M(obj, jR, h1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 14:
                if (w(obj2, i10)) {
                    h1.N(obj, jR, h1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 15:
                if (w(obj2, i10)) {
                    h1.M(obj, jR, h1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 16:
                if (w(obj2, i10)) {
                    h1.N(obj, jR, h1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 17:
                I(obj, obj2, i10);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f4821n.a(obj, obj2, jR);
                break;
            case 50:
                a1.E(this.f4824q, obj, obj2, jR);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (D(obj2, iQ, i10)) {
                    h1.O(obj, jR, h1.z(obj2, jR));
                    f0(obj, iQ, i10);
                }
                break;
            case 60:
                J(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (D(obj2, iQ, i10)) {
                    h1.O(obj, jR, h1.z(obj2, jR));
                    f0(obj, iQ, i10);
                }
                break;
            case 68:
                J(obj, obj2, i10);
                break;
        }
    }

    private Object L(Object obj, int i10) {
        y0 y0VarS = s(i10);
        long jR = R(k0(i10));
        if (!w(obj, i10)) {
            return y0VarS.f();
        }
        Object object = f4807s.getObject(obj, jR);
        if (B(object)) {
            return object;
        }
        Object objF = y0VarS.f();
        if (object != null) {
            y0VarS.a(objF, object);
        }
        return objF;
    }

    private Object M(Object obj, int i10, int i11) {
        y0 y0VarS = s(i11);
        if (!D(obj, i10, i11)) {
            return y0VarS.f();
        }
        Object object = f4807s.getObject(obj, R(k0(i11)));
        if (B(object)) {
            return object;
        }
        Object objF = y0VarS.f();
        if (object != null) {
            y0VarS.a(objF, object);
        }
        return objF;
    }

    static m0 N(Class cls, h0 h0Var, o0 o0Var, y yVar, e1 e1Var, n nVar, e0 e0Var) {
        if (h0Var instanceof w0) {
            return P((w0) h0Var, o0Var, yVar, e1Var, nVar, e0Var);
        }
        androidx.appcompat.app.g0.a(h0Var);
        return O(null, o0Var, yVar, e1Var, nVar, e0Var);
    }

    static m0 O(b1 b1Var, o0 o0Var, y yVar, e1 e1Var, n nVar, e0 e0Var) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0250  */
    /* JADX WARN: Code duplicated, block: B:122:0x0253  */
    /* JADX WARN: Code duplicated, block: B:125:0x026a  */
    /* JADX WARN: Code duplicated, block: B:126:0x026d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0325  */
    /* JADX WARN: Code duplicated, block: B:179:0x0374  */
    /* JADX WARN: Code duplicated, block: B:182:0x0381  */
    static m0 P(w0 w0Var, o0 o0Var, y yVar, e1 e1Var, n nVar, e0 e0Var) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28 = 0;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        Field fieldD0;
        char cCharAt9;
        int i31 = 0;
        int i32 = 0;
        int i33;
        Object obj;
        Field fieldD1;
        int i34;
        Object obj2;
        Field fieldD2;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        String strE = w0Var.e();
        int length = strE.length();
        char c10 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i10 = i39 + 1;
                if (strE.charAt(i39) < 55296) {
                    break;
                }
                i39 = i10;
            }
        } else {
            i10 = 1;
        }
        int i40 = i10 + 1;
        int iCharAt2 = strE.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i41 = iCharAt2 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                cCharAt13 = strE.charAt(i40);
                if (cCharAt13 < 55296) {
                    break;
                }
                i41 |= (cCharAt13 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            iCharAt2 = i41 | (cCharAt13 << i42);
            i40 = i38;
        }
        if (iCharAt2 == 0) {
            iArr = f4806r;
            i14 = 0;
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i16 = 0;
            i11 = 0;
            i15 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt3 = strE.charAt(i40);
            if (iCharAt3 >= 55296) {
                int i44 = iCharAt3 & 8191;
                int i45 = 13;
                while (true) {
                    i24 = i43 + 1;
                    cCharAt8 = strE.charAt(i43);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i24;
                }
                iCharAt3 = i44 | (cCharAt8 << i45);
                i43 = i24;
            }
            int i46 = i43 + 1;
            int iCharAt4 = strE.charAt(i43);
            if (iCharAt4 >= 55296) {
                int i47 = iCharAt4 & 8191;
                int i48 = 13;
                while (true) {
                    i23 = i46 + 1;
                    cCharAt7 = strE.charAt(i46);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i23;
                }
                iCharAt4 = i47 | (cCharAt7 << i48);
                i46 = i23;
            }
            int i49 = i46 + 1;
            int iCharAt5 = strE.charAt(i46);
            if (iCharAt5 >= 55296) {
                int i50 = iCharAt5 & 8191;
                int i51 = 13;
                while (true) {
                    i22 = i49 + 1;
                    cCharAt6 = strE.charAt(i49);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i22;
                }
                iCharAt5 = i50 | (cCharAt6 << i51);
                i49 = i22;
            }
            int i52 = i49 + 1;
            int iCharAt6 = strE.charAt(i49);
            if (iCharAt6 >= 55296) {
                int i53 = iCharAt6 & 8191;
                int i54 = 13;
                while (true) {
                    i21 = i52 + 1;
                    cCharAt5 = strE.charAt(i52);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i21;
                }
                iCharAt6 = i53 | (cCharAt5 << i54);
                i52 = i21;
            }
            int i55 = i52 + 1;
            iCharAt = strE.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i20 = i55 + 1;
                    cCharAt4 = strE.charAt(i55);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i20;
                }
                iCharAt = i56 | (cCharAt4 << i57);
                i55 = i20;
            }
            int i58 = i55 + 1;
            int iCharAt7 = strE.charAt(i55);
            if (iCharAt7 >= 55296) {
                int i59 = iCharAt7 & 8191;
                int i60 = 13;
                while (true) {
                    i19 = i58 + 1;
                    cCharAt3 = strE.charAt(i58);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i19;
                }
                iCharAt7 = i59 | (cCharAt3 << i60);
                i58 = i19;
            }
            int i61 = i58 + 1;
            int iCharAt8 = strE.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i18 = i61 + 1;
                    cCharAt2 = strE.charAt(i61);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i18;
                }
                iCharAt8 = i62 | (cCharAt2 << i63);
                i61 = i18;
            }
            int i64 = i61 + 1;
            int iCharAt9 = strE.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = 13;
                while (true) {
                    i17 = i64 + 1;
                    cCharAt = strE.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i17;
                }
                iCharAt9 = i65 | (cCharAt << i66);
                i64 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i11 = (iCharAt3 * 2) + iCharAt4;
            int i67 = iCharAt7;
            i12 = iCharAt5;
            i13 = i67;
            i14 = iCharAt3;
            iArr = iArr2;
            i15 = iCharAt9;
            i40 = i64;
            i16 = iCharAt6;
        }
        Unsafe unsafe = f4807s;
        Object[] objArrD = w0Var.d();
        Class<?> cls = w0Var.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i68 = i15 + i13;
        int i69 = i68;
        int i70 = i15;
        int i71 = 0;
        int i72 = 0;
        while (i40 < length) {
            int i73 = i40 + 1;
            int iCharAt10 = strE.charAt(i40);
            if (iCharAt10 >= c10) {
                int i74 = iCharAt10 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i37 = i75 + 1;
                    cCharAt12 = strE.charAt(i75);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i74 |= (cCharAt12 & 8191) << i76;
                    i76 += 13;
                    i75 = i37;
                }
                iCharAt10 = i74 | (cCharAt12 << i76);
                i25 = i37;
            } else {
                i25 = i73;
            }
            int i77 = i25 + 1;
            int iCharAt11 = strE.charAt(i25);
            if (iCharAt11 >= c10) {
                int i78 = iCharAt11 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i36 = i79 + 1;
                    cCharAt11 = strE.charAt(i79);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i78 |= (cCharAt11 & 8191) << i80;
                    i80 += 13;
                    i79 = i36;
                }
                iCharAt11 = i78 | (cCharAt11 << i80);
                i26 = i36;
            } else {
                i26 = i77;
            }
            int i81 = iCharAt11 & KotlinVersion.MAX_COMPONENT_VALUE;
            int i82 = length;
            if ((iCharAt11 & Spliterator.IMMUTABLE) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            int[] iArr4 = iArr3;
            if (i81 >= 51) {
                int i83 = i26 + 1;
                int iCharAt12 = strE.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i84 = iCharAt12 & 8191;
                    int i85 = 13;
                    while (true) {
                        i35 = i83 + 1;
                        cCharAt10 = strE.charAt(i83);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i84 |= (cCharAt10 & 8191) << i85;
                        i85 += 13;
                        i83 = i35;
                        c11 = 55296;
                    }
                    iCharAt12 = i84 | (cCharAt10 << i85);
                    i83 = i35;
                }
                int i86 = i81 - 51;
                int i87 = i83;
                if (i86 == 9 || i86 == 17) {
                    i32 = i11 + 1;
                    objArr[((i72 / 3) * 2) + 1] = objArrD[i11];
                } else {
                    if (i86 == 12 && (w0Var.c().equals(t0.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i32 = i11 + 1;
                        objArr[((i72 / 3) * 2) + 1] = objArrD[i11];
                    }
                    i33 = iCharAt12 * 2;
                    obj = objArrD[i33];
                    if (obj instanceof Field) {
                        fieldD1 = (Field) obj;
                    } else {
                        fieldD1 = d0(cls, (String) obj);
                        objArrD[i33] = fieldD1;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldD1);
                    i34 = i33 + 1;
                    obj2 = objArrD[i34];
                    if (obj2 instanceof Field) {
                        fieldD2 = (Field) obj2;
                    } else {
                        fieldD2 = d0(cls, (String) obj2);
                        objArrD[i34] = fieldD2;
                    }
                    strE = strE;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD2);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i30 = 0;
                    i27 = iCharAt10;
                    i40 = i87;
                }
                i11 = i32;
                i33 = iCharAt12 * 2;
                obj = objArrD[i33];
                if (obj instanceof Field) {
                    fieldD1 = (Field) obj;
                } else {
                    fieldD1 = d0(cls, (String) obj);
                    objArrD[i33] = fieldD1;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldD1);
                i34 = i33 + 1;
                obj2 = objArrD[i34];
                if (obj2 instanceof Field) {
                    fieldD2 = (Field) obj2;
                } else {
                    fieldD2 = d0(cls, (String) obj2);
                    objArrD[i34] = fieldD2;
                }
                strE = strE;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD2);
                iObjectFieldOffset = iObjectFieldOffset4;
                i30 = 0;
                i27 = iCharAt10;
                i40 = i87;
            } else {
                int i88 = i11 + 1;
                Field fieldD3 = d0(cls, (String) objArrD[i11]);
                if (i81 == 9 || i81 == 17) {
                    i27 = iCharAt10;
                    objArr[((i72 / 3) * 2) + 1] = fieldD3.getType();
                } else {
                    if (i81 == 27 || i81 == 49) {
                        i27 = iCharAt10;
                        i31 = i11 + 2;
                        objArr[((i72 / 3) * 2) + 1] = objArrD[i88];
                    } else if (i81 == 12 || i81 == 30 || i81 == 44) {
                        i27 = iCharAt10;
                        if (w0Var.c() == t0.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i31 = i11 + 2;
                            objArr[((i72 / 3) * 2) + 1] = objArrD[i88];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                        if ((iCharAt11 & 4096) != 0 || i81 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i89 = i26 + 1;
                            int iCharAt13 = strE.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i29 = i89 + 1;
                                    cCharAt9 = strE.charAt(i89);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i89 = i29;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                            } else {
                                i29 = i89;
                            }
                            int i92 = (i14 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrD[i92];
                            if (obj3 instanceof Field) {
                                fieldD0 = (Field) obj3;
                            } else {
                                fieldD0 = d0(cls, (String) obj3);
                                objArrD[i92] = fieldD0;
                            }
                            i30 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldD0);
                        }
                        if (i81 >= 18 && i81 <= 49) {
                            iArr[i69] = iObjectFieldOffset;
                            i69++;
                        }
                        i11 = i28;
                        i40 = i29;
                    } else {
                        if (i81 == 50) {
                            int i93 = i70 + 1;
                            iArr[i70] = i72;
                            int i94 = (i72 / 3) * 2;
                            int i95 = i11 + 2;
                            objArr[i94] = objArrD[i88];
                            if ((iCharAt11 & 2048) != 0) {
                                i28 = i11 + 3;
                                objArr[i94 + 1] = objArrD[i95];
                                i27 = iCharAt10;
                                i70 = i93;
                            } else {
                                i28 = i95;
                                i70 = i93;
                                i27 = iCharAt10;
                            }
                        } else {
                            i27 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        }
                        if (i81 >= 18) {
                            iArr[i69] = iObjectFieldOffset;
                            i69++;
                        }
                        i11 = i28;
                        i40 = i29;
                    }
                    i28 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    }
                    if (i81 >= 18) {
                        iArr[i69] = iObjectFieldOffset;
                        i69++;
                    }
                    i11 = i28;
                    i40 = i29;
                }
                i28 = i88;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldD3);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                }
                if (i81 >= 18) {
                    iArr[i69] = iObjectFieldOffset;
                    i69++;
                }
                i11 = i28;
                i40 = i29;
            }
            int i96 = i72 + 1;
            iArr4[i72] = i27;
            int i97 = i72 + 2;
            int i98 = iObjectFieldOffset2;
            iArr4[i96] = ((iCharAt11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 536870912 : 0) | ((iCharAt11 & Spliterator.NONNULL) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? IntCompanionObject.MIN_VALUE : 0) | (i81 << 20) | iObjectFieldOffset;
            i72 += 3;
            iArr4[i97] = (i30 << 20) | i98;
            length = i82;
            iArr3 = iArr4;
            strE = strE;
            c10 = 55296;
        }
        return new m0(iArr3, objArr, i12, i16, w0Var.b(), w0Var.c(), false, iArr, i15, i68, o0Var, yVar, e1Var, nVar, e0Var);
    }

    private int Q(int i10) {
        return this.f4808a[i10];
    }

    private static long R(int i10) {
        return i10 & 1048575;
    }

    private static boolean S(Object obj, long j10) {
        return ((Boolean) h1.z(obj, j10)).booleanValue();
    }

    private static double T(Object obj, long j10) {
        return ((Double) h1.z(obj, j10)).doubleValue();
    }

    private static float U(Object obj, long j10) {
        return ((Float) h1.z(obj, j10)).floatValue();
    }

    private static int V(Object obj, long j10) {
        return ((Integer) h1.z(obj, j10)).intValue();
    }

    private static long W(Object obj, long j10) {
        return ((Long) h1.z(obj, j10)).longValue();
    }

    private int X(int i10) {
        if (i10 < this.f4810c || i10 > this.f4811d) {
            return -1;
        }
        return g0(i10, 0);
    }

    private int Y(int i10) {
        return this.f4808a[i10 + 2];
    }

    private <T extends java.io.IOException> void Z(Object obj, long j10, x0 x0Var, y0 y0Var, m mVar) throws T {
        x0Var.<T>K(this.f4821n.c(obj, j10), y0Var, mVar);
    
    }

    private <T extends java.io.IOException> void a0(Object obj, int i10, x0 x0Var, y0 y0Var, m mVar) throws T {
        x0Var.<T>L(this.f4821n.c(obj, R(i10)), y0Var, mVar);
    
    }

    private <T extends java.io.IOException> void b0(Object obj, int i10, x0 x0Var) throws T {
        if (v(i10)) {
            h1.O(obj, R(i10), x0Var.<T>H());
        } else if (this.f4814g) {
            h1.O(obj, R(i10), x0Var.<T>v());
        } else {
            h1.O(obj, R(i10), x0Var.<T>z());
        }
    
    }

    private <T extends java.io.IOException> void c0(Object obj, int i10, x0 x0Var) throws T {
        if (v(i10)) {
            x0Var.<T>y(this.f4821n.c(obj, R(i10)));
        } else {
            x0Var.<T>x(this.f4821n.c(obj, R(i10)));
        }
    
    }

    private static Field d0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void e0(Object obj, int i10) {
        int iY = Y(i10);
        long j10 = 1048575 & iY;
        if (j10 == 1048575) {
            return;
        }
        h1.M(obj, j10, (1 << (iY >>> 20)) | h1.w(obj, j10));
    }

    private void f0(Object obj, int i10, int i11) {
        h1.M(obj, Y(i11) & 1048575, i10);
    }

    private int g0(int i10, int i11) {
        int length = (this.f4808a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iQ = Q(i13);
            if (i10 == iQ) {
                return i13;
            }
            if (i10 < iQ) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private void h0(Object obj, int i10, Object obj2) {
        f4807s.putObject(obj, R(k0(i10)), obj2);
        e0(obj, i10);
    }

    private void i0(Object obj, int i10, int i11, Object obj2) {
        f4807s.putObject(obj, R(k0(i11)), obj2);
        f0(obj, i10, i11);
    }

    private boolean j(Object obj, Object obj2, int i10) {
        return w(obj, i10) == w(obj2, i10);
    }

    private static int j0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private static boolean k(Object obj, long j10) {
        return h1.p(obj, j10);
    }

    private int k0(int i10) {
        return this.f4808a[i10 + 1];
    }

    private static void l(Object obj) {
        if (B(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void l0(Object obj, k1 k1Var) {
        Map.Entry entry;
        Iterator it;
        int i10;
        int i11;
        int i12;
        m0 m0Var = this;
        if (m0Var.f4813f) {
            q qVarC = m0Var.f4823p.c(obj);
            if (qVarC.d()) {
                entry = null;
                it = null;
            } else {
                Iterator itF = qVarC.f();
                entry = (Map.Entry) itF.next();
                it = itF;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = m0Var.f4808a.length;
        Unsafe unsafe = f4807s;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        while (i13 < length) {
            int iK0 = m0Var.k0(i13);
            int iQ = m0Var.Q(i13);
            int iJ0 = j0(iK0);
            if (iJ0 <= 17) {
                int i16 = m0Var.f4808a[i13 + 2];
                int i17 = i16 & 1048575;
                if (i17 != i14) {
                    i15 = i17 == 1048575 ? 0 : unsafe.getInt(obj, i17);
                    i14 = i17;
                }
                i10 = i14;
                i11 = i15;
                i12 = 1 << (i16 >>> 20);
            } else {
                i10 = i14;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && m0Var.f4823p.a(entry) <= iQ) {
                m0Var.f4823p.j(k1Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jR = R(iK0);
            switch (iJ0) {
                case 0:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.e(iQ, m(obj, jR));
                    }
                    break;
                case 1:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.A(iQ, p(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 2:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.n(iQ, unsafe.getLong(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 3:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.l(iQ, unsafe.getLong(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 4:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.r(iQ, unsafe.getInt(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 5:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.h(iQ, unsafe.getLong(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 6:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.d(iQ, unsafe.getInt(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 7:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.o(iQ, k(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 8:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        m0Var.o0(iQ, unsafe.getObject(obj, jR), k1Var);
                    }
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.J(iQ, unsafe.getObject(obj, jR), m0Var.s(i13));
                    }
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.L(iQ, (f) unsafe.getObject(obj, jR));
                    }
                    m0Var = this;
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.b(iQ, unsafe.getInt(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 12:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.D(iQ, unsafe.getInt(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 13:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.p(iQ, unsafe.getInt(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 14:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.u(iQ, unsafe.getLong(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 15:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.H(iQ, unsafe.getInt(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 16:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.z(iQ, unsafe.getLong(obj, jR));
                    }
                    m0Var = this;
                    break;
                case 17:
                    if (m0Var.x(obj, i13, i10, i11, i12)) {
                        k1Var.K(iQ, unsafe.getObject(obj, jR), m0Var.s(i13));
                    }
                    break;
                case 18:
                    a1.N(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 19:
                    a1.R(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 20:
                    a1.U(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 21:
                    a1.c0(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 22:
                    a1.T(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 23:
                    a1.Q(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 24:
                    a1.P(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 25:
                    a1.L(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 26:
                    a1.a0(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var);
                    break;
                case 27:
                    a1.V(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, m0Var.s(i13));
                    break;
                case 28:
                    a1.M(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var);
                    break;
                case 29:
                    a1.b0(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 30 /* 30 */:
                    a1.O(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 31:
                    a1.W(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 32:
                    a1.X(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 33:
                    a1.Y(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 34:
                    a1.Z(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, false);
                    break;
                case 35:
                    a1.N(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 36:
                    a1.R(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 37:
                    a1.U(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 38:
                    a1.c0(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 39:
                    a1.T(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 40:
                    a1.Q(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 41:
                    a1.P(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 42:
                    a1.L(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 43:
                    a1.b0(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 44:
                    a1.O(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 45:
                    a1.W(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 46:
                    a1.X(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 47:
                    a1.Y(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 48:
                    a1.Z(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, true);
                    break;
                case 49:
                    a1.S(m0Var.Q(i13), (List) unsafe.getObject(obj, jR), k1Var, m0Var.s(i13));
                    break;
                case 50:
                    m0Var.n0(k1Var, iQ, unsafe.getObject(obj, jR), i13);
                    break;
                case 51:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.e(iQ, T(obj, jR));
                    }
                    break;
                case 52:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.A(iQ, U(obj, jR));
                    }
                    break;
                case 53:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.n(iQ, W(obj, jR));
                    }
                    break;
                case 54:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.l(iQ, W(obj, jR));
                    }
                    break;
                case 55:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.r(iQ, V(obj, jR));
                    }
                    break;
                case 56:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.h(iQ, W(obj, jR));
                    }
                    break;
                case 57:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.d(iQ, V(obj, jR));
                    }
                    break;
                case 58:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.o(iQ, S(obj, jR));
                    }
                    break;
                case 59:
                    if (m0Var.D(obj, iQ, i13)) {
                        m0Var.o0(iQ, unsafe.getObject(obj, jR), k1Var);
                    }
                    break;
                case 60:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.J(iQ, unsafe.getObject(obj, jR), m0Var.s(i13));
                    }
                    break;
                case 61:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.L(iQ, (f) unsafe.getObject(obj, jR));
                    }
                    break;
                case 62:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.b(iQ, V(obj, jR));
                    }
                    break;
                case 63:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.D(iQ, V(obj, jR));
                    }
                    break;
                case 64:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.p(iQ, V(obj, jR));
                    }
                    break;
                case 65:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.u(iQ, W(obj, jR));
                    }
                    break;
                case 66:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.H(iQ, V(obj, jR));
                    }
                    break;
                case 67:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.z(iQ, W(obj, jR));
                    }
                    break;
                case 68:
                    if (m0Var.D(obj, iQ, i13)) {
                        k1Var.K(iQ, unsafe.getObject(obj, jR), m0Var.s(i13));
                    }
                    break;
                default:
                    break;
            }
            i13 += 3;
            i15 = i11;
            i14 = i10;
            entry = entry;
        }
        while (entry != null) {
            m0Var.f4823p.j(k1Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        m0Var.p0(m0Var.f4822o, obj, k1Var);
    }

    private static double m(Object obj, long j10) {
        return h1.u(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void m0(Object obj, k1 k1Var) {
        Iterator itA;
        Map.Entry entry;
        p0(this.f4822o, obj, k1Var);
        if (this.f4813f) {
            q qVarC = this.f4823p.c(obj);
            if (qVarC.d()) {
                itA = null;
                entry = null;
            } else {
                itA = qVarC.a();
                entry = (Map.Entry) itA.next();
            }
        } else {
            itA = null;
            entry = null;
        }
        for (int length = this.f4808a.length - 3; length >= 0; length -= 3) {
            int iK0 = k0(length);
            int iQ = Q(length);
            while (entry != null && this.f4823p.a(entry) > iQ) {
                this.f4823p.j(k1Var, entry);
                entry = itA.hasNext() ? (Map.Entry) itA.next() : null;
            }
            switch (j0(iK0)) {
                case 0:
                    if (w(obj, length)) {
                        k1Var.e(iQ, m(obj, R(iK0)));
                    }
                    break;
                case 1:
                    if (w(obj, length)) {
                        k1Var.A(iQ, p(obj, R(iK0)));
                    }
                    break;
                case 2:
                    if (w(obj, length)) {
                        k1Var.n(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 3:
                    if (w(obj, length)) {
                        k1Var.l(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 4:
                    if (w(obj, length)) {
                        k1Var.r(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 5:
                    if (w(obj, length)) {
                        k1Var.h(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 6:
                    if (w(obj, length)) {
                        k1Var.d(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 7:
                    if (w(obj, length)) {
                        k1Var.o(iQ, k(obj, R(iK0)));
                    }
                    break;
                case 8:
                    if (w(obj, length)) {
                        o0(iQ, h1.z(obj, R(iK0)), k1Var);
                    }
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    if (w(obj, length)) {
                        k1Var.J(iQ, h1.z(obj, R(iK0)), s(length));
                    }
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    if (w(obj, length)) {
                        k1Var.L(iQ, (f) h1.z(obj, R(iK0)));
                    }
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    if (w(obj, length)) {
                        k1Var.b(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 12:
                    if (w(obj, length)) {
                        k1Var.D(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 13:
                    if (w(obj, length)) {
                        k1Var.p(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 14:
                    if (w(obj, length)) {
                        k1Var.u(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 15:
                    if (w(obj, length)) {
                        k1Var.H(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 16:
                    if (w(obj, length)) {
                        k1Var.z(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 17:
                    if (w(obj, length)) {
                        k1Var.K(iQ, h1.z(obj, R(iK0)), s(length));
                    }
                    break;
                case 18:
                    a1.N(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 19:
                    a1.R(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 20:
                    a1.U(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 21:
                    a1.c0(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 22:
                    a1.T(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 23:
                    a1.Q(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 24:
                    a1.P(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 25:
                    a1.L(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 26:
                    a1.a0(Q(length), (List) h1.z(obj, R(iK0)), k1Var);
                    break;
                case 27:
                    a1.V(Q(length), (List) h1.z(obj, R(iK0)), k1Var, s(length));
                    break;
                case 28:
                    a1.M(Q(length), (List) h1.z(obj, R(iK0)), k1Var);
                    break;
                case 29:
                    a1.b0(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 30 /* 30 */:
                    a1.O(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 31:
                    a1.W(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 32:
                    a1.X(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 33:
                    a1.Y(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 34:
                    a1.Z(Q(length), (List) h1.z(obj, R(iK0)), k1Var, false);
                    break;
                case 35:
                    a1.N(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 36:
                    a1.R(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 37:
                    a1.U(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 38:
                    a1.c0(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 39:
                    a1.T(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 40:
                    a1.Q(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 41:
                    a1.P(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 42:
                    a1.L(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 43:
                    a1.b0(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 44:
                    a1.O(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 45:
                    a1.W(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 46:
                    a1.X(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 47:
                    a1.Y(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 48:
                    a1.Z(Q(length), (List) h1.z(obj, R(iK0)), k1Var, true);
                    break;
                case 49:
                    a1.S(Q(length), (List) h1.z(obj, R(iK0)), k1Var, s(length));
                    break;
                case 50:
                    n0(k1Var, iQ, h1.z(obj, R(iK0)), length);
                    break;
                case 51:
                    if (D(obj, iQ, length)) {
                        k1Var.e(iQ, T(obj, R(iK0)));
                    }
                    break;
                case 52:
                    if (D(obj, iQ, length)) {
                        k1Var.A(iQ, U(obj, R(iK0)));
                    }
                    break;
                case 53:
                    if (D(obj, iQ, length)) {
                        k1Var.n(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 54:
                    if (D(obj, iQ, length)) {
                        k1Var.l(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 55:
                    if (D(obj, iQ, length)) {
                        k1Var.r(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 56:
                    if (D(obj, iQ, length)) {
                        k1Var.h(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 57:
                    if (D(obj, iQ, length)) {
                        k1Var.d(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 58:
                    if (D(obj, iQ, length)) {
                        k1Var.o(iQ, S(obj, R(iK0)));
                    }
                    break;
                case 59:
                    if (D(obj, iQ, length)) {
                        o0(iQ, h1.z(obj, R(iK0)), k1Var);
                    }
                    break;
                case 60:
                    if (D(obj, iQ, length)) {
                        k1Var.J(iQ, h1.z(obj, R(iK0)), s(length));
                    }
                    break;
                case 61:
                    if (D(obj, iQ, length)) {
                        k1Var.L(iQ, (f) h1.z(obj, R(iK0)));
                    }
                    break;
                case 62:
                    if (D(obj, iQ, length)) {
                        k1Var.b(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 63:
                    if (D(obj, iQ, length)) {
                        k1Var.D(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 64:
                    if (D(obj, iQ, length)) {
                        k1Var.p(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 65:
                    if (D(obj, iQ, length)) {
                        k1Var.u(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 66:
                    if (D(obj, iQ, length)) {
                        k1Var.H(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 67:
                    if (D(obj, iQ, length)) {
                        k1Var.z(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 68:
                    if (D(obj, iQ, length)) {
                        k1Var.K(iQ, h1.z(obj, R(iK0)), s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f4823p.j(k1Var, entry);
            entry = itA.hasNext() ? (Map.Entry) itA.next() : null;
        }
    }

    private boolean n(Object obj, Object obj2, int i10) {
        int iK0 = k0(i10);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                return j(obj, obj2, i10) && Double.doubleToLongBits(h1.u(obj, jR)) == Double.doubleToLongBits(h1.u(obj2, jR));
            case 1:
                return j(obj, obj2, i10) && Float.floatToIntBits(h1.v(obj, jR)) == Float.floatToIntBits(h1.v(obj2, jR));
            case 2:
                return j(obj, obj2, i10) && h1.x(obj, jR) == h1.x(obj2, jR);
            case 3:
                return j(obj, obj2, i10) && h1.x(obj, jR) == h1.x(obj2, jR);
            case 4:
                return j(obj, obj2, i10) && h1.w(obj, jR) == h1.w(obj2, jR);
            case 5:
                return j(obj, obj2, i10) && h1.x(obj, jR) == h1.x(obj2, jR);
            case 6:
                return j(obj, obj2, i10) && h1.w(obj, jR) == h1.w(obj2, jR);
            case 7:
                return j(obj, obj2, i10) && h1.p(obj, jR) == h1.p(obj2, jR);
            case 8:
                return j(obj, obj2, i10) && a1.H(h1.z(obj, jR), h1.z(obj2, jR));
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return j(obj, obj2, i10) && a1.H(h1.z(obj, jR), h1.z(obj2, jR));
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return j(obj, obj2, i10) && a1.H(h1.z(obj, jR), h1.z(obj2, jR));
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return j(obj, obj2, i10) && h1.w(obj, jR) == h1.w(obj2, jR);
            case 12:
                return j(obj, obj2, i10) && h1.w(obj, jR) == h1.w(obj2, jR);
            case 13:
                return j(obj, obj2, i10) && h1.w(obj, jR) == h1.w(obj2, jR);
            case 14:
                return j(obj, obj2, i10) && h1.x(obj, jR) == h1.x(obj2, jR);
            case 15:
                return j(obj, obj2, i10) && h1.w(obj, jR) == h1.w(obj2, jR);
            case 16:
                return j(obj, obj2, i10) && h1.x(obj, jR) == h1.x(obj2, jR);
            case 17:
                return j(obj, obj2, i10) && a1.H(h1.z(obj, jR), h1.z(obj2, jR));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return a1.H(h1.z(obj, jR), h1.z(obj2, jR));
            case 50:
                return a1.H(h1.z(obj, jR), h1.z(obj2, jR));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return C(obj, obj2, i10) && a1.H(h1.z(obj, jR), h1.z(obj2, jR));
            default:
                return true;
        }
    }

    private void n0(k1 k1Var, int i10, Object obj, int i11) {
        if (obj != null) {
            this.f4824q.c(r(i11));
            k1Var.N(i10, null, this.f4824q.h(obj));
        }
    }

    private Object o(Object obj, int i10, Object obj2, e1 e1Var, Object obj3) {
        Q(i10);
        if (h1.z(obj, R(k0(i10))) == null) {
            return obj2;
        }
        q(i10);
        return obj2;
    }

    private void o0(int i10, Object obj, k1 k1Var) {
        if (obj instanceof String) {
            k1Var.k(i10, (String) obj);
        } else {
            k1Var.L(i10, (f) obj);
        }
    }

    private static float p(Object obj, long j10) {
        return h1.v(obj, j10);
    }

    private void p0(e1 e1Var, Object obj, k1 k1Var) {
        e1Var.t(e1Var.g(obj), k1Var);
    }

    private u.c q(int i10) {
        androidx.appcompat.app.g0.a(this.f4809b[((i10 / 3) * 2) + 1]);
        return null;
    }

    private Object r(int i10) {
        return this.f4809b[(i10 / 3) * 2];
    }

    private y0 s(int i10) {
        int i11 = (i10 / 3) * 2;
        y0 y0Var = (y0) this.f4809b[i11];
        if (y0Var != null) {
            return y0Var;
        }
        y0 y0VarC = u0.a().c((Class) this.f4809b[i11 + 1]);
        this.f4809b[i11] = y0VarC;
        return y0VarC;
    }

    private int t(e1 e1Var, Object obj) {
        return e1Var.h(e1Var.g(obj));
    }

    private static int u(Object obj, long j10) {
        return h1.w(obj, j10);
    }

    private static boolean v(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean w(Object obj, int i10) {
        boolean zEquals;
        int iY = Y(i10);
        long j10 = 1048575 & iY;
        if (j10 != 1048575) {
            return (h1.w(obj, j10) & (1 << (iY >>> 20))) != 0;
        }
        int iK0 = k0(i10);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                return Double.doubleToRawLongBits(h1.u(obj, jR)) != 0;
            case 1:
                return Float.floatToRawIntBits(h1.v(obj, jR)) != 0;
            case 2:
                return h1.x(obj, jR) != 0;
            case 3:
                return h1.x(obj, jR) != 0;
            case 4:
                return h1.w(obj, jR) != 0;
            case 5:
                return h1.x(obj, jR) != 0;
            case 6:
                return h1.w(obj, jR) != 0;
            case 7:
                return h1.p(obj, jR);
            case 8:
                Object objZ = h1.z(obj, jR);
                if (objZ instanceof String) {
                    zEquals = ((String) objZ).isEmpty();
                } else {
                    if (!(objZ instanceof f)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = f.f4689q.equals(objZ);
                }
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return h1.z(obj, jR) != null;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                zEquals = f.f4689q.equals(h1.z(obj, jR));
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return h1.w(obj, jR) != 0;
            case 12:
                return h1.w(obj, jR) != 0;
            case 13:
                return h1.w(obj, jR) != 0;
            case 14:
                return h1.x(obj, jR) != 0;
            case 15:
                return h1.w(obj, jR) != 0;
            case 16:
                return h1.x(obj, jR) != 0;
            case 17:
                return h1.z(obj, jR) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean x(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return w(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean y(Object obj, int i10, y0 y0Var) {
        return y0Var.c(h1.z(obj, R(i10)));
    }

    private boolean z(Object obj, int i10, int i11) {
        List list = (List) h1.z(obj, R(i10));
        if (list.isEmpty()) {
            return true;
        }
        y0 y0VarS = s(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!y0VarS.c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public void a(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f4808a.length; i10 += 3) {
            K(obj, obj2, i10);
        }
        a1.F(this.f4822o, obj, obj2);
        if (this.f4813f) {
            a1.D(this.f4823p, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // androidx.glance.appwidget.protobuf.y0
    public void b(Object obj) {
        if (B(obj)) {
            if (obj instanceof t) {
                t tVar = (t) obj;
                tVar.m();
                tVar.l();
                tVar.E();
            }
            int length = this.f4808a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iK0 = k0(i10);
                long jR = R(iK0);
                int iJ0 = j0(iK0);
                if (iJ0 != 9) {
                    if (iJ0 != 60 && iJ0 != 68) {
                        switch (iJ0) {
                            case 17:
                                if (w(obj, i10)) {
                                    s(i10).b(f4807s.getObject(obj, jR));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30 /* 30 */:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f4821n.b(obj, jR);
                                break;
                            case 50:
                                Unsafe unsafe = f4807s;
                                Object object = unsafe.getObject(obj, jR);
                                if (object != null) {
                                    unsafe.putObject(obj, jR, this.f4824q.b(object));
                                }
                                break;
                        }
                    } else if (D(obj, Q(i10), i10)) {
                        s(i10).b(f4807s.getObject(obj, jR));
                    }
                } else if (w(obj, i10)) {
                    s(i10).b(f4807s.getObject(obj, jR));
                }
            }
            this.f4822o.j(obj);
            if (this.f4813f) {
                this.f4823p.f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0096 A[SYNTHETIC] */
    @Override // androidx.glance.appwidget.protobuf.y0
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 1048575;
        int i14 = 0;
        while (i12 < this.f4818k) {
            int i15 = this.f4817j[i12];
            int iQ = Q(i15);
            int iK0 = k0(i15);
            int i16 = this.f4808a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i13) {
                if (i17 != 1048575) {
                    i14 = f4807s.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i13;
                i11 = i14;
            }
            Object obj2 = obj;
            if (E(iK0) && !x(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iJ0 = j0(iK0);
            if (iJ0 == 9 || iJ0 == 17) {
                if (x(obj2, i15, i10, i11, i18) && !y(obj2, iK0, s(i15))) {
                    return false;
                }
            } else if (iJ0 == 27) {
                if (!z(obj2, iK0, i15)) {
                    return false;
                }
            } else if (iJ0 == 60 || iJ0 == 68) {
                if (D(obj2, iQ, i15) && !y(obj2, iK0, s(i15))) {
                    return false;
                }
            } else if (iJ0 != 49) {
                if (iJ0 == 50 && !A(obj2, iK0, i15)) {
                    return false;
                }
            } else if (!z(obj2, iK0, i15)) {
                return false;
            }
            i12++;
            obj = obj2;
            i13 = i10;
            i14 = i11;
        }
        return !this.f4813f || this.f4823p.c(obj).e();
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public boolean d(Object obj, Object obj2) {
        int length = this.f4808a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!n(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f4822o.g(obj).equals(this.f4822o.g(obj2))) {
            return false;
        }
        if (this.f4813f) {
            return this.f4823p.c(obj).equals(this.f4823p.c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0554 A[PHI: r0 r1
  0x0554: PHI (r0v2 androidx.glance.appwidget.protobuf.m0) = 
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v24 androidx.glance.appwidget.protobuf.m0)
  (r0v30 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
  (r0v1 androidx.glance.appwidget.protobuf.m0)
 binds: [B:22:0x005d, B:245:0x054a, B:215:0x04ad, B:201:0x0464, B:193:0x043d, B:187:0x0416, B:164:0x032d, B:158:0x030f, B:152:0x02f1, B:146:0x02d3, B:140:0x02b5, B:134:0x0297, B:128:0x0279, B:122:0x025b, B:116:0x023d, B:110:0x0220, B:104:0x0203, B:98:0x01e6, B:92:0x01c9, B:85:0x01a7, B:80:0x0173, B:77:0x0167, B:74:0x0157, B:71:0x0147, B:68:0x0137, B:65:0x012b, B:62:0x011f, B:59:0x0112, B:53:0x00f4, B:50:0x00e1, B:47:0x00d0, B:44:0x00c1, B:41:0x00b2, B:38:0x00a7, B:35:0x009c, B:32:0x008d, B:29:0x007e, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]
  0x0554: PHI (r1v4 java.lang.Object) = 
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v5 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
  (r1v1 java.lang.Object)
 binds: [B:22:0x005d, B:245:0x054a, B:215:0x04ad, B:201:0x0464, B:193:0x043d, B:187:0x0416, B:164:0x032d, B:158:0x030f, B:152:0x02f1, B:146:0x02d3, B:140:0x02b5, B:134:0x0297, B:128:0x0279, B:122:0x025b, B:116:0x023d, B:110:0x0220, B:104:0x0203, B:98:0x01e6, B:92:0x01c9, B:85:0x01a7, B:80:0x0173, B:77:0x0167, B:74:0x0157, B:71:0x0147, B:68:0x0137, B:65:0x012b, B:62:0x011f, B:59:0x0112, B:53:0x00f4, B:50:0x00e1, B:47:0x00d0, B:44:0x00c1, B:41:0x00b2, B:38:0x00a7, B:35:0x009c, B:32:0x008d, B:29:0x007e, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.glance.appwidget.protobuf.y0
    public int e(Object obj) {
        int i10;
        int iG;
        int iO;
        int iU;
        int i11;
        int iL;
        int iN;
        m0 m0Var = this;
        Object obj2 = obj;
        Unsafe unsafe = f4807s;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i13 < m0Var.f4808a.length) {
            int iK0 = m0Var.k0(i13);
            int iJ0 = j0(iK0);
            int iQ = m0Var.Q(i13);
            int i17 = m0Var.f4808a[i13 + 2];
            int i18 = i17 & i12;
            if (iJ0 <= 17) {
                if (i18 != i14) {
                    i15 = i18 == i12 ? 0 : unsafe.getInt(obj2, i18);
                    i14 = i18;
                }
                i10 = 1 << (i17 >>> 20);
            } else {
                i10 = 0;
            }
            int i19 = i16;
            long jR = R(iK0);
            if (iJ0 < r.f4836d0.a() || iJ0 > r.f4849q0.a()) {
                i18 = 0;
            }
            switch (iJ0) {
                case 0:
                    if (!m0Var.x(obj2, i13, i14, i15, i10)) {
                        i16 = i19;
                    } else {
                        iG = i.g(iQ, 0.0d);
                        i16 = i19 + iG;
                    }
                    break;
                case 1:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iO = i.o(iQ, 0.0f);
                        i16 = i19 + iO;
                        m0Var = this;
                        obj2 = obj;
                    }
                    m0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 2:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.u(iQ, unsafe.getLong(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case 3:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.O(iQ, unsafe.getLong(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case 4:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.s(iQ, unsafe.getInt(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case 5:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iO = i.m(iQ, 0L);
                        i16 = i19 + iO;
                        m0Var = this;
                        obj2 = obj;
                    }
                    m0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 6:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iO = i.k(iQ, 0);
                        i16 = i19 + iO;
                        m0Var = this;
                        obj2 = obj;
                    }
                    m0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 7:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iO = i.c(iQ, true);
                        i16 = i19 + iO;
                        m0Var = this;
                        obj2 = obj;
                    }
                    m0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 8:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        Object object = unsafe.getObject(obj2, jR);
                        iU = object instanceof f ? i.e(iQ, (f) object) : i.J(iQ, (String) object);
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    if (!m0Var.x(obj2, i13, i14, i15, i10)) {
                        i16 = i19;
                    } else {
                        iG = a1.o(iQ, unsafe.getObject(obj2, jR), m0Var.s(i13));
                        i16 = i19 + iG;
                    }
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.e(iQ, (f) unsafe.getObject(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.M(iQ, unsafe.getInt(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case 12:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.i(iQ, unsafe.getInt(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case 13:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iO = i.B(iQ, 0);
                        i16 = i19 + iO;
                        m0Var = this;
                        obj2 = obj;
                    }
                    m0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 14:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iO = i.D(iQ, 0L);
                        i16 = i19 + iO;
                        m0Var = this;
                        obj2 = obj;
                    }
                    m0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 15:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.F(iQ, unsafe.getInt(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case 16:
                    if (m0Var.x(obj2, i13, i14, i15, i10)) {
                        iU = i.H(iQ, unsafe.getLong(obj2, jR));
                        i16 = i19 + iU;
                        m0Var = this;
                    }
                    m0Var = this;
                    i16 = i19;
                    break;
                case 17:
                    if (!m0Var.x(obj2, i13, i14, i15, i10)) {
                        i16 = i19;
                    } else {
                        iG = i.q(iQ, (j0) unsafe.getObject(obj2, jR), m0Var.s(i13));
                        i16 = i19 + iG;
                    }
                    break;
                case 18:
                    iG = a1.h(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 19:
                    iG = a1.f(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 20:
                    iG = a1.m(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 21:
                    iG = a1.x(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 22:
                    iG = a1.k(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 23:
                    iG = a1.h(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 24:
                    iG = a1.f(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 25:
                    iG = a1.a(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 26:
                    iG = a1.u(iQ, (List) unsafe.getObject(obj2, jR));
                    i16 = i19 + iG;
                    break;
                case 27:
                    iG = a1.p(iQ, (List) unsafe.getObject(obj2, jR), m0Var.s(i13));
                    i16 = i19 + iG;
                    break;
                case 28:
                    iG = a1.c(iQ, (List) unsafe.getObject(obj2, jR));
                    i16 = i19 + iG;
                    break;
                case 29:
                    iG = a1.v(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 30 /* 30 */:
                    iG = a1.d(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 31:
                    iG = a1.f(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 32:
                    iG = a1.h(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 33:
                    iG = a1.q(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 34:
                    iG = a1.s(iQ, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iG;
                    break;
                case 35:
                    i11 = a1.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 36:
                    i11 = a1.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 37:
                    i11 = a1.n((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 38:
                    i11 = a1.y((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 39:
                    i11 = a1.l((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 40:
                    i11 = a1.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 41:
                    i11 = a1.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 42:
                    i11 = a1.b((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 43:
                    i11 = a1.w((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 44:
                    i11 = a1.e((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 45:
                    i11 = a1.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 46:
                    i11 = a1.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 47:
                    i11 = a1.r((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 48:
                    i11 = a1.t((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (m0Var.f4816i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iL = i.L(iQ);
                        iN = i.N(i11);
                        i16 = i19 + iL + iN + i11;
                    }
                    break;
                case 49:
                    iG = a1.j(iQ, (List) unsafe.getObject(obj2, jR), m0Var.s(i13));
                    i16 = i19 + iG;
                    break;
                case 50:
                    iG = m0Var.f4824q.f(iQ, unsafe.getObject(obj2, jR), m0Var.r(i13));
                    i16 = i19 + iG;
                    break;
                case 51:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.g(iQ, 0.0d);
                        i16 = i19 + iG;
                    }
                    break;
                case 52:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.o(iQ, 0.0f);
                        i16 = i19 + iG;
                    }
                    break;
                case 53:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.u(iQ, W(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 54:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.O(iQ, W(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 55:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.s(iQ, V(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 56:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.m(iQ, 0L);
                        i16 = i19 + iG;
                    }
                    break;
                case 57:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.k(iQ, 0);
                        i16 = i19 + iG;
                    }
                    break;
                case 58:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.c(iQ, true);
                        i16 = i19 + iG;
                    }
                    break;
                case 59:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jR);
                        iG = object2 instanceof f ? i.e(iQ, (f) object2) : i.J(iQ, (String) object2);
                        i16 = i19 + iG;
                    }
                    break;
                case 60:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = a1.o(iQ, unsafe.getObject(obj2, jR), m0Var.s(i13));
                        i16 = i19 + iG;
                    }
                    break;
                case 61:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.e(iQ, (f) unsafe.getObject(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 62:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.M(iQ, V(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 63:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.i(iQ, V(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 64:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.B(iQ, 0);
                        i16 = i19 + iG;
                    }
                    break;
                case 65:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.D(iQ, 0L);
                        i16 = i19 + iG;
                    }
                    break;
                case 66:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.F(iQ, V(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 67:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.H(iQ, W(obj2, jR));
                        i16 = i19 + iG;
                    }
                    break;
                case 68:
                    if (!m0Var.D(obj2, iQ, i13)) {
                        i16 = i19;
                    } else {
                        iG = i.q(iQ, (j0) unsafe.getObject(obj2, jR), m0Var.s(i13));
                        i16 = i19 + iG;
                    }
                    break;
                default:
                    i16 = i19;
                    break;
            }
            i13 += 3;
            i12 = 1048575;
        }
        int iT = i16 + m0Var.t(m0Var.f4822o, obj2);
        return m0Var.f4813f ? iT + m0Var.f4823p.c(obj2).c() : iT;
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public Object f() {
        return this.f4820m.a(this.f4812e);
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public int g(Object obj) {
        int i10;
        int iF;
        int length = this.f4808a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iK0 = k0(i12);
            int iQ = Q(i12);
            long jR = R(iK0);
            int iHashCode = 37;
            switch (j0(iK0)) {
                case 0:
                    i10 = i11 * 53;
                    iF = u.f(Double.doubleToLongBits(h1.u(obj, jR)));
                    i11 = i10 + iF;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iF = Float.floatToIntBits(h1.v(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iF = u.f(h1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iF = u.f(h1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iF = h1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iF = u.f(h1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iF = h1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iF = u.c(h1.p(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iF = ((String) h1.z(obj, jR)).hashCode();
                    i11 = i10 + iF;
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    Object objZ = h1.z(obj, jR);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    i10 = i11 * 53;
                    iF = h1.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    i10 = i11 * 53;
                    iF = h1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iF = h1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iF = h1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iF = u.f(h1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iF = h1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iF = u.f(h1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 17:
                    Object objZ2 = h1.z(obj, jR);
                    if (objZ2 != null) {
                        iHashCode = objZ2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30 /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    iF = h1.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iF = h1.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case 51:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = u.f(Double.doubleToLongBits(T(obj, jR)));
                        i11 = i10 + iF;
                    }
                    break;
                case 52:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = Float.floatToIntBits(U(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 53:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = u.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 54:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = u.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 55:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 56:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = u.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 57:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 58:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = u.c(S(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 59:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = ((String) h1.z(obj, jR)).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 60:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = h1.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 61:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = h1.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 62:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 63:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 64:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 65:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = u.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 66:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = V(obj, jR);
                        i11 = i10 + iF;
                    }
                    break;
                case 67:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = u.f(W(obj, jR));
                        i11 = i10 + iF;
                    }
                    break;
                case 68:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = h1.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f4822o.g(obj).hashCode();
        return this.f4813f ? (iHashCode2 * 53) + this.f4823p.c(obj).hashCode() : iHashCode2;
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public void h(Object obj, k1 k1Var) {
        if (k1Var.i() == k1.a.DESCENDING) {
            m0(obj, k1Var);
        } else {
            l0(obj, k1Var);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public void i(Object obj, x0 x0Var, m mVar) {
        mVar.getClass();
        l(obj);
        G(this.f4822o, this.f4823p, obj, x0Var, mVar);
    }
}
