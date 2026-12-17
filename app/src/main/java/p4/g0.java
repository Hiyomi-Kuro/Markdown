package p4;

import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15927t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f15928u;

        a(c9.e eVar) {
            super(3, eVar);
        }

        public final Object D(y yVar, boolean z10, c9.e eVar) {
            a aVar = new a(eVar);
            aVar.f15928u = yVar;
            return aVar.z(n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((y) obj, ((Boolean) obj2).booleanValue(), (c9.e) obj3);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15927t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return obj;
            }
            y8.y.b(obj);
            y yVar = (y) this.f15928u;
            this.f15927t = 1;
            Object objC = yVar.c(this);
            return objC == objF ? objF : objC;
        }
    }

    public static final Object a(f0 f0Var, c9.e eVar) {
        return f0Var.a(new a(null), eVar);
    }
}
