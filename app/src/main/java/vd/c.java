package vd;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.r0;
import java.util.Spliterator;
import kotlin.uuid.Uuid;
import m9.t;
import t0.m;
import t0.p;
import t0.__NativeAlias_x0_f503cc;
import u.d0;
import x0.g4;
import x0.l3;
import x0.o;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f20963a = p.i(a.d(), 0, 0, 0, 0, a.f(), 0, 0, 0, a.b(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 65535, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m f20964b = p.n(a.c(), 0, 0, 0, 0, a.e(), 0, 0, 0, a.a(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 65535, null);

    public static final void b(boolean z10, boolean z11, final l9.p pVar, o oVar, final int i10, final int i11) {
        int i12;
        m mVarA;
        t.e(pVar, "content");
        o oVarP = oVar.p(1439528282);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && oVarP.c(z10)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.c(z11) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= oVarP.l(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i12 & 147) != 146, i12 & 1)) {
            oVarP.o();
            if ((i10 & 1) == 0 || oVarP.H()) {
                if ((i11 & 1) != 0) {
                    z10 = d0.a(oVarP, 0);
                    i12 &= -15;
                }
                if (i13 != 0) {
                    z11 = true;
                }
            } else {
                oVarP.z();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
            }
            oVarP.T();
            if (y.L()) {
                y.U(1439528282, i12, -1, "md.obsidian.entrypoints.ui.theme.AndroidTheme (Theme.kt:40)");
            }
            if (z11 && Build.VERSION.SDK_INT >= 31) {
                oVarP.V(-261121411);
                Context context = (Context) oVarP.A(r0.g());
                mVarA = z10 ? t0.__NativeAlias_d0_f503cc.a(context) : t0.__NativeAlias_d0_f503cc.d(context);
                oVarP.K();
            } else if (z10) {
                oVarP.V(407223657);
                oVarP.K();
                mVarA = f20963a;
            } else {
                oVarP.V(407224554);
                oVarP.K();
                mVarA = f20964b;
            }
            __NativeAlias_x0_f503cc.g(mVarA, null, d.a(), pVar, oVarP, ((i12 << 3) & 7168) | 384, 2);
            if (y.L()) {
                y.T();
            }
        } else {
            oVarP.z();
        }
        final boolean z12 = z10;
        final boolean z13 = z11;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: vd.b
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c.c(z12, z13, pVar, i10, i11, (o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(boolean z10, boolean z11, l9.p pVar, int i10, int i11, o oVar, int i12) {
        b(z10, z11, pVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }
}
