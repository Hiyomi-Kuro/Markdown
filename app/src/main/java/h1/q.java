package h1;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Iterable, n9.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f11436t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final q f11437u = new q(0, 0, 0, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f11438p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f11439q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f11440r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long[] f11441s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final q a() {
            return q.f11437u;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f11442r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11443s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f11444t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f11445u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f11446v;

        final q owner;

        b(q owner, c9.e eVar) {
            super(2, eVar);
            this.owner = owner;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object u(kc.j jVar, c9.e eVar) {
            return ((b) a(jVar, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((kc.j) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.owner, eVar);
            bVar.f11446v = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:19:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b5 -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d3 -> B:43:0x00f4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:42:0x00f3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: h1.q.b.z(java.lang.Object):java.lang.Object");
        }
    }

    private q(long j10, long j11, long j12, long[] jArr) {
        this.f11438p = j10;
        this.f11439q = j11;
        this.f11440r = j12;
        this.f11441s = jArr;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return kc.k.b(new b(this, null)).iterator();
    }

    public final q r(q qVar) {
        q qVarS;
        q qVar2 = f11437u;
        if (qVar == qVar2) {
            return this;
        }
        if (this == qVar2) {
            return qVar2;
        }
        long j10 = qVar.f11440r;
        long j11 = this.f11440r;
        if (j10 == j11) {
            long[] jArr = qVar.f11441s;
            long[] jArr2 = this.f11441s;
            if (jArr == jArr2) {
                return new q((~qVar.f11438p) & this.f11438p, (~qVar.f11439q) & this.f11439q, j11, jArr2);
            }
        }
        long[] jArr3 = qVar.f11441s;
        if (jArr3 != null) {
            qVarS = this;
            for (long j12 : jArr3) {
                qVarS = qVarS.s(j12);
            }
        } else {
            qVarS = this;
        }
        if (qVar.f11439q != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if ((qVar.f11439q & (1 << i10)) != 0) {
                    qVarS = qVarS.s(qVar.f11440r + ((long) i10));
                }
            }
        }
        if (qVar.f11438p != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((qVar.f11438p & (1 << i11)) != 0) {
                    qVarS = qVarS.s(qVar.f11440r + ((long) i11) + ((long) 64));
                }
            }
        }
        return qVarS;
    }

    public final q s(long j10) {
        long[] jArr;
        int iA;
        long j11 = j10 - this.f11440r;
        long j12 = 0;
        if (m9.t.h(j11, j12) >= 0 && m9.t.h(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.f11439q;
            if ((j14 & j13) != 0) {
                return new q(this.f11438p, j14 & (~j13), this.f11440r, this.f11441s);
            }
        } else if (m9.t.h(j11, 64) >= 0 && m9.t.h(j11, Uuid.SIZE_BITS) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.f11438p;
            if ((j16 & j15) != 0) {
                return new q(j16 & (~j15), this.f11439q, this.f11440r, this.f11441s);
            }
        } else if (m9.t.h(j11, j12) < 0 && (jArr = this.f11441s) != null && (iA = r.a(jArr, j10)) >= 0) {
            return new q(this.f11438p, this.f11439q, this.f11440r, r.e(jArr, iA));
        }
        return this;
    }

    public final boolean t(long j10) {
        long[] jArr;
        long j11 = j10 - this.f11440r;
        long j12 = 0;
        if (m9.t.h(j11, j12) >= 0 && m9.t.h(j11, 64) < 0) {
            return ((1 << ((int) j11)) & this.f11439q) != 0;
        }
        if (m9.t.h(j11, 64) < 0 || m9.t.h(j11, Uuid.SIZE_BITS) >= 0) {
            return m9.t.h(j11, j12) <= 0 && (jArr = this.f11441s) != null && r.a(jArr, j10) >= 0;
        }
        return ((1 << (((int) j11) - 64)) & this.f11438p) != 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(z8.u.w(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        sb2.append(c.d(arrayList, null, null, null, 0, null, null, 63, null));
        sb2.append(']');
        return sb2.toString();
    }

    public final long u(long j10) {
        long[] jArr = this.f11441s;
        if (jArr != null) {
            return jArr[0];
        }
        long j11 = this.f11439q;
        if (j11 != 0) {
            return this.f11440r + ((long) Long.numberOfTrailingZeros(j11));
        }
        long j12 = this.f11438p;
        return j12 != 0 ? this.f11440r + ((long) 64) + ((long) Long.numberOfTrailingZeros(j12)) : j10;
    }

    public final q v(q qVar) {
        q qVarW;
        q qVar2 = f11437u;
        if (qVar == qVar2) {
            return this;
        }
        if (this == qVar2) {
            return qVar;
        }
        long j10 = qVar.f11440r;
        long j11 = this.f11440r;
        if (j10 == j11) {
            long[] jArr = qVar.f11441s;
            long[] jArr2 = this.f11441s;
            if (jArr == jArr2) {
                return new q(qVar.f11438p | this.f11438p, qVar.f11439q | this.f11439q, j11, jArr2);
            }
        }
        int i10 = 0;
        if (this.f11441s == null) {
            long[] jArr3 = this.f11441s;
            if (jArr3 != null) {
                for (long j12 : jArr3) {
                    qVar = qVar.w(j12);
                }
            }
            if (this.f11439q != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if ((this.f11439q & (1 << i11)) != 0) {
                        qVar = qVar.w(this.f11440r + ((long) i11));
                    }
                }
            }
            if (this.f11438p != 0) {
                while (i10 < 64) {
                    if ((this.f11438p & (1 << i10)) != 0) {
                        qVar = qVar.w(this.f11440r + ((long) i10) + ((long) 64));
                    }
                    i10++;
                }
            }
            return qVar;
        }
        long[] jArr4 = qVar.f11441s;
        if (jArr4 != null) {
            qVarW = this;
            for (long j13 : jArr4) {
                qVarW = qVarW.w(j13);
            }
        } else {
            qVarW = this;
        }
        if (qVar.f11439q != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((qVar.f11439q & (1 << i12)) != 0) {
                    qVarW = qVarW.w(qVar.f11440r + ((long) i12));
                }
            }
        }
        if (qVar.f11438p != 0) {
            while (i10 < 64) {
                if ((qVar.f11438p & (1 << i10)) != 0) {
                    qVarW = qVarW.w(qVar.f11440r + ((long) i10) + ((long) 64));
                }
                i10++;
            }
        }
        return qVarW;
    }

    public final q w(long j10) {
        long j11;
        long j12;
        long[] jArrB;
        long j13 = j10 - this.f11440r;
        long j14 = 0;
        if (m9.t.h(j13, j14) < 0 || m9.t.h(j13, 64) >= 0) {
            long j15 = 64;
            if (m9.t.h(j13, j15) < 0 || m9.t.h(j13, Uuid.SIZE_BITS) >= 0) {
                long j16 = Uuid.SIZE_BITS;
                if (m9.t.h(j13, j16) < 0) {
                    long[] jArr = this.f11441s;
                    if (jArr == null) {
                        return new q(this.f11438p, this.f11439q, this.f11440r, new long[]{j10});
                    }
                    int iA = r.a(jArr, j10);
                    if (iA < 0) {
                        return new q(this.f11438p, this.f11439q, this.f11440r, r.d(jArr, -(iA + 1), j10));
                    }
                } else if (!t(j10)) {
                    long j17 = this.f11438p;
                    long j18 = this.f11439q;
                    long j19 = this.f11440r;
                    long j20 = 1;
                    long j21 = ((j10 + j20) / j15) * j15;
                    if (m9.t.h(j21, j14) < 0) {
                        j21 = (LongCompanionObject.MAX_VALUE - j16) + j20;
                    }
                    __NativeAlias_p_ac4ae9 pVar = null;
                    long j22 = j17;
                    while (true) {
                        if (m9.t.h(j19, j21) >= 0) {
                            j11 = j18;
                            j12 = j19;
                            break;
                        }
                        if (j18 != 0) {
                            if (pVar == null) {
                                pVar = new __NativeAlias_p_ac4ae9(this.f11441s);
                            }
                            int i10 = 0;
                            while (i10 < 64) {
                                long j23 = j18;
                                if ((j18 & (1 << i10)) != 0) {
                                    pVar.a(((long) i10) + j19);
                                }
                                i10++;
                                j18 = j23;
                            }
                        }
                        if (j22 == 0) {
                            j12 = j21;
                            j11 = 0;
                            break;
                        }
                        j19 += j15;
                        j18 = j22;
                        j22 = 0;
                    }
                    if (pVar == null || (jArrB = pVar.b()) == null) {
                        jArrB = this.f11441s;
                    }
                    return new q(j22, j11, j12, jArrB).w(j10);
                }
            } else {
                long j24 = 1 << (((int) j13) - 64);
                long j25 = this.f11438p;
                if ((j25 & j24) == 0) {
                    return new q(j25 | j24, this.f11439q, this.f11440r, this.f11441s);
                }
            }
        } else {
            long j26 = 1 << ((int) j13);
            long j27 = this.f11439q;
            if ((j27 & j26) == 0) {
                return new q(this.f11438p, j27 | j26, this.f11440r, this.f11441s);
            }
        }
        return this;
    }
}
