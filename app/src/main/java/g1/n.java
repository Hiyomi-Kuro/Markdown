package g1;

import l9.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f10662a = e(new p() { // from class: g1.l
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return n.c((o) obj, obj2);
        }
    }, new l9.l() { // from class: g1.m
        @Override // l9.l
        public final Object m(Object obj) {
            return n.d(obj);
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f10663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l9.l f10664b;

        a(p pVar, l9.l lVar) {
            this.f10663a = pVar;
            this.f10664b = lVar;
        }

        @Override // g1.k
        public Object a(Object obj) {
            return this.f10664b.m(obj);
        }

        @Override // g1.k
        public Object b(o oVar, Object obj) {
            return this.f10663a.u(oVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(o oVar, Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }

    public static final k e(p pVar, l9.l lVar) {
        return new a(pVar, lVar);
    }

    public static final k f() {
        k kVar = f10662a;
        t.c(kVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return kVar;
    }
}
