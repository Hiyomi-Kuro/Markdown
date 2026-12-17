package s6;

import androidx.appcompat.app.g0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements __NativeAlias_n_bc6df4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.room.h f18210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w5.a f18211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w5.d f18212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w5.d f18213d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends w5.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // w5.a
        public /* bridge */ /* synthetic */ void g(c6.f fVar, Object obj) {
            g0.a(obj);
            i(fVar, null);
        }

        public void i(c6.f fVar, m mVar) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends w5.d {
        b(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends w5.d {
        c(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // w5.d
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(androidx.room.h hVar) {
        this.f18210a = hVar;
        this.f18211b = new a(hVar);
        this.f18212c = new b(hVar);
        this.f18213d = new c(hVar);
    }

    @Override // s6.n
    public void a(String str) {
        this.f18210a.b();
        c6.f fVarA = this.f18212c.a();
        if (str == null) {
            fVarA.H(1);
        } else {
            fVarA.k(1, str);
        }
        this.f18210a.c();
        try {
            fVarA.m();
            this.f18210a.r();
        } finally {
            this.f18210a.g();
            this.f18212c.f(fVarA);
        }
    }

    @Override // s6.n
    public void b() {
        this.f18210a.b();
        c6.f fVarA = this.f18213d.a();
        this.f18210a.c();
        try {
            fVarA.m();
            this.f18210a.r();
        } finally {
            this.f18210a.g();
            this.f18213d.f(fVarA);
        }
    }
}
