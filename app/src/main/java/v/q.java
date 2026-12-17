package v;

import x0.g2;
import y.e;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2 f20697a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {

        /* JADX INFO: renamed from: v.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0364a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0364a f20698a = new C0364a();

            private C0364a() {
                super(null);
            }

            public String toString() {
                return "Closed";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f20699a;

            public /* synthetic */ b(long j10, m9.k kVar) {
                this(j10);
            }

            public final long a() {
                return this.f20699a;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof b) {
                    return q1.e.j(this.f20699a, ((b) obj).f20699a);
                }
                return false;
            }

            public int hashCode() {
                return q1.e.o(this.f20699a);
            }

            public String toString() {
                return "Open(offset=" + ((Object) q1.e.s(this.f20699a)) + ')';
            }

            private b(long j10) {
                super(null);
                this.f20699a = j10;
                if ((j10 & 9223372034707292159L) != 9205357640488583168L) {
                    return;
                }
                e.c("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public q(a aVar) {
        this.f20697a = x0.a5.f(aVar, x0.a5.n());
    }

    public final a a() {
        return (a) this.f20697a.getValue();
    }

    public final void b(a aVar) {
        this.f20697a.setValue(aVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            return m9.t.a(((q) obj).a(), a());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return "ContextMenuState(status=" + a() + ')';
    }

    public /* synthetic */ q(a aVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? a.C0364a.f20698a : aVar);
    }
}
