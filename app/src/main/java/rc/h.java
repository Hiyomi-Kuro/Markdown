package rc;

import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class h {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17450s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17451t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17452u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f17453v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f17454w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f17455x;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17454w = obj;
            this.f17455x |= IntCompanionObject.MIN_VALUE;
            return h.c(null, null, false, this);
        }
    }

    public static final Object b(e eVar, qc.s sVar, c9.e eVar2) {
        Object objC = c(eVar, sVar, true, eVar2);
        return objC == d9.b.f() ? objC : n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.c(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(e eVar, qc.s sVar, boolean z10, c9.e eVar2) {
        a aVar;
        qc.f it;
        qc.f fVar;
        e eVar3;
        Object objB;
        if (eVar2 instanceof a) {
            aVar = (a) eVar2;
            int i10 = aVar.f17455x;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f17455x = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar2);
            }
        } else {
            aVar = new a(eVar2);
        }
        Object obj = aVar.f17454w;
        Object objF = d9.b.f();
        int i11 = aVar.f17455x;
        try {
            if (i11 == 0) {
                y8.y.b(obj);
                f.k(eVar);
                it = sVar.iterator();
                aVar.f17450s = eVar;
                aVar.f17451t = sVar;
                aVar.f17452u = it;
                aVar.f17453v = z10;
                aVar.f17455x = 1;
                objB = it.b(aVar);
                if (objB == objF) {
                    eVar3 = eVar;
                    fVar = it;
                    obj = objB;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z10) {
                            qc.k.a(sVar, null);
                        }
                        return n0.f23721a;
                    }
                    Object next = fVar.next();
                    aVar.f17450s = eVar3;
                    aVar.f17451t = sVar;
                    aVar.f17452u = fVar;
                    aVar.f17453v = z10;
                    aVar.f17455x = 2;
                }
                return objF;
            }
            if (i11 == 1) {
                z10 = aVar.f17453v;
                fVar = (qc.f) aVar.f17452u;
                sVar = (qc.s) aVar.f17451t;
                eVar3 = (e) aVar.f17450s;
                y8.y.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        qc.k.a(sVar, null);
                    }
                    return n0.f23721a;
                }
                Object next2 = fVar.next();
                aVar.f17450s = eVar3;
                aVar.f17451t = sVar;
                aVar.f17452u = fVar;
                aVar.f17453v = z10;
                aVar.f17455x = 2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f17453v;
                fVar = (qc.f) aVar.f17452u;
                sVar = (qc.s) aVar.f17451t;
                eVar3 = (e) aVar.f17450s;
                y8.y.b(obj);
            }
            it = fVar;
            eVar = eVar3;
            aVar.f17450s = eVar;
            aVar.f17451t = sVar;
            aVar.f17452u = it;
            aVar.f17453v = z10;
            aVar.f17455x = 1;
            objB = it.b(aVar);
            if (objB == objF) {
                eVar3 = eVar;
                fVar = it;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        qc.k.a(sVar, null);
                    }
                    return n0.f23721a;
                }
                Object next3 = fVar.next();
                aVar.f17450s = eVar3;
                aVar.f17451t = sVar;
                aVar.f17452u = fVar;
                aVar.f17453v = z10;
                aVar.f17455x = 2;
            }
            return objF;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z10) {
                    qc.k.a(sVar, th);
                }
                throw th2;
            }
        }
    }
}
