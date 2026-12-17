package p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f15314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15315b;

    public /* synthetic */ k(int i10, m9.k kVar) {
        this(i10);
    }

    public static /* synthetic */ int b(k kVar, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: binarySearch");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = kVar.f15315b;
        }
        return kVar.a(i10, i11, i12);
    }

    public static /* synthetic */ String f(k kVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        return kVar.e(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public final int a(int i10, int i11, int i12) {
        if (i11 < 0 || i11 >= i12 || i12 > this.f15315b) {
            q.d.c("");
        }
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = this.f15314a[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    public final int c() {
        if (this.f15315b == 0) {
            q.d.d("IntList is empty.");
        }
        return this.f15314a[0];
    }

    public final int d(int i10) {
        if (i10 < 0 || i10 >= this.f15315b) {
            q.d.c("Index must be between 0 and size");
        }
        return this.f15314a[i10];
    }

    public final String e(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4) {
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence2);
        int[] iArr = this.f15314a;
        int i11 = this.f15315b;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i12 == i10) {
                sb2.append(charSequence4);
                String string = sb2.toString();
                m9.t.d(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append(charSequence);
            }
            sb2.append(i13);
        }
        sb2.append(charSequence3);
        String string2 = sb2.toString();
        m9.t.d(string2, "toString(...)");
        return string2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            int i10 = kVar.f15315b;
            int i11 = this.f15315b;
            if (i10 == i11) {
                int[] iArr = this.f15314a;
                int[] iArr2 = kVar.f15314a;
                s9.f fVarP = s9.g.p(0, i11);
                int iH = fVarP.h();
                int iJ = fVarP.j();
                if (iH > iJ) {
                    return true;
                }
                while (iArr[iH] == iArr2[iH]) {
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

    public final int g() {
        if (this.f15315b == 0) {
            q.d.d("IntList is empty.");
        }
        return this.f15314a[this.f15315b - 1];
    }

    public int hashCode() {
        int[] iArr = this.f15314a;
        int i10 = this.f15315b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12] * 31;
        }
        return i11;
    }

    public String toString() {
        return f(this, null, "[", "]", 0, null, 25, null);
    }

    private k(int i10) {
        this.f15314a = i10 == 0 ? p.a() : new int[i10];
    }
}
