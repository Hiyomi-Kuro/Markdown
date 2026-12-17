package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f15380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15381b;

    public /* synthetic */ s(int i10, m9.k kVar) {
        this(i10);
    }

    public static /* synthetic */ String c(s sVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return sVar.b(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public final long a(int i10) {
        if (i10 < 0 || i10 >= this.f15381b) {
            q.d.c("Index must be between 0 and size");
        }
        return this.f15380a[i10];
    }

    public final String b(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4) {
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence2);
        long[] jArr = this.f15380a;
        int i11 = this.f15381b;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = jArr[i12];
            if (i12 == i10) {
                sb2.append(charSequence4);
                String string = sb2.toString();
                m9.t.d(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append(charSequence);
            }
            sb2.append(j10);
        }
        sb2.append(charSequence3);
        String string2 = sb2.toString();
        m9.t.d(string2, "toString(...)");
        return string2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            int i10 = sVar.f15381b;
            int i11 = this.f15381b;
            if (i10 == i11) {
                long[] jArr = this.f15380a;
                long[] jArr2 = sVar.f15380a;
                s9.f fVarP = s9.g.p(0, i11);
                int iH = fVarP.h();
                int iJ = fVarP.j();
                if (iH > iJ) {
                    return true;
                }
                while (jArr[iH] == jArr2[iH]) {
                    if (iH == iJ) {
                        return true;
                    }
                    iH++;
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        long[] jArr = this.f15380a;
        int i10 = this.f15381b;
        int iA = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iA += r.a(jArr[i11]) * 31;
        }
        return iA;
    }

    public String toString() {
        return c(this, null, "[", "]", 0, null, 25, null);
    }

    private s(int i10) {
        this.f15380a = i10 == 0 ? w.a() : new long[i10];
    }
}
