package aa;

import m9.t;
import z9.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb.c f849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gb.b f852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f853e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f854f = new a();

        private a() {
            super(o.B, "Function", false, null, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f855f = new b();

        private b() {
            super(o.f24432y, "KFunction", true, null, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f856f = new c();

        private c() {
            super(o.f24432y, "KSuspendFunction", true, null, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f857f = new d();

        private d() {
            super(o.f24426s, "SuspendFunction", false, null, true);
        }
    }

    public f(gb.c cVar, String str, boolean z10, gb.b bVar, boolean z11) {
        t.e(cVar, "packageFqName");
        t.e(str, "classNamePrefix");
        this.f849a = cVar;
        this.f850b = str;
        this.f851c = z10;
        this.f852d = bVar;
        this.f853e = z11;
    }

    public final String a() {
        return this.f850b;
    }

    public final gb.c b() {
        return this.f849a;
    }

    public final gb.f c(int i10) {
        gb.f fVarL = gb.f.l(this.f850b + i10);
        t.d(fVarL, "identifier(...)");
        return fVarL;
    }

    public String toString() {
        return new StringBuilder().append(this.f849a).append('.').append(this.f850b).append('N').toString();
    }
}
