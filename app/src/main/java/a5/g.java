package a5;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SizeF;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f225t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f226u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ y f227v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f228w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ y4.n f229x;

        /* JADX INFO: renamed from: a5.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0005a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f230t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ y f231u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Context f232v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ y4.n f233w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0005a(y yVar, Context context, y4.n nVar, c9.e eVar) {
                super(2, eVar);
                this.f231u = yVar;
                this.f232v = context;
                this.f233w = nVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0005a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0005a(this.f231u, this.f232v, this.f233w, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f230t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    y yVar = this.f231u;
                    Context context = this.f232v;
                    y4.n nVar = this.f233w;
                    this.f230t = 1;
                    if (yVar.i(context, nVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b implements o {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ AtomicReference f234p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ qc.r f235q;

            /* JADX INFO: renamed from: a5.g$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0006a extends m9.v implements l9.l {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ qc.r f236q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0006a(qc.r rVar) {
                    super(1);
                    this.f236q = rVar;
                }

                public final void a(Throwable th) {
                    this.f236q.n(null);
                }

                @Override // l9.l
                public /* bridge */ /* synthetic */ Object m(Object obj) {
                    a((Throwable) obj);
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: renamed from: a5.g$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0007b extends e9.d {

                private final a5.g.a.b capturedOwner;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                Object f237s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                Object f238t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                Object f239u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                /* synthetic */ Object f240v;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                int f242x;

                C0007b(a5.g.a.b capturedOwner, c9.e eVar) {
                    super(eVar);
                    this.capturedOwner = capturedOwner;
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    this.f240v = obj;
                    this.f242x |= IntCompanionObject.MIN_VALUE;
                    return this.capturedOwner.I(null, this);
                }
            }

            b(AtomicReference atomicReference, qc.r rVar) {
                this.f234p = atomicReference;
                this.f235q = rVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // a5.o
            public final Object I(l9.p pVar, c9.e eVar) {
                C0007b c0007b;
                if (eVar instanceof C0007b) {
                    c0007b = (C0007b) eVar;
                    int i10 = c0007b.f242x;
                    if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                        c0007b.f242x = i10 - IntCompanionObject.MIN_VALUE;
                    } else {
                        c0007b = new C0007b(this, eVar);
                    }
                } else {
                    c0007b = new C0007b(this, eVar);
                }
                Object obj = c0007b.f240v;
                Object objF = d9.b.f();
                int i11 = c0007b.f242x;
                if (i11 == 0) {
                    y8.y.b(obj);
                    AtomicReference atomicReference = this.f234p;
                    qc.r rVar = this.f235q;
                    c0007b.f237s = pVar;
                    c0007b.f238t = atomicReference;
                    c0007b.f239u = rVar;
                    c0007b.f242x = 1;
                    oc.n nVar = new oc.n(d9.b.c(c0007b), 1);
                    nVar.C();
                    nVar.h(new C0006a(rVar));
                    oc.m mVar = (oc.m) atomicReference.getAndSet(nVar);
                    if (mVar != null) {
                        e9.b.a(oc.m.a.a(mVar, null, 1, null));
                    }
                    rVar.n(pVar);
                    Object objV = nVar.v();
                    if (objV == d9.b.f()) {
                        e9.h.c(c0007b);
                    }
                    if (objV == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                throw new y8.k();
            }

            @Override // c9.i
            public c9.i R(c9.i.c cVar) {
                return o.a.c(this, cVar);
            }

            @Override // c9.i
            public Object U(Object obj, l9.p pVar) {
                return o.a.a(this, obj, pVar);
            }

            @Override // c9.i.b, c9.i
            public c9.i.b c(c9.i.c cVar) {
                return o.a.b(this, cVar);
            }

            @Override // c9.i.b
            public /* synthetic */ c9.i.c getKey() {
                return n.a(this);
            }

            @Override // c9.i
            public c9.i y(c9.i iVar) {
                return o.a.d(this, iVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(y yVar, Context context, y4.n nVar, c9.e eVar) {
            super(2, eVar);
            this.f227v = yVar;
            this.f228w = context;
            this.f229x = nVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(qc.r rVar, c9.e eVar) {
            return ((a) a(rVar, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((qc.r) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f227v, this.f228w, this.f229x, eVar);
            aVar.f226u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f225t;
            if (i10 == 0) {
                y8.y.b(obj);
                b bVar = new b(new AtomicReference(null), (qc.r) this.f226u);
                C0005a c0005a = new C0005a(this.f227v, this.f228w, this.f229x, null);
                this.f225t = 1;
                if (oc.i.g(bVar, c0005a, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    public static final long a(DisplayMetrics displayMetrics, AppWidgetManager appWidgetManager, int i10) {
        AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(i10);
        if (appWidgetInfo == null) {
            return f3.l.f10001b.b();
        }
        int i11 = appWidgetInfo.minWidth;
        int i12 = appWidgetInfo.resizeMode & 1;
        int i13 = IntCompanionObject.MAX_VALUE;
        int iMin = Math.min(i11, i12 != 0 ? appWidgetInfo.minResizeWidth : IntCompanionObject.MAX_VALUE);
        int i14 = appWidgetInfo.minHeight;
        if ((appWidgetInfo.resizeMode & 2) != 0) {
            i13 = appWidgetInfo.minResizeHeight;
        }
        return f3.j.a(d1.c(iMin, displayMetrics), d1.c(Math.min(i14, i13), displayMetrics));
    }

    public static final String b(int i10) {
        return "appWidget-" + i10;
    }

    private static final List c(Bundle bundle, l9.a aVar) {
        int i10 = bundle.getInt("appWidgetMinHeight", 0);
        int i11 = bundle.getInt("appWidgetMaxHeight", 0);
        int i12 = bundle.getInt("appWidgetMinWidth", 0);
        int i13 = bundle.getInt("appWidgetMaxWidth", 0);
        return (i10 == 0 || i11 == 0 || i12 == 0 || i13 == 0) ? z8.u.e(aVar.b()) : z8.u.o(f3.l.c(f3.j.a(f3.i.m(i12), f3.i.m(i11))), f3.l.c(f3.j.a(f3.i.m(i13), f3.i.m(i10))));
    }

    public static final List d(Bundle bundle, l9.a aVar) {
        ArrayList<SizeF> parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            return c(bundle, aVar);
        }
        ArrayList arrayList = new ArrayList(z8.u.w(parcelableArrayList, 10));
        for (SizeF sizeF : parcelableArrayList) {
            arrayList.add(f3.l.c(f3.j.a(f3.i.m(sizeF.getWidth()), f3.i.m(sizeF.getHeight()))));
        }
        return arrayList;
    }

    private static final f3.l e(Bundle bundle) {
        int i10 = bundle.getInt("appWidgetMinHeight", 0);
        int i11 = bundle.getInt("appWidgetMaxWidth", 0);
        if (i10 == 0 || i11 == 0) {
            return null;
        }
        return f3.l.c(f3.j.a(f3.i.m(i11), f3.i.m(i10)));
    }

    public static final List f(Bundle bundle) {
        return z8.u.q(e(bundle), g(bundle));
    }

    private static final f3.l g(Bundle bundle) {
        int i10 = bundle.getInt("appWidgetMaxHeight", 0);
        int i11 = bundle.getInt("appWidgetMinWidth", 0);
        if (i10 == 0 || i11 == 0) {
            return null;
        }
        return f3.l.c(f3.j.a(f3.i.m(i11), f3.i.m(i10)));
    }

    public static final AppWidgetManager h(Context context) {
        Object systemService = context.getSystemService("appwidget");
        m9.t.c(systemService, "null cannot be cast to non-null type android.appwidget.AppWidgetManager");
        return (AppWidgetManager) systemService;
    }

    public static final boolean i(e eVar) {
        int iA = eVar.a();
        return Integer.MIN_VALUE <= iA && iA < -1;
    }

    public static final boolean j(e eVar) {
        return !i(eVar);
    }

    public static final void k(Throwable th) {
        Log.e("GlanceAppWidget", "Error in Glance App Widget", th);
    }

    public static final rc.d l(y yVar, Context context, y4.n nVar) {
        return rc.f.c(new a(yVar, context, nVar, null));
    }

    public static final String m(e eVar) {
        return b(eVar.a());
    }

    public static final SizeF n(long j10) {
        return new SizeF(f3.l.h(j10), f3.l.g(j10));
    }
}
