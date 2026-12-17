package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f7370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7371b;

    public w(float[] fArr) {
        m9.t.e(fArr, "bufferWithData");
        this.f7370a = fArr;
        this.f7371b = fArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        float[] fArr = this.f7370a;
        if (fArr.length < i10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, s9.g.e(i10, fArr.length * 2));
            m9.t.d(fArrCopyOf, "copyOf(...)");
            this.f7370a = fArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7371b;
    }

    public final void e(float f10) {
        h1.c(this, 0, 1, null);
        float[] fArr = this.f7370a;
        int iD = d();
        this.f7371b = iD + 1;
        fArr[iD] = f10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public float[] a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f7370a, d());
        m9.t.d(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }
}
