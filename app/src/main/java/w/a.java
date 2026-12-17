package w;

import android.os.Build;
import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewConfiguration f20966a;

    public a(ViewConfiguration viewConfiguration) {
        this.f20966a = viewConfiguration;
    }

    @Override // w.s0
    public /* synthetic */ boolean a() {
        return r0.b(this);
    }

    @Override // w.s0
    public /* synthetic */ boolean b(d2.r rVar) {
        return r0.a(this, rVar);
    }

    @Override // w.s0
    public long c(f3.e eVar, d2.r rVar, long j10) {
        float f10 = -e(eVar);
        float f11 = -d(eVar);
        List listC = rVar.c();
        q1.e eVarD = q1.e.d(q1.e.f16606b.c());
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            eVarD = q1.e.d(q1.e.q(eVarD.t(), ((d2.d0) listC.get(i10)).m()));
        }
        long jT = eVarD.t();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jT >> 32)) * f11;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jT & 4294967295L)) * f10;
        return q1.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public final float d(f3.e eVar) {
        return Build.VERSION.SDK_INT > 26 ? r1.f21308a.a(this.f20966a) : eVar.R0(f3.i.m(64));
    }

    public final float e(f3.e eVar) {
        return Build.VERSION.SDK_INT > 26 ? r1.f21308a.b(this.f20966a) : eVar.R0(f3.i.m(64));
    }
}
