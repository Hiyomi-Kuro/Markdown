package v;

import static d0.o.b;
import static p.r.a;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.ui.platform.r0;
import c.j0;
import h2.d0;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.o1;
import o1.j;
import r1.p1;
import u.__NativeAlias_t1_51e698;
import x0.g4;
import x0.k0;
import x0.l3;
import x0.r5;
import y8.n0;
import z.c1;
import z.i0;
import z.y0;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.o1;
import o1.j;
import r1.p1;
import u.__NativeAlias_t1_51e698;
import x0.g4;
import x0.k0;
import x0.l3;
import x0.r5;
import y8.n0;
import z.c1;
import z.i0;
import z.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.compose.ui.window.m f20733a = new androidx.compose.ui.window.m(true, false, false, false, 14, (m9.k) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f20734b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.l f20735p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h f20736q;

        a(l9.l lVar, h hVar) {
            this.f20735p = lVar;
            this.f20736q = hVar;
        }

        public final void a(z.s sVar, x0.o oVar, int i10) {
            if (!oVar.C((i10 & 17) != 16, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(860259975, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder.<anonymous> (ContextMenuUi.android.kt:143)");
            }
            Object objG = oVar.g();
            if (objG == x0.o.f22761a.a()) {
                objG = new o();
                oVar.L(objG);
            }
            o oVar2 = (o) objG;
            l9.l lVar = this.f20735p;
            h hVar = this.f20736q;
            oVar2.d();
            lVar.m(oVar2);
            oVar2.b(hVar, oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a((z.s) obj, (x0.o) obj2, ((Number) obj3).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k1.n f20737p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h f20738q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.l f20739r;

        b(k1.n nVar, h hVar, l9.l lVar) {
            this.f20737p = nVar;
            this.f20738q = hVar;
            this.f20739r = lVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(795909757, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:132)");
            }
            y.i(this.f20737p, this.f20738q, this.f20739r, oVar, 0, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    static {
        o1.a aVar = o1.f17182b;
        f20734b = new h(aVar.f(), aVar.a(), aVar.a(), o1.k(aVar.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), o1.k(aVar.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x013d  */
    /* JADX WARN: Code duplicated, block: B:60:0x016a  */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    private static void provide(x0.o composer, h2.d0 density, k1.n modifier) {
        int key = a(x0.i.b(composer, 0));
        x0.k0 locals = composer.G();
        k1.n provided = k1.k.e(composer, modifier);
        j2.g.a providers = j2.g.f12423f;
        l9.a localsProvider = providers.a();
        if (!c.j0.a(composer.u())) x0.i.d();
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

    public static final void g(final h hVar, k1.n nVar, final l9.q qVar, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(621449936);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.U(hVar) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.U(nVar) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.l(qVar) ? 256 : 128;
        k1.n modifier = nVar;
        if (composer.C((changed & 147) != 146, changed & 1)) {
            if ((i11 & 2) != 0) modifier = k1.n.f13140a;
            if (x0.y.L()) x0.y.U(621449936, changed, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:158)");
            p style = p.f20680a;
            k1.n layout = __NativeAlias_t1_51e698.g(androidx.compose.foundation.layout.g.o(androidx.compose.foundation.layout.c.a(androidx.compose.foundation.a.b(j.b(modifier, style.j(), c0.g.c(style.c()), false, 0L, 0L, 28, null), hVar.a(), null, 2, null), i0.Max), 0.0f, style.k(), 1, null), __NativeAlias_t1_51e698.b(0, composer, 0, 1), false, null, false, 14, null);
            h2.d0 density = z.__NativeAlias_p_395df8.a(z.d.f24073a.f(), k1.e.f13092a.i(), composer, 0);
            provide(composer, density, layout);
            qVar.l(z.t.f24222a, composer, Integer.valueOf((((changed << 3) & 7168) >> 6 & 112) | 6));
            composer.R();
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n captured = modifier;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) { return y.h(hVar, captured, qVar, i10, i11, (x0.o) obj, ((Integer) flags).intValue()); }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h(h hVar, k1.n nVar, l9.q qVar, int i10, int i11, x0.o oVar, int i12) {
        g(hVar, nVar, qVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    public static final void i(k1.n nVar, h hVar, final l9.l lVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        final k1.n nVar2;
        final h hVar2;
        x0.o oVarP = oVar.p(-1430784946);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.U(hVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.l(lVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i12 & 147) != 146, i12 & 1)) {
            if (i13 != 0) {
                nVar = k1.n.f13140a;
            }
            k1.n nVar3 = nVar;
            if (i14 != 0) {
                hVar = f20734b;
            }
            h hVar3 = hVar;
            if (x0.y.L()) {
                x0.y.U(-1430784946, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.android.kt:141)");
            }
            g(hVar3, nVar3, f1.g.e(860259975, true, new a(lVar, hVar3), oVarP, 54), oVarP, ((i12 >> 3) & 14) | 384 | ((i12 << 3) & 112), 0);
            if (x0.y.L()) {
                x0.y.T();
            }
            hVar2 = hVar3;
            nVar2 = nVar3;
        } else {
            oVarP.z();
            nVar2 = nVar;
            hVar2 = hVar;
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: v.u
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return y.j(nVar2, hVar2, lVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 j(k1.n nVar, h hVar, l9.l lVar, int i10, int i11, x0.o oVar, int i12) {
        i(nVar, hVar, lVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018d  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01de  */
    /* JADX WARN: Code duplicated, block: B:112:0x0224  */
    /* JADX WARN: Code duplicated, block: B:115:0x0230  */
    /* JADX WARN: Code duplicated, block: B:116:0x0234  */
    /* JADX WARN: Code duplicated, block: B:119:0x0255  */
    /* JADX WARN: Code duplicated, block: B:121:0x0263  */
    /* JADX WARN: Code duplicated, block: B:124:0x027c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0281  */
    /* JADX WARN: Code duplicated, block: B:128:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x029e  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:91:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x017d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    public static final void k(final String str, final boolean selected, final h colors, k1.n nVar, l9.q trailing, final l9.a action, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(-1027365588);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.U(str) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.c(selected) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.U(colors) ? 256 : 128;
        if ((i11 & 8) != 0) changed |= 3072;
        else if ((i10 & 3072) == 0) changed |= composer.U(nVar) ? 2048 : 1024;
        if ((i11 & 16) != 0) changed |= 24576;
        else if ((i10 & 24576) == 0) changed |= composer.l(trailing) ? 16384 : 8192;
        if ((i11 & 32) != 0) changed |= 196608;
        else if ((i10 & 196608) == 0) changed |= composer.l(action) ? 131072 : 65536;
        k1.n modifier = nVar;
        l9.q tail = trailing;
        if (composer.C((changed & 74899) != 74898, changed & 1)) {
            if ((i11 & 8) != 0) modifier = k1.n.f13140a;
            if ((i11 & 16) != 0) tail = null;
            if (x0.y.L()) x0.y.U(-1027365588, changed, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:196)");
            p style = p.f20680a;
            k1.e.c textStyle = style.h();
            z.d.f animation = z.d.f24073a.m(style.f());
            Object value = composer.g();
            if ((changed & 112) == 32 || (changed & 458752) == 131072 || value == x0.o.f22761a.a()) {
                value = new l9.a() { public Object b() { return y.l(selected, action); } };
                composer.L(value);
            }
            k1.n layout = androidx.compose.foundation.layout.g.o(androidx.compose.foundation.layout.l.n(androidx.compose.foundation.layout.l.e(androidx.compose.foundation.d.h(modifier, selected, str, null, null, (l9.a) value, 12, null), 0.0f, 1, null), style.b(), style.i(), style.a(), style.i()), style.f(), 0.0f, 2, null);
            provide(composer, y0.b(animation, textStyle, composer, 54), layout);
            if (tail != null) {
                composer.V(-1483499796);
                k1.n slot = androidx.compose.foundation.layout.l.j(k1.n.f13140a, style.g(), 0.0f, style.g(), style.g(), 2, null);
                provide(composer, z.j.i(k1.e.f13092a.m(), false), slot);
                tail.l(o1.g(selected ? colors.d() : colors.b()), composer, 0);
                composer.R();
            } else {
                composer.V(-536832197); composer.K();
            }
            if (tail != null) composer.K();
            b(str, c1.f24072a.a(k1.n.f13140a, 1.0f, true), style.l(selected ? colors.e() : colors.c()), null, 0, false, 1, 0, null, null, composer, (changed & 14) | 1572864, 952);
            composer.R();
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n captured = modifier;
        final l9.q capturedTail = tail;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) { return y.m(str, selected, colors, captured, capturedTail, action, i10, i11, (x0.o) obj, ((Integer) flags).intValue()); }
        });
    }

    public static final n0 l(boolean z10, l9.a aVar) {
        if (z10) {
            aVar.b();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 m(String str, boolean z10, h hVar, k1.n nVar, l9.q qVar, l9.a aVar, int i10, int i11, x0.o oVar, int i12) {
        k(str, z10, hVar, nVar, qVar, aVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    public static final void n(androidx.compose.ui.window.l lVar, l9.a aVar, k1.n nVar, l9.l lVar2, x0.o oVar, final int i10, final int i11) {
        int i12;
        l9.a aVar2;
        final l9.l lVar3;
        final androidx.compose.ui.window.l lVar4;
        final k1.n nVar2;
        x0.o oVarP = oVar.p(712057293);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(lVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.l(aVar) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.U(nVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= oVarP.l(lVar2) ? 2048 : Spliterator.IMMUTABLE;
        }
        if (oVarP.C((i12 & 1171) != 1170, i12 & 1)) {
            if (i13 != 0) {
                nVar = k1.n.f13140a;
            }
            k1.n nVar3 = nVar;
            if (x0.y.L()) {
                x0.y.U(712057293, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:108)");
            }
            aVar2 = aVar;
            o(lVar, aVar2, nVar3, r(0, 0, oVarP, 0, 3), lVar2, oVarP, (i12 & 1022) | ((i12 << 3) & 57344), 0);
            lVar4 = lVar;
            lVar3 = lVar2;
            if (x0.y.L()) {
                x0.y.T();
            }
            nVar2 = nVar3;
        } else {
            aVar2 = aVar;
            lVar3 = lVar2;
            lVar4 = lVar;
            oVarP.z();
            nVar2 = nVar;
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            final l9.a aVar3 = aVar2;
            g4VarW.a(new l9.p() { // from class: v.s
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return y.p(lVar4, aVar3, nVar2, lVar3, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x007a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x008f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void o(final androidx.compose.ui.window.l popup, final l9.a dismiss, k1.n nVar, final h colors, final l9.l content, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(1447189339);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.U(popup) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.l(dismiss) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.U(nVar) ? 256 : 128;
        if ((i11 & 8) != 0) changed |= 3072;
        else if ((i10 & 3072) == 0) changed |= composer.U(colors) ? 2048 : 1024;
        if ((i11 & 16) != 0) changed |= 24576;
        else if ((i10 & 24576) == 0) changed |= composer.l(content) ? 16384 : 8192;
        k1.n modifier = nVar;
        if (composer.C((changed & 9363) != 9362, changed & 1)) {
            if ((i11 & 4) != 0) modifier = k1.n.f13140a;
            if (x0.y.L()) x0.y.U(1447189339, changed, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:126)");
            androidx.compose.ui.window.a.a(popup, dismiss, f20733a, f1.g.e(795909757, true, new b(modifier, colors, content), composer, 54), composer, (changed & 14) | 3456 | (changed & 112), 0);
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n captured = modifier;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) { return y.q(popup, dismiss, captured, colors, content, i10, i11, (x0.o) obj, ((Integer) flags).intValue()); }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 p(androidx.compose.ui.window.l lVar, l9.a aVar, k1.n nVar, l9.l lVar2, int i10, int i11, x0.o oVar, int i12) {
        n(lVar, aVar, nVar, lVar2, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 q(androidx.compose.ui.window.l lVar, l9.a aVar, k1.n nVar, h hVar, l9.l lVar2, int i10, int i11, x0.o oVar, int i12) {
        o(lVar, aVar, nVar, hVar, lVar2, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    public static final h r(int i10, int i11, x0.o oVar, int i12, int i13) {
        int i14 = (i13 & 1) != 0 ? R.style.Widget_PopupMenu : i10;
        int i15 = (i13 & 2) != 0 ? R.style.TextAppearance_Widget_PopupMenu_Large : i11;
        if (x0.y.L()) {
            x0.y.U(1689505294, i12, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:383)");
        }
        Context context = (Context) oVar.A(r0.g());
        boolean zU = oVar.U((Configuration) oVar.A(r0.f())) | oVar.U(context);
        Object objG = oVar.g();
        if (zU || objG == x0.o.f22761a.a()) {
            h hVar = f20734b;
            long jU = u(context, i14, R.attr.colorBackground, hVar.a());
            ColorStateList colorStateListV = v(context, i15, R.attr.textColorPrimary);
            long jT = t(colorStateListV, hVar.e());
            long jS = s(colorStateListV, hVar.c());
            Object hVar2 = new h(jU, jT, jT, jS, jS, null);
            oVar.L(hVar2);
            objG = hVar2;
        }
        h hVar3 = (h) objG;
        if (x0.y.L()) {
            x0.y.T();
        }
        return hVar3;
    }

    private static final long s(ColorStateList colorStateList, long j10) {
        int i10 = p1.i(j10);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, i10)) : null;
        return (numValueOf == null || numValueOf.intValue() == i10) ? j10 : p1.b(numValueOf.intValue());
    }

    private static final long t(ColorStateList colorStateList, long j10) {
        int i10 = p1.i(j10);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, i10)) : null;
        return (numValueOf == null || numValueOf.intValue() == i10) ? j10 : p1.b(numValueOf.intValue());
    }

    private static final long u(Context context, int i10, int i11, long j10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i11});
        int i12 = p1.i(j10);
        int color = typedArrayObtainStyledAttributes.getColor(0, i12);
        typedArrayObtainStyledAttributes.recycle();
        return color == i12 ? j10 : p1.b(color);
    }

    private static final ColorStateList v(Context context, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i11});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }
}
