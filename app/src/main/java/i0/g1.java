package i0;
import f1.g;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.textclassifier.TextClassification;
import x0.g4;
import x0.l3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f11715a = new g1();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ TextClassification f11716p;

        a(TextClassification textClassification) {
            this.f11716p = textClassification;
        }

        public final String a(x0.o oVar, int i10) {
            oVar.V(950061013);
            if (x0.y.L()) {
                x0.y.U(950061013, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:246)");
            }
            String strValueOf = String.valueOf(this.f11716p.getLabel());
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return strValueOf;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((x0.o) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Drawable f11717p;

        b(Drawable drawable) {
            this.f11717p = drawable;
        }

        public final void a(long j10, x0.o oVar, int i10) {
            if (!oVar.C((i10 & 17) != 16, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1123224187, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:247)");
            }
            g1.f11715a.g(this.f11717p, oVar, 48);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a(((r1.o1) obj).u(), (x0.o) obj2, ((Number) obj3).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ RemoteAction f11718p;

        c(RemoteAction remoteAction) {
            this.f11718p = remoteAction;
        }

        public final String a(x0.o oVar, int i10) {
            oVar.V(-1376593684);
            if (x0.y.L()) {
                x0.y.U(-1376593684, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:254)");
            }
            String string = this.f11718p.getTitle().toString();
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return string;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((x0.o) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ RemoteAction f11719p;

        d(RemoteAction remoteAction) {
            this.f11719p = remoteAction;
        }

        public final void a(long j10, x0.o oVar, int i10) {
            if (!oVar.C((i10 & 17) != 16, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1261173016, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:257)");
            }
            g1.f11715a.h(this.f11719p.getIcon(), oVar, 48);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a(((r1.o1) obj).u(), (x0.o) obj2, ((Number) obj3).intValue());
            return y8.n0.f23721a;
        }
    }

    private g1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(final Drawable drawable, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(257732500);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(drawable) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (oVarP.C((i11 & 3) != 2, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(257732500, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:274)");
            }
            k1.n nVarK = androidx.compose.foundation.layout.l.k(k1.n.f13140a, v.p.f20680a.g());
            boolean zL = oVarP.l(drawable);
            Object objG = oVarP.g();
            if (zL || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: i0.d1
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return g1.k(drawable, (t1.g) obj);
                    }
                };
                oVarP.L(objG);
            }
            z.j.b(androidx.compose.ui.draw.b.b(nVarK, (l9.l) objG), oVarP, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.e1
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return g1.l(g1.this, drawable, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(final Icon icon, x0.o oVar, final int i10) {
        int i11;
        g4 g4VarW;
        l9.p pVar;
        x0.o oVarP = oVar.p(2116504409);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(icon) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(this) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(2116504409, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:267)");
            }
            Context context = (Context) oVarP.A(androidx.compose.ui.platform.r0.g());
            boolean zU = oVarP.U(icon) | oVarP.U(context);
            Object objG = oVarP.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = icon.loadDrawable(context);
                oVarP.L(objG);
            }
            Drawable drawable = (Drawable) objG;
            if (drawable == null) {
                if (x0.y.L()) {
                    x0.y.T();
                }
                g4VarW = oVarP.w();
                if (g4VarW == null) {
                    return;
                } else {
                    pVar = new l9.p() { // from class: i0.z0
                        @Override // l9.p
                        public final Object u(Object obj, Object obj2) {
                            return g1.i(g1.this, icon, i10, (x0.o) obj, ((Integer) obj2).intValue());
                        }
                    };
                    g4VarW.a(pVar);
                    return;
                }
            } else {
                g(drawable, oVarP, i11 & 112);
                if (x0.y.L()) {
                    x0.y.T();
                }
            }
        }
        oVarP.z();
        g4VarW = oVarP.w();
        if (g4VarW != null) {
            pVar = new l9.p() { // from class: i0.a1
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return g1.j(g1.this, icon, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            };
            g4VarW.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(g1 g1Var, Icon icon, int i10, x0.o oVar, int i11) {
        g1Var.h(icon, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 j(g1 g1Var, Icon icon, int i10, x0.o oVar, int i11) {
        g1Var.h(icon, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(Drawable drawable, t1.g gVar) {
        r1.g1 g1VarI = gVar.U0().i();
        drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (gVar.c() >> 32)), (int) Float.intBitsToFloat((int) (gVar.c() & 4294967295L)));
        drawable.draw(r1.e0.d(g1VarI));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(g1 g1Var, Drawable drawable, int i10, x0.o oVar, int i11) {
        g1Var.g(drawable, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(Context context, TextClassification textClassification) {
        s0.f11787a.a(context, textClassification);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 q(RemoteAction remoteAction) {
        s0.f11787a.b(remoteAction.getActionIntent());
        return y8.n0.f23721a;
    }

    public final void o(v.o oVar, final Context context, g0.h hVar) {
        if (context == null) {
            return;
        }
        int iB = hVar.b();
        final TextClassification textClassificationC = hVar.c();
        if (iB < 0) {
            a aVar = new a(textClassificationC);
            Drawable icon = textClassificationC.getIcon();
            v.o.f(oVar, aVar, null, false, icon != null ? g.c(-1123224187, true, new b(icon)) : null, new l9.a() { // from class: i0.b1
                @Override // l9.a
                public final Object b() {
                    return g1.p(context, textClassificationC);
                }
            }, 6, null);
        } else {
            final RemoteAction remoteActionA = v0.a(textClassificationC.getActions().get(iB));
            v.o.f(oVar, new c(remoteActionA), null, false, ((iB == 0) || remoteActionA.shouldShowIcon()) ? g.c(-1261173016, true, new d(remoteActionA)) : null, new l9.a() { // from class: i0.c1
                @Override // l9.a
                public final Object b() {
                    return g1.q(remoteActionA);
                }
            }, 6, null);
        }
    }
}
