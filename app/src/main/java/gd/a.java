package gd;

import android.app.Activity;
import android.app.Service;
import androidx.lifecycle.f0;
import java.util.Collections;
import java.util.Map;
import md.obsidian.ObsidianApp;
import md.obsidian.entrypoints.ui.activity.setup_quick_action.SetupQuickActionActivity;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: gd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0188a implements r8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f11012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Activity f11013c;

        @Override // r8.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0188a a(Activity activity) {
            this.f11013c = (Activity) w8.b.b(activity);
            return this;
        }

        @Override // r8.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public gd.e build() {
            w8.b.a(this.f11013c, Activity.class);
            return new b(this.f11011a, this.f11012b, this.f11013c);
        }

        private C0188a(h hVar, d dVar) {
            this.f11011a = hVar;
            this.f11012b = dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends gd.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f11015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f11016c = this;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        w8.c f11017d;

        /* JADX INFO: renamed from: gd.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0189a implements w8.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final h f11018a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final d f11019b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final b f11020c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final int f11021d;

            /* JADX INFO: renamed from: gd.a$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            class C0190a implements wd.b.c {
                C0190a() {
                }

                @Override // wd.b.c
                public wd.b a(wd.b.d dVar) {
                    return new wd.b((nd.a) C0189a.this.f11018a.f11039d.get(), dVar);
                }
            }

            C0189a(h hVar, d dVar, b bVar, int i10) {
                this.f11018a = hVar;
                this.f11019b = dVar;
                this.f11020c = bVar;
                this.f11021d = i10;
            }

            @Override // x8.a
            public Object get() {
                if (this.f11021d == 0) {
                    return new C0190a();
                }
                throw new AssertionError(this.f11021d);
            }
        }

        b(h hVar, d dVar, Activity activity) {
            this.f11014a = hVar;
            this.f11015b = dVar;
            c(activity);
        }

        private void c(Activity activity) {
            this.f11017d = w8.d.a(new C0189a(this.f11014a, this.f11015b, this.f11016c, 0));
        }

        private SetupQuickActionActivity d(SetupQuickActionActivity setupQuickActionActivity) {
            qd.g.a(setupQuickActionActivity, (wd.b.c) this.f11017d.get());
            return setupQuickActionActivity;
        }

        @Override // qd.f
        public void a(SetupQuickActionActivity setupQuickActionActivity) {
            d(setupQuickActionActivity);
        }

        @Override // s8.a.InterfaceC0339a
        public s8.a.b b() {
            return s8.b.a(Collections.EMPTY_MAP, new i(this.f11014a, this.f11015b));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c implements r8.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private t8.f f11024b;

        @Override // r8.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public gd.f build() {
            w8.b.a(this.f11024b, t8.f.class);
            return new d(this.f11023a, this.f11024b);
        }

        @Override // r8.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c a(t8.f fVar) {
            this.f11024b = (t8.f) w8.b.b(fVar);
            return this;
        }

        private c(h hVar) {
            this.f11023a = hVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class d extends gd.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f11026b = this;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w8.c f11027c;

        /* JADX INFO: renamed from: gd.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0191a implements w8.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final h f11028a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final d f11029b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f11030c;

            C0191a(h hVar, d dVar, int i10) {
                this.f11028a = hVar;
                this.f11029b = dVar;
                this.f11030c = i10;
            }

            @Override // x8.a
            public Object get() {
                if (this.f11030c == 0) {
                    return t8.c.a();
                }
                throw new AssertionError(this.f11030c);
            }
        }

        d(h hVar, t8.f fVar) {
            this.f11025a = hVar;
            c(fVar);
        }

        private void c(t8.f fVar) {
            this.f11027c = w8.a.b(new C0191a(this.f11025a, this.f11026b, 0));
        }

        @Override // t8.b.d
        public o8.a a() {
            return (o8.a) this.f11027c.get();
        }

        @Override // t8.a.InterfaceC0353a
        public r8.a b() {
            return new C0188a(this.f11025a, this.f11026b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u8.a f11031a;

        public e a(u8.a aVar) {
            this.f11031a = (u8.a) w8.b.b(aVar);
            return this;
        }

        public gd.h b() {
            w8.b.a(this.f11031a, u8.a.class);
            return new h(this.f11031a);
        }

        private e() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class f implements r8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Service f11033b;

        @Override // r8.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public gd.g build() {
            w8.b.a(this.f11033b, Service.class);
            return new g(this.f11032a, this.f11033b);
        }

        @Override // r8.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public f a(Service service) {
            this.f11033b = (Service) w8.b.b(service);
            return this;
        }

        private f(h hVar) {
            this.f11032a = hVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class g extends gd.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f11035b = this;

        g(h hVar, Service service) {
            this.f11034a = hVar;
        }

        private pd.c b(pd.c cVar) {
            pd.e.a(cVar, (nd.a) this.f11034a.f11039d.get());
            return cVar;
        }

        @Override // pd.d
        public void a(pd.c cVar) {
            b(cVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class h extends gd.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u8.a f11036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f11037b = this;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w8.c f11038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        w8.c f11039d;

        /* JADX INFO: renamed from: gd.a$h$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0192a implements w8.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final h f11040a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f11041b;

            C0192a(h hVar, int i10) {
                this.f11040a = hVar;
                this.f11041b = i10;
            }

            @Override // x8.a
            public Object get() {
                int i10 = this.f11041b;
                if (i10 == 0) {
                    return jd.e.a((p4.i) this.f11040a.f11038c.get());
                }
                if (i10 == 1) {
                    return jd.d.a(u8.b.a(this.f11040a.f11036a));
                }
                throw new AssertionError(this.f11041b);
            }
        }

        h(u8.a aVar) {
            this.f11036a = aVar;
            e(aVar);
        }

        private void e(u8.a aVar) {
            this.f11038c = w8.a.b(new C0192a(this.f11037b, 1));
            this.f11039d = w8.a.b(new C0192a(this.f11037b, 0));
        }

        @Override // t8.g.a
        public r8.c a() {
            return new f(this.f11037b);
        }

        @Override // gd.d
        public void b(ObsidianApp obsidianApp) {
        }

        @Override // t8.b.InterfaceC0354b
        public r8.b c() {
            return new c(this.f11037b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class i implements r8.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f11043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f0 f11044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o8.c f11045d;

        @Override // r8.d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public gd.i build() {
            w8.b.a(this.f11044c, f0.class);
            w8.b.a(this.f11045d, o8.c.class);
            return new j(this.f11042a, this.f11043b, this.f11044c, this.f11045d);
        }

        @Override // r8.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public i a(f0 f0Var) {
            this.f11044c = (f0) w8.b.b(f0Var);
            return this;
        }

        @Override // r8.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public i b(o8.c cVar) {
            this.f11045d = (o8.c) w8.b.b(cVar);
            return this;
        }

        private i(h hVar, d dVar) {
            this.f11042a = hVar;
            this.f11043b = dVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class j extends gd.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f11046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f11047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final j f11048c = this;

        j(h hVar, d dVar, f0 f0Var, o8.c cVar) {
            this.f11046a = hVar;
            this.f11047b = dVar;
        }

        @Override // s8.c.InterfaceC0340c
        public Map a() {
            return Collections.EMPTY_MAP;
        }

        @Override // s8.c.InterfaceC0340c
        public Map b() {
            return Collections.EMPTY_MAP;
        }
    }

    public static e a() {
        return new e();
    }
}
