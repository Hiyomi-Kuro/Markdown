package w;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;
import oc.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f20978s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f20979t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f20980u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f20981v;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f20980u = obj;
            this.f20981v |= IntCompanionObject.MIN_VALUE;
            return d0.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f20982r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f20983s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ c9.i f20984t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.p f20985u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c9.i iVar, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.f20984t = iVar;
            this.f20985u = pVar;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object C(d2.c cVar, c9.e eVar) {
            return ((b) a(cVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return C((d2.c) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f20984t, this.f20985u, eVar);
            bVar.f20983s = obj;
            return bVar;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(4:40|21|(2:24|25)|34) */
        /* JADX WARN: Code duplicated, block: B:24:0x0051  */
        /* JADX WARN: Code duplicated, block: B:32:0x0069  */
        /* JADX WARN: Code duplicated, block: B:35:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x0075  */
        /* JADX WARN: Code duplicated, block: B:40:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
        
            r1 = r9;
            r9 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
        
            if (w.d0.c(r1, null, r8, 1, null) == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [d2.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v3, types: [d2.c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8, types: [l9.p] */
        /* JADX WARN: Type inference failed for: r9v12 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005a -> B:12:0x0029). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0071 -> B:12:0x0029). Please report as a decompilation issue!!! */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f20982r;
            d2.c child;
            switch (state) {
                case 0:
                    y8.y.b(obj);
                    child = (d2.c) this.f20983s;
                    break;
                case 1:
                    child = (d2.c) this.f20983s;
                    try {
                        y8.y.b(obj);
                    } catch (CancellationException cancellationException) {
                        if (cleanupAfterCancellation(child, cancellationException, suspended)) {
                            return suspended;
                        }
                        break;
                    }
                    try {
                        this.f20983s = child;
                        this.f20982r = 2;
                        if (d0.c(child, null, this, 1, null) == suspended) {
                            return suspended;
                        }
                    } catch (CancellationException cancellationException) {
                        if (cleanupAfterCancellation(child, cancellationException, suspended)) {
                            return suspended;
                        }
                    }
                    break;
                case 2:
                    child = (d2.c) this.f20983s;
                    try {
                        y8.y.b(obj);
                    } catch (CancellationException cancellationException) {
                        if (cleanupAfterCancellation(child, cancellationException, suspended)) {
                            return suspended;
                        }
                    }
                    break;
                case 3:
                    child = (d2.c) this.f20983s;
                    y8.y.b(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (u1.n(this.f20984t)) {
                try {
                    this.f20983s = child;
                    this.f20982r = 1;
                    if (this.f20985u.u(child, this) == suspended) {
                        return suspended;
                    }
                } catch (CancellationException cancellationException) {
                    if (cleanupAfterCancellation(child, cancellationException, suspended)) {
                        return suspended;
                    }
                    continue;
                }

                try {
                    this.f20983s = child;
                    this.f20982r = 2;
                    if (d0.c(child, null, this, 1, null) == suspended) {
                        return suspended;
                    }
                } catch (CancellationException cancellationException) {
                    if (cleanupAfterCancellation(child, cancellationException, suspended)) {
                        return suspended;
                    }
                }
            }
            return y8.n0.f23721a;
        }

        private boolean cleanupAfterCancellation(d2.c child, CancellationException cancellationException, Object suspended) {
            if (!u1.n(this.f20984t)) {
                throw cancellationException;
            }
            this.f20983s = child;
            this.f20982r = 3;
            return d0.c(child, null, this, 1, null) == suspended;
        }
    }

    public static final boolean a(d2.c cVar) {
        List listC = cVar.V().c();
        int size = listC.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            if (((d2.d0) listC.get(i10)).i()) {
                z10 = true;
                break;
            }
        }
        return !z10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:20:0x005d->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0045 A[EDGE_INSN: B:28:0x0045->B:16:0x0045 BREAK  A[LOOP:0: B:20:0x005d->B:24:0x006c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:19:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(d2.c r7, d2.t r8, c9.e r9) {
        /*
            boolean r0 = r9 instanceof w.d0.a
            if (r0 == 0) goto L13
            r0 = r9
            w.d0$a r0 = (w.d0.a) r0
            int r1 = r0.f20981v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20981v = r1
            goto L18
        L13:
            w.d0$a r0 = new w.d0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f20980u
            java.lang.Object r1 = d9.b.f()
            int r2 = r0.f20981v
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.f20979t
            d2.t r7 = (d2.t) r7
            java.lang.Object r8 = r0.f20978s
            d2.c r8 = (d2.c) r8
            y8.y.b(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L52
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            y8.y.b(r9)
            boolean r9 = a(r7)
            if (r9 != 0) goto L6f
        L45:
            r0.f20978s = r7
            r0.f20979t = r8
            r0.f20981v = r3
            java.lang.Object r9 = r7.j1(r8, r0)
            if (r9 != r1) goto L52
            return r1
        L52:
            d2.r r9 = (d2.r) r9
            java.util.List r9 = r9.c()
            int r2 = r9.size()
            r4 = 0
        L5d:
            if (r4 >= r2) goto L6f
            java.lang.Object r5 = r9.get(r4)
            d2.d0 r5 = (d2.d0) r5
            boolean r5 = r5.i()
            if (r5 == 0) goto L6c
            goto L45
        L6c:
            int r4 = r4 + 1
            goto L5d
        L6f:
            y8.n0 r7 = y8.n0.f23721a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: w.d0.b(d2.c, d2.t, c9.e):java.lang.Object");
    }

    public static /* synthetic */ Object c(d2.c cVar, d2.t tVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            tVar = d2.t.Final;
        }
        return b(cVar, tVar, eVar);
    }

    public static final Object d(d2.k0 k0Var, l9.p pVar, c9.e eVar) {
        Object objD0 = k0Var.d0(new b(eVar.getContext(), pVar, null), eVar);
        return objD0 == d9.b.f() ? objD0 : y8.n0.f23721a;
    }
}
