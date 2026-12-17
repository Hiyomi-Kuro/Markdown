package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2514b = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0034a extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ c[] f2515q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0034a(c[] cVarArr) {
                super(2);
                this.f2515q = cVarArr;
            }

            public final Float a(s.a aVar, float f10) {
                return Float.valueOf(z.b(aVar, true, this.f2515q, f10));
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return a((s.a) obj, ((Number) obj2).floatValue());
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ c[] f2516q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c[] cVarArr) {
                super(2);
                this.f2516q = cVarArr;
            }

            public final Float a(s.a aVar, float f10) {
                return Float.valueOf(z.b(aVar, false, this.f2516q, f10));
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return a((s.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final c a(c... cVarArr) {
            return new c(new C0034a(cVarArr), null);
        }

        public final c b(c... cVarArr) {
            return new c(new b(cVarArr), null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(l9.p pVar, m9.k kVar) {
        this(pVar);
    }

    @Override // androidx.compose.ui.layout.y
    public float a(float f10, h2.q qVar, h2.q qVar2) {
        return Float.intBitsToFloat((int) (qVar2.K(qVar, q1.e.e((((long) Float.floatToRawIntBits(((int) (qVar.a() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L))) & 4294967295L));
    }

    private c(l9.p pVar) {
        super(pVar, null);
    }

    public c() {
        this(null);
    }
}
