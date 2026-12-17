package u2;

import u.__NativeAlias_w_51e698;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Layout f20166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f20167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f20168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f20169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private char[] f20170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20171f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f20172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f20174c;

        public a(int i10, int i11, boolean z10) {
            this.f20172a = i10;
            this.f20173b = i11;
            this.f20174c = z10;
        }

        public final int a() {
            return this.f20173b;
        }

        public final int b() {
            return this.f20172a;
        }

        public final boolean c() {
            return this.f20174c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20172a == aVar.f20172a && this.f20173b == aVar.f20173b && this.f20174c == aVar.f20174c;
        }

        public int hashCode() {
            return (((this.f20172a * 31) + this.f20173b) * 31) + __NativeAlias_w_51e698.a(this.f20174c);
        }

        public String toString() {
            return "BidiRun(start=" + this.f20172a + ", end=" + this.f20173b + ", isRtl=" + this.f20174c + ')';
        }
    }

    public o0(Layout layout) {
        this.f20166a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iD0 = lc.p.d0(this.f20166a.getText(), '\n', length, false, 4, null);
            length = iD0 < 0 ? this.f20166a.getText().length() : iD0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f20166a.getText().length());
        this.f20167b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(null);
        }
        this.f20168c = arrayList2;
        this.f20169d = new boolean[this.f20167b.size()];
        this.f20171f = this.f20167b.size();
    }

    private final float b(int i10, boolean z10) {
        int iH = s9.g.h(i10, this.f20166a.getLineEnd(this.f20166a.getLineForOffset(i10)));
        return z10 ? this.f20166a.getPrimaryHorizontal(iH) : this.f20166a.getSecondaryHorizontal(iH);
    }

    public static /* synthetic */ int g(o0 o0Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return o0Var.f(i10, z10);
    }

    private final int k(int i10, int i11) {
        while (i10 > i11 && i(this.f20166a.getText().charAt(i10 - 1))) {
            i10--;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    public final Bidi a(int i10) {
        Bidi bidi;
        if (this.f20169d[i10]) {
            return (Bidi) this.f20168c.get(i10);
        }
        int iIntValue = i10 == 0 ? 0 : ((Number) this.f20167b.get(i10 - 1)).intValue();
        int iIntValue2 = ((Number) this.f20167b.get(i10)).intValue();
        int i11 = iIntValue2 - iIntValue;
        char[] cArr = this.f20170e;
        if (cArr == null || cArr.length < i11) {
            cArr = new char[i11];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(this.f20166a.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i11)) {
            bidi = new Bidi(cArr2, 0, null, 0, i11, j(i10) ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        this.f20168c.set(i10, bidi);
        this.f20169d[i10] = true;
        if (bidi != null) {
            char[] cArr3 = this.f20170e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f20170e = cArr2;
        return bidi;
    }

    public final float c(int i10, boolean z10, boolean z11) {
        int iK = i10;
        if (!z11) {
            return b(i10, z10);
        }
        int iA = n0.a(this.f20166a, iK, z11);
        int lineStart = this.f20166a.getLineStart(iA);
        int lineEnd = this.f20166a.getLineEnd(iA);
        if (iK != lineStart && iK != lineEnd) {
            return b(i10, z10);
        }
        if (iK == 0 || iK == this.f20166a.getText().length()) {
            return b(i10, z10);
        }
        int iF = f(iK, z11);
        boolean zJ = j(iF);
        int iK2 = k(lineEnd, lineStart);
        int iH = h(iF);
        int i11 = lineStart - iH;
        int i12 = iK2 - iH;
        Bidi bidiA = a(iF);
        Bidi bidiCreateLineBidi = bidiA != null ? bidiA.createLineBidi(i11, i12) : null;
        boolean z12 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.f20166a.isRtlCharAt(lineStart);
            if (z10 || zJ == zIsRtlCharAt) {
                zJ = !zJ;
            }
            if (iK == lineStart) {
                z12 = zJ;
            } else if (!zJ) {
                z12 = true;
            }
            Layout layout = this.f20166a;
            return z12 ? layout.getLineLeft(iA) : layout.getLineRight(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i13 = 0; i13 < runCount; i13++) {
            aVarArr[i13] = new a(bidiCreateLineBidi.getRunStart(i13) + lineStart, bidiCreateLineBidi.getRunLimit(i13) + lineStart, bidiCreateLineBidi.getRunLevel(i13) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i14 = 0; i14 < runCount2; i14++) {
            bArr[i14] = (byte) bidiCreateLineBidi.getRunLevel(i14);
        }
        Bidi.reorderVisually(bArr, 0, aVarArr, 0, runCount);
        int i15 = -1;
        if (iK == lineStart) {
            for (int i16 = 0; i16 < runCount; i16++) {
                if (aVarArr[i16].b() == iK) {
                    i15 = i16;
                    break;
                }
            }
            a aVar = aVarArr[i15];
            if (z10 || zJ == aVar.c()) {
                zJ = !zJ;
            }
            if (i15 == 0 && zJ) {
                return this.f20166a.getLineLeft(iA);
            }
            if (i15 != z8.n.V(aVarArr) || zJ) {
                return zJ ? this.f20166a.getPrimaryHorizontal(aVarArr[i15 - 1].b()) : this.f20166a.getPrimaryHorizontal(aVarArr[i15 + 1].b());
            }
            return this.f20166a.getLineRight(iA);
        }
        if (iK > iK2) {
            iK = k(iK, lineStart);
        }
        for (int i17 = 0; i17 < runCount; i17++) {
            if (aVarArr[i17].a() == iK) {
                i15 = i17;
                break;
            }
        }
        a aVar2 = aVarArr[i15];
        if (!z10 && zJ != aVar2.c()) {
            zJ = !zJ;
        }
        if (i15 == 0 && zJ) {
            return this.f20166a.getLineLeft(iA);
        }
        if (i15 != z8.n.V(aVarArr) || zJ) {
            return zJ ? this.f20166a.getPrimaryHorizontal(aVarArr[i15 - 1].a()) : this.f20166a.getPrimaryHorizontal(aVarArr[i15 + 1].a());
        }
        return this.f20166a.getLineRight(iA);
    }

    public final a[] d(int i10) {
        Bidi bidiCreateLineBidi;
        int lineStart = this.f20166a.getLineStart(i10);
        int lineEnd = this.f20166a.getLineEnd(i10);
        int iG = g(this, lineStart, false, 2, null);
        int iH = h(iG);
        int i11 = lineStart - iH;
        int i12 = lineEnd - iH;
        Bidi bidiA = a(iG);
        if (bidiA == null || (bidiCreateLineBidi = bidiA.createLineBidi(i11, i12)) == null) {
            return new a[]{new a(lineStart, lineEnd, this.f20166a.isRtlCharAt(lineStart))};
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i13 = 0; i13 < runCount; i13++) {
            aVarArr[i13] = new a(bidiCreateLineBidi.getRunStart(i13) + lineStart, bidiCreateLineBidi.getRunLimit(i13) + lineStart, bidiCreateLineBidi.getRunLevel(i13) % 2 == 1);
        }
        return aVarArr;
    }

    public final int e(int i10) {
        return k(this.f20166a.getLineEnd(i10), this.f20166a.getLineStart(i10));
    }

    public final int f(int i10, boolean z10) {
        int iK = z8.u.k(this.f20167b, Integer.valueOf(i10), 0, 0, 6, null);
        int i11 = iK < 0 ? -(iK + 1) : iK + 1;
        if (z10 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == ((Number) this.f20167b.get(i12)).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    public final int h(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return ((Number) this.f20167b.get(i10 - 1)).intValue();
    }

    public final boolean i(char c10) {
        if (c10 == ' ' || c10 == '\n' || c10 == 5760) {
            return true;
        }
        return (m9.t.g(c10, ConstantsKt.DEFAULT_BUFFER_SIZE) >= 0 && m9.t.g(c10, 8202) <= 0 && c10 != 8199) || c10 == 8287 || c10 == 12288;
    }

    public final boolean j(int i10) {
        return this.f20166a.getParagraphDirection(this.f20166a.getLineForOffset(h(i10))) == -1;
    }
}
