package ud;

import c.j0;
import h2.d0;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import t0.__NativeAlias_k1_f503cc;
import t0.k3;
import t0.__NativeAlias_s0_f503cc;
import w.i1;
import w.o0;
import x0.g4;
import x0.k0;
import x0.l3;
import x0.r5;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:72:0x0133  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:83:0x023c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0242  */
    /* JADX WARN: Code duplicated, block: B:88:0x024e  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    private static void provide(x0.o composer, h2.d0 density, k1.n modifier) {
        int key = p.r.a(x0.i.b(composer, 0));
        x0.k0 locals = composer.G();
        k1.n provided = k1.k.e(composer, modifier);
        j2.g.a providers = j2.g.f12423f;
        l9.a localsProvider = providers.a();
        if (!j0.a(composer.u())) x0.i.d();
        composer.s();
        if (composer.m()) composer.f(localsProvider); else composer.I();
        x0.o child = r5.a(composer);
        r5.b(child, density, providers.c());
        r5.b(child, locals, providers.e());
        l9.p updater = providers.b();
        if (child.m() || !m9.t.a(child.g(), Integer.valueOf(key))) {
            child.L(Integer.valueOf(key)); child.r(Integer.valueOf(key), updater);
        }
        r5.b(child, provided, providers.d());
    }

    public static final void i(k1.n nVar, final String value, final l9.l onChange, final String label, String supporting, x0.o oVar, final int i10, final int i11) {
        m9.t.e(value, "value"); m9.t.e(onChange, "onValueChange"); m9.t.e(label, "label");
        x0.o composer = oVar.p(-990209987);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.U(nVar) ? 4 : 2;
        if ((i10 & 48) == 0) changed |= composer.U(value) ? 32 : 16;
        if ((i10 & 384) == 0) changed |= composer.l(onChange) ? 256 : 128;
        if ((i10 & 3072) == 0) changed |= composer.U(label) ? 2048 : 1024;
        if ((i11 & 16) != 0) changed |= 24576;
        else if ((i10 & 24576) == 0) changed |= composer.U(supporting) ? 16384 : 8192;
        k1.n modifier = nVar;
        String detail = supporting;
        if (composer.C((changed & 9363) != 9362, changed & 1)) {
            if ((i11 & 1) != 0) modifier = k1.n.f13140a;
            if ((i11 & 16) != 0) detail = null;
            if (y.L()) y.U(-990209987, changed, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.LabeledInputField (SetupQuickActionLoadedView.kt:92)");
            k1.n layout = androidx.compose.foundation.layout.l.e(androidx.compose.foundation.layout.l.p(modifier, 0.0f, f3.i.m(640), 1, null), 0.0f, 1, null);
            provide(composer, z.__NativeAlias_p_395df8.a(z.d.f24073a.f(), k1.e.f13092a.i(), composer, 0), layout);
            int shifted = changed >> 3;
            int flags = (shifted & 14) | 1573248 | (shifted & 112);
            __NativeAlias_k1_f503cc.e(value, onChange, androidx.compose.foundation.layout.l.e(androidx.compose.foundation.layout.g.o(k1.n.f13140a, 0.0f, 0.0f, 3, null), 0.0f, 1, null), false, false, null,
                f1.g.e(-1423526195, true, new l9.p() { public Object u(Object obj, Object flags) { return q.j(label, (x0.o) obj, ((Integer) flags).intValue()); } }, composer, 54),
                null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, null, null, composer, flags, 0, 0, 8388536);
            if (detail == null || lc.p.g0(detail)) composer.V(1726187023);
            else {
                composer.V(1729434955);
                __NativeAlias_s0_f503cc style = __NativeAlias_s0_f503cc.f18934a;
                int flag = __NativeAlias_s0_f503cc.f18935b;
                k3.g(detail, androidx.compose.foundation.layout.g.q(k1.n.f13140a, 0.0f, f3.i.m(4), 0.0f, f3.i.m(12), 5, null), style.a(composer, flag).v(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, style.e(composer, flag).e(), composer, ((changed >> 12) & 14) | 48, 0, 131064);
            }
            composer.K(); composer.R();
            if (y.L()) y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n captured = modifier; final String capturedDetail = detail;
        if (scope != null) scope.a(new l9.p() { public Object u(Object obj, Object flags) {
            return q.k(captured, value, onChange, label, capturedDetail, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
        }});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 j(String str, x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(-1423526195, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.LabeledInputField.<anonymous>.<anonymous> (SetupQuickActionLoadedView.kt:101)");
            }
            k3.g(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, oVar, 0, 0, 262142);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 k(k1.n nVar, String str, l9.l lVar, String str2, String str3, int i10, int i11, x0.o oVar, int i12) {
        i(nVar, str, lVar, str2, str3, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    public static final void l(k1.n nVar, final kd.b bVar, final l9.l lVar, x0.o oVar, final int i10, final int i11) {
        k1.n nVar2;
        int i12;
        final k1.n nVar3;
        m9.t.e(bVar, "quickAction");
        m9.t.e(lVar, "onEdit");
        x0.o oVarP = oVar.p(936861922);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            nVar2 = nVar;
        } else if ((i10 & 6) == 0) {
            nVar2 = nVar;
            i12 = (oVarP.U(nVar2) ? 4 : 2) | i10;
        } else {
            nVar2 = nVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i10 & 64) == 0 ? oVarP.U(bVar) : oVarP.l(bVar)) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= oVarP.l(lVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i12 & 147) != 146, i12 & 1)) {
            k1.n nVar4 = i13 != 0 ? k1.n.f13140a : nVar2;
            if (y.L()) {
                y.U(936861922, i12, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionLoadedView (SetupQuickActionLoadedView.kt:25)");
            }
            Object objG = oVarP.g();
            if (objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: ud.i
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return Float.valueOf(q.m(((Float) obj).floatValue()));
                    }
                };
                oVarP.L(objG);
            }
            o(bVar, lVar, androidx.compose.foundation.gestures.a.k(nVar4, i1.c((l9.l) objG, oVarP, 6), o0.Vertical, (16 & 4) != 0, (16 & 8) != 0 ? false : false, (16 & 16) != 0 ? null : null, (16 & 32) != 0 ? null : null), oVarP, (i12 >> 3) & 126, 0);
            if (y.L()) {
                y.T();
            }
            nVar3 = nVar4;
        } else {
            oVarP.z();
            nVar3 = nVar2;
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: ud.j
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return q.n(nVar3, bVar, lVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m(float f10) {
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 n(k1.n nVar, kd.b bVar, l9.l lVar, int i10, int i11, x0.o oVar, int i12) {
        l(nVar, bVar, lVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:113:0x0209  */
    /* JADX WARN: Code duplicated, block: B:115:0x021a  */
    /* JADX WARN: Code duplicated, block: B:116:0x021c  */
    /* JADX WARN: Code duplicated, block: B:125:0x022e  */
    /* JADX WARN: Code duplicated, block: B:130:0x023e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0260  */
    /* JADX WARN: Code duplicated, block: B:136:0x026d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0272  */
    /* JADX WARN: Code duplicated, block: B:141:0x027c  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x0155  */
    /* JADX WARN: Code duplicated, block: B:72:0x0157  */
    /* JADX WARN: Code duplicated, block: B:75:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0169  */
    /* JADX WARN: Code duplicated, block: B:84:0x0171  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b4  */
    private static final void o(final kd.b action, final l9.l onEdit, k1.n nVar, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(-1899795555);
        int changed = i10;
        if ((i10 & 6) == 0) changed |= ((i10 & 8) == 0 ? composer.U(action) : composer.l(action)) ? 4 : 2;
        if ((i10 & 48) == 0) changed |= composer.l(onEdit) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.U(nVar) ? 256 : 128;
        k1.n modifier = nVar;
        if (composer.C((changed & 147) != 146, changed & 1)) {
            if ((i11 & 4) != 0) modifier = k1.n.f13140a;
            if (y.L()) y.U(-1899795555, changed, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.SetupQuickActionViewBody (SetupQuickActionLoadedView.kt:44)");
            k1.n layout = androidx.compose.foundation.layout.g.m(androidx.compose.foundation.layout.l.c(modifier, 0.0f, 1, null), f3.i.m(16));
            provide(composer, z.__NativeAlias_p_395df8.a(z.d.f24073a.f(), k1.e.f13092a.i(), composer, 0), layout);
            if (action instanceof kd.b.g) {
                composer.V(-50865913);
                String vault = ((kd.b.g) action).getVaultName();
                boolean update = (changed & 112) == 32;
                update |= (changed & 14) != 4 || ((changed & 8) != 0 && composer.l(action));
                Object value = composer.g();
                if (update || value == x0.o.f22761a.a()) {
                    value = new l9.l() { public Object m(Object obj) { return q.p(onEdit, action, (String) obj); } };
                    composer.L(value);
                }
                i(null, vault, (l9.l) value, o2.f.a(gd.k.f11065i, composer, 0), o2.f.a(gd.k.f11062f, composer, 0), composer, 0, 1);
                composer.K();
            } else {
                if (!m9.t.a(action, kd.b.d.INSTANCE)) { composer.V(-1110023137); composer.K(); throw new y8.t(); }
                composer.V(-50490131); composer.K();
            }
            if (action instanceof kd.b.OpenNote) {
                composer.V(-50419172);
                String path = ((kd.b.OpenNote) action).getFileOrPath();
                boolean update = (changed & 112) == 32;
                update |= (changed & 14) != 4 || ((changed & 8) != 0 && composer.l(action));
                Object value = composer.g();
                if (update || value == x0.o.f22761a.a()) {
                    value = new l9.l() { public Object m(Object obj) { return q.q(onEdit, action, (String) obj); } };
                    composer.L(value);
                }
                i(null, path, (l9.l) value, o2.f.a(gd.k.f11063g, composer, 0), o2.f.a(gd.k.f11060d, composer, 0), composer, 0, 1);
            } else composer.V(-52497009);
            composer.K();
            if (action instanceof kd.b.Search) {
                composer.V(-50040290);
                String query = ((kd.b.Search) action).getQuery();
                boolean update = (changed & 112) == 32;
                update |= (changed & 14) != 4 || ((changed & 8) != 0 && composer.l(action));
                Object value = composer.g();
                if (update || value == x0.o.f22761a.a()) {
                    value = new l9.l() { public Object m(Object obj) { return q.r(onEdit, action, (String) obj); } };
                    composer.L(value);
                }
                i(null, query, (l9.l) value, o2.f.a(gd.k.f11064h, composer, 0), o2.f.a(gd.k.f11061e, composer, 0), composer, 0, 1);
            } else composer.V(-50040290);
            composer.K(); composer.R();
            if (y.L()) y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n captured = modifier;
        if (scope != null) scope.a(new l9.p() { public Object u(Object obj, Object flags) {
            return q.s(action, onEdit, captured, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
        }});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 p(l9.l lVar, kd.b bVar, String str) {
        m9.t.e(str, "it");
        lVar.m(((kd.b.g) bVar).a(str));
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 q(l9.l lVar, kd.b bVar, String str) {
        m9.t.e(str, "it");
        lVar.m(kd.b.OpenNote.d((kd.b.OpenNote) bVar, null, str, 1, null));
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 r(l9.l lVar, kd.b bVar, String str) {
        m9.t.e(str, "it");
        lVar.m(kd.b.Search.d((kd.b.Search) bVar, null, str, 1, null));
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 s(kd.b bVar, l9.l lVar, k1.n nVar, int i10, int i11, x0.o oVar, int i12) {
        o(bVar, lVar, nVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }
}
