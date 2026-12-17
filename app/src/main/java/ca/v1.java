package ca;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v1 f7203a = new v1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f7204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f7205c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f7206c = new a();

        private a() {
            super("inherited", false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f7207c = new b();

        private b() {
            super("internal", false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f7208c = new c();

        private c() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f7209c = new d();

        private d() {
            super("local", false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f7210c = new e();

        private e() {
            super("private", false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f7211c = new f();

        private f() {
            super("private_to_this", false);
        }

        @Override // ca.w1
        public String b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class g extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f7212c = new g();

        private g() {
            super("protected", true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class h extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f7213c = new h();

        private h() {
            super("public", true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class i extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f7214c = new i();

        private i() {
            super("unknown", false);
        }
    }

    static {
        Map mapC = z8.p0.c();
        mapC.put(f.f7211c, 0);
        mapC.put(e.f7210c, 0);
        mapC.put(b.f7207c, 1);
        mapC.put(g.f7212c, 1);
        h hVar = h.f7213c;
        mapC.put(hVar, 2);
        f7204b = z8.p0.b(mapC);
        f7205c = hVar;
    }

    private v1() {
    }

    public final Integer a(w1 w1Var, w1 w1Var2) {
        m9.t.e(w1Var, "first");
        m9.t.e(w1Var2, "second");
        if (w1Var == w1Var2) {
            return 0;
        }
        Map map = f7204b;
        Integer num = (Integer) map.get(w1Var);
        Integer num2 = (Integer) map.get(w1Var2);
        if (num == null || num2 == null || m9.t.a(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public final boolean b(w1 w1Var) {
        m9.t.e(w1Var, "visibility");
        return w1Var == e.f7210c || w1Var == f.f7211c;
    }
}
