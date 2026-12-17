package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e3 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends e3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j3 f17140a;

        public a(j3 j3Var) {
            super(null);
            this.f17140a = j3Var;
        }

        @Override // r1.e3
        public q1.g a() {
            return this.f17140a.getBounds();
        }

        public final j3 b() {
            return this.f17140a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends e3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q1.g f17141a;

        public b(q1.g gVar) {
            super(null);
            this.f17141a = gVar;
        }

        @Override // r1.e3
        public q1.g a() {
            return this.f17141a;
        }

        public final q1.g b() {
            return this.f17141a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && m9.t.a(this.f17141a, ((b) obj).f17141a);
        }

        public int hashCode() {
            return this.f17141a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends e3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q1.i f17142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j3 f17143b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(q1.i iVar) {
            super(null);
            j3 j3Var = null;
            this.f17142a = iVar;
            if (!q1.j.e(iVar)) {
                j3 j3VarA = u0.a();
                i3.c(j3VarA, iVar, null, 2, null);
                j3Var = j3VarA;
            }
            this.f17143b = j3Var;
        }

        @Override // r1.e3
        public q1.g a() {
            return q1.j.d(this.f17142a);
        }

        public final q1.i b() {
            return this.f17142a;
        }

        public final j3 c() {
            return this.f17143b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && m9.t.a(this.f17142a, ((c) obj).f17142a);
        }

        public int hashCode() {
            return this.f17142a.hashCode();
        }
    }

    public /* synthetic */ e3(m9.k kVar) {
        this();
    }

    public abstract q1.g a();

    private e3() {
    }
}
