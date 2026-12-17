package z5;

import android.os.Bundle;
import m9.t;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24313c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b6.b f24314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f24315b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n0 c(i iVar) {
            iVar.w().a(new b(iVar));
            return n0.f23721a;
        }

        public final h b(final i iVar) {
            t.e(iVar, "owner");
            return new h(new b6.b(iVar, new l9.a() { // from class: z5.g
                @Override // l9.a
                public final Object b() {
                    return h.a.c(iVar);
                }
            }), null);
        }

        private a() {
        }
    }

    public /* synthetic */ h(b6.b bVar, m9.k kVar) {
        this(bVar);
    }

    public static final h a(i iVar) {
        return f24313c.b(iVar);
    }

    public final f b() {
        return this.f24315b;
    }

    public final void c() {
        this.f24314a.f();
    }

    public final void d(Bundle bundle) {
        this.f24314a.h(bundle);
    }

    public final void e(Bundle bundle) {
        t.e(bundle, "outBundle");
        this.f24314a.i(bundle);
    }

    private h(b6.b bVar) {
        this.f24314a = bVar;
        this.f24315b = new f(bVar);
    }
}
