package x;

import java.util.ArrayList;
import java.util.List;
import l9.p;
import oc.j0;
import x0.b1;
import x0.g2;
import x0.n5;
import x0.o;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22514t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ j f22515u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ g2 f22516v;

        /* JADX INFO: renamed from: x.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0386a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ List f22517p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ g2 f22518q;

            C0386a(List list, g2 g2Var) {
                this.f22517p = list;
                this.f22518q = g2Var;
            }


            @Override // rc.e
            public Object c(Object obj, c9.e eVar) {
                return a((i) obj, eVar);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object a(i iVar, c9.e eVar) {
                if (iVar instanceof d) {
                    this.f22517p.add(iVar);
                } else if (iVar instanceof e) {
                    this.f22517p.remove(((e) iVar).a());
                }
                this.f22518q.setValue(e9.b.a(!this.f22517p.isEmpty()));
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j jVar, g2 g2Var, c9.e eVar) {
            super(2, eVar);
            this.f22515u = jVar;
            this.f22516v = g2Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.f22515u, this.f22516v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f22514t;
            if (i10 == 0) {
                y.b(obj);
                ArrayList arrayList = new ArrayList();
                rc.d dVarC = this.f22515u.c();
                C0386a c0386a = new C0386a(arrayList, this.f22516v);
                this.f22514t = 1;
                if (dVarC.a(c0386a, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            return n0.f23721a;
        }
    }

    public static final n5 a(j jVar, o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1805515472, i10, -1, "androidx.compose.foundation.interaction.collectIsFocusedAsState (FocusInteraction.kt:63)");
        }
        Object objG = oVar.g();
        o.a aVar = o.f22761a;
        if (objG == aVar.a()) {
            objG = x0.a5.f(Boolean.FALSE, x0.a5.n());
            oVar.L(objG);
        }
        g2 g2Var = (g2) objG;
        int i11 = i10 & 14;
        boolean z10 = ((i11 ^ 6) > 4 && oVar.U(jVar)) || (i10 & 6) == 4;
        Object objG2 = oVar.g();
        if (z10 || objG2 == aVar.a()) {
            objG2 = new a(jVar, g2Var, null);
            oVar.L(objG2);
        }
        b1.d(jVar, (p) objG2, oVar, i11);
        if (x0.y.L()) {
            x0.y.T();
        }
        return g2Var;
    }
}
