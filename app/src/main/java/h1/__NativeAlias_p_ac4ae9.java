package h1;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_p_ac4ae9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p.h0 f11429a;

    public __NativeAlias_p_ac4ae9(long[] jArr) {
        p.h0 h0Var;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            h0Var = new p.h0(jArrCopyOf.length);
            h0Var.e(h0Var.f15381b, jArrCopyOf);
        } else {
            h0Var = new p.h0(0, 1, null);
        }
        this.f11429a = h0Var;
    }

    public final void a(long j10) {
        this.f11429a.d(j10);
    }

    public final long[] b() {
        p.h0 h0Var = this.f11429a;
        int i10 = h0Var.f15381b;
        if (i10 == 0) {
            return null;
        }
        long[] jArr = new long[i10];
        long[] jArr2 = h0Var.f15380a;
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = jArr2[i11];
        }
        return jArr;
    }
}
