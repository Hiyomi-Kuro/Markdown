package i0;
import f1.g;
import java.util.Spliterator;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f11780a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.s f11781b = g.c(129995601, false, b.f11785p);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l9.s f11782c = g.c(636288403, false, c.f11786p);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static l9.s f11783d = g.c(-1357803046, false, a.f11784p);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.s {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f11784p = new a();

        a() {
        }

        public final void a(g0.g gVar, k0.i iVar, l9.a aVar, x0.o oVar, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = (((i10 & 8) == 0 ? oVar.U(gVar) : oVar.l(gVar)) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= ((i10 & 64) == 0 ? oVar.U(iVar) : oVar.l(iVar)) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                i11 |= oVar.l(aVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
            }
            if (!oVar.C((i11 & 1171) != 1170, i11 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1357803046, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
            }
            c0.q(gVar, iVar, aVar, oVar, i11 & 1022);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.s
        public /* bridge */ /* synthetic */ Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((g0.g) obj, (k0.i) obj2, (l9.a) obj3, (x0.o) obj4, ((Number) obj5).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.s {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f11785p = new b();

        b() {
        }

        public final void a(g0.g gVar, k0.i iVar, l9.a aVar, x0.o oVar, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = (((i10 & 8) == 0 ? oVar.U(gVar) : oVar.l(gVar)) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= ((i10 & 64) == 0 ? oVar.U(iVar) : oVar.l(iVar)) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                i11 |= oVar.l(aVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
            }
            if (!oVar.C((i11 & 1171) != 1170, i11 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(129995601, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
            }
            c0.q(gVar, iVar, aVar, oVar, i11 & 1022);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.s
        public /* bridge */ /* synthetic */ Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((g0.g) obj, (k0.i) obj2, (l9.a) obj3, (x0.o) obj4, ((Number) obj5).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.s {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final c f11786p = new c();

        c() {
        }

        public final void a(g0.g gVar, k0.i iVar, l9.a aVar, x0.o oVar, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = (((i10 & 8) == 0 ? oVar.U(gVar) : oVar.l(gVar)) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= ((i10 & 64) == 0 ? oVar.U(iVar) : oVar.l(iVar)) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                i11 |= oVar.l(aVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
            }
            if (!oVar.C((i11 & 1171) != 1170, i11 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(636288403, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
            }
            c0.q(gVar, iVar, aVar, oVar, i11 & 1022);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.s
        public /* bridge */ /* synthetic */ Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            a((g0.g) obj, (k0.i) obj2, (l9.a) obj3, (x0.o) obj4, ((Number) obj5).intValue());
            return y8.n0.f23721a;
        }
    }

    public final l9.s a() {
        return f11783d;
    }

    public final l9.s b() {
        return f11782c;
    }
}
