package u;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_o1_51e698 implements m1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final __NativeAlias_o1_51e698 f19841b = new __NativeAlias_o1_51e698();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f19842c = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends n1.a {
        public a(Magnifier magnifier) {
            super(magnifier);
        }

        @Override // u.n1.a, u.l1
        public void b(long j10, long j11, float f10) {
            if (!Float.isNaN(f10)) {
                d().setZoom(f10);
            }
            if ((9223372034707292159L & j11) != 9205357640488583168L) {
                d().show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
            } else {
                d().show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
            }
        }
    }

    private __NativeAlias_o1_51e698() {
    }

    @Override // u.m1
    public boolean a() {
        return f19842c;
    }

    @Override // u.m1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a b(View view, boolean z10, long j10, float f10, float f11, boolean z11, f3.e eVar, float f12) {
        if (z10) {
            return new a(new Magnifier(view));
        }
        long jK1 = eVar.k1(j10);
        float fR0 = eVar.R0(f10);
        float fR1 = eVar.R0(f11);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jK1 != 9205357640488583168L) {
            builder.setSize(o9.a.b(Float.intBitsToFloat((int) (jK1 >> 32))), o9.a.b(Float.intBitsToFloat((int) (jK1 & 4294967295L))));
        }
        if (!Float.isNaN(fR0)) {
            builder.setCornerRadius(fR0);
        }
        if (!Float.isNaN(fR1)) {
            builder.setElevation(fR1);
        }
        if (!Float.isNaN(f12)) {
            builder.setInitialZoom(f12);
        }
        builder.setClippingEnabled(z11);
        return new a(builder.build());
    }
}
