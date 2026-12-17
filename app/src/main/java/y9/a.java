package y9;

import ca.g1;
import gb.b;
import gb.c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import m9.k0;
import m9.t;
import qa.i0;
import qa.j0;
import z8.u;
import za.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23740a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f23741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f23742c;

    /* JADX INFO: renamed from: y9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0404a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k0 f23743a;

        C0404a(k0 k0Var) {
            this.f23743a = k0Var;
        }

        @Override // za.x.c
        public void a() {
        }

        @Override // za.x.c
        public x.a b(b bVar, g1 g1Var) {
            t.e(bVar, "classId");
            t.e(g1Var, "source");
            if (!t.a(bVar, i0.f16908a.a())) {
                return null;
            }
            this.f23743a.f14416p = true;
            return null;
        }
    }

    static {
        List listO = u.o(j0.f16919a, j0.f16930l, j0.f16931m, j0.f16922d, j0.f16924f, j0.f16927i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.a aVar = b.f10911d;
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(aVar.c((c) it.next()));
        }
        f23741b = linkedHashSet;
        b.a aVar2 = b.f10911d;
        c cVar = j0.f16928j;
        t.d(cVar, "REPEATABLE_ANNOTATION");
        f23742c = aVar2.c(cVar);
    }

    private a() {
    }

    public final b a() {
        return f23742c;
    }

    public final Set b() {
        return f23741b;
    }

    public final boolean c(x xVar) {
        t.e(xVar, "klass");
        k0 k0Var = new k0();
        xVar.c(new C0404a(k0Var), null);
        return k0Var.f14416p;
    }
}
