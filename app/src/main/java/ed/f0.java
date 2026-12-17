package ed;

import java.util.Arrays;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f9821a = e.f9818c.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9822b;

    private final void d(int i10, int i11, String str) {
        byte b10;
        int length = str.length();
        while (i10 < length) {
            int iF = f(i11, 2);
            char cCharAt = str.charAt(i10);
            if (cCharAt >= r0.a().length || (b10 = r0.a()[cCharAt]) == 0) {
                int i12 = iF + 1;
                this.f9821a[iF] = cCharAt;
                i11 = i12;
            } else if (b10 == 1) {
                String str2 = r0.b()[cCharAt];
                m9.t.b(str2);
                int iF2 = f(iF, str2.length());
                str2.getChars(0, str2.length(), this.f9821a, iF2);
                i11 = iF2 + str2.length();
                this.f9822b = i11;
            } else {
                char[] cArr = this.f9821a;
                cArr[iF] = '\\';
                cArr[iF + 1] = (char) b10;
                i11 = iF + 2;
                this.f9822b = i11;
            }
            i10++;
        }
        int iF3 = f(i11, 1);
        this.f9821a[iF3] = Typography.quote;
        this.f9822b = iF3 + 1;
    }

    private final void e(int i10) {
        f(this.f9822b, i10);
    }

    private final int f(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f9821a;
        if (cArr.length <= i12) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, s9.g.e(i12, i10 * 2));
            m9.t.d(cArrCopyOf, "copyOf(...)");
            this.f9821a = cArrCopyOf;
        }
        return i10;
    }

    @Override // ed.t
    public void a(char c10) {
        e(1);
        char[] cArr = this.f9821a;
        int i10 = this.f9822b;
        this.f9822b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // ed.t
    public void b(String str) {
        m9.t.e(str, "text");
        e(str.length() + 2);
        char[] cArr = this.f9821a;
        int i10 = this.f9822b;
        int i11 = i10 + 1;
        cArr[i10] = Typography.quote;
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            char c10 = cArr[i13];
            if (c10 < r0.a().length && r0.a()[c10] != 0) {
                d(i13 - i11, i13, str);
                return;
            }
        }
        cArr[i12] = Typography.quote;
        this.f9822b = i12 + 1;
    }

    @Override // ed.t
    public void c(String str) {
        m9.t.e(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        e(length);
        str.getChars(0, str.length(), this.f9821a, this.f9822b);
        this.f9822b += length;
    }

    public void g() {
        e.f9818c.c(this.f9821a);
    }

    public String toString() {
        return new String(this.f9821a, 0, this.f9822b);
    }

    @Override // ed.t
    public void writeLong(long j10) {
        c(String.valueOf(j10));
    }
}
