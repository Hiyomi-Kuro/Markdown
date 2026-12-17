package t6;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import k6.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l6.c f19372p = new l6.c();

    /* JADX INFO: renamed from: t6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class C0352a extends a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l6.j f19373q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ UUID f19374r;

        C0352a(l6.j jVar, UUID uuid) {
            this.f19373q = jVar;
            this.f19374r = uuid;
        }

        @Override // t6.a
        void g() {
            WorkDatabase workDatabaseQ = this.f19373q.q();
            workDatabaseQ.c();
            try {
                a(this.f19373q, this.f19374r.toString());
                workDatabaseQ.r();
                workDatabaseQ.g();
                f(this.f19373q);
            } catch (Throwable th) {
                workDatabaseQ.g();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l6.j f19375q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f19376r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f19377s;

        b(l6.j jVar, String str, boolean z10) {
            this.f19375q = jVar;
            this.f19376r = str;
            this.f19377s = z10;
        }

        @Override // t6.a
        void g() {
            WorkDatabase workDatabaseQ = this.f19375q.q();
            workDatabaseQ.c();
            try {
                Iterator it = workDatabaseQ.B().k(this.f19376r).iterator();
                while (it.hasNext()) {
                    a(this.f19375q, (String) it.next());
                }
                workDatabaseQ.r();
                workDatabaseQ.g();
                if (this.f19377s) {
                    f(this.f19375q);
                }
            } catch (Throwable th) {
                workDatabaseQ.g();
                throw th;
            }
        }
    }

    public static a b(UUID uuid, l6.j jVar) {
        return new C0352a(jVar, uuid);
    }

    public static a c(String str, l6.j jVar, boolean z10) {
        return new b(jVar, str, z10);
    }

    private void e(WorkDatabase workDatabase, String str) {
        s6.q qVarB = workDatabase.B();
        s6.b bVarT = workDatabase.t();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            t.a aVarM = qVarB.m(str2);
            if (aVarM != t.a.SUCCEEDED && aVarM != t.a.FAILED) {
                qVarB.l(t.a.CANCELLED, str2);
            }
            linkedList.addAll(bVarT.a(str2));
        }
    }

    void a(l6.j jVar, String str) {
        e(jVar.q(), str);
        jVar.o().l(str);
        Iterator it = jVar.p().iterator();
        while (it.hasNext()) {
            ((l6.e) it.next()).d(str);
        }
    }

    public k6.n d() {
        return this.f19372p;
    }

    void f(l6.j jVar) {
        l6.f.b(jVar.k(), jVar.q(), jVar.p());
    }

    abstract void g();

    @Override // java.lang.Runnable
    public void run() {
        try {
            g();
            this.f19372p.b(k6.n.f13313a);
        } catch (Throwable th) {
            this.f19372p.b(new k6.n.b.a(th));
        }
    }
}
