package androidx.concurrent.futures;

import e9.h;
import java.util.concurrent.ExecutionException;
import l9.l;
import m9.t;
import m9.v;
import oc.n;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m8.a f3326q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m8.a aVar) {
            super(1);
            this.f3326q = aVar;
        }

        public final void a(Throwable th) {
            this.f3326q.cancel(false);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    public static final Object b(m8.a aVar, c9.e eVar) throws Throwable {
        try {
            if (aVar.isDone()) {
                return androidx.concurrent.futures.a.j(aVar);
            }
            n nVar = new n(d9.b.c(eVar), 1);
            aVar.a(new f(aVar, nVar), c.INSTANCE);
            nVar.h(new a(aVar));
            Object objV = nVar.v();
            if (objV == d9.b.f()) {
                h.c(eVar);
            }
            return objV;
        } catch (ExecutionException e10) {
            throw c(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable c(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        if (cause == null) {
            t.n();
        }
        return cause;
    }
}
