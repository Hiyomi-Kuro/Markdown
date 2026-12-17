package t0;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import x0.a5;
import x0.g4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f18687a = x0.j0.g(a5.n(), new l9.a() { // from class: t0.h3
        @Override // l9.a
        public final Object b() {
            return k3.d();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final t2.__NativeAlias_x2_2a5bd0 d() {
        return w0.a0.a();
    }

    public static final void e(final t2.__NativeAlias_x2_2a5bd0 x2Var, final l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(15327438);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(x2Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(pVar) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(15327438, i11, -1, "androidx.compose.material3.ProvideTextStyle (Text.kt:459)");
            }
            x0.g3 g3Var = f18687a;
            x0.j0.c(g3Var.d(((t2.__NativeAlias_x2_2a5bd0) oVarP.A(g3Var)).I(x2Var)), pVar, oVarP, (i11 & 112) | x0.h3.f22623i);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: t0.j3
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return k3.f(x2Var, pVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(t2.__NativeAlias_x2_2a5bd0 x2Var, l9.p pVar, int i10, x0.o oVar, int i11) {
        e(x2Var, pVar, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0130  */
    /* JADX WARN: Code duplicated, block: B:102:0x0134  */
    /* JADX WARN: Code duplicated, block: B:104:0x013e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:112:0x0154  */
    /* JADX WARN: Code duplicated, block: B:114:0x015e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0161  */
    /* JADX WARN: Code duplicated, block: B:117:0x0166  */
    /* JADX WARN: Code duplicated, block: B:120:0x0170  */
    /* JADX WARN: Code duplicated, block: B:122:0x0179  */
    /* JADX WARN: Code duplicated, block: B:124:0x017f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0185  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:131:0x0191  */
    /* JADX WARN: Code duplicated, block: B:133:0x0196  */
    /* JADX WARN: Code duplicated, block: B:135:0x019a  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01af  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:156:0x01de  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:167:0x0202  */
    /* JADX WARN: Code duplicated, block: B:168:0x0205  */
    /* JADX WARN: Code duplicated, block: B:172:0x020d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0212  */
    /* JADX WARN: Code duplicated, block: B:175:0x0218  */
    /* JADX WARN: Code duplicated, block: B:177:0x021e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0221  */
    /* JADX WARN: Code duplicated, block: B:182:0x0229  */
    /* JADX WARN: Code duplicated, block: B:184:0x022f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0238  */
    /* JADX WARN: Code duplicated, block: B:189:0x023d  */
    /* JADX WARN: Code duplicated, block: B:192:0x024b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0258  */
    /* JADX WARN: Code duplicated, block: B:199:0x0261  */
    /* JADX WARN: Code duplicated, block: B:201:0x0268  */
    /* JADX WARN: Code duplicated, block: B:208:0x029a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x029c  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:212:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:215:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:217:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:222:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:224:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:225:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:227:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:228:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:230:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:231:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:233:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:234:0x02da  */
    /* JADX WARN: Code duplicated, block: B:236:0x02de  */
    /* JADX WARN: Code duplicated, block: B:237:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:239:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:241:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:242:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:244:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:245:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:248:0x0301  */
    /* JADX WARN: Code duplicated, block: B:251:0x0306  */
    /* JADX WARN: Code duplicated, block: B:254:0x030e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0337  */
    /* JADX WARN: Code duplicated, block: B:258:0x035a  */
    /* JADX WARN: Code duplicated, block: B:259:0x0365  */
    /* JADX WARN: Code duplicated, block: B:262:0x0373  */
    /* JADX WARN: Code duplicated, block: B:263:0x0376  */
    /* JADX WARN: Code duplicated, block: B:266:0x0387  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:270:0x039d  */
    /* JADX WARN: Code duplicated, block: B:272:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:275:0x0427  */
    /* JADX WARN: Code duplicated, block: B:277:0x0445  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:280:0x046b  */
    /* JADX WARN: Code duplicated, block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x010c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129  */
    private static int objectDirty(int bits, int shift, boolean defaulted, x0.o composer, Object value, boolean structural) {
        if (defaulted) return bits | (6 << shift);
        if ((bits & (7 << shift)) != 0) return bits;
        boolean changed = structural ? composer.l(value) : composer.U(value);
        return bits | ((changed ? 4 : 2) << shift);
    }

    private static int longDirty(int bits, int shift, boolean defaulted, x0.o composer, long value) {
        if (defaulted) return bits | (6 << shift);
        if ((bits & (7 << shift)) != 0) return bits;
        return bits | ((composer.j(value) ? 4 : 2) << shift);
    }

    private static int intDirty(int bits, int shift, boolean defaulted, x0.o composer, int value) {
        if (defaulted) return bits | (6 << shift);
        if ((bits & (7 << shift)) != 0) return bits;
        return bits | ((composer.i(value) ? 4 : 2) << shift);
    }

    public static final void g(final String str, k1.n nVar, long j10, d0.a2 a2Var, long j11, x2.q qVar, x2.s sVar, x2.h hVar, long j12, e3.k kVar, e3.j jVar, long j13, int i10, boolean z10, int i11, int i12, l9.l lVar, t2.__NativeAlias_x2_2a5bd0 x2Var, x0.o oVar, final int i13, final int i14, final int i15) {
        x0.o composer = oVar.p(0x6bda414b);
        int first = i13;
        int second = i14;
        first = objectDirty(first, 1, (i15 & 1) != 0, composer, str, false);
        first = objectDirty(first, 4, (i15 & 2) != 0, composer, nVar, false);
        first = longDirty(first, 7, (i15 & 4) != 0, composer, j10);
        first = objectDirty(first, 10, (i15 & 8) != 0, composer, a2Var, true);
        first = longDirty(first, 13, (i15 & 16) != 0, composer, j11);
        first = objectDirty(first, 16, (i15 & 32) != 0, composer, qVar, false);
        first = objectDirty(first, 19, (i15 & 64) != 0, composer, sVar, false);
        first = objectDirty(first, 22, (i15 & 128) != 0, composer, hVar, false);
        first = longDirty(first, 25, (i15 & 256) != 0, composer, j12);
        if ((i15 & 512) != 0) first |= 0x30000000;
        else if ((first & 0x30000000) == 0) first |= (composer.U(kVar) ? 2 : 1) << 28;
        second = objectDirty(second, 1, (i15 & 1024) != 0, composer, jVar, false);
        second = longDirty(second, 4, (i15 & 2048) != 0, composer, j13);
        second = intDirty(second, 7, (i15 & 4096) != 0, composer, i10);
        if ((i15 & 8192) != 0) second |= 6 << 10;
        else if ((second & (7 << 10)) == 0) second |= (composer.c(z10) ? 4 : 2) << 10;
        second = intDirty(second, 13, (i15 & 16384) != 0, composer, i11);
        second = intDirty(second, 16, (i15 & 32768) != 0, composer, i12);
        second = objectDirty(second, 19, (i15 & 65536) != 0, composer, lVar, true);
        if ((i15 & 131072) == 0) {
            second = objectDirty(second, 22, false, composer, x2Var, false);
        }

        boolean changed = (first & 0x12492493) != 0x12492492
                || (second & 0x492493) != 0x492492;
        if (composer.C(changed, first & 1)) {
            composer.o();
            if ((i13 & 1) == 0 || composer.H()) {
                if ((i15 & 2) != 0) nVar = k1.n.f13140a;
                if ((i15 & 4) != 0) j10 = r1.o1.f17182b.e();
                if ((i15 & 8) != 0) a2Var = null;
                if ((i15 & 16) != 0) j11 = f3.x.f10023b.a();
                if ((i15 & 32) != 0) qVar = null;
                if ((i15 & 64) != 0) sVar = null;
                if ((i15 & 128) != 0) hVar = null;
                if ((i15 & 256) != 0) j12 = f3.x.f10023b.a();
                if ((i15 & 512) != 0) kVar = null;
                if ((i15 & 1024) != 0) jVar = null;
                if ((i15 & 2048) != 0) j13 = f3.x.f10023b.a();
                if ((i15 & 4096) != 0) i10 = e3.w.f9661a.a();
                if ((i15 & 8192) != 0) z10 = true;
                if ((i15 & 16384) != 0) i11 = Integer.MAX_VALUE;
                if ((i15 & 32768) != 0) i12 = 1;
                if ((i15 & 65536) != 0) lVar = null;
                if ((i15 & 131072) != 0) {
                    x2Var = (t2.__NativeAlias_x2_2a5bd0) composer.A(f18687a);
                    second &= ~0x1c00000;
                }
            } else {
                composer.z();
                if ((i15 & 131072) != 0) second &= ~0x1c00000;
            }
            composer.T();
            if (x0.y.L()) x0.y.U(0x6bda414b, first, second, "androidx.compose.material3.Text (Text.kt:120)");
            composer.V(-0x21b08752);
            long color = j10;
            if (color == 16L) {
                composer.V(-0x21b0844d);
                color = x2Var.h();
                if (color == 16L) {
                    color = ((r1.o1) composer.A(__NativeAlias_s_f503cc.a())).u();
                }
                composer.K();
            }
            composer.K();
            int alignment = jVar != null ? jVar.n() : e3.j.f9616b.g();
            t2.__NativeAlias_x2_2a5bd0 style = x2Var.J(color, j11, sVar, qVar, null, hVar, null, j12,
                    null, null, null, r1.o1.f17182b.e(), kVar, null, null, alignment,
                    e3.l.f9630b.f(), j13, null, null, e3.f.f9570b.b(), e3.e.f9565b.c(), null, null);
            int basicChanged = (first & 0x7e) | ((second >> 9) & 0x1c00)
                    | ((second << 6) & 0xe000) | ((second << 6) & 0x70000)
                    | ((second << 6) & 0x380000) | ((second << 6) & 0x1c00000)
                    | ((first << 18) & 0x70000000);
            d0.o.b(str, nVar, style, lVar, i10, z10, i11, i12, null, a2Var, composer, basicChanged, 0x100);
            if (x0.y.L()) x0.y.T();
        } else {
            composer.z();
        }
        x0.g4 restart = composer.w();
        if (restart != null) {
            restart.a(new i3(str, nVar, j10, a2Var, j11, qVar, sVar, hVar, j12, kVar, jVar, j13,
                    i10, z10, i11, i12, lVar, x2Var, i13, i14, i15));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(String str, k1.n nVar, long j10, d0.a2 a2Var, long j11, x2.q qVar, x2.s sVar, x2.h hVar, long j12, e3.k kVar, e3.j jVar, long j13, int i10, boolean z10, int i11, int i12, l9.l lVar, t2.__NativeAlias_x2_2a5bd0 x2Var, int i13, int i14, int i15, x0.o oVar, int i16) {
        g(str, nVar, j10, a2Var, j11, qVar, sVar, hVar, j12, kVar, jVar, j13, i10, z10, i11, i12, lVar, x2Var, oVar, x0.l3.a(i13 | 1), x0.l3.a(i14), i15);
        return y8.n0.f23721a;
    }

    public static final x0.g3 i() {
        return f18687a;
    }
}
