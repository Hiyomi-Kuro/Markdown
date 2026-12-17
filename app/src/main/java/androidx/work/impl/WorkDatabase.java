package androidx.work.impl;

import android.content.Context;
import androidx.room.g;
import androidx.room.h;
import c6.c;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import s6.e;
import s6.k;
import s6.__NativeAlias_n_bc6df4;
import s6.q;
import s6.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f5832l = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements c6.c.InterfaceC0118c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5833a;

        a(Context context) {
            this.f5833a = context;
        }

        @Override // c6.c.InterfaceC0118c
        public c6.c a(c6.c.b bVar) {
            c6.c.b.a aVarA = c6.c.b.a(this.f5833a);
            aVarA.c(bVar.f7076b).b(bVar.f7077c).d(true);
            return new d6.c().a(aVarA.a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends h.b {
        b() {
        }

        @Override // androidx.room.h.b
        public void c(c6.b bVar) {
            super.c(bVar);
            bVar.e();
            try {
                bVar.j(WorkDatabase.w());
                bVar.x();
            } finally {
                bVar.G();
            }
        }
    }

    public static WorkDatabase s(Context context, Executor executor, boolean z10) {
        h.a aVarA;
        if (z10) {
            aVarA = g.c(context, WorkDatabase.class).c();
        } else {
            aVarA = g.a(context, WorkDatabase.class, l6.h.d());
            aVarA.f(new a(context));
        }
        return (WorkDatabase) aVarA.g(executor).a(u()).b(androidx.work.impl.a.f5842a).b(new androidx.work.impl.a.h(context, 2, 3)).b(androidx.work.impl.a.f5843b).b(androidx.work.impl.a.f5844c).b(new androidx.work.impl.a.h(context, 5, 6)).b(androidx.work.impl.a.f5845d).b(androidx.work.impl.a.f5846e).b(androidx.work.impl.a.f5847f).b(new androidx.work.impl.a.i(context)).b(new androidx.work.impl.a.h(context, 10, 11)).b(androidx.work.impl.a.f5848g).e().d();
    }

    static h.b u() {
        return new b();
    }

    static long v() {
        return System.currentTimeMillis() - f5832l;
    }

    static String w() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + v() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract __NativeAlias_n_bc6df4 A();

    public abstract q B();

    public abstract t C();

    public abstract s6.b t();

    public abstract e x();

    public abstract s6.h y();

    public abstract k z();
}
