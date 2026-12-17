package j0;

import j2.k;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;
import l9.l;
import m9.q;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends q implements l {
        a(Object obj) {
            super(1, obj, f0.a.class, "addFilter", "addFilter$foundation_release(Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            y((l) obj);
            return n0.f23721a;
        }

        public final void y(l lVar) {
            ((f0.a) this.f14404q).b(lVar);
        }
    }

    public static final g0.c c(k kVar) {
        final f0.a aVar = new f0.a();
        e(kVar, new a(aVar), new l() { // from class: j0.c
            @Override // l9.l
            public final Object m(Object obj) {
                return e.d(aVar, (l) obj);
            }
        });
        return aVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 d(f0.a aVar, l lVar) {
        lVar.m(aVar);
        return n0.f23721a;
    }

    private static final void e(k kVar, final l lVar, final l lVar2) {
        o2.c(kVar, b.f12296a, new l() { // from class: j0.d
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(e.f(lVar2, lVar, (__NativeAlias_n2_bf2635) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(l lVar, l lVar2, __NativeAlias_n2_bf2635 n2Var) {
        if (!(n2Var instanceof j0.a)) {
            throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
        }
        lVar.m(((j0.a) n2Var).e2());
        return true;
    }
}
