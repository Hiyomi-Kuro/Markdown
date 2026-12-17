package xc;

import tc.f0;
import tc.i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f23251a = i0.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f23252b = new f0("PERMIT");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f0 f23253c = new f0("TAKEN");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f0 f23254d = new f0("BROKEN");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f0 f23255e = new f0("CANCELLED");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f23256f = i0.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final f h(long j10, f fVar) {
        return new f(j10, fVar, 0);
    }
    public static final int d() {
        return f23251a;
    }

    public static final tc.f0 e() {
        return f23252b;
    }

    public static final tc.f0 g() {
        return f23253c;
    }

    public static final tc.f0 b() {
        return f23254d;
    }

    public static final tc.f0 c() {
        return f23255e;
    }

    public static final int f() {
        return f23256f;
    }

}
