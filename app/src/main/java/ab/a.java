package ab;

import db.c;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m9.k;
import m9.t;
import s9.g;
import z8.n;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC0013a f864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f872i;

    /* JADX INFO: renamed from: ab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum EnumC0013a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Map f874r;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f883p;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final /* synthetic */ f9.a f882z = f9.b.a(values());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0014a f873q = new C0014a(null);

        /* JADX INFO: renamed from: ab.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0014a {
            public /* synthetic */ C0014a(k kVar) {
                this();
            }

            public final EnumC0013a a(int i10) {
                EnumC0013a enumC0013a = (EnumC0013a) EnumC0013a.f874r.get(Integer.valueOf(i10));
                return enumC0013a == null ? EnumC0013a.UNKNOWN : enumC0013a;
            }

            private C0014a() {
            }
        }

        static {
            EnumC0013a[] enumC0013aArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(p0.e(enumC0013aArrValues.length), 16));
            for (EnumC0013a enumC0013a : enumC0013aArrValues) {
                linkedHashMap.put(Integer.valueOf(enumC0013a.f883p), enumC0013a);
            }
            f874r = linkedHashMap;
        }

        EnumC0013a(int i10) {
            this.f883p = i10;
        }

        public static final EnumC0013a g(int i10) {
            return f873q.a(i10);
        }
    }

    public a(EnumC0013a enumC0013a, c cVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10, String str2, byte[] bArr) {
        t.e(enumC0013a, "kind");
        t.e(cVar, "metadataVersion");
        this.f864a = enumC0013a;
        this.f865b = cVar;
        this.f866c = strArr;
        this.f867d = strArr2;
        this.f868e = strArr3;
        this.f869f = str;
        this.f870g = i10;
        this.f871h = str2;
        this.f872i = bArr;
    }

    private final boolean h(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final String[] a() {
        return this.f866c;
    }

    public final String[] b() {
        return this.f867d;
    }

    public final EnumC0013a c() {
        return this.f864a;
    }

    public final c d() {
        return this.f865b;
    }

    public final String e() {
        String str = this.f869f;
        if (this.f864a == EnumC0013a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    public final List f() {
        String[] strArr = this.f866c;
        if (this.f864a != EnumC0013a.MULTIFILE_CLASS) {
            strArr = null;
        }
        List listD = strArr != null ? n.d(strArr) : null;
        return listD == null ? u.l() : listD;
    }

    public final String[] g() {
        return this.f868e;
    }

    public final boolean i() {
        return h(this.f870g, 2);
    }

    public final boolean j() {
        return h(this.f870g, 16) && !h(this.f870g, 32);
    }

    public String toString() {
        return this.f864a + " version=" + this.f865b;
    }
}
