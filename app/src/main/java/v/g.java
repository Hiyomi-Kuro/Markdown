package v;

import static p.r.a;

import c.j0;
import h2.d0;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.k0;
import x0.l3;
import x0.r5;
import y8.n0;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.k0;
import x0.l3;
import x0.r5;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final void f(final q qVar, final l9.a aVar, k1.n nVar, final l9.l lVar, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(645832757);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.U(qVar) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.l(aVar) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.U(nVar) ? 256 : 128;
        if ((i11 & 8) != 0) changed |= 3072;
        else if ((i10 & 3072) == 0) changed |= composer.l(lVar) ? 2048 : 1024;
        k1.n resolved = nVar;
        if (composer.C((changed & 1171) != 1170, changed & 1)) {
            if ((i11 & 4) != 0) resolved = k1.n.f13140a;
            if (x0.y.L()) x0.y.U(645832757, changed, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:73)");
            q.a state = qVar.a();
            if (state instanceof q.a.b) {
                q.a.b open = (q.a.b) state;
                boolean update = composer.U(open);
                Object value = composer.g();
                if (update || value == x0.o.f22761a.a()) {
                    value = new l(f3.q.c(open.a()), (l9.p) null, 2, (m9.k) null);
                    composer.L(value);
                }
                y.n((l) value, aVar, resolved, lVar, composer, changed & 8176, 0);
            } else {
                if (x0.y.L()) x0.y.T();
                x0.g4 scope = composer.w();
                final k1.n captured = resolved;
                if (scope != null) scope.a(new l9.p() {
                    public Object u(Object obj, Object flags) {
                        return g.g(qVar, aVar, captured, lVar, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
                    }
                });
                return;
            }
            if (x0.y.L()) x0.y.T();
        } else {
            composer.z();
        }
        x0.g4 scope = composer.w();
        final k1.n captured = resolved;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) {
                return g.h(qVar, aVar, captured, lVar, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 g(q qVar, l9.a aVar, k1.n nVar, l9.l lVar, int i10, int i11, x0.o oVar, int i12) {
        f(qVar, aVar, nVar, lVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h(q qVar, l9.a aVar, k1.n nVar, l9.l lVar, int i10, int i11, x0.o oVar, int i12) {
        f(qVar, aVar, nVar, lVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x0127  */
    /* JADX WARN: Code duplicated, block: B:107:0x012f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137  */
    /* JADX WARN: Code duplicated, block: B:111:0x0149  */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:117:0x018a  */
    /* JADX WARN: Code duplicated, block: B:118:0x018e  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:131:0x0208  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x0105  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:99:0x011d  */
    public static final void i(final q qVar, final l9.a aVar, final l9.l lVar, k1.n nVar, boolean z10, l9.a aVar2, final l9.p pVar, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(1877873755);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.U(qVar) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.l(aVar) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.l(lVar) ? 256 : 128;
        if ((i11 & 8) != 0) changed |= 3072;
        else if ((i10 & 3072) == 0) changed |= composer.U(nVar) ? 2048 : 1024;
        if ((i11 & 16) != 0) changed |= 24576;
        else if ((i10 & 24576) == 0) changed |= composer.c(z10) ? 16384 : 8192;
        if ((i11 & 32) != 0) changed |= 196608;
        else if ((i10 & 196608) == 0) changed |= composer.l(aVar2) ? 131072 : 65536;
        if ((i11 & 64) != 0) changed |= 1572864;
        else if ((i10 & 1572864) == 0) changed |= composer.l(pVar) ? 1048576 : 524288;
        k1.n resolved = nVar;
        boolean visible = z10;
        l9.a action = aVar2;
        if (composer.C((changed & 0x92493) != 0x92492, changed & 1)) {
            if ((i11 & 8) != 0) resolved = k1.n.f13140a;
            if ((i11 & 16) != 0) visible = true;
            if ((i11 & 32) != 0) {
                Object value = composer.g();
                if (value == x0.o.f22761a.a()) {
                    value = new l9.a() { public Object b() { return g.j(); } };
                    composer.L(value);
                }
                action = (l9.a) value;
            }
            if (x0.y.L()) x0.y.U(1877873755, changed, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
            k1.n content;
            if (visible) {
                composer.V(1788348907);
                boolean update = (changed & 0x70000) == 0x20000 || (changed & 14) == 4;
                Object value = composer.g();
                if (update || value == x0.o.f22761a.a()) {
                    final l9.a captured = action;
                    value = new l9.l() {
                        public Object m(Object obj) { return g.k(captured, qVar, (q1.e) obj); }
                    };
                    composer.L(value);
                }
                content = i.a(resolved, (l9.l) value);
                composer.K();
            } else {
                composer.V(1788505767);
                composer.K();
                content = resolved;
            }
            h2.d0 density = z.j.i(k1.e.f13092a.m(), true);
            int key = a(x0.i.b(composer, 0));
            x0.k0 locals = composer.G();
            k1.n provided = k1.k.e(composer, content);
            j2.g.a providers = j2.g.f12423f;
            l9.a localsProvider = providers.a();
            if (!j0.a(composer.u())) x0.i.d();
            composer.s();
            if (composer.m()) composer.f(localsProvider);
            else composer.I();
            x0.o child = r5.a(composer);
            r5.b(child, density, providers.c());
            r5.b(child, locals, providers.e());
            l9.p keyUpdater = providers.b();
            if (child.m() || !m9.t.a(child.g(), Integer.valueOf(key))) {
                child.L(Integer.valueOf(key));
                child.r(Integer.valueOf(key), keyUpdater);
            }
            r5.b(child, provided, providers.d());
            pVar.u(composer, Integer.valueOf((changed >> 18) & 14));
            f(qVar, aVar, null, lVar, composer, (changed & 126) | ((changed << 3) & 7168), 4);
            composer.R();
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n capturedN = resolved;
        final boolean capturedZ = visible;
        final l9.a capturedA = action;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) {
                return g.l(qVar, aVar, lVar, capturedN, capturedZ, capturedA, pVar, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 j() {
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 k(l9.a aVar, q qVar, q1.e eVar) {
        aVar.b();
        qVar.b(new q.a.b(eVar.t(), null));
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 l(q qVar, l9.a aVar, l9.l lVar, k1.n nVar, boolean z10, l9.a aVar2, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        i(qVar, aVar, lVar, nVar, z10, aVar2, pVar, oVar, l3.a(i10 | 1), i11);
        return n0.f23721a;
    }
}
