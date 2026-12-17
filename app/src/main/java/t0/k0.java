package t0;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    /* JADX WARN: Code duplicated, block: B:101:0x010c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0112  */
    /* JADX WARN: Code duplicated, block: B:106:0x011d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0123  */
    /* JADX WARN: Code duplicated, block: B:110:0x012d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0138  */
    /* JADX WARN: Code duplicated, block: B:116:0x0168  */
    /* JADX WARN: Code duplicated, block: B:119:0x0171  */
    /* JADX WARN: Code duplicated, block: B:122:0x0181  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0106  */
    /* JADX WARN: Code duplicated, block: B:99:0x0109  */
    public static final void c(final l9.a aVar, k1.n nVar, boolean z10, g0 g0Var, x.l lVar, r1.v3 v3Var, final l9.p pVar, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(1413012038);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.l(aVar) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.U(nVar) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.c(z10) ? 256 : 128;
        if ((i10 & 3072) == 0) changed |= (i11 & 8) == 0 && composer.U(g0Var) ? 2048 : 1024;
        if ((i11 & 16) != 0) changed |= 24576;
        else if ((i10 & 24576) == 0) changed |= composer.U(lVar) ? 16384 : 8192;
        if ((i10 & 196608) == 0) changed |= (i11 & 32) == 0 && composer.U(v3Var) ? 131072 : 65536;
        if ((i11 & 64) != 0) changed |= 1572864;
        else if ((i10 & 1572864) == 0) changed |= composer.l(pVar) ? 1048576 : 524288;
        k1.n modifier = nVar;
        boolean enabled = z10;
        g0 colors = g0Var;
        x.l shape = lVar;
        r1.v3 interaction = v3Var;
        if (composer.C((changed & 0x92493) != 0x92492, changed & 1)) {
            composer.o();
            if ((i10 & 1) != 0 || composer.H()) {
                if ((i11 & 2) != 0) modifier = k1.n.f13140a;
                if ((i11 & 4) != 0) enabled = true;
                if ((i11 & 8) != 0) { colors = h0.f18527a.c(composer, 6); changed &= -7169; }
                if ((i11 & 16) != 0) shape = null;
                if ((i11 & 32) != 0) { interaction = h0.f18527a.b(composer, 6); changed &= -0x70001; }
            } else {
                composer.z();
                if ((i11 & 8) != 0) changed &= -7169;
                if ((i11 & 32) != 0) changed &= -0x70001;
            }
            composer.T();
            if (x0.y.L()) x0.y.U(1413012038, changed, -1, "androidx.compose.material3.IconButton (IconButton.kt:151)");
            int flags = ((changed >> 3) & 14) | ((changed << 3) & 0x70) | (changed & 0x380)
                    | ((changed >> 6) & 0x1c00) | ((changed << 3) & 0xe000)
                    | ((changed << 3) & 0x70000) | (changed & 0x380000);
            e(modifier, aVar, enabled, interaction, colors, shape, pVar, composer, flags);
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n capturedModifier = modifier;
        final boolean capturedEnabled = enabled;
        final g0 capturedColors = colors;
        final x.l capturedShape = shape;
        final r1.v3 capturedInteraction = interaction;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) {
                return d(aVar, capturedModifier, capturedEnabled, capturedColors, capturedShape, capturedInteraction, pVar, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 d(l9.a aVar, k1.n nVar, boolean z10, g0 g0Var, x.l lVar, r1.v3 v3Var, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        c(aVar, nVar, z10, g0Var, lVar, v3Var, pVar, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    private static final void e(final k1.n nVar, final l9.a aVar, final boolean z10, final r1.v3 v3Var, final g0 g0Var, final x.l lVar, final l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        x.l lVar2;
        x0.o oVarP = oVar.p(-1134296466);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(aVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.c(z10) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i10 & 3072) == 0) {
            i11 |= oVarP.U(v3Var) ? 2048 : Spliterator.IMMUTABLE;
        }
        if ((i10 & 24576) == 0) {
            i11 |= oVarP.U(g0Var) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= oVarP.U(lVar) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
        }
        if ((1572864 & i10) == 0) {
            i11 |= oVarP.l(pVar) ? 1048576 : 524288;
        }
        if (oVarP.C((599187 & i11) != 599186, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-1134296466, i11, -1, "androidx.compose.material3.IconButtonImpl (IconButton.kt:171)");
            }
            if (lVar == null) {
                oVarP.V(977045485);
                Object objG = oVarP.g();
                if (objG == x0.o.f22761a.a()) {
                    objG = x.k.a();
                    oVarP.L(objG);
                }
                lVar2 = (x.l) objG;
                oVarP.K();
            } else {
                oVarP.V(862800938);
                oVarP.K();
                lVar2 = lVar;
            }
            int i12 = i11;
            k1.n nVarC = u0.b.c(androidx.compose.foundation.d.e(androidx.compose.foundation.a.a(o1.e.a(androidx.compose.foundation.layout.l.l(r0.h(nVar), h0.e(h0.f18527a, 0, 1, null)), v3Var), g0Var.a(z10), v3Var), lVar2, a2.e(false, 0.0f, 0L, 7, null), (8 & 4) != 0 ? true : z10, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : q2.f.j(q2.f.f16645b.a()), aVar), null, 1, null);
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.d(), false);
            int iA = x0.i.a(oVarP, 0);
            x0.k0 k0VarG = oVarP.G();
            k1.n nVarE = k1.k.e(oVarP, nVarC);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!c.j0.a(oVarP.u())) {
                x0.i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, d0VarI, aVar2.c());
            r5.b(oVarA, k0VarG, aVar2.e());
            l9.p pVarB = aVar2.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar2.d());
            z.o oVar2 = z.o.f24186a;
            x0.j0.c(__NativeAlias_s_f503cc.a().d(r1.o1.g(g0Var.b(z10))), pVar, oVarP, x0.h3.f22623i | ((i12 >> 15) & 112));
            oVarP.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: t0.j0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return k0.f(nVar, aVar, z10, v3Var, g0Var, lVar, pVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(k1.n nVar, l9.a aVar, boolean z10, r1.v3 v3Var, g0 g0Var, x.l lVar, l9.p pVar, int i10, x0.o oVar, int i11) {
        e(nVar, aVar, z10, v3Var, g0Var, lVar, pVar, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }
}
