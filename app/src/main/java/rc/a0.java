package rc;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17407a = a.f17408a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f17408a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final a0 f17409b = new b0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final a0 f17410c = new c0();

        private a() {
        }

        public static /* synthetic */ a0 b(a aVar, long j10, long j11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = 0;
            }
            if ((i10 & 2) != 0) {
                j11 = LongCompanionObject.MAX_VALUE;
            }
            return aVar.a(j10, j11);
        }

        public final a0 a(long j10, long j11) {
            return new d0(j10, j11);
        }

        public final a0 c() {
            return f17409b;
        }

        public final a0 d() {
            return f17410c;
        }
    }

    d a(e0 e0Var);
}
