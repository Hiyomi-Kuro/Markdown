package androidx.compose.ui.graphics;

import m9.k;
import p.r;
import r1.z3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2472a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f2473b = z3.a(0.5f, 0.5f);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final long a() {
            return j.f2473b;
        }

        private a() {
        }
    }

    public static long b(long j10) {
        return j10;
    }

    public static final boolean c(long j10, long j11) {
        return j10 == j11;
    }

    public static final float d(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final float e(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static int f(long j10) {
        return r.a(j10);
    }

    public static String g(long j10) {
        return "TransformOrigin(packedValue=" + j10 + ')';
    }
}
