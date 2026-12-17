package androidx.compose.ui.window;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.c0;
import h2.d0;
import h2.e0;
import h2.f0;
import java.util.ArrayList;
import java.util.List;
import m9.v;
import y8.n0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f3265a = new b();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f3266q = new a();

        public a() {
            super(1);
        }

        public final void a(s.a aVar) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0049b extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s f3267q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0049b(s sVar) {
            super(1);
            this.f3267q = sVar;
        }

        public final void a(s.a aVar) {
            s.a.P(aVar, this.f3267q, 0, 0, 0.0f, 4, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ List f3268q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list) {
            super(1);
            this.f3268q = list;
        }

        public final void a(s.a aVar) {
            int iN = u.n(this.f3268q);
            if (iN < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                s.a aVar2 = aVar;
                s.a.P(aVar2, (s) this.f3268q.get(i10), 0, 0, 0.0f, 4, null);
                if (i10 == iN) {
                    return;
                }
                i10++;
                aVar = aVar2;
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return n0.f23721a;
        }
    }

    @Override // h2.d0
    public /* synthetic */ int b(h2.m mVar, List list, int i10) {
        return c0.d(this, mVar, list, i10);
    }

    @Override // h2.d0
    public final e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
        int size = list.size();
        if (size == 0) {
            return f0.b(lVar, 0, 0, null, a.f3266q, 4, null);
        }
        if (size == 1) {
            s sVarT = ((b0) list.get(0)).T(j10);
            return f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new C0049b(sVarT), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            s sVarT2 = ((b0) list.get(i10)).T(j10);
            iMax = Math.max(iMax, sVarT2.E0());
            iMax2 = Math.max(iMax2, sVarT2.w0());
            arrayList.add(sVarT2);
        }
        return f0.b(lVar, iMax, iMax2, null, new c(arrayList), 4, null);
    }

    @Override // h2.d0
    public /* synthetic */ int d(h2.m mVar, List list, int i10) {
        return c0.c(this, mVar, list, i10);
    }

    @Override // h2.d0
    public /* synthetic */ int h(h2.m mVar, List list, int i10) {
        return c0.a(this, mVar, list, i10);
    }

    @Override // h2.d0
    public /* synthetic */ int i(h2.m mVar, List list, int i10) {
        return c0.b(this, mVar, list, i10);
    }
}
