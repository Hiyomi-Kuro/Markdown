package r;

import l9.l;
import m9.v;
import r1.o1;
import r1.p1;
import s.k3;
import s.q2;
import s.s;
import s1.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f17109a = a.f17110q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f17110q = new a();

        /* JADX INFO: renamed from: r.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0318a extends v implements l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0318a f17111q = new C0318a();

            C0318a() {
                super(1);
            }

            public final s a(long j10) {
                long jI = o1.i(j10, k.f18063a.D());
                return new s(o1.n(jI), o1.r(jI), o1.q(jI), o1.o(jI));
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                return a(((o1) obj).u());
            }
        }

        /* JADX INFO: renamed from: r.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0319b extends v implements l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ s1.c f17112q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0319b(s1.c cVar) {
                super(1);
                this.f17112q = cVar;
            }

            public final long a(s sVar) {
                float fG = sVar.g();
                if (fG < 0.0f) {
                    fG = 0.0f;
                }
                if (fG > 1.0f) {
                    fG = 1.0f;
                }
                float fH = sVar.h();
                if (fH < -0.5f) {
                    fH = -0.5f;
                }
                if (fH > 0.5f) {
                    fH = 0.5f;
                }
                float fI = sVar.i();
                float f10 = fI >= -0.5f ? fI : -0.5f;
                float f11 = f10 <= 0.5f ? f10 : 0.5f;
                float f12 = sVar.f();
                float f13 = f12 >= 0.0f ? f12 : 0.0f;
                return o1.i(p1.a(fG, fH, f11, f13 <= 1.0f ? f13 : 1.0f, k.f18063a.D()), this.f17112q);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                return o1.g(a((s) obj));
            }
        }

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q2 a(s1.c cVar) {
            return k3.K(C0318a.f17111q, new C0319b(cVar));
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a((s1.c) obj);
        }
    }

    public static final l a(o1.a aVar) {
        return f17109a;
    }
}
