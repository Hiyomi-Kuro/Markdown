package androidx.compose.foundation.relocation;

import kotlin.jvm.internal.IntCompanionObject;
import q1.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b implements b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.c f2221a = new z0.c(new e[16], 0);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f2222s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f2223t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f2224u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f2225v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f2226w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f2228y;

        final b owner;

        a(b owner, c9.e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f2226w = obj;
            this.f2228y |= IntCompanionObject.MIN_VALUE;
            return this.owner.a(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g c(g gVar) {
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:18:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0068 -> B:19:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // b0.a
    public java.lang.Object a(q1.g r8, c9.e r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.relocation.b.a
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.relocation.b$a r0 = (androidx.compose.foundation.relocation.b.a) r0
            int r1 = r0.f2228y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2228y = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.b$a r0 = new androidx.compose.foundation.relocation.b$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f2226w
            java.lang.Object r1 = d9.b.f()
            int r2 = r0.f2228y
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.f2225v
            int r2 = r0.f2224u
            java.lang.Object r4 = r0.f2223t
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object r5 = r0.f2222s
            q1.g r5 = (q1.g) r5
            y8.y.b(r9)
            r9 = r5
            goto L6b
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            y8.y.b(r9)
            z0.c r9 = r7.f2221a
            java.lang.Object[] r2 = r9.f24249p
            int r9 = r9.n()
            r4 = 0
            r4 = r9
            r9 = r8
            r8 = r4
            r4 = r2
            r2 = 0
        L4f:
            if (r2 >= r8) goto L6d
            r5 = r4[r2]
            androidx.compose.foundation.relocation.e r5 = (androidx.compose.foundation.relocation.e) r5
            androidx.compose.foundation.relocation.a r6 = new androidx.compose.foundation.relocation.a
            r6.<init>()
            r0.f2222s = r9
            r0.f2223t = r4
            r0.f2224u = r2
            r0.f2225v = r8
            r0.f2228y = r3
            java.lang.Object r5 = n2.b.a(r5, r6, r0)
            if (r5 != r1) goto L6b
            return r1
        L6b:
            int r2 = r2 + r3
            goto L4f
        L6d:
            y8.n0 r8 = y8.n0.f23721a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.b.a(q1.g, c9.e):java.lang.Object");
    }

    public final z0.c d() {
        return this.f2221a;
    }
}
