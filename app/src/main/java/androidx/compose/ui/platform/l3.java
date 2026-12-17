package androidx.compose.ui.platform;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f2985a = x0.j0.j(a.f2986q);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f2986q = new a();

        a() {
            super(0);
        }

        public final w1 a() {
            return null;
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f2987s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f2988t;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f2987s = obj;
            this.f2988t |= IntCompanionObject.MIN_VALUE;
            return l3.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f2989s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f2990t;

        c(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f2989s = obj;
            this.f2990t |= IntCompanionObject.MIN_VALUE;
            return l3.c(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(k3 k3Var, l9.p pVar, c9.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f2988t;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f2988t = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f2987s;
        Object objF = d9.b.f();
        int i11 = bVar.f2988t;
        if (i11 == 0) {
            y8.y.b(obj);
            if (!k3Var.B().I1()) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            j2.__NativeAlias_t1_bf2635 t1VarQ = j2.l.q(k3Var);
            androidx.appcompat.app.g0.a(j2.l.p(k3Var).Q().c(f2985a));
            bVar.f2988t = 1;
            if (c(t1VarQ, null, pVar, bVar) == objF) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(j2.__NativeAlias_t1_bf2635 t1Var, w1 w1Var, l9.p pVar, c9.e eVar) {
        c cVar;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f2990t;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar.f2990t = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object obj = cVar.f2989s;
        Object objF = d9.b.f();
        int i11 = cVar.f2990t;
        if (i11 == 0) {
            y8.y.b(obj);
            cVar.f2990t = 1;
            if (t1Var.q(pVar, cVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                throw new y8.k();
            }
            y8.y.b(obj);
        }
        throw new y8.k();
    }
}
