package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f15255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f15256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15258d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {
        final a1 owner;

        a(a1 owner) {
            super(1);
            this.owner = owner;
        }

        @Override // l9.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence m(Object obj) {
            return obj == this.owner ? "(this)" : String.valueOf(obj);
        }
    }

    public /* synthetic */ a1(m9.k kVar) {
        this();
    }

    public static /* synthetic */ String g(a1 a1Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l9.l lVar2 = lVar;
        return a1Var.f(charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public final boolean a(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f15257c;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f15255a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (m9.t.a(this.f15256b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int b() {
        return this.f15257c;
    }

    public final int c() {
        return this.f15258d;
    }

    public final boolean d() {
        return this.f15258d == 0;
    }

    public final boolean e() {
        return this.f15258d != 0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[LOOP:0: B:14:0x0025->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[SYNTHETIC] */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        if (a1Var.c() != c()) {
            return false;
        }
        Object[] objArr = this.f15256b;
        long[] jArr = this.f15255a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && !a1Var.a(objArr[(i10 << 3) + i12])) {
                            return false;
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return true;
    }

    public final String f(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) {
        char c10;
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence2);
        renderEntries: {
            Object[] objArr = this.f15256b;
            long[] jArr = this.f15255a;
            int length = jArr.length - 2;
            if (length < 0) {
                sb2.append(charSequence3);
                break renderEntries;
            }
            int i11 = 0;
            int i12 = 0;
            loop0: while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((j10 & 255) < 128) {
                            c10 = '\b';
                            Object obj = objArr[(i11 << 3) + i14];
                            if (i12 == i10) {
                                sb2.append(charSequence4);
                                break loop0;
                            }
                            if (i12 != 0) {
                                sb2.append(charSequence);
                            }
                            if (lVar == null) {
                                sb2.append(obj);
                            } else {
                                sb2.append((CharSequence) lVar.m(obj));
                            }
                            i12++;
                        } else {
                            c10 = '\b';
                        }
                        j10 >>= c10;
                    }
                    if (i13 == 8) {
                    }
                    sb2.append(charSequence3);
                    break;
                }
                if (i11 == length) {
                    sb2.append(charSequence3);
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public int hashCode() {
        int iHashCode = (this.f15257c * 31) + this.f15258d;
        Object[] objArr = this.f15256b;
        long[] jArr = this.f15255a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (!m9.t.a(obj, this)) {
                                iHashCode += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return iHashCode;
                    }
                }
                if (i10 != length) {
                    i10++;
                }
            }
        }
        return iHashCode;
    }

    public String toString() {
        return g(this, null, "[", "]", 0, null, new a(this), 25, null);
    }

    private a1() {
        this.f15255a = z0.f15429a;
        this.f15256b = __nativeprobe.QArrayBridge.emptyObjectValues();
    }
}
