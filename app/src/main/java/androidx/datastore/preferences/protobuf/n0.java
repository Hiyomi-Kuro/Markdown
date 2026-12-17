package androidx.datastore.preferences.protobuf;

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
final class n0 implements z0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f4084r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f4085s = j1.A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f4086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f4087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k0 f4090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u0 f4093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f4095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f4096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p0 f4098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final z f4099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final g1 f4100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final n f4101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f0 f4102q;

    private n0(int[] iArr, Object[] objArr, int i10, int i11, k0 k0Var, u0 u0Var, boolean z10, int[] iArr2, int i12, int i13, p0 p0Var, z zVar, g1 g1Var, n nVar, f0 f0Var) {
        this.f4086a = iArr;
        this.f4087b = objArr;
        this.f4088c = i10;
        this.f4089d = i11;
        this.f4092g = k0Var instanceof t;
        this.f4093h = u0Var;
        this.f4091f = nVar != null && nVar.e(k0Var);
        this.f4094i = z10;
        this.f4095j = iArr2;
        this.f4096k = i12;
        this.f4097l = i13;
        this.f4098m = p0Var;
        this.f4099n = zVar;
        this.f4100o = g1Var;
        this.f4101p = nVar;
        this.f4090e = k0Var;
        this.f4102q = f0Var;
    }

    private boolean A(Object obj, int i10, int i11) {
        Map mapH = this.f4102q.h(j1.z(obj, R(i10)));
        if (mapH.isEmpty()) {
            return true;
        }
        if (this.f4102q.c(r(i11)).f3959c.a() != l1.c.MESSAGE) {
            return true;
        }
        z0 z0VarC = null;
        for (Object obj2 : mapH.values()) {
            if (z0VarC == null) {
                z0VarC = v0.a().c(obj2.getClass());
            }
            if (!z0VarC.c(obj2)) {
                return false;
            }
        }
        return true;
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
        return j1.w(obj, jY) == j1.w(obj2, jY);
    }

    private boolean D(Object obj, int i10, int i11) {
        return j1.w(obj, (long) (Y(i11) & 1048575)) == i10;
    }

    private static boolean E(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static long F(Object obj, long j10) {
        return j1.x(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:229:0x06d2 A[Catch: all -> 0x06f3, TRY_LEAVE, TryCatch #10 {all -> 0x06f3, blocks: (B:227:0x06cc, B:229:0x06d2, B:240:0x06f7, B:241:0x06fc), top: B:272:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:234:0x06df A[LOOP:2: B:232:0x06db->B:234:0x06df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x06f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x06f7 A[Catch: all -> 0x06f3, TRY_ENTER, TryCatch #10 {all -> 0x06f3, blocks: (B:227:0x06cc, B:229:0x06d2, B:240:0x06f7, B:241:0x06fc), top: B:272:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:246:0x070a A[LOOP:3: B:244:0x0706->B:246:0x070a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x072d A[LOOP:4: B:254:0x0729->B:256:0x072d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x0740  */
    /* JADX WARN: Code duplicated, block: B:316:0x06d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0703 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:? A[RETURN, SYNTHETIC] */
    private void G(g1 unknown, n extensions, Object message, y0 reader, m registry) throws java.io.IOException {
        Object fields = null;
        q extensionFields = null;
        try {
            while (true) {
                int number = reader.w();
                int pos = X(number);
                if (pos < 0) {
                    if (number == Integer.MAX_VALUE) return;
                    Object extension = f4091f ? extensions.b(registry, f4090e, number) : null;
                    if (extension != null) {
                        if (extensionFields == null) extensionFields = extensions.d(message);
                        fields = extensions.g(message, reader, extension, registry, extensionFields, fields, unknown);
                        continue;
                    }
                    if (unknown.q(reader)) {
                        if (reader.C()) continue;
                    } else {
                        if (fields == null) fields = unknown.f(message);
                        if (unknown.m(fields, reader, 0)) continue;
                    }
                    return;
                }
                int typeAndOffset = k0(pos);
                long offset = R(typeAndOffset);
                try {
                    switch (j0(typeAndOffset)) {
                        case 0: j1.K(message, offset, reader.readDouble()); e0(message, pos); break;
                        case 1: j1.L(message, offset, reader.readFloat()); e0(message, pos); break;
                        case 2: j1.N(message, offset, reader.G()); e0(message, pos); break;
                        case 3: j1.N(message, offset, reader.b()); e0(message, pos); break;
                        case 4: j1.M(message, offset, reader.B()); e0(message, pos); break;
                        case 5: j1.N(message, offset, reader.c()); e0(message, pos); break;
                        case 6: j1.M(message, offset, reader.g()); e0(message, pos); break;
                        case 7: j1.E(message, offset, reader.h()); e0(message, pos); break;
                        case 10: j1.O(message, offset, reader.z()); e0(message, pos); break;
                        case 11: j1.M(message, offset, reader.k()); e0(message, pos); break;
                        case 13: j1.M(message, offset, reader.D()); e0(message, pos); break;
                        case 14: j1.N(message, offset, reader.i()); e0(message, pos); break;
                        case 15: j1.M(message, offset, reader.s()); e0(message, pos); break;
                        case 16: j1.N(message, offset, reader.t()); e0(message, pos); break;
                        case 8: b0(message, typeAndOffset, reader); e0(message, pos); break;
                        case 9: {
                            k0 value = (k0) L(message, pos);
                            reader.J(value, s(pos), registry);
                            h0(message, pos, value);
                            break;
                        }
                        case 12: {
                            int value = reader.p();
                            q(pos);
                            j1.M(message, offset, value);
                            e0(message, pos);
                            break;
                        }
                        case 17: {
                            k0 value = (k0) L(message, pos);
                            reader.L(value, s(pos), registry);
                            h0(message, pos, value);
                            break;
                        }
                        case 18: reader.F(f4099n.c(message, offset)); break;
                        case 19: reader.A(f4099n.c(message, offset)); break;
                        case 20: reader.l(f4099n.c(message, offset)); break;
                        case 21: reader.j(f4099n.c(message, offset)); break;
                        case 22: reader.n(f4099n.c(message, offset)); break;
                        case 23: reader.I(f4099n.c(message, offset)); break;
                        case 24: reader.r(f4099n.c(message, offset)); break;
                        case 25: reader.u(f4099n.c(message, offset)); break;
                        case 31: reader.d(f4099n.c(message, offset)); break;
                        case 32: reader.m(f4099n.c(message, offset)); break;
                        case 33: reader.a(f4099n.c(message, offset)); break;
                        case 34: reader.e(f4099n.c(message, offset)); break;
                        case 35: reader.F(f4099n.c(message, offset)); break;
                        case 36: reader.A(f4099n.c(message, offset)); break;
                        case 37: reader.l(f4099n.c(message, offset)); break;
                        case 38: reader.j(f4099n.c(message, offset)); break;
                        case 39: reader.n(f4099n.c(message, offset)); break;
                        case 40: reader.I(f4099n.c(message, offset)); break;
                        case 41: reader.r(f4099n.c(message, offset)); break;
                        case 42: reader.u(f4099n.c(message, offset)); break;
                        case 43: reader.f(f4099n.c(message, offset)); break;
                        case 45: reader.d(f4099n.c(message, offset)); break;
                        case 46: reader.m(f4099n.c(message, offset)); break;
                        case 47: reader.a(f4099n.c(message, offset)); break;
                        case 48: reader.e(f4099n.c(message, offset)); break;
                        case 26: c0(message, typeAndOffset, reader); break;
                        case 27: a0(message, typeAndOffset, reader, s(pos), registry); break;
                        case 28: reader.E(f4099n.c(message, offset)); break;
                        case 29: reader.f(f4099n.c(message, offset)); break;
                        case 30: {
                            List list = f4099n.c(message, offset);
                            reader.o(list);
                            q(pos);
                            fields = b1.z(message, number, list, null, fields, unknown);
                            break;
                        }
                        case 44: {
                            List list = f4099n.c(message, offset);
                            reader.o(list);
                            q(pos);
                            fields = b1.z(message, number, list, null, fields, unknown);
                            break;
                        }
                        case 49: Z(message, offset, reader, s(pos), registry); break;
                        case 50: H(message, pos, r(pos), registry, reader); break;
                        case 51: j1.O(message, offset, Double.valueOf(reader.readDouble())); f0(message, number, pos); break;
                        case 52: j1.O(message, offset, Float.valueOf(reader.readFloat())); f0(message, number, pos); break;
                        case 53: j1.O(message, offset, Long.valueOf(reader.G())); f0(message, number, pos); break;
                        case 54: j1.O(message, offset, Long.valueOf(reader.b())); f0(message, number, pos); break;
                        case 55: j1.O(message, offset, Integer.valueOf(reader.B())); f0(message, number, pos); break;
                        case 56: j1.O(message, offset, Long.valueOf(reader.c())); f0(message, number, pos); break;
                        case 57: j1.O(message, offset, Integer.valueOf(reader.g())); f0(message, number, pos); break;
                        case 58: j1.O(message, offset, Boolean.valueOf(reader.h())); f0(message, number, pos); break;
                        case 61: j1.O(message, offset, reader.z()); f0(message, number, pos); break;
                        case 62: j1.O(message, offset, Integer.valueOf(reader.k())); f0(message, number, pos); break;
                        case 64: j1.O(message, offset, Integer.valueOf(reader.D())); f0(message, number, pos); break;
                        case 65: j1.O(message, offset, Long.valueOf(reader.i())); f0(message, number, pos); break;
                        case 66: j1.O(message, offset, Integer.valueOf(reader.s())); f0(message, number, pos); break;
                        case 67: j1.O(message, offset, Long.valueOf(reader.t())); f0(message, number, pos); break;
                        case 59: b0(message, typeAndOffset, reader); f0(message, number, pos); break;
                        case 60: {
                            k0 value = (k0) M(message, number, pos);
                            reader.J(value, s(pos), registry);
                            i0(message, number, pos, value);
                            break;
                        }
                        case 63: {
                            int value = reader.p();
                            q(pos);
                            j1.O(message, offset, Integer.valueOf(value));
                            f0(message, number, pos);
                            break;
                        }
                        case 68: {
                            k0 value = (k0) M(message, number, pos);
                            reader.L(value, s(pos), registry);
                            i0(message, number, pos, value);
                            break;
                        }
                        default: throw new IllegalStateException("Unknown field type");
                    }
                } catch (v.a invalidWireType) {
                    if (unknown.q(reader)) {
                        if (!reader.C()) return;
                    } else {
                        if (fields == null) fields = unknown.f(message);
                        if (!unknown.m(fields, reader, 0)) return;
                    }
                }
            }
        } finally {
            for (int i = f4096k; i < f4097l; i++) {
                fields = o(message, f4095j[i], fields, unknown, message);
            }
            if (fields != null) unknown.o(message, fields);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    private final void H(Object obj, int i10, Object obj2, m mVar, y0 y0Var) throws java.io.IOException {
        long jR = R(k0(i10));
        Object objZ = j1.z(obj, jR);
        if (objZ == null) {
            objZ = this.f4102q.e(obj2);
            j1.O(obj, jR, objZ);
        } else if (this.f4102q.g(objZ)) {
            Object objE = this.f4102q.e(obj2);
            this.f4102q.a(objE, objZ);
            j1.O(obj, jR, objE);
            objZ = objE;
        }
        y0Var.K(this.f4102q.d(objZ), this.f4102q.c(obj2), mVar);
    }

    private void I(Object obj, Object obj2, int i10) {
        if (w(obj2, i10)) {
            long jR = R(k0(i10));
            Unsafe unsafe = f4085s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i10) + " is present but null: " + obj2);
            }
            z0 z0VarS = s(i10);
            if (!w(obj, i10)) {
                if (B(object)) {
                    Object objF = z0VarS.f();
                    z0VarS.a(objF, object);
                    unsafe.putObject(obj, jR, objF);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                e0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objF2 = z0VarS.f();
                z0VarS.a(objF2, object2);
                unsafe.putObject(obj, jR, objF2);
                object2 = objF2;
            }
            z0VarS.a(object2, object);
        }
    }

    private void J(Object obj, Object obj2, int i10) {
        int iQ = Q(i10);
        if (D(obj2, iQ, i10)) {
            long jR = R(k0(i10));
            Unsafe unsafe = f4085s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i10) + " is present but null: " + obj2);
            }
            z0 z0VarS = s(i10);
            if (!D(obj, iQ, i10)) {
                if (B(object)) {
                    Object objF = z0VarS.f();
                    z0VarS.a(objF, object);
                    unsafe.putObject(obj, jR, objF);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                f0(obj, iQ, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objF2 = z0VarS.f();
                z0VarS.a(objF2, object2);
                unsafe.putObject(obj, jR, objF2);
                object2 = objF2;
            }
            z0VarS.a(object2, object);
        }
    }

    private void K(Object obj, Object obj2, int i10) {
        int iK0 = k0(i10);
        long jR = R(iK0);
        int iQ = Q(i10);
        switch (j0(iK0)) {
            case 0:
                if (w(obj2, i10)) {
                    j1.K(obj, jR, j1.u(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 1:
                if (w(obj2, i10)) {
                    j1.L(obj, jR, j1.v(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 2:
                if (w(obj2, i10)) {
                    j1.N(obj, jR, j1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 3:
                if (w(obj2, i10)) {
                    j1.N(obj, jR, j1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 4:
                if (w(obj2, i10)) {
                    j1.M(obj, jR, j1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 5:
                if (w(obj2, i10)) {
                    j1.N(obj, jR, j1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 6:
                if (w(obj2, i10)) {
                    j1.M(obj, jR, j1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 7:
                if (w(obj2, i10)) {
                    j1.E(obj, jR, j1.p(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 8:
                if (w(obj2, i10)) {
                    j1.O(obj, jR, j1.z(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                I(obj, obj2, i10);
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                if (w(obj2, i10)) {
                    j1.O(obj, jR, j1.z(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                if (w(obj2, i10)) {
                    j1.M(obj, jR, j1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 12:
                if (w(obj2, i10)) {
                    j1.M(obj, jR, j1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 13:
                if (w(obj2, i10)) {
                    j1.M(obj, jR, j1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 14:
                if (w(obj2, i10)) {
                    j1.N(obj, jR, j1.x(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 15:
                if (w(obj2, i10)) {
                    j1.M(obj, jR, j1.w(obj2, jR));
                    e0(obj, i10);
                }
                break;
            case 16:
                if (w(obj2, i10)) {
                    j1.N(obj, jR, j1.x(obj2, jR));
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
                this.f4099n.a(obj, obj2, jR);
                break;
            case 50:
                b1.E(this.f4102q, obj, obj2, jR);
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
                    j1.O(obj, jR, j1.z(obj2, jR));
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
                    j1.O(obj, jR, j1.z(obj2, jR));
                    f0(obj, iQ, i10);
                }
                break;
            case 68:
                J(obj, obj2, i10);
                break;
        }
    }

    private Object L(Object obj, int i10) {
        z0 z0VarS = s(i10);
        long jR = R(k0(i10));
        if (!w(obj, i10)) {
            return z0VarS.f();
        }
        Object object = f4085s.getObject(obj, jR);
        if (B(object)) {
            return object;
        }
        Object objF = z0VarS.f();
        if (object != null) {
            z0VarS.a(objF, object);
        }
        return objF;
    }

    private Object M(Object obj, int i10, int i11) {
        z0 z0VarS = s(i11);
        if (!D(obj, i10, i11)) {
            return z0VarS.f();
        }
        Object object = f4085s.getObject(obj, R(k0(i11)));
        if (B(object)) {
            return object;
        }
        Object objF = z0VarS.f();
        if (object != null) {
            z0VarS.a(objF, object);
        }
        return objF;
    }

    static n0 N(Class cls, i0 i0Var, p0 p0Var, z zVar, g1 g1Var, n nVar, f0 f0Var) {
        if (i0Var instanceof x0) {
            return P((x0) i0Var, p0Var, zVar, g1Var, nVar, f0Var);
        }
        androidx.appcompat.app.g0.a(i0Var);
        return O(null, p0Var, zVar, g1Var, nVar, f0Var);
    }

    static n0 O(d1 d1Var, p0 p0Var, z zVar, g1 g1Var, n nVar, f0 f0Var) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0250  */
    /* JADX WARN: Code duplicated, block: B:122:0x0253  */
    /* JADX WARN: Code duplicated, block: B:125:0x026a  */
    /* JADX WARN: Code duplicated, block: B:126:0x026d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0325  */
    /* JADX WARN: Code duplicated, block: B:179:0x0374  */
    /* JADX WARN: Code duplicated, block: B:182:0x0381  */
    private static int readInfoInt(String info, int[] cursor) {
        int next = info.charAt(cursor[0]++);
        if (next < 0xD800) return next;
        int result = next & 0x1FFF;
        int shift = 13;
        while ((next = info.charAt(cursor[0]++)) >= 0xD800) {
            result |= (next & 0x1FFF) << shift;
            shift += 13;
        }
        return result | (next << shift);
    }

    static n0 P(x0 info, p0 listSchema, z fieldSchema, g1 unknown, n extensions, f0 mapSchema) {
        String text = info.e();
        int[] cursor = {0};
        readInfoInt(text, cursor); // flags
        int fieldCount = readInfoInt(text, cursor);
        int oneofCount = 0, min = 0, max = 0, entries = 0, maps = 0, repeated = 0, checked = 0;
        if (fieldCount != 0) {
            oneofCount = readInfoInt(text, cursor);
            readInfoInt(text, cursor); // has-bits count
            min = readInfoInt(text, cursor);
            max = readInfoInt(text, cursor);
            entries = readInfoInt(text, cursor);
            maps = readInfoInt(text, cursor);
            repeated = readInfoInt(text, cursor);
            checked = readInfoInt(text, cursor);
        }
        int[] indices = new int[checked + maps + repeated];
        int[] buffer = new int[entries * 3];
        Object[] objects = new Object[entries * 2];
        Object[] source = info.d();
        Class<?> cls = info.b().getClass();
        int sourcePos = oneofCount * 2 + (fieldCount == 0 ? 0 : 0);
        // The header's has-bits count is also part of the source prefix.
        int[] header = {0};
        readInfoInt(text, header);
        readInfoInt(text, header);
        if (fieldCount != 0) {
            readInfoInt(text, header);
            sourcePos += readInfoInt(text, header);
        }
        int checkPos = 0, mapPos = checked, repeatedPos = checked + maps, pos = 0;
        while (cursor[0] < text.length()) {
            int number = readInfoInt(text, cursor);
            int bits = readInfoInt(text, cursor);
            int type = bits & 255;
            if ((bits & 0x400) != 0) indices[checkPos++] = pos;
            int fieldOffset, presenceOffset = 0xFFFFF, shift = 0;
            int objectIndex = (pos / 3) * 2;
            if (type >= 51) {
                int oneofIndex = readInfoInt(text, cursor);
                int oneofType = type - 51;
                if (oneofType == 9 || oneofType == 17 ||
                    (oneofType == 12 && (info.c() == u0.PROTO2 || (bits & 0x800) != 0))) {
                    objects[objectIndex + 1] = source[sourcePos++];
                }
                int index = oneofIndex * 2;
                Field field = infoField(cls, source, index);
                fieldOffset = (int) f4085s.objectFieldOffset(field);
                Field caseField = infoField(cls, source, index + 1);
                presenceOffset = (int) f4085s.objectFieldOffset(caseField);
            } else {
                Field field = d0(cls, (String) source[sourcePos++]);
                if (type == 9 || type == 17) {
                    objects[objectIndex + 1] = field.getType();
                } else if (type == 27 || type == 49) {
                    objects[objectIndex + 1] = source[sourcePos++];
                } else if (type == 12 || type == 30 || type == 44) {
                    if (info.c() == u0.PROTO2 || (bits & 0x800) != 0)
                        objects[objectIndex + 1] = source[sourcePos++];
                } else if (type == 50) {
                    indices[mapPos++] = pos;
                    objects[objectIndex] = source[sourcePos++];
                    if ((bits & 0x800) != 0) objects[objectIndex + 1] = source[sourcePos++];
                }
                fieldOffset = (int) f4085s.objectFieldOffset(field);
                if ((bits & 0x1000) != 0 && type <= 17) {
                    int hasIndex = readInfoInt(text, cursor);
                    Field hasField = infoField(cls, source, oneofCount * 2 + hasIndex / 32);
                    presenceOffset = (int) f4085s.objectFieldOffset(hasField);
                    shift = hasIndex % 32;
                }
                if (type >= 18 && type <= 49) indices[repeatedPos++] = fieldOffset;
            }
            buffer[pos++] = number;
            buffer[pos++] = ((bits & 0x200) != 0 ? 0x20000000 : 0)
                    | ((bits & 0x100) != 0 ? 0x10000000 : 0)
                    | ((bits & 0x800) != 0 ? 0x80000000 : 0)
                    | (type << 20) | fieldOffset;
            buffer[pos++] = (shift << 20) | presenceOffset;
        }
        return new n0(buffer, objects, min, max, info.b(), info.c(), false,
                indices, checked, checked + maps, listSchema, fieldSchema, unknown, extensions, mapSchema);
    }

    private static Field infoField(Class<?> cls, Object[] source, int index) {
        Object value = source[index];
        if (value instanceof Field) return (Field) value;
        Field field = d0(cls, (String) value);
        source[index] = field;
        return field;
    }

    private int Q(int i10) {
        return this.f4086a[i10];
    }

    private static long R(int i10) {
        return i10 & 1048575;
    }

    private static boolean S(Object obj, long j10) {
        return ((Boolean) j1.z(obj, j10)).booleanValue();
    }

    private static double T(Object obj, long j10) {
        return ((Double) j1.z(obj, j10)).doubleValue();
    }

    private static float U(Object obj, long j10) {
        return ((Float) j1.z(obj, j10)).floatValue();
    }

    private static int V(Object obj, long j10) {
        return ((Integer) j1.z(obj, j10)).intValue();
    }

    private static long W(Object obj, long j10) {
        return ((Long) j1.z(obj, j10)).longValue();
    }

    private int X(int i10) {
        if (i10 < this.f4088c || i10 > this.f4089d) {
            return -1;
        }
        return g0(i10, 0);
    }

    private int Y(int i10) {
        return this.f4086a[i10 + 2];
    }

    private void Z(Object obj, long j10, y0 y0Var, z0 z0Var, m mVar) throws java.io.IOException {
        y0Var.M(this.f4099n.c(obj, j10), z0Var, mVar);
    }

    private void a0(Object obj, int i10, y0 y0Var, z0 z0Var, m mVar) throws java.io.IOException {
        y0Var.N(this.f4099n.c(obj, R(i10)), z0Var, mVar);
    }

    private void b0(Object obj, int i10, y0 y0Var) throws java.io.IOException {
        if (v(i10)) {
            j1.O(obj, R(i10), y0Var.H());
        } else if (this.f4092g) {
            j1.O(obj, R(i10), y0Var.v());
        } else {
            j1.O(obj, R(i10), y0Var.z());
        }
    }

    private void c0(Object obj, int i10, y0 y0Var) throws java.io.IOException {
        if (v(i10)) {
            y0Var.y(this.f4099n.c(obj, R(i10)));
        } else {
            y0Var.x(this.f4099n.c(obj, R(i10)));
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
        j1.M(obj, j10, (1 << (iY >>> 20)) | j1.w(obj, j10));
    }

    private void f0(Object obj, int i10, int i11) {
        j1.M(obj, Y(i11) & 1048575, i10);
    }

    private int g0(int i10, int i11) {
        int length = (this.f4086a.length / 3) - 1;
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
        f4085s.putObject(obj, R(k0(i10)), obj2);
        e0(obj, i10);
    }

    private void i0(Object obj, int i10, int i11, Object obj2) {
        f4085s.putObject(obj, R(k0(i11)), obj2);
        f0(obj, i10, i11);
    }

    private boolean j(Object obj, Object obj2, int i10) {
        return w(obj, i10) == w(obj2, i10);
    }

    private static int j0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private static boolean k(Object obj, long j10) {
        return j1.p(obj, j10);
    }

    private int k0(int i10) {
        return this.f4086a[i10 + 1];
    }

    private static void l(Object obj) {
        if (B(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    private void l0(Object obj, m1 m1Var) throws java.io.IOException {
        Map.Entry entry;
        Iterator it;
        int i10;
        int i11;
        int i12;
        n0 n0Var = this;
        if (n0Var.f4091f) {
            q qVarC = n0Var.f4101p.c(obj);
            if (qVarC.j()) {
                entry = null;
                it = null;
            } else {
                Iterator itN = qVarC.n();
                entry = (Map.Entry) itN.next();
                it = itN;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = n0Var.f4086a.length;
        Unsafe unsafe = f4085s;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        while (i13 < length) {
            int iK0 = n0Var.k0(i13);
            int iQ = n0Var.Q(i13);
            int iJ0 = j0(iK0);
            if (iJ0 <= 17) {
                int i16 = n0Var.f4086a[i13 + 2];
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
            while (entry != null && n0Var.f4101p.a(entry) <= iQ) {
                n0Var.f4101p.j(m1Var, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jR = R(iK0);
            switch (iJ0) {
                case 0:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.e(iQ, m(obj, jR));
                    }
                    break;
                case 1:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.A(iQ, p(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 2:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.n(iQ, unsafe.getLong(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 3:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.l(iQ, unsafe.getLong(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 4:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.r(iQ, unsafe.getInt(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 5:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.h(iQ, unsafe.getLong(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 6:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.d(iQ, unsafe.getInt(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 7:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.o(iQ, k(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 8:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        n0Var.o0(iQ, unsafe.getObject(obj, jR), m1Var);
                    }
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.M(iQ, unsafe.getObject(obj, jR), n0Var.s(i13));
                    }
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.L(iQ, (f) unsafe.getObject(obj, jR));
                    }
                    n0Var = this;
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.b(iQ, unsafe.getInt(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 12:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.D(iQ, unsafe.getInt(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 13:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.p(iQ, unsafe.getInt(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 14:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.u(iQ, unsafe.getLong(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 15:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.H(iQ, unsafe.getInt(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 16:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.z(iQ, unsafe.getLong(obj, jR));
                    }
                    n0Var = this;
                    break;
                case 17:
                    if (n0Var.x(obj, i13, i10, i11, i12)) {
                        m1Var.O(iQ, unsafe.getObject(obj, jR), n0Var.s(i13));
                    }
                    break;
                case 18:
                    b1.N(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 19:
                    b1.R(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 20:
                    b1.U(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 21:
                    b1.c0(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 22:
                    b1.T(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 23:
                    b1.Q(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 24:
                    b1.P(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 25:
                    b1.L(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 26:
                    b1.a0(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var);
                    break;
                case 27:
                    b1.V(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, n0Var.s(i13));
                    break;
                case 28:
                    b1.M(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var);
                    break;
                case 29:
                    b1.b0(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 30 /* 30 */:
                    b1.O(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 31:
                    b1.W(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 32:
                    b1.X(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 33:
                    b1.Y(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 34:
                    b1.Z(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, false);
                    break;
                case 35:
                    b1.N(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 36:
                    b1.R(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 37:
                    b1.U(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 38:
                    b1.c0(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 39:
                    b1.T(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 40:
                    b1.Q(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 41:
                    b1.P(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 42:
                    b1.L(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 43:
                    b1.b0(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 44:
                    b1.O(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 45:
                    b1.W(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 46:
                    b1.X(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 47:
                    b1.Y(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 48:
                    b1.Z(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, true);
                    break;
                case 49:
                    b1.S(n0Var.Q(i13), (List) unsafe.getObject(obj, jR), m1Var, n0Var.s(i13));
                    break;
                case 50:
                    n0Var.n0(m1Var, iQ, unsafe.getObject(obj, jR), i13);
                    break;
                case 51:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.e(iQ, T(obj, jR));
                    }
                    break;
                case 52:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.A(iQ, U(obj, jR));
                    }
                    break;
                case 53:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.n(iQ, W(obj, jR));
                    }
                    break;
                case 54:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.l(iQ, W(obj, jR));
                    }
                    break;
                case 55:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.r(iQ, V(obj, jR));
                    }
                    break;
                case 56:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.h(iQ, W(obj, jR));
                    }
                    break;
                case 57:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.d(iQ, V(obj, jR));
                    }
                    break;
                case 58:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.o(iQ, S(obj, jR));
                    }
                    break;
                case 59:
                    if (n0Var.D(obj, iQ, i13)) {
                        n0Var.o0(iQ, unsafe.getObject(obj, jR), m1Var);
                    }
                    break;
                case 60:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.M(iQ, unsafe.getObject(obj, jR), n0Var.s(i13));
                    }
                    break;
                case 61:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.L(iQ, (f) unsafe.getObject(obj, jR));
                    }
                    break;
                case 62:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.b(iQ, V(obj, jR));
                    }
                    break;
                case 63:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.D(iQ, V(obj, jR));
                    }
                    break;
                case 64:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.p(iQ, V(obj, jR));
                    }
                    break;
                case 65:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.u(iQ, W(obj, jR));
                    }
                    break;
                case 66:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.H(iQ, V(obj, jR));
                    }
                    break;
                case 67:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.z(iQ, W(obj, jR));
                    }
                    break;
                case 68:
                    if (n0Var.D(obj, iQ, i13)) {
                        m1Var.O(iQ, unsafe.getObject(obj, jR), n0Var.s(i13));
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
            n0Var.f4101p.j(m1Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        n0Var.p0(n0Var.f4100o, obj, m1Var);
    }

    private static double m(Object obj, long j10) {
        return j1.u(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void m0(Object obj, m1 m1Var) throws java.io.IOException {
        Iterator itE;
        Map.Entry entry;
        p0(this.f4100o, obj, m1Var);
        if (this.f4091f) {
            q qVarC = this.f4101p.c(obj);
            if (qVarC.j()) {
                itE = null;
                entry = null;
            } else {
                itE = qVarC.e();
                entry = (Map.Entry) itE.next();
            }
        } else {
            itE = null;
            entry = null;
        }
        for (int length = this.f4086a.length - 3; length >= 0; length -= 3) {
            int iK0 = k0(length);
            int iQ = Q(length);
            while (entry != null && this.f4101p.a(entry) > iQ) {
                this.f4101p.j(m1Var, entry);
                entry = itE.hasNext() ? (Map.Entry) itE.next() : null;
            }
            switch (j0(iK0)) {
                case 0:
                    if (w(obj, length)) {
                        m1Var.e(iQ, m(obj, R(iK0)));
                    }
                    break;
                case 1:
                    if (w(obj, length)) {
                        m1Var.A(iQ, p(obj, R(iK0)));
                    }
                    break;
                case 2:
                    if (w(obj, length)) {
                        m1Var.n(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 3:
                    if (w(obj, length)) {
                        m1Var.l(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 4:
                    if (w(obj, length)) {
                        m1Var.r(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 5:
                    if (w(obj, length)) {
                        m1Var.h(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 6:
                    if (w(obj, length)) {
                        m1Var.d(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 7:
                    if (w(obj, length)) {
                        m1Var.o(iQ, k(obj, R(iK0)));
                    }
                    break;
                case 8:
                    if (w(obj, length)) {
                        o0(iQ, j1.z(obj, R(iK0)), m1Var);
                    }
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    if (w(obj, length)) {
                        m1Var.M(iQ, j1.z(obj, R(iK0)), s(length));
                    }
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    if (w(obj, length)) {
                        m1Var.L(iQ, (f) j1.z(obj, R(iK0)));
                    }
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    if (w(obj, length)) {
                        m1Var.b(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 12:
                    if (w(obj, length)) {
                        m1Var.D(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 13:
                    if (w(obj, length)) {
                        m1Var.p(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 14:
                    if (w(obj, length)) {
                        m1Var.u(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 15:
                    if (w(obj, length)) {
                        m1Var.H(iQ, u(obj, R(iK0)));
                    }
                    break;
                case 16:
                    if (w(obj, length)) {
                        m1Var.z(iQ, F(obj, R(iK0)));
                    }
                    break;
                case 17:
                    if (w(obj, length)) {
                        m1Var.O(iQ, j1.z(obj, R(iK0)), s(length));
                    }
                    break;
                case 18:
                    b1.N(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 19:
                    b1.R(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 20:
                    b1.U(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 21:
                    b1.c0(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 22:
                    b1.T(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 23:
                    b1.Q(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 24:
                    b1.P(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 25:
                    b1.L(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 26:
                    b1.a0(Q(length), (List) j1.z(obj, R(iK0)), m1Var);
                    break;
                case 27:
                    b1.V(Q(length), (List) j1.z(obj, R(iK0)), m1Var, s(length));
                    break;
                case 28:
                    b1.M(Q(length), (List) j1.z(obj, R(iK0)), m1Var);
                    break;
                case 29:
                    b1.b0(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 30 /* 30 */:
                    b1.O(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 31:
                    b1.W(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 32:
                    b1.X(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 33:
                    b1.Y(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 34:
                    b1.Z(Q(length), (List) j1.z(obj, R(iK0)), m1Var, false);
                    break;
                case 35:
                    b1.N(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 36:
                    b1.R(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 37:
                    b1.U(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 38:
                    b1.c0(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 39:
                    b1.T(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 40:
                    b1.Q(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 41:
                    b1.P(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 42:
                    b1.L(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 43:
                    b1.b0(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 44:
                    b1.O(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 45:
                    b1.W(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 46:
                    b1.X(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 47:
                    b1.Y(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 48:
                    b1.Z(Q(length), (List) j1.z(obj, R(iK0)), m1Var, true);
                    break;
                case 49:
                    b1.S(Q(length), (List) j1.z(obj, R(iK0)), m1Var, s(length));
                    break;
                case 50:
                    n0(m1Var, iQ, j1.z(obj, R(iK0)), length);
                    break;
                case 51:
                    if (D(obj, iQ, length)) {
                        m1Var.e(iQ, T(obj, R(iK0)));
                    }
                    break;
                case 52:
                    if (D(obj, iQ, length)) {
                        m1Var.A(iQ, U(obj, R(iK0)));
                    }
                    break;
                case 53:
                    if (D(obj, iQ, length)) {
                        m1Var.n(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 54:
                    if (D(obj, iQ, length)) {
                        m1Var.l(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 55:
                    if (D(obj, iQ, length)) {
                        m1Var.r(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 56:
                    if (D(obj, iQ, length)) {
                        m1Var.h(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 57:
                    if (D(obj, iQ, length)) {
                        m1Var.d(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 58:
                    if (D(obj, iQ, length)) {
                        m1Var.o(iQ, S(obj, R(iK0)));
                    }
                    break;
                case 59:
                    if (D(obj, iQ, length)) {
                        o0(iQ, j1.z(obj, R(iK0)), m1Var);
                    }
                    break;
                case 60:
                    if (D(obj, iQ, length)) {
                        m1Var.M(iQ, j1.z(obj, R(iK0)), s(length));
                    }
                    break;
                case 61:
                    if (D(obj, iQ, length)) {
                        m1Var.L(iQ, (f) j1.z(obj, R(iK0)));
                    }
                    break;
                case 62:
                    if (D(obj, iQ, length)) {
                        m1Var.b(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 63:
                    if (D(obj, iQ, length)) {
                        m1Var.D(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 64:
                    if (D(obj, iQ, length)) {
                        m1Var.p(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 65:
                    if (D(obj, iQ, length)) {
                        m1Var.u(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 66:
                    if (D(obj, iQ, length)) {
                        m1Var.H(iQ, V(obj, R(iK0)));
                    }
                    break;
                case 67:
                    if (D(obj, iQ, length)) {
                        m1Var.z(iQ, W(obj, R(iK0)));
                    }
                    break;
                case 68:
                    if (D(obj, iQ, length)) {
                        m1Var.O(iQ, j1.z(obj, R(iK0)), s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f4101p.j(m1Var, entry);
            entry = itE.hasNext() ? (Map.Entry) itE.next() : null;
        }
    }

    private boolean n(Object obj, Object obj2, int i10) {
        int iK0 = k0(i10);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                return j(obj, obj2, i10) && Double.doubleToLongBits(j1.u(obj, jR)) == Double.doubleToLongBits(j1.u(obj2, jR));
            case 1:
                return j(obj, obj2, i10) && Float.floatToIntBits(j1.v(obj, jR)) == Float.floatToIntBits(j1.v(obj2, jR));
            case 2:
                return j(obj, obj2, i10) && j1.x(obj, jR) == j1.x(obj2, jR);
            case 3:
                return j(obj, obj2, i10) && j1.x(obj, jR) == j1.x(obj2, jR);
            case 4:
                return j(obj, obj2, i10) && j1.w(obj, jR) == j1.w(obj2, jR);
            case 5:
                return j(obj, obj2, i10) && j1.x(obj, jR) == j1.x(obj2, jR);
            case 6:
                return j(obj, obj2, i10) && j1.w(obj, jR) == j1.w(obj2, jR);
            case 7:
                return j(obj, obj2, i10) && j1.p(obj, jR) == j1.p(obj2, jR);
            case 8:
                return j(obj, obj2, i10) && b1.H(j1.z(obj, jR), j1.z(obj2, jR));
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return j(obj, obj2, i10) && b1.H(j1.z(obj, jR), j1.z(obj2, jR));
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return j(obj, obj2, i10) && b1.H(j1.z(obj, jR), j1.z(obj2, jR));
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return j(obj, obj2, i10) && j1.w(obj, jR) == j1.w(obj2, jR);
            case 12:
                return j(obj, obj2, i10) && j1.w(obj, jR) == j1.w(obj2, jR);
            case 13:
                return j(obj, obj2, i10) && j1.w(obj, jR) == j1.w(obj2, jR);
            case 14:
                return j(obj, obj2, i10) && j1.x(obj, jR) == j1.x(obj2, jR);
            case 15:
                return j(obj, obj2, i10) && j1.w(obj, jR) == j1.w(obj2, jR);
            case 16:
                return j(obj, obj2, i10) && j1.x(obj, jR) == j1.x(obj2, jR);
            case 17:
                return j(obj, obj2, i10) && b1.H(j1.z(obj, jR), j1.z(obj2, jR));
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
                return b1.H(j1.z(obj, jR), j1.z(obj2, jR));
            case 50:
                return b1.H(j1.z(obj, jR), j1.z(obj2, jR));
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
                return C(obj, obj2, i10) && b1.H(j1.z(obj, jR), j1.z(obj2, jR));
            default:
                return true;
        }
    }

    private void n0(m1 m1Var, int i10, Object obj, int i11) throws java.io.IOException {
        if (obj != null) {
            m1Var.N(i10, this.f4102q.c(r(i11)), this.f4102q.h(obj));
        }
    }

    private Object o(Object obj, int i10, Object obj2, g1 g1Var, Object obj3) {
        Q(i10);
        if (j1.z(obj, R(k0(i10))) == null) {
            return obj2;
        }
        q(i10);
        return obj2;
    }

    private void o0(int i10, Object obj, m1 m1Var) throws java.io.IOException {
        if (obj instanceof String) {
            m1Var.k(i10, (String) obj);
        } else {
            m1Var.L(i10, (f) obj);
        }
    }

    private static float p(Object obj, long j10) {
        return j1.v(obj, j10);
    }

    private void p0(g1 g1Var, Object obj, m1 m1Var) throws java.io.IOException {
        g1Var.t(g1Var.g(obj), m1Var);
    }

    private u.a q(int i10) {
        androidx.appcompat.app.g0.a(this.f4087b[((i10 / 3) * 2) + 1]);
        return null;
    }

    private Object r(int i10) {
        return this.f4087b[(i10 / 3) * 2];
    }

    private z0 s(int i10) {
        int i11 = (i10 / 3) * 2;
        z0 z0Var = (z0) this.f4087b[i11];
        if (z0Var != null) {
            return z0Var;
        }
        z0 z0VarC = v0.a().c((Class) this.f4087b[i11 + 1]);
        this.f4087b[i11] = z0VarC;
        return z0VarC;
    }

    private int t(g1 g1Var, Object obj) {
        return g1Var.h(g1Var.g(obj));
    }

    private static int u(Object obj, long j10) {
        return j1.w(obj, j10);
    }

    private static boolean v(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean w(Object obj, int i10) {
        boolean zEquals;
        int iY = Y(i10);
        long j10 = 1048575 & iY;
        if (j10 != 1048575) {
            return (j1.w(obj, j10) & (1 << (iY >>> 20))) != 0;
        }
        int iK0 = k0(i10);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                return Double.doubleToRawLongBits(j1.u(obj, jR)) != 0;
            case 1:
                return Float.floatToRawIntBits(j1.v(obj, jR)) != 0;
            case 2:
                return j1.x(obj, jR) != 0;
            case 3:
                return j1.x(obj, jR) != 0;
            case 4:
                return j1.w(obj, jR) != 0;
            case 5:
                return j1.x(obj, jR) != 0;
            case 6:
                return j1.w(obj, jR) != 0;
            case 7:
                return j1.p(obj, jR);
            case 8:
                Object objZ = j1.z(obj, jR);
                if (objZ instanceof String) {
                    zEquals = ((String) objZ).isEmpty();
                } else {
                    if (!(objZ instanceof f)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = f.f3964q.equals(objZ);
                }
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return j1.z(obj, jR) != null;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                zEquals = f.f3964q.equals(j1.z(obj, jR));
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return j1.w(obj, jR) != 0;
            case 12:
                return j1.w(obj, jR) != 0;
            case 13:
                return j1.w(obj, jR) != 0;
            case 14:
                return j1.x(obj, jR) != 0;
            case 15:
                return j1.w(obj, jR) != 0;
            case 16:
                return j1.x(obj, jR) != 0;
            case 17:
                return j1.z(obj, jR) != null;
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

    private static boolean y(Object obj, int i10, z0 z0Var) {
        return z0Var.c(j1.z(obj, R(i10)));
    }

    private boolean z(Object obj, int i10, int i11) {
        List list = (List) j1.z(obj, R(i10));
        if (list.isEmpty()) {
            return true;
        }
        z0 z0VarS = s(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!z0VarS.c(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public void a(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f4086a.length; i10 += 3) {
            K(obj, obj2, i10);
        }
        b1.F(this.f4100o, obj, obj2);
        if (this.f4091f) {
            b1.D(this.f4101p, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.z0
    public void b(Object obj) {
        if (B(obj)) {
            if (obj instanceof t) {
                t tVar = (t) obj;
                tVar.m();
                tVar.l();
                tVar.E();
            }
            int length = this.f4086a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iK0 = k0(i10);
                long jR = R(iK0);
                int iJ0 = j0(iK0);
                if (iJ0 != 9) {
                    if (iJ0 != 60 && iJ0 != 68) {
                        switch (iJ0) {
                            case 17:
                                if (w(obj, i10)) {
                                    s(i10).b(f4085s.getObject(obj, jR));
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
                                this.f4099n.b(obj, jR);
                                break;
                            case 50:
                                Unsafe unsafe = f4085s;
                                Object object = unsafe.getObject(obj, jR);
                                if (object != null) {
                                    unsafe.putObject(obj, jR, this.f4102q.b(object));
                                }
                                break;
                        }
                    } else if (D(obj, Q(i10), i10)) {
                        s(i10).b(f4085s.getObject(obj, jR));
                    }
                } else if (w(obj, i10)) {
                    s(i10).b(f4085s.getObject(obj, jR));
                }
            }
            this.f4100o.j(obj);
            if (this.f4091f) {
                this.f4101p.f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0096 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.z0
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 1048575;
        int i14 = 0;
        while (i12 < this.f4096k) {
            int i15 = this.f4095j[i12];
            int iQ = Q(i15);
            int iK0 = k0(i15);
            int i16 = this.f4086a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i13) {
                if (i17 != 1048575) {
                    i14 = f4085s.getInt(obj, i17);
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
        return !this.f4091f || this.f4101p.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public boolean d(Object obj, Object obj2) {
        int length = this.f4086a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!n(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f4100o.g(obj).equals(this.f4100o.g(obj2))) {
            return false;
        }
        if (this.f4091f) {
            return this.f4101p.c(obj).equals(this.f4101p.c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0554 A[PHI: r0 r1
  0x0554: PHI (r0v2 androidx.datastore.preferences.protobuf.n0) = 
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v24 androidx.datastore.preferences.protobuf.n0)
  (r0v30 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
  (r0v1 androidx.datastore.preferences.protobuf.n0)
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
    @Override // androidx.datastore.preferences.protobuf.z0
    public int e(Object obj) {
        int i10;
        int iH;
        int iP;
        int iW;
        int i11;
        int iO;
        int iQ;
        n0 n0Var = this;
        Object obj2 = obj;
        Unsafe unsafe = f4085s;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i13 < n0Var.f4086a.length) {
            int iK0 = n0Var.k0(i13);
            int iJ0 = j0(iK0);
            int iQ2 = n0Var.Q(i13);
            int i17 = n0Var.f4086a[i13 + 2];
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
            if (iJ0 < r.f4118d0.a() || iJ0 > r.f4131q0.a()) {
                i18 = 0;
            }
            switch (iJ0) {
                case 0:
                    if (!n0Var.x(obj2, i13, i14, i15, i10)) {
                        i16 = i19;
                    } else {
                        iH = i.h(iQ2, 0.0d);
                        i16 = i19 + iH;
                    }
                    break;
                case 1:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iP = i.p(iQ2, 0.0f);
                        i16 = i19 + iP;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 2:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.w(iQ2, unsafe.getLong(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case 3:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.R(iQ2, unsafe.getLong(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case 4:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.u(iQ2, unsafe.getInt(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case 5:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iP = i.n(iQ2, 0L);
                        i16 = i19 + iP;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 6:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iP = i.l(iQ2, 0);
                        i16 = i19 + iP;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 7:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iP = i.c(iQ2, true);
                        i16 = i19 + iP;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 8:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        Object object = unsafe.getObject(obj2, jR);
                        iW = object instanceof f ? i.f(iQ2, (f) object) : i.M(iQ2, (String) object);
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    if (!n0Var.x(obj2, i13, i14, i15, i10)) {
                        i16 = i19;
                    } else {
                        iH = b1.o(iQ2, unsafe.getObject(obj2, jR), n0Var.s(i13));
                        i16 = i19 + iH;
                    }
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.f(iQ2, (f) unsafe.getObject(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.P(iQ2, unsafe.getInt(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case 12:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.j(iQ2, unsafe.getInt(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case 13:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iP = i.E(iQ2, 0);
                        i16 = i19 + iP;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 14:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iP = i.G(iQ2, 0L);
                        i16 = i19 + iP;
                        n0Var = this;
                        obj2 = obj;
                    }
                    n0Var = this;
                    obj2 = obj;
                    i16 = i19;
                    break;
                case 15:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.I(iQ2, unsafe.getInt(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case 16:
                    if (n0Var.x(obj2, i13, i14, i15, i10)) {
                        iW = i.K(iQ2, unsafe.getLong(obj2, jR));
                        i16 = i19 + iW;
                        n0Var = this;
                    }
                    n0Var = this;
                    i16 = i19;
                    break;
                case 17:
                    if (!n0Var.x(obj2, i13, i14, i15, i10)) {
                        i16 = i19;
                    } else {
                        iH = i.r(iQ2, (k0) unsafe.getObject(obj2, jR), n0Var.s(i13));
                        i16 = i19 + iH;
                    }
                    break;
                case 18:
                    iH = b1.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 19:
                    iH = b1.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 20:
                    iH = b1.m(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 21:
                    iH = b1.x(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 22:
                    iH = b1.k(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 23:
                    iH = b1.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 24:
                    iH = b1.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 25:
                    iH = b1.a(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 26:
                    iH = b1.u(iQ2, (List) unsafe.getObject(obj2, jR));
                    i16 = i19 + iH;
                    break;
                case 27:
                    iH = b1.p(iQ2, (List) unsafe.getObject(obj2, jR), n0Var.s(i13));
                    i16 = i19 + iH;
                    break;
                case 28:
                    iH = b1.c(iQ2, (List) unsafe.getObject(obj2, jR));
                    i16 = i19 + iH;
                    break;
                case 29:
                    iH = b1.v(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 30 /* 30 */:
                    iH = b1.d(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 31:
                    iH = b1.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 32:
                    iH = b1.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 33:
                    iH = b1.q(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 34:
                    iH = b1.s(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i16 = i19 + iH;
                    break;
                case 35:
                    i11 = b1.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 36:
                    i11 = b1.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 37:
                    i11 = b1.n((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 38:
                    i11 = b1.y((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 39:
                    i11 = b1.l((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 40:
                    i11 = b1.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 41:
                    i11 = b1.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 42:
                    i11 = b1.b((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 43:
                    i11 = b1.w((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 44:
                    i11 = b1.e((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 45:
                    i11 = b1.g((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 46:
                    i11 = b1.i((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 47:
                    i11 = b1.r((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 48:
                    i11 = b1.t((List) unsafe.getObject(obj2, jR));
                    if (i11 <= 0) {
                        i16 = i19;
                    } else {
                        if (n0Var.f4094i) {
                            unsafe.putInt(obj2, i18, i11);
                        }
                        iO = i.O(iQ2);
                        iQ = i.Q(i11);
                        i16 = i19 + iO + iQ + i11;
                    }
                    break;
                case 49:
                    iH = b1.j(iQ2, (List) unsafe.getObject(obj2, jR), n0Var.s(i13));
                    i16 = i19 + iH;
                    break;
                case 50:
                    iH = n0Var.f4102q.f(iQ2, unsafe.getObject(obj2, jR), n0Var.r(i13));
                    i16 = i19 + iH;
                    break;
                case 51:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.h(iQ2, 0.0d);
                        i16 = i19 + iH;
                    }
                    break;
                case 52:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.p(iQ2, 0.0f);
                        i16 = i19 + iH;
                    }
                    break;
                case 53:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.w(iQ2, W(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 54:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.R(iQ2, W(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 55:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.u(iQ2, V(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 56:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.n(iQ2, 0L);
                        i16 = i19 + iH;
                    }
                    break;
                case 57:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.l(iQ2, 0);
                        i16 = i19 + iH;
                    }
                    break;
                case 58:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.c(iQ2, true);
                        i16 = i19 + iH;
                    }
                    break;
                case 59:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jR);
                        iH = object2 instanceof f ? i.f(iQ2, (f) object2) : i.M(iQ2, (String) object2);
                        i16 = i19 + iH;
                    }
                    break;
                case 60:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = b1.o(iQ2, unsafe.getObject(obj2, jR), n0Var.s(i13));
                        i16 = i19 + iH;
                    }
                    break;
                case 61:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.f(iQ2, (f) unsafe.getObject(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 62:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.P(iQ2, V(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 63:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.j(iQ2, V(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 64:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.E(iQ2, 0);
                        i16 = i19 + iH;
                    }
                    break;
                case 65:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.G(iQ2, 0L);
                        i16 = i19 + iH;
                    }
                    break;
                case 66:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.I(iQ2, V(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 67:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.K(iQ2, W(obj2, jR));
                        i16 = i19 + iH;
                    }
                    break;
                case 68:
                    if (!n0Var.D(obj2, iQ2, i13)) {
                        i16 = i19;
                    } else {
                        iH = i.r(iQ2, (k0) unsafe.getObject(obj2, jR), n0Var.s(i13));
                        i16 = i19 + iH;
                    }
                    break;
                default:
                    i16 = i19;
                    break;
            }
            i13 += 3;
            i12 = 1048575;
        }
        int iT = i16 + n0Var.t(n0Var.f4100o, obj2);
        return n0Var.f4091f ? iT + n0Var.f4101p.c(obj2).h() : iT;
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public Object f() {
        return this.f4098m.a(this.f4090e);
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public int g(Object obj) {
        int i10;
        int iF;
        int length = this.f4086a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iK0 = k0(i12);
            int iQ = Q(i12);
            long jR = R(iK0);
            int iHashCode = 37;
            switch (j0(iK0)) {
                case 0:
                    i10 = i11 * 53;
                    iF = u.f(Double.doubleToLongBits(j1.u(obj, jR)));
                    i11 = i10 + iF;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iF = Float.floatToIntBits(j1.v(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iF = u.f(j1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iF = u.f(j1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iF = j1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iF = u.f(j1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iF = j1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iF = u.c(j1.p(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iF = ((String) j1.z(obj, jR)).hashCode();
                    i11 = i10 + iF;
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    Object objZ = j1.z(obj, jR);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    i10 = i11 * 53;
                    iF = j1.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    i10 = i11 * 53;
                    iF = j1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iF = j1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iF = j1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iF = u.f(j1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iF = j1.w(obj, jR);
                    i11 = i10 + iF;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iF = u.f(j1.x(obj, jR));
                    i11 = i10 + iF;
                    break;
                case 17:
                    Object objZ2 = j1.z(obj, jR);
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
                    iF = j1.z(obj, jR).hashCode();
                    i11 = i10 + iF;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iF = j1.z(obj, jR).hashCode();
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
                        iF = ((String) j1.z(obj, jR)).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 60:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = j1.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 61:
                    if (D(obj, iQ, i12)) {
                        i10 = i11 * 53;
                        iF = j1.z(obj, jR).hashCode();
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
                        iF = j1.z(obj, jR).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f4100o.g(obj).hashCode();
        return this.f4091f ? (iHashCode2 * 53) + this.f4101p.c(obj).hashCode() : iHashCode2;
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public void h(Object obj, y0 y0Var, m mVar) throws java.io.IOException {
        mVar.getClass();
        l(obj);
        G(this.f4100o, this.f4101p, obj, y0Var, mVar);
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public void i(Object obj, m1 m1Var) throws java.io.IOException {
        if (m1Var.i() == m1.a.DESCENDING) {
            m0(obj, m1Var);
        } else {
            l0(obj, m1Var);
        }
    }
}
