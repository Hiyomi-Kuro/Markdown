package androidx.compose.ui.layout;

import j2.n0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends n0.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f2640b = new x();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f2641q = new a();

        a() {
            super(1);
        }

        public final void a(s.a aVar) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s f2642q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(s sVar) {
            super(1);
            this.f2642q = sVar;
        }

        public final void a(s.a aVar) {
            s.a.T(aVar, this.f2642q, 0, 0, 0.0f, null, 12, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ List f2643q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list) {
            super(1);
            this.f2643q = list;
        }

        public final void a(s.a aVar) {
            List list = this.f2643q;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                s.a.T(aVar, (s) list.get(i10), 0, 0, 0.0f, null, 12, null);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return y8.n0.f23721a;
        }
    }

    private x() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // h2.d0
    public h2.e0 c(l lVar, List list, long j10) {
        int size = list.size();
        if (size == 0) {
            return h2.f0.b(lVar, f3.b.n(j10), f3.b.m(j10), null, a.f2641q, 4, null);
        }
        if (size == 1) {
            s sVarT = ((h2.b0) list.get(0)).T(j10);
            return h2.f0.b(lVar, f3.c.g(j10, sVarT.E0()), f3.c.f(j10, sVarT.w0()), null, new b(sVarT), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            s sVarT2 = ((h2.b0) list.get(i10)).T(j10);
            iMax = Math.max(sVarT2.E0(), iMax);
            iMax2 = Math.max(sVarT2.w0(), iMax2);
            arrayList.add(sVarT2);
        }
        return h2.f0.b(lVar, f3.c.g(j10, iMax), f3.c.f(j10, iMax2), null, new c(arrayList), 4, null);
    }
}
