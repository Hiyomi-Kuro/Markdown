package f4;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f10121a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f10122b = new long[20];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10123c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10124d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10125e = 0;

    s0() {
    }

    private void b() {
        this.f10124d = 0;
        this.f10123c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j10;
        int i10 = this.f10124d;
        if (i10 < 2) {
            return 0.0f;
        }
        int i11 = this.f10125e;
        int i12 = ((i11 + 20) - (i10 - 1)) % 20;
        long j11 = this.f10122b[i11];
        while (true) {
            jArr = this.f10122b;
            j10 = jArr[i12];
            if (j11 - j10 <= 100) {
                break;
            }
            this.f10124d--;
            i12 = (i12 + 1) % 20;
        }
        int i13 = this.f10124d;
        if (i13 < 2) {
            return 0.0f;
        }
        if (i13 == 2) {
            int i14 = (i12 + 1) % 20;
            long j12 = jArr[i14];
            if (j10 == j12) {
                return 0.0f;
            }
            return this.f10121a[i14] / (j12 - j10);
        }
        int i15 = 0;
        float fAbs = 0.0f;
        for (int i16 = 0; i16 < this.f10124d - 1; i16++) {
            int i17 = i16 + i12;
            long[] jArr2 = this.f10122b;
            long j13 = jArr2[i17 % 20];
            int i18 = (i17 + 1) % 20;
            if (jArr2[i18] != j13) {
                i15++;
                float f10 = f(fAbs);
                float f11 = this.f10121a[i18] / (this.f10122b[i18] - j13);
                fAbs += (f11 - f10) * Math.abs(f11);
                if (i15 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return f(fAbs);
    }

    private static float f(float f10) {
        return (f10 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f10) * 2.0f));
    }

    void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f10124d != 0 && eventTime - this.f10122b[this.f10125e] > 40) {
            b();
        }
        int i10 = (this.f10125e + 1) % 20;
        this.f10125e = i10;
        int i11 = this.f10124d;
        if (i11 != 20) {
            this.f10124d = i11 + 1;
        }
        this.f10121a[i10] = motionEvent.getAxisValue(26);
        this.f10122b[this.f10125e] = eventTime;
    }

    void c(int i10, float f10) {
        float fE = e() * i10;
        this.f10123c = fE;
        if (fE < (-Math.abs(f10))) {
            this.f10123c = -Math.abs(f10);
        } else if (this.f10123c > Math.abs(f10)) {
            this.f10123c = Math.abs(f10);
        }
    }

    float d(int i10) {
        if (i10 != 26) {
            return 0.0f;
        }
        return this.f10123c;
    }
}
