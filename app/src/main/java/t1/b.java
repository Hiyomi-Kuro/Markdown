package t1;

import r1.b3;
import r1.g1;
import r1.j3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f19092a;

        a(d dVar) {
            this.f19092a = dVar;
        }

        @Override // t1.j
        public void a(float[] fArr) {
            this.f19092a.i().m(fArr);
        }

        @Override // t1.j
        public void b(j3 j3Var, int i10) {
            this.f19092a.i().b(j3Var, i10);
        }

        @Override // t1.j
        public void c(float f10, float f11, float f12, float f13, int i10) {
            this.f19092a.i().c(f10, f11, f12, f13, i10);
        }

        @Override // t1.j
        public void d(float f10, float f11) {
            this.f19092a.i().d(f10, f11);
        }

        @Override // t1.j
        public void e(float f10, float f11, long j10) {
            g1 g1VarI = this.f19092a.i();
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            g1VarI.d(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
            g1VarI.e(f10, f11);
            g1VarI.d(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
        }

        @Override // t1.j
        public void f(float f10, float f11, float f12, float f13) {
            g1 g1VarI = this.f19092a.i();
            d dVar = this.f19092a;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (h() >> 32)) - (f12 + f10);
            long jD = q1.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (h() & 4294967295L)) - (f13 + f11))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
            if (!(Float.intBitsToFloat((int) (jD >> 32)) >= 0.0f && Float.intBitsToFloat((int) (jD & 4294967295L)) >= 0.0f)) {
                b3.a("Width and height must be greater than or equal to zero");
            }
            dVar.g(jD);
            g1VarI.d(f10, f11);
        }

        @Override // t1.j
        public void g(float f10, long j10) {
            g1 g1VarI = this.f19092a.i();
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            g1VarI.d(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
            g1VarI.f(f10);
            g1VarI.d(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
        }

        public long h() {
            return this.f19092a.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j b(d dVar) {
        return new a(dVar);
    }
}
