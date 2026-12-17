package db;

import bb.w;
import java.util.Spliterator;
import kotlin.KotlinVersion;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f9450f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w.d f9452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y8.f f9453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f9454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9455e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: db.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final /* synthetic */ class C0156a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f9456a;

            static {
                int[] iArr = new int[w.c.values().length];
                try {
                    iArr[w.c.WARNING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[w.c.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[w.c.HIDDEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9456a = iArr;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final i a(int i10, d dVar, j jVar) {
            y8.f fVar;
            t.e(dVar, "nameResolver");
            t.e(jVar, "table");
            w wVarB = jVar.b(i10);
            if (wVarB == null) {
                return null;
            }
            b bVarA = b.f9457d.a(wVarB.J() ? Integer.valueOf(wVarB.D()) : null, wVarB.K() ? Integer.valueOf(wVarB.E()) : null);
            w.c cVarB = wVarB.B();
            t.b(cVarB);
            int i11 = C0156a.f9456a[cVarB.ordinal()];
            if (i11 == 1) {
                fVar = y8.f.WARNING;
            } else if (i11 == 2) {
                fVar = y8.f.ERROR;
            } else {
                if (i11 != 3) {
                    throw new y8.t();
                }
                fVar = y8.f.HIDDEN;
            }
            y8.f fVar2 = fVar;
            Integer numValueOf = wVarB.G() ? Integer.valueOf(wVarB.A()) : null;
            String string = wVarB.I() ? dVar.getString(wVarB.C()) : null;
            w.d dVarF = wVarB.F();
            t.d(dVarF, "getVersionKind(...)");
            return new i(bVarA, dVarF, fVar2, numValueOf, string);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f9457d = new a(null);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f9458e = new b(Spliterator.NONNULL, Spliterator.NONNULL, Spliterator.NONNULL);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9461c;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final b a(Integer num, Integer num2) {
                if (num2 != null) {
                    return new b(num2.intValue() & KotlinVersion.MAX_COMPONENT_VALUE, (num2.intValue() >> 8) & KotlinVersion.MAX_COMPONENT_VALUE, (num2.intValue() >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
                }
                return num != null ? new b(num.intValue() & 7, (num.intValue() >> 3) & 15, (num.intValue() >> 7) & 127) : b.f9458e;
            }

            private a() {
            }
        }

        public b(int i10, int i11, int i12) {
            this.f9459a = i10;
            this.f9460b = i11;
            this.f9461c = i12;
        }

        public final String a() {
            StringBuilder sb2;
            int i10;
            if (this.f9461c == 0) {
                sb2 = new StringBuilder();
                sb2.append(this.f9459a);
                sb2.append('.');
                i10 = this.f9460b;
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.f9459a);
                sb2.append('.');
                sb2.append(this.f9460b);
                sb2.append('.');
                i10 = this.f9461c;
            }
            sb2.append(i10);
            return sb2.toString();
        }

        public final int b() {
            return this.f9459a;
        }

        public final int c() {
            return this.f9460b;
        }

        public final int d() {
            return this.f9461c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f9459a == bVar.f9459a && this.f9460b == bVar.f9460b && this.f9461c == bVar.f9461c;
        }

        public int hashCode() {
            return (((this.f9459a * 31) + this.f9460b) * 31) + this.f9461c;
        }

        public String toString() {
            return a();
        }
    }

    public i(b bVar, w.d dVar, y8.f fVar, Integer num, String str) {
        t.e(bVar, "version");
        t.e(dVar, "kind");
        t.e(fVar, "level");
        this.f9451a = bVar;
        this.f9452b = dVar;
        this.f9453c = fVar;
        this.f9454d = num;
        this.f9455e = str;
    }

    public final Integer a() {
        return this.f9454d;
    }

    public final w.d b() {
        return this.f9452b;
    }

    public final y8.f c() {
        return this.f9453c;
    }

    public final String d() {
        return this.f9455e;
    }

    public final b e() {
        return this.f9451a;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("since ");
        sb2.append(this.f9451a);
        sb2.append(' ');
        sb2.append(this.f9453c);
        String str2 = "";
        if (this.f9454d != null) {
            str = " error " + this.f9454d.intValue();
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f9455e != null) {
            str2 = ": " + this.f9455e;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
