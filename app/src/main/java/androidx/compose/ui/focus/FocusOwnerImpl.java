package androidx.compose.ui.focus;

import android.os.Trace;
import android.view.KeyEvent;
import androidx.appcompat.app.g0;
import java.util.Spliterator;
import j2.b1;
import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.n0;
import j2.__NativeAlias_t1_bf2635;
import java.util.ArrayList;
import kotlin.io.ConstantsKt;
import m9.o0;
import p.j0;
import p.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class FocusOwnerImpl implements p1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p1.s f2326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_t1_bf2635 f2327b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p1.f f2329d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j0 f2331f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f2333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2334i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f2328c = new q(t.f2386a.b(), null, null, 6, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k1.n f2330e = new b1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return FocusOwnerImpl.this.x().hashCode();
        }

        public q j() {
            return FocusOwnerImpl.this.x();
        }

        @Override
        public k1.n.c g() {
            return j();
        }

        public void k(q node) {
        }

        @Override
        public void i(k1.n.c node) {
            k((q) node);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l0 f2332g = new l0(1);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2335a;

        static {
            int[] iArr = new int[p1.b.values().length];
            try {
                iArr[p1.b.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p1.b.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p1.b.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p1.b.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2335a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q f2336q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ FocusOwnerImpl f2337r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.l f2338s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q qVar, FocusOwnerImpl focusOwnerImpl, l9.l lVar) {
            super(1);
            this.f2336q = qVar;
            this.f2337r = focusOwnerImpl;
            this.f2338s = lVar;
        }

        public final Boolean a(q qVar) {
            boolean zBooleanValue;
            if (m9.t.a(qVar, this.f2336q)) {
                zBooleanValue = false;
            } else {
                if (m9.t.a(qVar, this.f2337r.x())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = ((Boolean) this.f2338s.m(qVar)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }

        @Override // l9.l
        public Object m(Object obj) {
            return a((q) obj);
        }

    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o0 f2339q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f2340r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o0 o0Var, int i10) {
            super(1);
            this.f2339q = o0Var;
            this.f2340r = i10;
        }

        public final Boolean a(q qVar) {
            this.f2339q.f14422p = Boolean.valueOf(qVar.K(this.f2340r));
            return (Boolean) this.f2339q.f14422p;
        }

        @Override // l9.l
        public Object m(Object obj) {
            return a((q) obj);
        }

    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f2341q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10) {
            super(1);
            this.f2341q = i10;
        }

        public final Boolean a(q qVar) {
            return Boolean.valueOf(qVar.K(this.f2341q));
        }

        @Override // l9.l
        public Object m(Object obj) {
            return a((q) obj);
        }

    }

    public FocusOwnerImpl(p1.s sVar, __NativeAlias_t1_bf2635 t1Var) {
        this.f2326a = sVar;
        this.f2327b = t1Var;
        this.f2329d = new p1.f(this, t1Var);
    }

    private final boolean B(KeyEvent keyEvent) {
        long jA = b2.d.a(keyEvent);
        int iB = b2.d.b(keyEvent);
        b2.c.a aVar = b2.c.f6185a;
        if (b2.c.e(iB, aVar.a())) {
            j0 j0Var = this.f2331f;
            if (j0Var == null) {
                j0Var = new j0(3);
                this.f2331f = j0Var;
            }
            j0Var.l(jA);
        } else if (b2.c.e(iB, aVar.b())) {
            j0 j0Var2 = this.f2331f;
            if (j0Var2 == null || !j0Var2.a(jA)) {
                return false;
            }
            j0 j0Var3 = this.f2331f;
            if (j0Var3 != null) {
                j0Var3.m(jA);
            }
        }
        return true;
    }

    private final boolean v(boolean z10, boolean z11) {
        f1 f1VarS0;
        if (s() == null) {
            return true;
        }
        if (i() && !z10) {
            return false;
        }
        q qVarS = s();
        o(null);
        if (z11 && qVarS != null) {
            qVarS.i2(i() ? p1.p.Captured : p1.p.Active, p1.p.Inactive);
            int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
            if (!qVarS.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarF1 = qVarS.B().F1();
            n0 n0VarP = j2.l.p(qVarS);
            while (n0VarP != null) {
                if ((n0VarP.s0().k().y1() & iA) != 0) {
                    while (cVarF1 != null) {
                        if ((cVarF1.D1() & iA) != 0) {
                            z0.c cVar = null;
                            k1.n.c cVarI = cVarF1;
                            while (cVarI != null) {
                                if (cVarI instanceof q) {
                                    ((q) cVarI).i2(p1.p.ActiveParent, p1.p.Inactive);
                                } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                    int i10 = 0;
                                    for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarI = cVarF2;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar.b(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar.b(cVarF2);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarI = j2.l.i(cVar);
                            }
                        }
                        cVarF1 = cVarF1.F1();
                    }
                }
                n0VarP = n0VarP.z0();
                cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
            }
        }
        return true;
    }

    private final q w() {
        return __NativeAlias_s_1c71e6.b(this.f2328c);
    }

    private final k1.n.c y(j2.k kVar) {
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE) | __NativeAlias_j1_bf2635.a(ConstantsKt.DEFAULT_BUFFER_SIZE);
        if (!kVar.B().I1()) {
            g2.a.b("visitLocalDescendants called on an unattached node");
        }
        k1.n.c cVarB = kVar.B();
        k1.n.c cVar = null;
        if ((cVarB.y1() & iA) != 0) {
            for (k1.n.c cVarZ1 = cVarB.z1(); cVarZ1 != null; cVarZ1 = cVarZ1.z1()) {
                if ((cVarZ1.D1() & iA) != 0) {
                    if ((__NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE) & cVarZ1.D1()) != 0) {
                        return cVar;
                    }
                    cVar = cVarZ1;
                }
            }
        }
        return cVar;
    }

    public boolean A(int i10, q1.g gVar) {
        Boolean boolK = k(i10, gVar, new d(i10));
        if (boolK != null) {
            return boolK.booleanValue();
        }
        return false;
    }

    @Override // p1.k
    public k1.n a() {
        return this.f2330e;
    }

    @Override // p1.k
    public boolean b(androidx.compose.ui.focus.d dVar, q1.g gVar) {
        return this.f2326a.b(dVar, gVar);
    }

    @Override // p1.k
    public void c() {
        this.f2326a.c();
    }

    @Override // p1.k
    public void d(q qVar) {
        this.f2329d.f(qVar);
    }

    @Override // p1.k
    public void e() {
        this.f2329d.e();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0184 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018c, B:116:0x019a, B:117:0x019d, B:119:0x01ac, B:122:0x01bd, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:150:0x0215, B:131:0x01d7, B:133:0x01de, B:135:0x01e2, B:137:0x01ec, B:139:0x01f3, B:141:0x01f7, B:143:0x01fd, B:145:0x0206, B:146:0x020a, B:147:0x020d, B:151:0x021a, B:152:0x021f, B:154:0x0225, B:156:0x022b, B:159:0x0236, B:161:0x023e, B:168:0x0255, B:169:0x0257, B:170:0x0267, B:172:0x026b, B:174:0x026f, B:201:0x02ce, B:178:0x027b, B:180:0x0284, B:182:0x028a, B:184:0x0293, B:186:0x029a, B:188:0x029e, B:189:0x02a3, B:191:0x02a9, B:192:0x02b0, B:194:0x02b8, B:195:0x02bd, B:197:0x02c3, B:198:0x02c6, B:202:0x02d9, B:206:0x02e9, B:207:0x02f9, B:209:0x02fd, B:211:0x0301, B:238:0x0360, B:215:0x030d, B:217:0x0316, B:219:0x031c, B:221:0x0325, B:223:0x032c, B:225:0x0330, B:226:0x0335, B:228:0x033b, B:229:0x0342, B:231:0x034a, B:232:0x034f, B:234:0x0355, B:235:0x0358, B:240:0x036d, B:242:0x0374, B:247:0x0387, B:248:0x0389, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d8, B:65:0x00dc, B:35:0x007c, B:37:0x0083, B:39:0x0087, B:41:0x0091, B:43:0x0098, B:45:0x009c, B:47:0x00a2, B:49:0x00ab, B:50:0x00af, B:51:0x00b2, B:54:0x00ba, B:55:0x00bf, B:56:0x00c4, B:58:0x00ca, B:60:0x00d0, B:66:0x00e2, B:68:0x00f2, B:69:0x00f5, B:71:0x0103, B:74:0x0114, B:78:0x011f, B:109:0x0180, B:111:0x0184, B:81:0x0124, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0189  */
    /* JADX WARN: Code duplicated, block: B:332:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e2 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018c, B:116:0x019a, B:117:0x019d, B:119:0x01ac, B:122:0x01bd, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:150:0x0215, B:131:0x01d7, B:133:0x01de, B:135:0x01e2, B:137:0x01ec, B:139:0x01f3, B:141:0x01f7, B:143:0x01fd, B:145:0x0206, B:146:0x020a, B:147:0x020d, B:151:0x021a, B:152:0x021f, B:154:0x0225, B:156:0x022b, B:159:0x0236, B:161:0x023e, B:168:0x0255, B:169:0x0257, B:170:0x0267, B:172:0x026b, B:174:0x026f, B:201:0x02ce, B:178:0x027b, B:180:0x0284, B:182:0x028a, B:184:0x0293, B:186:0x029a, B:188:0x029e, B:189:0x02a3, B:191:0x02a9, B:192:0x02b0, B:194:0x02b8, B:195:0x02bd, B:197:0x02c3, B:198:0x02c6, B:202:0x02d9, B:206:0x02e9, B:207:0x02f9, B:209:0x02fd, B:211:0x0301, B:238:0x0360, B:215:0x030d, B:217:0x0316, B:219:0x031c, B:221:0x0325, B:223:0x032c, B:225:0x0330, B:226:0x0335, B:228:0x033b, B:229:0x0342, B:231:0x034a, B:232:0x034f, B:234:0x0355, B:235:0x0358, B:240:0x036d, B:242:0x0374, B:247:0x0387, B:248:0x0389, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d8, B:65:0x00dc, B:35:0x007c, B:37:0x0083, B:39:0x0087, B:41:0x0091, B:43:0x0098, B:45:0x009c, B:47:0x00a2, B:49:0x00ab, B:50:0x00af, B:51:0x00b2, B:54:0x00ba, B:55:0x00bf, B:56:0x00c4, B:58:0x00ca, B:60:0x00d0, B:66:0x00e2, B:68:0x00f2, B:69:0x00f5, B:71:0x0103, B:74:0x0114, B:78:0x011f, B:109:0x0180, B:111:0x0184, B:81:0x0124, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018c, B:116:0x019a, B:117:0x019d, B:119:0x01ac, B:122:0x01bd, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:150:0x0215, B:131:0x01d7, B:133:0x01de, B:135:0x01e2, B:137:0x01ec, B:139:0x01f3, B:141:0x01f7, B:143:0x01fd, B:145:0x0206, B:146:0x020a, B:147:0x020d, B:151:0x021a, B:152:0x021f, B:154:0x0225, B:156:0x022b, B:159:0x0236, B:161:0x023e, B:168:0x0255, B:169:0x0257, B:170:0x0267, B:172:0x026b, B:174:0x026f, B:201:0x02ce, B:178:0x027b, B:180:0x0284, B:182:0x028a, B:184:0x0293, B:186:0x029a, B:188:0x029e, B:189:0x02a3, B:191:0x02a9, B:192:0x02b0, B:194:0x02b8, B:195:0x02bd, B:197:0x02c3, B:198:0x02c6, B:202:0x02d9, B:206:0x02e9, B:207:0x02f9, B:209:0x02fd, B:211:0x0301, B:238:0x0360, B:215:0x030d, B:217:0x0316, B:219:0x031c, B:221:0x0325, B:223:0x032c, B:225:0x0330, B:226:0x0335, B:228:0x033b, B:229:0x0342, B:231:0x034a, B:232:0x034f, B:234:0x0355, B:235:0x0358, B:240:0x036d, B:242:0x0374, B:247:0x0387, B:248:0x0389, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d8, B:65:0x00dc, B:35:0x007c, B:37:0x0083, B:39:0x0087, B:41:0x0091, B:43:0x0098, B:45:0x009c, B:47:0x00a2, B:49:0x00ab, B:50:0x00af, B:51:0x00b2, B:54:0x00ba, B:55:0x00bf, B:56:0x00c4, B:58:0x00ca, B:60:0x00d0, B:66:0x00e2, B:68:0x00f2, B:69:0x00f5, B:71:0x0103, B:74:0x0114, B:78:0x011f, B:109:0x0180, B:111:0x0184, B:81:0x0124, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0103 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018c, B:116:0x019a, B:117:0x019d, B:119:0x01ac, B:122:0x01bd, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:150:0x0215, B:131:0x01d7, B:133:0x01de, B:135:0x01e2, B:137:0x01ec, B:139:0x01f3, B:141:0x01f7, B:143:0x01fd, B:145:0x0206, B:146:0x020a, B:147:0x020d, B:151:0x021a, B:152:0x021f, B:154:0x0225, B:156:0x022b, B:159:0x0236, B:161:0x023e, B:168:0x0255, B:169:0x0257, B:170:0x0267, B:172:0x026b, B:174:0x026f, B:201:0x02ce, B:178:0x027b, B:180:0x0284, B:182:0x028a, B:184:0x0293, B:186:0x029a, B:188:0x029e, B:189:0x02a3, B:191:0x02a9, B:192:0x02b0, B:194:0x02b8, B:195:0x02bd, B:197:0x02c3, B:198:0x02c6, B:202:0x02d9, B:206:0x02e9, B:207:0x02f9, B:209:0x02fd, B:211:0x0301, B:238:0x0360, B:215:0x030d, B:217:0x0316, B:219:0x031c, B:221:0x0325, B:223:0x032c, B:225:0x0330, B:226:0x0335, B:228:0x033b, B:229:0x0342, B:231:0x034a, B:232:0x034f, B:234:0x0355, B:235:0x0358, B:240:0x036d, B:242:0x0374, B:247:0x0387, B:248:0x0389, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d8, B:65:0x00dc, B:35:0x007c, B:37:0x0083, B:39:0x0087, B:41:0x0091, B:43:0x0098, B:45:0x009c, B:47:0x00a2, B:49:0x00ab, B:50:0x00af, B:51:0x00b2, B:54:0x00ba, B:55:0x00bf, B:56:0x00c4, B:58:0x00ca, B:60:0x00d0, B:66:0x00e2, B:68:0x00f2, B:69:0x00f5, B:71:0x0103, B:74:0x0114, B:78:0x011f, B:109:0x0180, B:111:0x0184, B:81:0x0124, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0112 A[ADDED_TO_REGION, LOOP:15: B:73:0x0112->B:101:0x0167, LOOP_START, PHI: r10
  0x0112: PHI (r10v9 k1.n$c) = (r10v4 k1.n$c), (r10v10 k1.n$c) binds: [B:72:0x0110, B:101:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0114 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018c, B:116:0x019a, B:117:0x019d, B:119:0x01ac, B:122:0x01bd, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:150:0x0215, B:131:0x01d7, B:133:0x01de, B:135:0x01e2, B:137:0x01ec, B:139:0x01f3, B:141:0x01f7, B:143:0x01fd, B:145:0x0206, B:146:0x020a, B:147:0x020d, B:151:0x021a, B:152:0x021f, B:154:0x0225, B:156:0x022b, B:159:0x0236, B:161:0x023e, B:168:0x0255, B:169:0x0257, B:170:0x0267, B:172:0x026b, B:174:0x026f, B:201:0x02ce, B:178:0x027b, B:180:0x0284, B:182:0x028a, B:184:0x0293, B:186:0x029a, B:188:0x029e, B:189:0x02a3, B:191:0x02a9, B:192:0x02b0, B:194:0x02b8, B:195:0x02bd, B:197:0x02c3, B:198:0x02c6, B:202:0x02d9, B:206:0x02e9, B:207:0x02f9, B:209:0x02fd, B:211:0x0301, B:238:0x0360, B:215:0x030d, B:217:0x0316, B:219:0x031c, B:221:0x0325, B:223:0x032c, B:225:0x0330, B:226:0x0335, B:228:0x033b, B:229:0x0342, B:231:0x034a, B:232:0x034f, B:234:0x0355, B:235:0x0358, B:240:0x036d, B:242:0x0374, B:247:0x0387, B:248:0x0389, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d8, B:65:0x00dc, B:35:0x007c, B:37:0x0083, B:39:0x0087, B:41:0x0091, B:43:0x0098, B:45:0x009c, B:47:0x00a2, B:49:0x00ab, B:50:0x00af, B:51:0x00b2, B:54:0x00ba, B:55:0x00bf, B:56:0x00c4, B:58:0x00ca, B:60:0x00d0, B:66:0x00e2, B:68:0x00f2, B:69:0x00f5, B:71:0x0103, B:74:0x0114, B:78:0x011f, B:109:0x0180, B:111:0x0184, B:81:0x0124, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:78:0x011f A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018c, B:116:0x019a, B:117:0x019d, B:119:0x01ac, B:122:0x01bd, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:150:0x0215, B:131:0x01d7, B:133:0x01de, B:135:0x01e2, B:137:0x01ec, B:139:0x01f3, B:141:0x01f7, B:143:0x01fd, B:145:0x0206, B:146:0x020a, B:147:0x020d, B:151:0x021a, B:152:0x021f, B:154:0x0225, B:156:0x022b, B:159:0x0236, B:161:0x023e, B:168:0x0255, B:169:0x0257, B:170:0x0267, B:172:0x026b, B:174:0x026f, B:201:0x02ce, B:178:0x027b, B:180:0x0284, B:182:0x028a, B:184:0x0293, B:186:0x029a, B:188:0x029e, B:189:0x02a3, B:191:0x02a9, B:192:0x02b0, B:194:0x02b8, B:195:0x02bd, B:197:0x02c3, B:198:0x02c6, B:202:0x02d9, B:206:0x02e9, B:207:0x02f9, B:209:0x02fd, B:211:0x0301, B:238:0x0360, B:215:0x030d, B:217:0x0316, B:219:0x031c, B:221:0x0325, B:223:0x032c, B:225:0x0330, B:226:0x0335, B:228:0x033b, B:229:0x0342, B:231:0x034a, B:232:0x034f, B:234:0x0355, B:235:0x0358, B:240:0x036d, B:242:0x0374, B:247:0x0387, B:248:0x0389, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d8, B:65:0x00dc, B:35:0x007c, B:37:0x0083, B:39:0x0087, B:41:0x0091, B:43:0x0098, B:45:0x009c, B:47:0x00a2, B:49:0x00ab, B:50:0x00af, B:51:0x00b2, B:54:0x00ba, B:55:0x00bf, B:56:0x00c4, B:58:0x00ca, B:60:0x00d0, B:66:0x00e2, B:68:0x00f2, B:69:0x00f5, B:71:0x0103, B:74:0x0114, B:78:0x011f, B:109:0x0180, B:111:0x0184, B:81:0x0124, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:253:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0124 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018c, B:116:0x019a, B:117:0x019d, B:119:0x01ac, B:122:0x01bd, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:150:0x0215, B:131:0x01d7, B:133:0x01de, B:135:0x01e2, B:137:0x01ec, B:139:0x01f3, B:141:0x01f7, B:143:0x01fd, B:145:0x0206, B:146:0x020a, B:147:0x020d, B:151:0x021a, B:152:0x021f, B:154:0x0225, B:156:0x022b, B:159:0x0236, B:161:0x023e, B:168:0x0255, B:169:0x0257, B:170:0x0267, B:172:0x026b, B:174:0x026f, B:201:0x02ce, B:178:0x027b, B:180:0x0284, B:182:0x028a, B:184:0x0293, B:186:0x029a, B:188:0x029e, B:189:0x02a3, B:191:0x02a9, B:192:0x02b0, B:194:0x02b8, B:195:0x02bd, B:197:0x02c3, B:198:0x02c6, B:202:0x02d9, B:206:0x02e9, B:207:0x02f9, B:209:0x02fd, B:211:0x0301, B:238:0x0360, B:215:0x030d, B:217:0x0316, B:219:0x031c, B:221:0x0325, B:223:0x032c, B:225:0x0330, B:226:0x0335, B:228:0x033b, B:229:0x0342, B:231:0x034a, B:232:0x034f, B:234:0x0355, B:235:0x0358, B:240:0x036d, B:242:0x0374, B:247:0x0387, B:248:0x0389, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d8, B:65:0x00dc, B:35:0x007c, B:37:0x0083, B:39:0x0087, B:41:0x0091, B:43:0x0098, B:45:0x009c, B:47:0x00a2, B:49:0x00ab, B:50:0x00af, B:51:0x00b2, B:54:0x00ba, B:55:0x00bf, B:56:0x00c4, B:58:0x00ca, B:60:0x00d0, B:66:0x00e2, B:68:0x00f2, B:69:0x00f5, B:71:0x0103, B:74:0x0114, B:78:0x011f, B:109:0x0180, B:111:0x0184, B:81:0x0124, B:83:0x012b, B:85:0x012f, B:87:0x0139, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:253:0x0009 }] */
    @Override // p1.k
    public boolean f(KeyEvent keyEvent, l9.a aVar) {
        q qVar;
        int iA;
        k1.n.c cVarF1;
        n0 n0VarP;
        Object obj;
        b2.e eVar;
        k1.n.c cVarB;
        f1 f1VarS0;
        z0.c cVar;
        k1.n.c cVarI;
        Object obj2;
        f1 f1VarS1;
        f1 f1VarS2;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.f2329d.b()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            if (!B(keyEvent)) {
                Trace.endSection();
                return false;
            }
            q qVarW = w();
            cVarB = qVarW == null ? null : y(qVarW);
            if (cVarB == null) {
                if (qVarW != null) {
                    int iA2 = __NativeAlias_j1_bf2635.a(ConstantsKt.DEFAULT_BUFFER_SIZE);
                    if (!qVarW.B().I1()) {
                        g2.a.b("visitAncestors called on an unattached node");
                    }
                    k1.n.c cVarB2 = qVarW.B();
                    n0 n0VarP2 = j2.l.p(qVarW);
                    loop10: while (true) {
                        if (n0VarP2 == null) {
                            obj2 = null;
                            break;
                        }
                        if ((n0VarP2.s0().k().y1() & iA2) != 0) {
                            while (cVarB2 != null) {
                                if ((cVarB2.D1() & iA2) != 0) {
                                    z0.c cVar2 = null;
                                    k1.n.c cVarI2 = cVarB2;
                                    while (cVarI2 != null) {
                                        if (cVarI2 instanceof b2.e) {
                                            obj2 = cVarI2;
                                            break loop10;
                                        }
                                        if ((cVarI2.D1() & iA2) != 0 && (cVarI2 instanceof j2.n)) {
                                            k1.n.c cVarF2 = ((j2.n) cVarI2).f2();
                                            int i10 = 0;
                                            while (cVarF2 != null) {
                                                if ((cVarF2.D1() & iA2) != 0) {
                                                    i10++;
                                                    if (i10 == 1) {
                                                        cVarI2 = cVarI2;
                                                        cVar2 = cVar2;
                                                        cVar2 = cVar2;
                                                        y8.n0 n0Var = y8.n0.f23721a;
                                                        cVarI2 = cVarF2;
                                                    } else {
                                                        if (cVar2 == null) {
                                                            cVar2 = new z0.c(new k1.n.c[16], 0);
                                                        }
                                                        if (cVarI2 != null) {
                                                            cVar2.b(cVarI2);
                                                            cVarI2 = null;
                                                        }
                                                        cVar2.b(cVarF2);
                                                    }
                                                } else {
                                                    cVarI2 = cVarI2;
                                                    cVar2 = cVar2;
                                                }
                                                cVarF2 = cVarF2.z1();
                                                cVarI2 = cVarI2;
                                                cVar2 = cVar2;
                                            }
                                            if (i10 == 1) {
                                                cVarI2 = cVarI2;
                                                cVar2 = cVar2;
                                            } else {
                                                cVarI2 = cVarI2;
                                                cVar2 = cVar2;
                                            }
                                        }
                                        cVarI2 = j2.l.i(cVar2);
                                    }
                                }
                                cVarB2 = cVarB2.F1();
                            }
                        }
                        n0VarP2 = n0VarP2.z0();
                        cVarB2 = (n0VarP2 == null || (f1VarS1 = n0VarP2.s0()) == null) ? null : f1VarS1.o();
                    }
                    b2.e eVar2 = (b2.e) obj2;
                    if (eVar2 != null) {
                        cVarB = eVar2.B();
                    }
                }
                if (cVarB == null) {
                    qVar = this.f2328c;
                    iA = __NativeAlias_j1_bf2635.a(ConstantsKt.DEFAULT_BUFFER_SIZE);
                    if (!qVar.B().I1()) {
                        g2.a.b("visitAncestors called on an unattached node");
                    }
                    cVarF1 = qVar.B().F1();
                    n0VarP = j2.l.p(qVar);
                    loop14: while (true) {
                        if (n0VarP == null) {
                            obj = null;
                            break;
                        }
                        if ((n0VarP.s0().k().y1() & iA) != 0) {
                            while (cVarF1 != null) {
                                if ((cVarF1.D1() & iA) != 0) {
                                    cVar = null;
                                    cVarI = cVarF1;
                                    while (cVarI != null) {
                                        if (cVarI instanceof b2.e) {
                                            obj = cVarI;
                                            break loop14;
                                        }
                                        if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                            k1.n.c cVarF3 = ((j2.n) cVarI).f2();
                                            int i11 = 0;
                                            while (cVarF3 != null) {
                                                if ((cVarF3.D1() & iA) != 0) {
                                                    i11++;
                                                    if (i11 == 1) {
                                                        cVarI = cVarI;
                                                        cVar = cVar;
                                                        cVar = cVar;
                                                        y8.n0 n0Var2 = y8.n0.f23721a;
                                                        cVarI = cVarF3;
                                                    } else {
                                                        if (cVar == null) {
                                                            cVar = new z0.c(new k1.n.c[16], 0);
                                                        }
                                                        if (cVarI != null) {
                                                            cVar.b(cVarI);
                                                            cVarI = null;
                                                        }
                                                        cVar.b(cVarF3);
                                                    }
                                                } else {
                                                    cVarI = cVarI;
                                                    cVar = cVar;
                                                }
                                                cVarF3 = cVarF3.z1();
                                                cVarI = cVarI;
                                                cVar = cVar;
                                            }
                                            if (i11 == 1) {
                                                cVarI = cVarI;
                                                cVar = cVar;
                                            } else {
                                                cVarI = cVarI;
                                                cVar = cVar;
                                            }
                                        }
                                        cVarI = j2.l.i(cVar);
                                    }
                                }
                                cVarF1 = cVarF1.F1();
                            }
                        }
                        n0VarP = n0VarP.z0();
                        cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
                    }
                    eVar = (b2.e) obj;
                    if (eVar != null) {
                        cVarB = eVar.B();
                    } else {
                        cVarB = null;
                    }
                }
            }
            if (cVarB != null) {
                int iA3 = __NativeAlias_j1_bf2635.a(ConstantsKt.DEFAULT_BUFFER_SIZE);
                if (!cVarB.B().I1()) {
                    g2.a.b("visitAncestors called on an unattached node");
                }
                k1.n.c cVarF4 = cVarB.B().F1();
                n0 n0VarP3 = j2.l.p(cVarB);
                ArrayList arrayList = null;
                while (n0VarP3 != null) {
                    if ((n0VarP3.s0().k().y1() & iA3) != 0) {
                        while (cVarF4 != null) {
                            if ((cVarF4.D1() & iA3) != 0) {
                                k1.n.c cVarI3 = cVarF4;
                                z0.c cVar3 = null;
                                while (cVarI3 != null) {
                                    if (cVarI3 instanceof b2.e) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(cVarI3);
                                    } else if ((cVarI3.D1() & iA3) != 0 && (cVarI3 instanceof j2.n)) {
                                        int i12 = 0;
                                        for (k1.n.c cVarF5 = ((j2.n) cVarI3).f2(); cVarF5 != null; cVarF5 = cVarF5.z1()) {
                                            if ((cVarF5.D1() & iA3) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    y8.n0 n0Var3 = y8.n0.f23721a;
                                                    cVarI3 = cVarF5;
                                                } else {
                                                    if (cVar3 == null) {
                                                        cVar3 = new z0.c(new k1.n.c[16], 0);
                                                    }
                                                    if (cVarI3 != null) {
                                                        cVar3.b(cVarI3);
                                                        cVarI3 = null;
                                                    }
                                                    cVar3.b(cVarF5);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    cVarI3 = j2.l.i(cVar3);
                                }
                            }
                            cVarF4 = cVarF4.F1();
                        }
                    }
                    n0VarP3 = n0VarP3.z0();
                    cVarF4 = (n0VarP3 == null || (f1VarS2 = n0VarP3.s0()) == null) ? null : f1VarS2.o();
                }
                if (arrayList != null) {
                    int size = arrayList.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i13 = size - 1;
                            if (((b2.e) arrayList.get(size)).N(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                            if (i13 < 0) {
                                break;
                            }
                            size = i13;
                        }
                    }
                    y8.n0 n0Var4 = y8.n0.f23721a;
                }
                k1.n.c cVarB3 = cVarB.B();
                o0 o0Var = new o0();
                o0 o0Var2 = new o0();
                o0Var2.f14422p = cVarB3;
                while (true) {
                    Object obj3 = o0Var2.f14422p;
                    if (obj3 != null) {
                        if (obj3 instanceof b2.e) {
                            if (((b2.e) obj3).N(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                        } else if ((((k1.n.c) obj3).D1() & iA3) != 0) {
                            Object obj4 = o0Var2.f14422p;
                            if (obj4 instanceof j2.n) {
                                int i14 = 0;
                                for (k1.n.c cVarF6 = ((j2.n) obj4).f2(); cVarF6 != null; cVarF6 = cVarF6.z1()) {
                                    if ((cVarF6.D1() & iA3) != 0) {
                                        i14++;
                                        if (i14 == 1) {
                                            o0Var2.f14422p = cVarF6;
                                            y8.n0 n0Var5 = y8.n0.f23721a;
                                        } else {
                                            z0.c cVar4 = (z0.c) o0Var.f14422p;
                                            if (cVar4 == null) {
                                                cVar4 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            o0Var.f14422p = cVar4;
                                            k1.n.c cVar5 = (k1.n.c) o0Var2.f14422p;
                                            if (cVar5 != null) {
                                                cVar4.b(cVar5);
                                                o0Var2.f14422p = null;
                                            }
                                            z0.c cVar6 = (z0.c) o0Var.f14422p;
                                            if (cVar6 != null) {
                                                cVar6.b(cVarF6);
                                            }
                                        }
                                    }
                                }
                                if (i14 == 1) {
                                }
                            }
                        }
                        o0Var2.f14422p = j2.l.i((z0.c) o0Var.f14422p);
                    } else {
                        if (((Boolean) aVar.b()).booleanValue()) {
                            Trace.endSection();
                            return true;
                        }
                        k1.n.c cVarB4 = cVarB.B();
                        o0 o0Var3 = new o0();
                        o0 o0Var4 = new o0();
                        o0Var4.f14422p = cVarB4;
                        while (true) {
                            Object obj5 = o0Var4.f14422p;
                            if (obj5 == null) {
                                if (arrayList != null) {
                                    int size2 = arrayList.size();
                                    for (int i15 = 0; i15 < size2; i15++) {
                                        if (((b2.e) arrayList.get(i15)).m0(keyEvent)) {
                                            Trace.endSection();
                                            return true;
                                        }
                                    }
                                    y8.n0 n0Var6 = y8.n0.f23721a;
                                }
                                y8.n0 n0Var7 = y8.n0.f23721a;
                                break;
                            }
                            if (obj5 instanceof b2.e) {
                                if (((b2.e) obj5).m0(keyEvent)) {
                                    Trace.endSection();
                                    return true;
                                }
                            } else if ((((k1.n.c) obj5).D1() & iA3) != 0) {
                                Object obj6 = o0Var4.f14422p;
                                if (obj6 instanceof j2.n) {
                                    int i16 = 0;
                                    for (k1.n.c cVarF7 = ((j2.n) obj6).f2(); cVarF7 != null; cVarF7 = cVarF7.z1()) {
                                        if ((cVarF7.D1() & iA3) != 0) {
                                            i16++;
                                            if (i16 == 1) {
                                                o0Var4.f14422p = cVarF7;
                                                y8.n0 n0Var8 = y8.n0.f23721a;
                                            } else {
                                                z0.c cVar7 = (z0.c) o0Var3.f14422p;
                                                if (cVar7 == null) {
                                                    cVar7 = new z0.c(new k1.n.c[16], 0);
                                                }
                                                o0Var3.f14422p = cVar7;
                                                k1.n.c cVar8 = (k1.n.c) o0Var4.f14422p;
                                                if (cVar8 != null) {
                                                    cVar7.b(cVar8);
                                                    o0Var4.f14422p = null;
                                                }
                                                z0.c cVar9 = (z0.c) o0Var3.f14422p;
                                                if (cVar9 != null) {
                                                    cVar9.b(cVarF7);
                                                }
                                            }
                                        }
                                    }
                                    if (i16 == 1) {
                                    }
                                }
                            }
                            o0Var4.f14422p = j2.l.i((z0.c) o0Var3.f14422p);
                        }
                    }
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r4v10, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v5, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v9, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // p1.k
    public boolean g(f2.b bVar, l9.a aVar) {
        f2.a aVar2;
        int size;
        f1 f1VarS0;
        k1.n.c I;
        f1 f1VarS1;
        if (this.f2329d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        q qVarW = w();
        if (qVarW != null) {
            int iA = __NativeAlias_j1_bf2635.a(Spliterator.SUBSIZED);
            if (!qVarW.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarB = qVarW.B();
            n0 n0VarP = j2.l.p(qVarW);
            loop0: while (true) {
                if (n0VarP == null) {
                    I = null;
                    break;
                }
                if ((n0VarP.s0().k().y1() & iA) != 0) {
                    while (cVarB != null) {
                        if ((cVarB.D1() & iA) != 0) {
                            z0.c cVar = null;
                            I = cVarB;
                            while (I != null) {
                                if (I instanceof f2.a) {
                                    break loop0;
                                }
                                if ((I.D1() & iA) != 0 && (I instanceof j2.n)) {
                                    k1.n.c cVarF2 = ((j2.n) I).f2();
                                    int i10 = 0;
                                    while (cVarF2 != null) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                I = I;
                                                cVar = cVar;
                                                cVar = cVar;
                                                I = cVarF2;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (I != null) {
                                                    cVar.b(I);
                                                    I = null;
                                                }
                                                cVar.b(cVarF2);
                                            }
                                        } else {
                                            I = I;
                                            cVar = cVar;
                                        }
                                        cVarF2 = cVarF2.z1();
                                        I = I;
                                        cVar = cVar;
                                    }
                                    if (i10 == 1) {
                                        I = I;
                                        cVar = cVar;
                                    } else {
                                        I = I;
                                        cVar = cVar;
                                    }
                                }
                                I = j2.l.i(cVar);
                            }
                        }
                        cVarB = cVarB.F1();
                    }
                }
                n0VarP = n0VarP.z0();
                cVarB = (n0VarP == null || (f1VarS1 = n0VarP.s0()) == null) ? null : f1VarS1.o();
            }
            aVar2 = (f2.a) I;
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            int iA2 = __NativeAlias_j1_bf2635.a(Spliterator.SUBSIZED);
            if (!aVar2.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarF1 = aVar2.B().F1();
            n0 n0VarP2 = j2.l.p(aVar2);
            ArrayList arrayList = null;
            while (n0VarP2 != null) {
                if ((n0VarP2.s0().k().y1() & iA2) != 0) {
                    while (cVarF1 != null) {
                        if ((cVarF1.D1() & iA2) != 0) {
                            k1.n.c cVarI = cVarF1;
                            z0.c cVar2 = null;
                            while (cVarI != null) {
                                if (cVarI instanceof f2.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarI);
                                } else if ((cVarI.D1() & iA2) != 0 && (cVarI instanceof j2.n)) {
                                    int i11 = 0;
                                    for (k1.n.c cVarF3 = ((j2.n) cVarI).f2(); cVarF3 != null; cVarF3 = cVarF3.z1()) {
                                        if ((cVarF3.D1() & iA2) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarI = cVarF3;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar2.b(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar2.b(cVarF3);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarI = j2.l.i(cVar2);
                            }
                        }
                        cVarF1 = cVarF1.F1();
                    }
                }
                n0VarP2 = n0VarP2.z0();
                cVarF1 = (n0VarP2 == null || (f1VarS0 = n0VarP2.s0()) == null) ? null : f1VarS0.o();
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    if (((f2.a) arrayList.get(size)).d1(bVar)) {
                        return true;
                    }
                    if (i12 < 0) {
                        break;
                    }
                    size = i12;
                }
            }
            k1.n.c B = aVar2.B();
            z0.c cVar3 = null;
            while (B != null) {
                if (B instanceof f2.a) {
                    if (((f2.a) B).d1(bVar)) {
                        return true;
                    }
                } else if ((B.D1() & iA2) != 0 && (B instanceof j2.n)) {
                    k1.n.c cVarF4 = ((j2.n) B).f2();
                    int i13 = 0;
                    while (cVarF4 != null) {
                        if ((cVarF4.D1() & iA2) != 0) {
                            i13++;
                            if (i13 == 1) {
                                B = B;
                                cVar3 = cVar3;
                                cVar3 = cVar3;
                                B = cVarF4;
                            } else {
                                if (cVar3 == null) {
                                    cVar3 = new z0.c(new k1.n.c[16], 0);
                                }
                                if (B != null) {
                                    cVar3.b(B);
                                    B = null;
                                }
                                cVar3.b(cVarF4);
                            }
                        } else {
                            B = B;
                            cVar3 = cVar3;
                        }
                        cVarF4 = cVarF4.z1();
                        B = B;
                        cVar3 = cVar3;
                    }
                    if (i13 == 1) {
                        B = B;
                        cVar3 = cVar3;
                    } else {
                        B = B;
                        cVar3 = cVar3;
                    }
                }
                B = j2.l.i(cVar3);
            }
            if (((Boolean) aVar.b()).booleanValue()) {
                return true;
            }
            k1.n.c B2 = aVar2.B();
            z0.c cVar4 = null;
            while (B2 != null) {
                if (B2 instanceof f2.a) {
                    if (((f2.a) B2).n1(bVar)) {
                        return true;
                    }
                } else if ((B2.D1() & iA2) != 0 && (B2 instanceof j2.n)) {
                    k1.n.c cVarF5 = ((j2.n) B2).f2();
                    int i14 = 0;
                    while (cVarF5 != null) {
                        if ((cVarF5.D1() & iA2) != 0) {
                            i14++;
                            if (i14 == 1) {
                                B2 = B2;
                                cVar4 = cVar4;
                                cVar4 = cVar4;
                                B2 = cVarF5;
                            } else {
                                if (cVar4 == null) {
                                    cVar4 = new z0.c(new k1.n.c[16], 0);
                                }
                                if (B2 != null) {
                                    cVar4.b(B2);
                                    B2 = null;
                                }
                                cVar4.b(cVarF5);
                            }
                        } else {
                            B2 = B2;
                            cVar4 = cVar4;
                        }
                        cVarF5 = cVarF5.z1();
                        B2 = B2;
                        cVar4 = cVar4;
                    }
                    if (i14 == 1) {
                        B2 = B2;
                        cVar4 = cVar4;
                    } else {
                        B2 = B2;
                        cVar4 = cVar4;
                    }
                }
                B2 = j2.l.i(cVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    if (((f2.a) arrayList.get(i15)).n1(bVar)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p1.k
    public void h(p1.d dVar) {
        this.f2329d.g(dVar);
    }

    @Override // p1.k
    public boolean i() {
        return this.f2334i;
    }

    @Override // p1.k
    public boolean j(boolean z10, boolean z11, boolean z12, int i10) {
        boolean zV;
        if (z10) {
            zV = v(z10, z11);
        } else {
            int i11 = a.f2335a[r.e(this.f2328c, i10).ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                zV = false;
            } else {
                if (i11 != 4) {
                    throw new y8.t();
                }
                zV = v(z10, z11);
            }
        }
        if (zV && z12) {
            c();
        }
        return zV;
    }

    @Override // p1.k
    public Boolean k(int i10, q1.g gVar, l9.l lVar) {
        q qVarW = w();
        if (qVarW != null) {
            k kVarA = __NativeAlias_s_1c71e6.a(qVarW, i10, this.f2327b.getLayoutDirectionEnum());
            k.a aVar = k.f2371b;
            if (m9.t.a(kVarA, aVar.a())) {
                return null;
            }
            if (m9.t.a(kVarA, aVar.c())) {
                q qVarW2 = w();
                if (qVarW2 != null) {
                    return (Boolean) lVar.m(qVarW2);
                }
                return null;
            }
            if (!m9.t.a(kVarA, aVar.b())) {
                return Boolean.valueOf(kVarA.d(lVar));
            }
        } else {
            qVarW = null;
        }
        return __NativeAlias_s_1c71e6.e(this.f2328c, i10, this.f2327b.getLayoutDirectionEnum(), gVar, new b(qVarW, this, lVar));
    }

    @Override // p1.k
    public p1.o l() {
        return this.f2328c.g0();
    }

    @Override // p1.k
    public boolean m(a2.c cVar, l9.a aVar) {
        f1 f1VarS0;
        if (this.f2329d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated.");
            return false;
        }
        q qVarW = w();
        if (qVarW != null) {
            int iA = __NativeAlias_j1_bf2635.a(2097152);
            if (!qVarW.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarB = qVarW.B();
            n0 n0VarP = j2.l.p(qVarW);
            while (n0VarP != null) {
                if ((n0VarP.s0().k().y1() & iA) != 0) {
                    while (cVarB != null) {
                        if ((cVarB.D1() & iA) != 0) {
                            k1.n.c cVarI = cVarB;
                            z0.c cVar2 = null;
                            while (cVarI != null) {
                                if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                    int i10 = 0;
                                    for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarI = cVarF2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar2.b(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar2.b(cVarF2);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarI = j2.l.i(cVar2);
                            }
                        }
                        cVarB = cVarB.F1();
                    }
                }
                n0VarP = n0VarP.z0();
                cVarB = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
            }
            g0.a(null);
        }
        return false;
    }

    @Override // p1.k
    public q1.g n() {
        q qVarW = w();
        if (qVarW != null) {
            return __NativeAlias_s_1c71e6.d(qVarW);
        }
        return null;
    }

    @Override // p1.k
    public void o(q qVar) {
        q qVar2 = this.f2333h;
        this.f2333h = qVar;
        if (qVar == null || qVar2 != qVar) {
            z(false);
        }
        if (k1.i.f13121c) {
            l0 l0VarT = t();
            Object[] objArr = l0VarT.f15388a;
            int i10 = l0VarT.f15389b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((p1.g) objArr[i11]).b(qVar2, qVar);
            }
        }
    }

    @Override // p1.h
    public boolean p(int i10) {
        if (k1.i.f13122d && this.f2326a.d(i10)) {
            return true;
        }
        o0 o0Var = new o0();
        o0Var.f14422p = Boolean.FALSE;
        q qVarS = s();
        Boolean boolK = k(i10, this.f2326a.getEmbeddedViewFocusRect(), new c(o0Var, i10));
        if (m9.t.a(boolK, Boolean.TRUE) && qVarS != s()) {
            return true;
        }
        if (boolK != null && o0Var.f14422p != null) {
            if (boolK.booleanValue() && ((Boolean) o0Var.f14422p).booleanValue()) {
                return true;
            }
            if (g.a(i10)) {
                return j(false, true, false, i10) && A(i10, null);
            }
            if (!k1.i.f13122d && this.f2326a.d(i10)) {
                return true;
            }
        }
        return false;
    }

    @Override // p1.k
    public boolean q(KeyEvent keyEvent) {
        f1 f1VarS0;
        if (this.f2329d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        q qVarB = __NativeAlias_s_1c71e6.b(this.f2328c);
        if (qVarB != null) {
            int iA = __NativeAlias_j1_bf2635.a(131072);
            if (!qVarB.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarB = qVarB.B();
            n0 n0VarP = j2.l.p(qVarB);
            while (n0VarP != null) {
                if ((n0VarP.s0().k().y1() & iA) != 0) {
                    while (cVarB != null) {
                        if ((cVarB.D1() & iA) != 0) {
                            k1.n.c cVarI = cVarB;
                            z0.c cVar = null;
                            while (cVarI != null) {
                                if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                    int i10 = 0;
                                    for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarI = cVarF2;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar.b(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar.b(cVarF2);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarI = j2.l.i(cVar);
                            }
                        }
                        cVarB = cVarB.F1();
                    }
                }
                n0VarP = n0VarP.z0();
                cVarB = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
            }
            g0.a(null);
        }
        return false;
    }

    @Override // p1.k
    public void r() {
        r.b(this.f2328c, true, true);
    }

    @Override // p1.k
    public q s() {
        return this.f2333h;
    }

    @Override // p1.k
    public l0 t() {
        return this.f2332g;
    }

    @Override // p1.h
    public void u(boolean z10) {
        j(z10, true, true, androidx.compose.ui.focus.d.f2344b.c());
    }

    public final q x() {
        return this.f2328c;
    }

    public void z(boolean z10) {
        if (!((z10 && s() == null) ? false : true)) {
            g2.a.a("Cannot capture focus when the active focus target node is unset");
        }
        this.f2334i = z10;
    }
}
