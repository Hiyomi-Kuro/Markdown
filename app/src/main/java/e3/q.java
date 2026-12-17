package e3;

import r1.d1;
import r1.o1;
import r1.s3;
import r1.w3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9640a = a.f9641a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f9641a = new a();

        private a() {
        }

        public final q a(d1 d1Var, float f10) {
            if (d1Var == null) {
                return b.f9642b;
            }
            if (d1Var instanceof w3) {
                return b(m.c(((w3) d1Var).b(), f10));
            }
            if (d1Var instanceof s3) {
                return new c((s3) d1Var, f10);
            }
            throw new y8.t();
        }

        public final q b(long j10) {
            return j10 != 16 ? new d(j10, null) : b.f9642b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f9642b = new b();

        private b() {
        }

        @Override // e3.q
        public long a() {
            return o1.f17182b.e();
        }

        @Override // e3.q
        public /* synthetic */ q b(l9.a aVar) {
            return p.b(this, aVar);
        }

        @Override // e3.q
        public /* synthetic */ q c(q qVar) {
            return p.a(this, qVar);
        }

        @Override // e3.q
        public d1 d() {
            return null;
        }

        @Override // e3.q
        public float f() {
            return Float.NaN;
        }
    }

    long a();

    q b(l9.a aVar);

    q c(q qVar);

    d1 d();

    float f();
}
