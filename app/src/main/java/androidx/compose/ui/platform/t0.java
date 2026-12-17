package androidx.compose.ui.platform;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.IntCompanionObject;
import y2.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements m3, oc.j0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final View f3099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final y0 f3100q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final oc.j0 f3101r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicReference f3102s = k1.u.a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        final t0 t;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f3103s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f3105u;

        a(t0 t0Var, c9.e eVar) {
            super(eVar);
            this.t = t0Var;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f3103s = obj;
            this.f3105u |= IntCompanionObject.MIN_VALUE;
            return this.t.a(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j3 f3106q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ t0 f3107r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ t0 f3108q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t0 t0Var) {
                super(0);
                this.f3108q = t0Var;
            }

            public final void a() {
                oc.k0.e(this.f3108q.f3101r, null, 1, null);
            }

            @Override // l9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j3 j3Var, t0 t0Var) {
            super(1);
            this.f3106q = j3Var;
            this.f3107r = t0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w2 m(oc.j0 j0Var) {
            return new w2(this.f3106q, new a(this.f3107r));
        }

        @Override
        public Object m(Object codexArg1) {
            return m((oc.j0) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {

        final t0 w;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f3109t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f3110u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f3111v;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ w2 f3113q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ t0 f3114r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w2 w2Var, t0 t0Var) {
                super(1);
                this.f3113q = w2Var;
                this.f3114r = t0Var;
            }

            public final void a(Throwable th) {
                this.f3113q.d();
                this.f3114r.f3100q.f();
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((Throwable) obj);
                return y8.n0.f23721a;
            }
        }

        c(t0 t0Var, c9.e eVar) {
            super(2, eVar);
            this.w = t0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(w2 w2Var, c9.e eVar) {
            return ((c) a(w2Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((w2) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            c cVar = new c(this.w, eVar);
            cVar.f3111v = obj;
            return cVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f3110u;
            if (i10 == 0) {
                y8.y.b(obj);
                w2 w2Var = (w2) this.f3111v;
                t0 t0Var = this.w;
                this.f3111v = w2Var;
                this.f3109t = t0Var;
                this.f3110u = 1;
                oc.n nVar = new oc.n(d9.b.c(this), 1);
                nVar.C();
                t0Var.f3100q.e();
                nVar.h(new a(w2Var, t0Var));
                Object objV = nVar.v();
                if (objV == d9.b.f()) {
                    e9.h.c(this);
                }
                if (objV == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            throw new y8.k();
        }
    }

    public t0(View view, y0 y0Var, oc.j0 j0Var) {
        this.f3099p = view;
        this.f3100q = y0Var;
        this.f3101r = j0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.platform.m3
    public Object a(j3 j3Var, c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f3105u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f3105u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f3103s;
        Object objF = d9.b.f();
        int i11 = aVar.f3105u;
        if (i11 == 0) {
            y8.y.b(obj);
            AtomicReference atomicReference = this.f3102s;
            b bVar = new b(j3Var, this);
            c cVar = new c(this, null);
            aVar.f3105u = 1;
            if (k1.u.d(atomicReference, bVar, cVar, aVar) == objF) {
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

    public final InputConnection d(EditorInfo editorInfo) {
        w2 w2Var = (w2) k1.u.c(this.f3102s);
        if (w2Var != null) {
            return w2Var.c(editorInfo);
        }
        return null;
    }

    public final boolean e() {
        w2 w2Var = (w2) k1.u.c(this.f3102s);
        return w2Var != null && w2Var.e();
    }

    @Override // oc.j0
    public c9.i getCoroutineContext() {
        return this.f3101r.getCoroutineContext();
    }

    @Override // androidx.compose.ui.platform.m3
    public View getView() {
        return this.f3099p;
    }
}
