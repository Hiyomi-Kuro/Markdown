package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z0.c f12442q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z0.c cVar) {
            super(1);
            this.f12442q = cVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(k1.n.b bVar) {
            this.f12442q.b(bVar);
            return Boolean.TRUE;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a((k1.n.b) obj);
        }
    }

    public static final int c(k1.n.b bVar, k1.n.b bVar2) {
        if (m9.t.a(bVar, bVar2)) {
            return 2;
        }
        return k1.d.a(bVar, bVar2) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z0.c d(k1.n nVar, z0.c cVar, z0.c cVar2) {
        cVar2.b(nVar);
        a aVar = null;
        while (cVar2.n() != 0) {
            k1.n nVar2 = (k1.n) cVar2.t(cVar2.n() - 1);
            if (nVar2 instanceof k1.h) {
                k1.h hVar = (k1.h) nVar2;
                cVar2.b(hVar.g());
                cVar2.b(hVar.i());
            } else if (nVar2 instanceof k1.n.b) {
                cVar.b(nVar2);
            } else {
                if (aVar == null) {
                    aVar = new a(cVar);
                }
                nVar2.a(aVar);
                aVar = aVar;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b1 b1Var, k1.n.c cVar) {
        m9.t.c(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        b1Var.i(cVar);
    }
}
