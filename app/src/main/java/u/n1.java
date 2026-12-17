package u;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n1 implements m1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1 f19835b = new n1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f19836c = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a implements l1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Magnifier f19837a;

        public a(Magnifier magnifier) {
            this.f19837a = magnifier;
        }

        @Override // u.l1
        public long a() {
            return f3.t.c((((long) this.f19837a.getHeight()) & 4294967295L) | (((long) this.f19837a.getWidth()) << 32));
        }

        @Override // u.l1
        public void b(long j10, long j11, float f10) {
            this.f19837a.show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }

        @Override // u.l1
        public void c() {
            this.f19837a.update();
        }

        public final Magnifier d() {
            return this.f19837a;
        }

        @Override // u.l1
        public void dismiss() {
            this.f19837a.dismiss();
        }
    }

    private n1() {
    }

    @Override // u.m1
    public boolean a() {
        return f19836c;
    }

    @Override // u.m1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a b(View view, boolean z10, long j10, float f10, float f11, boolean z11, f3.e eVar, float f12) {
        return new a(new Magnifier(view));
    }
}
