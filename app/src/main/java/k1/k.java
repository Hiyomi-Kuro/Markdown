package k1;

import m9.v;
import m9.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f13134q = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(n.b bVar) {
            return Boolean.valueOf(!(bVar instanceof j));
        }

        @Override // l9.l
        public final Object m(Object obj) {
            return a((n.b) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x0.o f13135q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x0.o oVar) {
            super(2);
            this.f13135q = oVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n a(n nVar, n.b bVar) {
            boolean z10 = bVar instanceof j;
            n nVarD = bVar;
            if (z10) {
                l9.q qVarG = ((j) bVar).g();
                m9.t.c(qVarG, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                nVarD = k.d(this.f13135q, (n) ((l9.q) v0.d(qVarG, 3)).l(n.f13140a, this.f13135q, 0));
            }
            return nVar.e(nVarD);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return a((n) obj, (n.b) obj2);
        }
    }

    public static final n b(n nVar, l9.l lVar, l9.q qVar) {
        return nVar.e(new j(lVar, qVar));
    }

    public static /* synthetic */ n c(n nVar, l9.l lVar, l9.q qVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = androidx.compose.ui.platform.__NativeProbePlatformX2.a();
        }
        return b(nVar, lVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n d(x0.o oVar, n nVar) {
        if (nVar.a(a.f13134q)) {
            return nVar;
        }
        oVar.e(1219399079);
        n nVar2 = (n) nVar.b(n.f13140a, new b(oVar));
        oVar.Q();
        return nVar2;
    }

    public static final n e(x0.o oVar, n nVar) {
        oVar.V(439770924);
        n nVarD = d(oVar, nVar);
        oVar.K();
        return nVarD;
    }
}
