package w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21015a = a.f21016a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f21016a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final s.l f21017b = s.m.h(0.0f, 0.0f, null, 7, null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f f21018c = new C0369a();

        /* JADX INFO: renamed from: w.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0369a implements f {
            C0369a() {
            }

            @Override // w.f
            public /* synthetic */ float a(float f10, float f11, float f12) {
                return e.a(this, f10, f11, f12);
            }

            @Override // w.f
            public /* synthetic */ s.l b() {
                return e.b(this);
            }
        }

        private a() {
        }

        public final float a(float f10, float f11, float f12) {
            float f13 = f11 + f10;
            if (f10 >= 0.0f && f13 <= f12) {
                return 0.0f;
            }
            if (f10 < 0.0f && f13 > f12) {
                return 0.0f;
            }
            float f14 = f13 - f12;
            return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
        }

        public final f b() {
            return f21018c;
        }

        public final s.l c() {
            return f21017b;
        }
    }

    float a(float f10, float f11, float f12);

    s.l b();
}
