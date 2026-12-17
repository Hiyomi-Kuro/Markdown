package md.obsidian.entrypoints.ui.activity.setup_quick_action;

import a5.a0;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.lifecycle.q0;
import androidx.lifecycle.s0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import c.__NativeAlias_j_84a516;
import c.s;
import static d.a.setupQuickActionContent;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import m9.p0;
import m9.t;
import m9.v;
import md.obsidian.entrypoints.ui.activity.setup_quick_action.SetupQuickActionActivity;
import oc.j0;
import x0.b1;
import y4.n;
import y8.n0;
import y8.o;
import y8.u;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 -2\u00020\u0001:\u0003./0B\u0007鍨刓u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@鍨刓u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0082@鍨刓u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0082@鍨刓u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002鍨刓u0006\u0004\b\u0011\u0010\u0003J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@鍨刓u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002鍨刓u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014鍨刓u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.鍨刓u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004鍨刓u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002鍨刓u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+绡揬u00061"}, d2 = {"Lmd/obsidian/entrypoints/ui/activity/setup_quick_action/SetupQuickActionActivity;", "Lc/j;", "<init>", "()V", "Lwd/b$b;", "effect", "Ly8/n0;", "z0", "(Lwd/b$b;Lc9/e;)Ljava/lang/Object;", "", "appwidgetId", "Lkd/g;", "quickActionKind", "u0", "(ILkd/g;Lc9/e;)Ljava/lang/Object;", "t0", "(Lkd/g;Lc9/e;)Ljava/lang/Object;", "A0", "Lhd/b$c;", "newState", "B0", "(ILhd/b$c;Lc9/e;)Ljava/lang/Object;", "C0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lwd/b$c;", "P", "Lwd/b$c;", "s0", "()Lwd/b$c;", "setVmFactory", "(Lwd/b$c;)V", "vmFactory", "Lmd/obsidian/entrypoints/ui/activity/setup_quick_action/SetupQuickActionActivity$b;", "Q", "Lmd/obsidian/entrypoints/ui/activity/setup_quick_action/SetupQuickActionActivity$b;", "initParamsFactory", "Lwd/b;", "R", "Ly8/o;", "r0", "()Lwd/b;", "viewModel", "S", "b", "c", "a", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SetupQuickActionActivity extends md.obsidian.entrypoints.ui.activity.setup_quick_action.a {
    public static final int T = 8;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public wd.b.c vmFactory;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final b initParamsFactory = new c();

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final o viewModel = new s0(p0.b(wd.b.class), new k(this), new l9.a() { // from class: qd.b
        @Override // l9.a
        public final Object b() {
            return SetupQuickActionActivity.D0(SetupQuickActionActivity.this);
        }
    }, new l(null, this));

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface b {
        wd.b.d a(Intent intent);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class c implements b {
        public c() {
        }

        private final wd.b.d b(Bundle bundle) {
            int i10 = bundle.getInt("appWidgetId", 0);
            SetupQuickActionActivity.this.setResult(0, new Intent().putExtra("appWidgetId", i10));
            if (i10 == 0) {
                throw new IllegalArgumentException("Invalid appwidget ID.");
            }
            ComponentName componentName = AppWidgetManager.getInstance(SetupQuickActionActivity.this).getAppWidgetInfo(i10).provider;
            t.b(componentName);
            return new wd.b.d.a(md.b.a(componentName), new kd.a.AppWidget(i10));
        }

        private final wd.b.d c(Bundle bundle) {
            ComponentName componentNameA = od.b.a(bundle);
            if (componentNameA == null) {
                throw new IllegalArgumentException("The component name is required.");
            }
            kd.g gVarA = md.b.a(componentNameA);
            String className = componentNameA.getClassName();
            t.d(className, "getClassName(...)");
            return new wd.b.d.a(gVarA, new kd.a.QsTile(className));
        }

        private final wd.b.d d(Bundle bundle) {
            ComponentName componentNameA = od.b.a(bundle);
            if (componentNameA == null) {
                throw new IllegalArgumentException("The component name is required.");
            }
            kd.g gVarA = md.b.a(componentNameA);
            return new wd.b.d.a(gVarA, new kd.a.Shortcut(ld.b.a(gVarA)));
        }

        @Override // md.obsidian.entrypoints.ui.activity.setup_quick_action.SetupQuickActionActivity.b
        public wd.b.d a(Intent intent) {
            t.e(intent, "intent");
            Bundle extras = intent.getExtras();
            if (extras == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String action = intent.getAction();
            if (action == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int iHashCode = action.hashCode();
            if (iHashCode != -194238494) {
                if (iHashCode != 299056860) {
                    if (iHashCode == 1948416196 && action.equals("android.intent.action.CREATE_SHORTCUT")) {
                        return d(extras);
                    }
                } else if (action.equals("android.appwidget.action.APPWIDGET_CONFIGURE")) {
                    return b(extras);
                }
            } else if (action.equals("android.service.quicksettings.action.QS_TILE_PREFERENCES")) {
                return c(extras);
            }
            throw new IllegalStateException(("Unknown action: " + action).toString());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.d {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ SetupQuickActionActivity x;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f14525s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14526t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f14527u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f14528v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f14529w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f14531y;

        d(SetupQuickActionActivity setupQuickActionActivity, c9.e eVar) {
            super(eVar);
            this.x = setupQuickActionActivity;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f14529w = obj;
            this.f14531y |= IntCompanionObject.MIN_VALUE;
            return this.x.u0(0, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f14532t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f14533u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f14534v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f14535w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ wd.a f14536x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ SetupQuickActionActivity f14537y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(wd.a aVar, SetupQuickActionActivity setupQuickActionActivity, c9.e eVar) {
            super(2, eVar);
            this.f14536x = aVar;
            this.f14537y = setupQuickActionActivity;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new e(this.f14536x, this.f14537y, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
        
            if (r2.u0(r4, r1, r7) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
        
            if (r3.t0(r1, r7) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x008a, code lost:
        
            return r0;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f14535w;
            if (i10 == 0) {
                y.b(obj);
                wd.a aVar = this.f14536x;
                wd.a.c cVar = aVar instanceof wd.a.c ? (wd.a.c) aVar : null;
                if (cVar == null) {
                    return n0.f23721a;
                }
                kd.g gVarB = cVar.b();
                kd.a aVarA = cVar.a();
                if (aVarA instanceof kd.a.AppWidget) {
                    SetupQuickActionActivity setupQuickActionActivity = this.f14537y;
                    int iA = ((kd.a.AppWidget) aVarA).getWidgetId();
                    this.f14532t = e9.l.a(cVar);
                    this.f14533u = e9.l.a(gVarB);
                    this.f14534v = e9.l.a(aVarA);
                    this.f14535w = 1;
                } else {
                    if (!(aVarA instanceof kd.a.QsTile)) {
                        if (aVarA instanceof kd.a.Shortcut) {
                            throw new u(null, 1, null);
                        }
                        throw new y8.t();
                    }
                    SetupQuickActionActivity setupQuickActionActivity2 = this.f14537y;
                    this.f14532t = e9.l.a(cVar);
                    this.f14533u = e9.l.a(gVarB);
                    this.f14534v = e9.l.a(aVarA);
                    this.f14535w = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.m implements p {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ SetupQuickActionActivity u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14538t;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ SetupQuickActionActivity f14540p;

            a(SetupQuickActionActivity setupQuickActionActivity) {
                this.f14540p = setupQuickActionActivity;
            }


            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object a(wd.b.InterfaceC0383b interfaceC0383b, c9.e eVar) {
                Object objZ0 = this.f14540p.z0(interfaceC0383b, eVar);
                return objZ0 == d9.b.f() ? objZ0 : n0.f23721a;
            }

            @Override
            public Object c(Object value, c9.e eVar) {
                return a((wd.b.InterfaceC0383b) value, eVar);
            }
        }

        f(SetupQuickActionActivity setupQuickActionActivity, c9.e eVar) {
            super(2, eVar);
            this.u = setupQuickActionActivity;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((f) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new f(this.u, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f14538t;
            if (i10 == 0) {
                y.b(obj);
                rc.u uVarI = this.u.r0().i();
                a aVar = new a(this.u);
                this.f14538t = 1;
                if (uVarI.a(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            throw new y8.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14541t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ wd.a f14542u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ SetupQuickActionActivity f14543v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(wd.a aVar, SetupQuickActionActivity setupQuickActionActivity, c9.e eVar) {
            super(2, eVar);
            this.f14542u = aVar;
            this.f14543v = setupQuickActionActivity;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((g) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new g(this.f14542u, this.f14543v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f14541t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(obj);
            if (this.f14542u instanceof wd.a.C0382a) {
                this.f14543v.C0();
                this.f14543v.finishAfterTransition();
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends e9.d {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ SetupQuickActionActivity u;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f14544s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f14545t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f14547v;

        h(SetupQuickActionActivity setupQuickActionActivity, c9.e eVar) {
            super(eVar);
            this.u = setupQuickActionActivity;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f14545t = obj;
            this.f14547v |= IntCompanionObject.MIN_VALUE;
            return this.u.z0(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends e9.d {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ SetupQuickActionActivity z;

        int A;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f14548s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f14549t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f14550u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f14551v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f14552w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f14553x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        /* synthetic */ Object f14554y;

        i(SetupQuickActionActivity setupQuickActionActivity, c9.e eVar) {
            super(eVar);
            this.z = setupQuickActionActivity;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f14554y = obj;
            this.A |= IntCompanionObject.MIN_VALUE;
            return this.z.B0(0, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14556t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ hd.b.Loaded f14557u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(hd.b.Loaded cVar, c9.e eVar) {
            super(2, eVar);
            this.f14557u = cVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(hd.b bVar, c9.e eVar) {
            return ((j) a(bVar, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((hd.b) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new j(this.f14557u, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f14556t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(obj);
            return this.f14557u;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class k extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_j_84a516 f14558q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(__NativeAlias_j_84a516 jVar) {
            super(0);
            this.f14558q = jVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final v0 b() {
            return this.f14558q.n();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class l extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.a f14559q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_j_84a516 f14560r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(l9.a aVar, __NativeAlias_j_84a516 jVar) {
            super(0);
            this.f14559q = aVar;
            this.f14560r = jVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s5.a b() {
            s5.a aVar;
            l9.a aVar2 = this.f14559q;
            return (aVar2 == null || (aVar = (s5.a) aVar2.b()) == null) ? this.f14560r.j() : aVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class m implements t0.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SetupQuickActionActivity a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ wd.b.d b;

        m(SetupQuickActionActivity setupQuickActionActivity, wd.b.d dVar) {
            this.a = setupQuickActionActivity;
            this.b = dVar;
        }

        @Override // androidx.lifecycle.t0.c
        public q0 a(Class cls) {
            t.e(cls, "modelClass");
            wd.b bVarA = this.a.s0().a(this.b);
            t.c(bVarA, "null cannot be cast to non-null type T of md.obsidian.entrypoints.ui.activity.setup_quick_action.SetupQuickActionActivity.viewModel_delegate$lambda$0.<no name provided>.create");
            return bVarA;
        }

        @Override // androidx.lifecycle.t0.c
        public /* bridge */ q0 b(Class cls, s5.a aVar) {
            return u0.b(this, cls, aVar);
        }

        @Override // androidx.lifecycle.t0.c
        public /* bridge */ q0 c(t9.c cVar, s5.a aVar) {
            return u0.c(this, cVar, aVar);
        }
    }

    private final void A0() {
        setResult(-1);
        r0().h(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00e3, code lost:
    
        if (r14.m(r7, r2, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B0(int widgetId, hd.b.Loaded action, c9.e continuation) {
        i state;
        if (continuation instanceof i && (((i) continuation).A & Integer.MIN_VALUE) != 0) {
            state = (i) continuation;
            state.A -= Integer.MIN_VALUE;
        } else state = new i(this, continuation);
        Object result = state.f14554y;
        Object suspended = d9.b.f();
        int label = state.A;
        a0 factory;
        n widget;
        kd.g kind;
        if (label == 0) {
            y.b(result);
            Context context = getApplicationContext();
            t.d(context, "getApplicationContext(...)");
            factory = new a0(context);
            widget = factory.g(widgetId);
            kind = kd.g.f13518p.a(action.getQuickAction());
            Context application = getApplicationContext();
            t.d(application, "getApplicationContext(...)");
            rd.e request = new rd.e(kind);
            j callback = new j(action, null);
            state.f14549t = e9.l.a(action);
            state.f14550u = e9.l.a(factory);
            state.f14551v = widget;
            state.f14552w = kind;
            state.f14548s = widgetId;
            state.A = 1;
            if (e5.a.b(application, request, widget, callback, state) == suspended) return suspended;
        } else if (label == 1) {
            widgetId = state.f14548s;
            action = (hd.b.Loaded) state.f14549t;
            factory = (a0) state.f14550u;
            widget = (n) state.f14551v;
            kind = (kd.g) state.f14552w;
            y.b(result);
        } else if (label == 2) {
            widgetId = state.f14548s;
            y.b(result);
            Intent intent = new Intent();
            intent.putExtra("appWidgetId", widgetId);
            setResult(-1, intent);
            return n0.f23721a;
        } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        rd.c request = new rd.c(kind);
        Context application = getApplicationContext();
        t.d(application, "getApplicationContext(...)");
        state.f14549t = e9.l.a(action);
        state.f14550u = e9.l.a(factory);
        state.f14551v = e9.l.a(widget);
        state.f14552w = e9.l.a(kind);
        state.f14553x = e9.l.a(request);
        state.f14548s = widgetId;
        state.A = 2;
        if (request.m(application, widget, state) == suspended) return suspended;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", widgetId);
        setResult(-1, intent);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0() {
        Toast.makeText(this, getString(gd.k.f11070n), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0.c D0(SetupQuickActionActivity activity) {
        wd.b.d params;
        try {
            b factory = activity.initParamsFactory;
            Intent intent = activity.getIntent();
            if (intent == null) throw new IllegalArgumentException("Required value was null.");
            params = factory.a(intent);
        } catch (Throwable failure) {
            Log.e("SetupQuickActionActv", "Failed to derive setup params.", failure);
            params = wd.b.d.C0385b.f22492a;
        }
        return new m(activity, params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final wd.b r0() {
        return (wd.b) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object t0(kd.g gVar, c9.e eVar) {
        if (gVar != kd.g.OPEN_APP) {
            Object objL = r0().l(eVar);
            return objL == d9.b.f() ? objL : n0.f23721a;
        }
        setResult(-1);
        finishAfterTransition();
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u0(int i10, kd.g gVar, c9.e eVar) {
        d dVar;
        Object objB;
        if (eVar instanceof d) {
            dVar = (d) eVar;
            int i11 = dVar.f14531y;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar.f14531y = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar = new d(this, eVar);
            }
        } else {
            dVar = new d(this, eVar);
        }
        Object objA = dVar.f14529w;
        Object objF = d9.b.f();
        int i12 = dVar.f14531y;
        try {
            if (i12 == 0) {
                y.b(objA);
                Context applicationContext = getApplicationContext();
                t.d(applicationContext, "getApplicationContext(...)");
                a0 a0Var = new a0(applicationContext);
                x.a aVar = x.f23732q;
                Context applicationContext2 = getApplicationContext();
                t.d(applicationContext2, "getApplicationContext(...)");
                rd.e eVar2 = new rd.e(gVar);
                n nVarG = a0Var.g(i10);
                dVar.f14527u = e9.l.a(gVar);
                dVar.f14528v = e9.l.a(a0Var);
                dVar.f14525s = i10;
                dVar.f14526t = 0;
                dVar.f14531y = 1;
                objA = e5.a.a(applicationContext2, eVar2, nVarG, dVar);
                if (objA == objF) {
                    return objF;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(objA);
            }
            objB = x.b((hd.b) objA);
        } catch (Throwable th) {
            x.a aVar2 = x.f23732q;
            objB = x.b(y.a(th));
        }
        Throwable thE = x.e(objB);
        if (thE != null) {
            Log.e("SetupQuickActionActv", "Failed to load widget state", thE);
            objB = hd.b.a.INSTANCE;
        }
        r0().m((hd.b) objB);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 v0(final SetupQuickActionActivity setupQuickActionActivity, x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (x0.y.L()) {
                x0.y.U(617031422, i10, -1, "md.obsidian.entrypoints.ui.activity.setup_quick_action.SetupQuickActionActivity.onCreate.<anonymous> (SetupQuickActionActivity.kt:61)");
            }
            wd.a aVarJ = setupQuickActionActivity.r0().j();
            n0 n0Var = n0.f23721a;
            boolean zL = oVar.l(aVarJ) | oVar.l(setupQuickActionActivity);
            Object objG = oVar.g();
            if (zL || objG == x0.o.f22761a.a()) {
                objG = new e(aVarJ, setupQuickActionActivity, null);
                oVar.L(objG);
            }
            b1.d(n0Var, (p) objG, oVar, 6);
            boolean zL2 = oVar.l(setupQuickActionActivity);
            Object objG2 = oVar.g();
            if (zL2 || objG2 == x0.o.f22761a.a()) {
                objG2 = new f(setupQuickActionActivity, null);
                oVar.L(objG2);
            }
            b1.d(n0Var, (p) objG2, oVar, 6);
            boolean zL3 = oVar.l(aVarJ) | oVar.l(setupQuickActionActivity);
            Object objG3 = oVar.g();
            if (zL3 || objG3 == x0.o.f22761a.a()) {
                objG3 = new g(aVarJ, setupQuickActionActivity, null);
                oVar.L(objG3);
            }
            b1.d(aVarJ, (p) objG3, oVar, 0);
            boolean zL4 = oVar.l(setupQuickActionActivity);
            Object objG4 = oVar.g();
            if (zL4 || objG4 == x0.o.f22761a.a()) {
                objG4 = new l9.l() { // from class: qd.c
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return SetupQuickActionActivity.w0(setupQuickActionActivity, (kd.b) obj);
                    }
                };
                oVar.L(objG4);
            }
            l9.l lVar = (l9.l) objG4;
            boolean zL5 = oVar.l(setupQuickActionActivity);
            Object objG5 = oVar.g();
            if (zL5 || objG5 == x0.o.f22761a.a()) {
                objG5 = new l9.a() { // from class: qd.d
                    @Override // l9.a
                    public final Object b() {
                        return SetupQuickActionActivity.x0(setupQuickActionActivity);
                    }
                };
                oVar.L(objG5);
            }
            l9.a aVar = (l9.a) objG5;
            boolean zL6 = oVar.l(setupQuickActionActivity);
            Object objG6 = oVar.g();
            if (zL6 || objG6 == x0.o.f22761a.a()) {
                objG6 = new l9.a() { // from class: qd.e
                    @Override // l9.a
                    public final Object b() {
                        return SetupQuickActionActivity.y0(setupQuickActionActivity);
                    }
                };
                oVar.L(objG6);
            }
            ud.h.e(null, aVarJ, lVar, aVar, (l9.a) objG6, oVar, 0, 1);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 w0(SetupQuickActionActivity setupQuickActionActivity, kd.b bVar) {
        t.e(bVar, "it");
        setupQuickActionActivity.r0().p(bVar);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 x0(SetupQuickActionActivity setupQuickActionActivity) {
        setupQuickActionActivity.r0().n();
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 y0(SetupQuickActionActivity setupQuickActionActivity) {
        setupQuickActionActivity.r0().o();
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z0(wd.b.InterfaceC0383b interfaceC0383b, c9.e eVar) {
        h hVar;
        if (eVar instanceof h) {
            hVar = (h) eVar;
            int i10 = hVar.f14547v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                hVar.f14547v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                hVar = new h(this, eVar);
            }
        } else {
            hVar = new h(this, eVar);
        }
        Object obj = hVar.f14545t;
        Object objF = d9.b.f();
        int i11 = hVar.f14547v;
        try {
            if (i11 == 0) {
                y.b(obj);
                if (t.a(interfaceC0383b, wd.b.InterfaceC0383b.a.f22485a)) {
                    C0();
                } else if (t.a(interfaceC0383b, wd.b.InterfaceC0383b.C0384b.f22486a)) {
                    finishAfterTransition();
                } else if (interfaceC0383b instanceof wd.b.InterfaceC0383b.c) {
                    int iA = ((wd.b.InterfaceC0383b.c) interfaceC0383b).a();
                    hd.b.Loaded cVarB = ((wd.b.InterfaceC0383b.c) interfaceC0383b).b();
                    hVar.f14544s = e9.l.a(interfaceC0383b);
                    hVar.f14547v = 1;
                    if (B0(iA, cVarB, hVar) == objF) {
                        return objF;
                    }
                } else {
                    if (!t.a(interfaceC0383b, wd.b.InterfaceC0383b.d.f22489a)) {
                        throw new y8.t();
                    }
                    A0();
                }
                return n0.f23721a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(obj);
            r0().h(null);
        } catch (Throwable th) {
            r0().h(th);
        }
        return n0.f23721a;
    }

    @Override // md.obsidian.entrypoints.ui.activity.setup_quick_action.a, c.j, q3.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        s.b(this, null, null, 3, null);
        setupQuickActionContent(this, null, f1.g.c(617031422, true, new p() { // from class: qd.a
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return SetupQuickActionActivity.v0(SetupQuickActionActivity.this, (x0.o) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    public final wd.b.c s0() {
        wd.b.c cVar = this.vmFactory;
        if (cVar != null) {
            return cVar;
        }
        t.r("vmFactory");
        return null;
    }
}
