package ed;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ed.a f9840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9843d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.k implements l9.q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f9844r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f9845s;

        final j0 t;

        a(j0 j0Var, c9.e eVar) {
            super(3, eVar);
            this.t = j0Var;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object C(y8.c cVar, y8.n0 n0Var, c9.e eVar) {
            a aVar = new a(this.t, eVar);
            aVar.f9845s = cVar;
            return aVar.z(y8.n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return C((y8.c) obj, (y8.n0) obj2, (c9.e) obj3);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f9844r;
            if (i10 == 0) {
                y8.y.b(obj);
                y8.c cVar = (y8.c) this.f9845s;
                byte bF = this.t.f9840a.F();
                if (bF == 1) {
                    return this.t.j(true);
                }
                if (bF == 0) {
                    return this.t.j(false);
                }
                if (bF != 6) {
                    if (bF == 8) {
                        return this.t.f();
                    }
                    ed.a.z(this.t.f9840a, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new y8.k();
                }
                j0 j0Var = this.t;
                this.f9844r = 1;
                obj = j0Var.i(cVar, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return (dd.h) obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f9847s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f9848t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f9849u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f9850v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f9851w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f9853y;

        final j0 x;

        b(j0 j0Var, c9.e eVar) {
            super(eVar);
            this.x = j0Var;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f9851w = obj;
            this.f9853y |= IntCompanionObject.MIN_VALUE;
            return this.x.i(null, this);
        }
    }

    public j0(dd.f fVar, ed.a aVar) {
        m9.t.e(fVar, "configuration");
        m9.t.e(aVar, "lexer");
        this.f9840a = aVar;
        this.f9841b = fVar.q();
        this.f9842c = fVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dd.h f() {
        byte bK = this.f9840a.k();
        if (this.f9840a.F() == 4) {
            ed.a.z(this.f9840a, "Unexpected leading comma", 0, null, 6, null);
            throw new y8.k();
        }
        ArrayList arrayList = new ArrayList();
        while (this.f9840a.f()) {
            arrayList.add(e());
            bK = this.f9840a.k();
            if (bK != 4) {
                ed.a aVar = this.f9840a;
                boolean z10 = bK == 9;
                int i10 = aVar.f9800a;
                if (!z10) {
                    ed.a.z(aVar, "Expected end of the array or comma", i10, null, 4, null);
                    throw new y8.k();
                }
            }
        }
        if (bK == 8) {
            this.f9840a.l((byte) 9);
        } else if (bK == 4) {
            if (!this.f9842c) {
                z.f(this.f9840a, "array");
                throw new y8.k();
            }
            this.f9840a.l((byte) 9);
        }
        return new dd.c(arrayList);
    }

    private final dd.h g() {
        return (dd.h) y8.b.b(new y8.a(new a(this, null)), y8.n0.f23721a);
    }

    private final dd.h h() {
        byte bL = this.f9840a.l((byte) 6);
        if (this.f9840a.F() == 4) {
            ed.a.z(this.f9840a, "Unexpected leading comma", 0, null, 6, null);
            throw new y8.k();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.f9840a.f()) {
            String strS = this.f9841b ? this.f9840a.s() : this.f9840a.q();
            this.f9840a.l((byte) 5);
            linkedHashMap.put(strS, e());
            bL = this.f9840a.k();
            if (bL != 4) {
                if (bL == 7) {
                    break;
                }
                ed.a.z(this.f9840a, "Expected end of the object or comma", 0, null, 6, null);
                throw new y8.k();
            }
        }
        if (bL == 6) {
            this.f9840a.l((byte) 7);
        } else if (bL == 4) {
            if (!this.f9842c) {
                z.g(this.f9840a, null, 1, null);
                throw new y8.k();
            }
            this.f9840a.l((byte) 7);
        }
        return new dd.a0(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0096 -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(y8.c r20, c9.e r21) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ed.j0.i(y8.c, c9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dd.c0 j(boolean z10) {
        String strS = (this.f9841b || !z10) ? this.f9840a.s() : this.f9840a.q();
        return (z10 || !m9.t.a(strS, "null")) ? new dd.t(strS, z10, null, 4, null) : dd.x.INSTANCE;
    }

    public final dd.h e() {
        byte bF = this.f9840a.F();
        if (bF == 1) {
            return j(true);
        }
        if (bF == 0) {
            return j(false);
        }
        if (bF == 6) {
            int i10 = this.f9843d + 1;
            this.f9843d = i10;
            dd.h hVarG = i10 == 200 ? g() : h();
            this.f9843d--;
            return hVarG;
        }
        if (bF == 8) {
            return f();
        }
        ed.a.z(this.f9840a, "Cannot read Json element because of unexpected " + ed.b.c(bF), 0, null, 6, null);
        throw new y8.k();
    }
}
