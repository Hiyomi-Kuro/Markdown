package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2535b = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0035a extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ e0[] f2536q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0035a(e0[] e0VarArr) {
                super(2);
                this.f2536q = e0VarArr;
            }

            public final Float a(s.a aVar, float f10) {
                return Float.valueOf(z.b(aVar, true, this.f2536q, f10));
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return a((s.a) obj, ((Number) obj2).floatValue());
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ e0[] f2537q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e0[] e0VarArr) {
                super(2);
                this.f2537q = e0VarArr;
            }

            public final Float a(s.a aVar, float f10) {
                return Float.valueOf(z.b(aVar, false, this.f2537q, f10));
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return a((s.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final e0 a(l9.p pVar) {
            return new e0(pVar, null);
        }

        public final e0 b(e0... e0VarArr) {
            return a(new C0035a(e0VarArr));
        }

        public final e0 c(e0... e0VarArr) {
            return a(new b(e0VarArr));
        }

        private a() {
        }
    }

    public /* synthetic */ e0(l9.p pVar, m9.k kVar) {
        this(pVar);
    }

    @Override // androidx.compose.ui.layout.y
    public float a(float f10, h2.q qVar, h2.q qVar2) {
        return Float.intBitsToFloat((int) (qVar2.K(qVar, q1.e.e((((long) Float.floatToRawIntBits(((int) (qVar.a() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32))) >> 32));
    }

    private e0(l9.p pVar) {
        super(pVar, null);
    }

    public e0() {
        this(null);
    }
}
