package c5;

import android.R;
import android.content.Context;
import android.os.Build;
import f1.g;
import f3.i;
import h5.c;
import h5.d;
import h5.n;
import h5.s;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import l9.p;
import l9.q;
import m9.v;
import x0.g4;
import x0.o;
import x0.y;
import y4.h;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: c5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0116a extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p f7059q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f7060r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p f7061s;

        /* JADX INFO: renamed from: c5.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0117a extends v implements q {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ p f7062q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ float f7063r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ p f7064s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0117a(p pVar, float f10, p pVar2) {
                super(3);
                this.f7062q = pVar;
                this.f7063r = f10;
                this.f7064s = pVar2;
            }

            public final void a(d dVar, o oVar, int i10) {
                if (y.L()) {
                    y.U(-2017632145, i10, -1, "androidx.glance.appwidget.components.Scaffold.<anonymous>.<anonymous> (Scaffold.kt:70)");
                }
                p pVar = this.f7062q;
                oVar.e(1546176406);
                if (pVar != null) {
                    pVar.u(oVar, 0);
                    n0 n0Var = n0.f23721a;
                }
                oVar.Q();
                h5.b.a(dVar.a(n.d(y4.p.f23596a, this.f7063r, 0.0f, 2, null)), null, this.f7064s, oVar, 0, 2);
                if (y.L()) {
                    y.T();
                }
            }

            @Override // l9.q
            public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
                a((d) obj, (o) obj2, ((Number) obj3).intValue());
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0116a(p pVar, float f10, p pVar2) {
            super(2);
            this.f7059q = pVar;
            this.f7060r = f10;
            this.f7061s = pVar2;
        }

        public final void a(o oVar, int i10) {
            if ((i10 & 3) == 2 && oVar.t()) {
                oVar.z();
                return;
            }
            if (y.L()) {
                y.U(-1361862747, i10, -1, "androidx.glance.appwidget.components.Scaffold.<anonymous> (Scaffold.kt:69)");
            }
            c.a(s.b(y4.p.f23596a), 0, 0, g.b(oVar, -2017632145, true, new C0117a(this.f7059q, this.f7060r, this.f7061s)), oVar, 3072, 6);
            if (y.L()) {
                y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ y4.p f7065q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p f7066r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m5.a f7067s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f7068t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p f7069u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f7070v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f7071w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(y4.p pVar, p pVar2, m5.a aVar, float f10, p pVar3, int i10, int i11) {
            super(2);
            this.f7065q = pVar;
            this.f7066r = pVar2;
            this.f7067s = aVar;
            this.f7068t = f10;
            this.f7069u = pVar3;
            this.f7070v = i10;
            this.f7071w = i11;
        }

        public final void a(o oVar, int i10) {
            a.a(this.f7065q, this.f7066r, this.f7067s, this.f7068t, this.f7069u, oVar, this.f7070v | 1, this.f7071w);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x006e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0071  */
    /* JADX WARN: Code duplicated, block: B:48:0x0075  */
    /* JADX WARN: Code duplicated, block: B:50:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x007e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:68:0x00af A[PHI: r1 r2 r13 r14
  0x00af: PHI (r1v10 m5.a) = (r1v4 m5.a), (r1v12 m5.a) binds: [B:77:0x00cc, B:67:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r2v28 int) = (r2v15 int), (r2v29 int) binds: [B:77:0x00cc, B:67:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r13v4 y4.p) = (r13v1 y4.p), (r13v0 y4.p) binds: [B:77:0x00cc, B:67:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r14v4 l9.p) = (r14v1 l9.p), (r14v0 l9.p) binds: [B:77:0x00cc, B:67:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0131  */
    /* JADX WARN: Code duplicated, block: B:96:0x013e  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void a(y4.p pVar, p pVar2, m5.a aVar, float f10, p pVar3, o oVar, int i10, int i11) {
        o composer = oVar.p(123646151);
        int changed = i10;
        if ((i11 & 1) != 0) {
            changed |= 6;
        } else if ((i10 & 6) == 0) {
            changed |= composer.U(pVar) ? 4 : 2;
        }
        if ((i11 & 2) != 0) {
            changed |= 48;
        } else if ((i10 & 48) == 0) {
            changed |= composer.U(pVar2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            changed |= (i11 & 4) == 0 && composer.U(aVar) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            changed |= 3072;
        } else if ((i10 & 3072) == 0) {
            changed |= composer.h(f10) ? 2048 : 1024;
        }
        if ((i11 & 16) != 0) {
            changed |= 24576;
        } else if ((i10 & 24576) == 0) {
            changed |= composer.U(pVar3) ? 16384 : 8192;
        }

        if ((changed & 9363) == 9362 && composer.t()) {
            composer.z();
        } else {
            composer.o();
            if ((i10 & 1) != 0 && !composer.H()) {
                composer.z();
                if ((i11 & 4) != 0) {
                    changed &= -897;
                }
            } else {
                if ((i11 & 1) != 0) {
                    pVar = y4.p.f23596a;
                }
                if ((i11 & 2) != 0) {
                    pVar2 = null;
                }
                if ((i11 & 4) != 0) {
                    aVar = y4.s.f23599a.a(composer, y4.s.f23600b).d();
                    changed &= -897;
                }
                if ((i11 & 8) != 0) {
                    f10 = i.m(12);
                }
                composer.T();
                if (y.L()) {
                    y.U(123646151, changed, -1, "androidx.glance.appwidget.components.Scaffold (Scaffold.kt:52)");
                }
                y4.p modifier = a5.c.a(y4.c.a(s.b(pVar), aVar));
                boolean hasRadius = ((Context) composer.A(h.b())).getResources()
                        .getResourceName(R.dimen.system_app_widget_background_radius) != null;
                if (Build.VERSION.SDK_INT >= 31 && hasRadius) {
                    modifier = a5.p.a(modifier, R.dimen.system_app_widget_background_radius);
                }
                h5.b.a(modifier, null, g.b(composer, -1361862747, true, new C0116a(pVar2, f10, pVar3)), composer, 384, 2);
                if (y.L()) {
                    y.T();
                }
            }
        }
        g4 update = composer.w();
        if (update != null) {
            update.a(new b(pVar, pVar2, aVar, f10, pVar3, i10, i11));
        }
    }
}
