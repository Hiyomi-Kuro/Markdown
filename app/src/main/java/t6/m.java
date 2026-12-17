package t6;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f19394p = androidx.work.impl.utils.futures.c.t();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends m {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l6.j f19395q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f19396r;

        a(l6.j jVar, String str) {
            this.f19395q = jVar;
            this.f19396r = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // t6.m
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List c() {
            return (List) s6.p.f18218t.apply(this.f19395q.q().B().s(this.f19396r));
        }
    }

    public static m a(l6.j jVar, String str) {
        return new a(jVar, str);
    }

    public m8.a b() {
        return this.f19394p;
    }

    abstract Object c();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f19394p.p(c());
        } catch (Throwable th) {
            this.f19394p.q(th);
        }
    }
}
