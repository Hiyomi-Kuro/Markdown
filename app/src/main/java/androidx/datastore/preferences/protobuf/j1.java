package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.KotlinVersion;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f4023a = A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f4024b = androidx.datastore.preferences.protobuf.d.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f4025c = m(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f4026d = m(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f4027e = y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f4028f = Q();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f4029g = P();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f4030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f4031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f4032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f4033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f4034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f4035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f4036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f4037o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f4038p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f4039q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f4040r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f4041s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f4042t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f4043u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f4044v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f4045w;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public boolean c(Object obj, long j10) {
            return j1.f4045w ? j1.q(obj, j10) : j1.r(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public double d(Object obj, long j10) {
            return Double.longBitsToDouble(g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public float e(Object obj, long j10) {
            return Float.intBitsToFloat(f(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void j(Object obj, long j10, boolean z10) {
            if (j1.f4045w) {
                j1.F(obj, j10, z10);
            } else {
                j1.G(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void k(Object obj, long j10, byte b10) {
            if (j1.f4045w) {
                j1.I(obj, j10, b10);
            } else {
                j1.J(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void l(Object obj, long j10, double d10) {
            o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void m(Object obj, long j10, float f10) {
            n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public boolean r() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public boolean c(Object obj, long j10) {
            return j1.f4045w ? j1.q(obj, j10) : j1.r(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public double d(Object obj, long j10) {
            return Double.longBitsToDouble(g(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public float e(Object obj, long j10) {
            return Float.intBitsToFloat(f(obj, j10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void j(Object obj, long j10, boolean z10) {
            if (j1.f4045w) {
                j1.F(obj, j10, z10);
            } else {
                j1.G(obj, j10, z10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void k(Object obj, long j10, byte b10) {
            if (j1.f4045w) {
                j1.I(obj, j10, b10);
            } else {
                j1.J(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void l(Object obj, long j10, double d10) {
            o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void m(Object obj, long j10, float f10) {
            n(obj, j10, Float.floatToIntBits(f10));
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public boolean r() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public boolean c(Object obj, long j10) {
            return this.f4046a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public double d(Object obj, long j10) {
            return this.f4046a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public float e(Object obj, long j10) {
            return this.f4046a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void j(Object obj, long j10, boolean z10) {
            this.f4046a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void k(Object obj, long j10, byte b10) {
            this.f4046a.putByte(obj, j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void l(Object obj, long j10, double d10) {
            this.f4046a.putDouble(obj, j10, d10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public void m(Object obj, long j10, float f10) {
            this.f4046a.putFloat(obj, j10, f10);
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public boolean q() {
            if (!super.q()) {
                return false;
            }
            try {
                Class<?> cls = this.f4046a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                j1.D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.j1.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f4046a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                j1.D(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f4046a;

        e(Unsafe unsafe) {
            this.f4046a = unsafe;
        }

        public final int a(Class cls) {
            return this.f4046a.arrayBaseOffset(cls);
        }

        public final int b(Class cls) {
            return this.f4046a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j10);

        public abstract double d(Object obj, long j10);

        public abstract float e(Object obj, long j10);

        public final int f(Object obj, long j10) {
            return this.f4046a.getInt(obj, j10);
        }

        public final long g(Object obj, long j10) {
            return this.f4046a.getLong(obj, j10);
        }

        public final Object h(Object obj, long j10) {
            return this.f4046a.getObject(obj, j10);
        }

        public final long i(Field field) {
            return this.f4046a.objectFieldOffset(field);
        }

        public abstract void j(Object obj, long j10, boolean z10);

        public abstract void k(Object obj, long j10, byte b10);

        public abstract void l(Object obj, long j10, double d10);

        public abstract void m(Object obj, long j10, float f10);

        public final void n(Object obj, long j10, int i10) {
            this.f4046a.putInt(obj, j10, i10);
        }

        public final void o(Object obj, long j10, long j11) {
            this.f4046a.putLong(obj, j10, j11);
        }

        public final void p(Object obj, long j10, Object obj2) {
            this.f4046a.putObject(obj, j10, obj2);
        }

        public boolean q() {
            Unsafe unsafe = this.f4046a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                j1.D(th);
                return false;
            }
        }

        public boolean r() {
            Unsafe unsafe = this.f4046a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return j1.l() != null;
            } catch (Throwable th) {
                j1.D(th);
                return false;
            }
        }
    }

    static {
        long j10 = j(byte[].class);
        f4030h = j10;
        f4031i = j(boolean[].class);
        f4032j = k(boolean[].class);
        f4033k = j(int[].class);
        f4034l = k(int[].class);
        f4035m = j(long[].class);
        f4036n = k(long[].class);
        f4037o = j(float[].class);
        f4038p = k(float[].class);
        f4039q = j(double[].class);
        f4040r = k(double[].class);
        f4041s = j(Object[].class);
        f4042t = k(Object[].class);
        f4043u = o(l());
        f4044v = (int) (j10 & 7);
        f4045w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    static Unsafe A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean B() {
        return f4029g;
    }

    static boolean C() {
        return f4028f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Throwable th) {
        Logger.getLogger(j1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static void E(Object obj, long j10, boolean z10) {
        f4027e.j(obj, j10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(Object obj, long j10, boolean z10) {
        I(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Object obj, long j10, boolean z10) {
        J(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    static void H(byte[] bArr, long j10, byte b10) {
        f4027e.k(bArr, f4030h + j10, b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iW = w(obj, j11);
        int i10 = ((~((int) j10)) & 3) << 3;
        M(obj, j11, ((255 & b10) << i10) | (iW & (~(KotlinVersion.MAX_COMPONENT_VALUE << i10))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        M(obj, j11, ((255 & b10) << i10) | (w(obj, j11) & (~(KotlinVersion.MAX_COMPONENT_VALUE << i10))));
    }

    static void K(Object obj, long j10, double d10) {
        f4027e.l(obj, j10, d10);
    }

    static void L(Object obj, long j10, float f10) {
        f4027e.m(obj, j10, f10);
    }

    static void M(Object obj, long j10, int i10) {
        f4027e.n(obj, j10, i10);
    }

    static void N(Object obj, long j10, long j11) {
        f4027e.o(obj, j10, j11);
    }

    static void O(Object obj, long j10, Object obj2) {
        f4027e.p(obj, j10, obj2);
    }

    private static boolean P() {
        e eVar = f4027e;
        if (eVar == null) {
            return false;
        }
        return eVar.q();
    }

    private static boolean Q() {
        e eVar = f4027e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    static Object i(Class cls) {
        try {
            return f4023a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private static int j(Class cls) {
        if (f4029g) {
            return f4027e.a(cls);
        }
        return -1;
    }

    private static int k(Class cls) {
        if (f4029g) {
            return f4027e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field l() {
        Field fieldN;
        if (androidx.datastore.preferences.protobuf.d.c() && (fieldN = n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldN;
        }
        Field fieldN2 = n(Buffer.class, "address");
        if (fieldN2 == null || fieldN2.getType() != Long.TYPE) {
            return null;
        }
        return fieldN2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean m(Class cls) {
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return false;
        }
        try {
            Class cls2 = f4024b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field n(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long o(Field field) {
        e eVar;
        if (field == null || (eVar = f4027e) == null) {
            return -1L;
        }
        return eVar.i(field);
    }

    static boolean p(Object obj, long j10) {
        return f4027e.c(obj, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(Object obj, long j10) {
        return s(obj, j10) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(Object obj, long j10) {
        return t(obj, j10) != 0;
    }

    private static byte s(Object obj, long j10) {
        return (byte) ((w(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    private static byte t(Object obj, long j10) {
        return (byte) ((w(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & KotlinVersion.MAX_COMPONENT_VALUE);
    }

    static double u(Object obj, long j10) {
        return f4027e.d(obj, j10);
    }

    static float v(Object obj, long j10) {
        return f4027e.e(obj, j10);
    }

    static int w(Object obj, long j10) {
        return f4027e.f(obj, j10);
    }

    static long x(Object obj, long j10) {
        return f4027e.g(obj, j10);
    }

    private static e y() {
        Unsafe unsafe = f4023a;
        if (unsafe == null) {
            return null;
        }
        if (!androidx.datastore.preferences.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (f4025c) {
            return new c(unsafe);
        }
        if (f4026d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object z(Object obj, long j10) {
        return f4027e.h(obj, j10);
    }
}
