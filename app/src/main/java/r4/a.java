package r4;

import android.content.Context;
import java.util.List;
import l9.l;
import m9.t;
import m9.v;
import oc.j0;
import oc.k0;
import oc.m2;
import oc.x0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: r4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0321a extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0321a f17272q = new C0321a();

        C0321a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List a(Context context) {
            t.e(context, "it");
            return u.l();
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return a((Context) obj1);
        }
    }

    public static final p9.c a(String str, q4.b bVar, l lVar, j0 j0Var) {
        t.e(str, "name");
        t.e(lVar, "produceMigrations");
        t.e(j0Var, "scope");
        return new c(str, bVar, lVar, j0Var);
    }

    public static /* synthetic */ p9.c b(String str, q4.b bVar, l lVar, j0 j0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            lVar = C0321a.f17272q;
        }
        if ((i10 & 8) != 0) {
            j0Var = k0.a(x0.b().y(m2.b(null, 1, null)));
        }
        return a(str, bVar, lVar, j0Var);
    }
}
