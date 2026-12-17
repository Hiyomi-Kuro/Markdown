package d4;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n f9189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f9190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f9191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a f9192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final a f9193h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f9196c;

    /* JADX INFO: renamed from: d4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0147a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f9197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n f9199c;

        public C0147a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z10) {
            return z10 ? a.f9193h : a.f9192g;
        }

        private void c(boolean z10) {
            this.f9197a = z10;
            this.f9199c = a.f9189d;
            this.f9198b = 2;
        }

        public a a() {
            return (this.f9198b == 2 && this.f9199c == a.f9189d) ? b(this.f9197a) : new a(this.f9197a, this.f9198b, this.f9199c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f9200f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f9201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f9202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f9205e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f9200f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z10) {
            this.f9201a = charSequence;
            this.f9202b = z10;
            this.f9203c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < 1792 ? f9200f[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char cCharAt;
            int i10 = this.f9204d;
            do {
                int i11 = this.f9204d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f9201a;
                int i12 = i11 - 1;
                this.f9204d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f9205e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f9204d = i10;
            this.f9205e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i10 = this.f9204d;
                if (i10 >= this.f9203c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f9201a;
                this.f9204d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f9205e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char cCharAt;
            int i10 = this.f9204d;
            while (true) {
                int i11 = this.f9204d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f9201a;
                int i12 = i11 - 1;
                this.f9204d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f9205e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f9204d;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f9201a;
                        int i14 = i13 - 1;
                        this.f9204d = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.f9205e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f9204d = i10;
            this.f9205e = Typography.greater;
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i10 = this.f9204d;
            while (true) {
                int i11 = this.f9204d;
                if (i11 >= this.f9203c) {
                    this.f9204d = i10;
                    this.f9205e = Typography.less;
                    return (byte) 13;
                }
                CharSequence charSequence = this.f9201a;
                this.f9204d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f9205e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f9204d;
                        if (i12 >= this.f9203c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f9201a;
                        this.f9204d = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.f9205e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f9201a.charAt(this.f9204d - 1);
            this.f9205e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f9201a, this.f9204d);
                this.f9204d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f9204d--;
            byte bC = c(this.f9205e);
            if (!this.f9202b) {
                return bC;
            }
            char c10 = this.f9205e;
            if (c10 == '>') {
                return h();
            }
            return c10 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f9201a.charAt(this.f9204d);
            this.f9205e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f9201a, this.f9204d);
                this.f9204d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f9204d++;
            byte bC = c(this.f9205e);
            if (!this.f9202b) {
                return bC;
            }
            char c10 = this.f9205e;
            if (c10 == '<') {
                return i();
            }
            return c10 == '&' ? g() : bC;
        }

        int d() {
            this.f9204d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f9204d < this.f9203c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f9204d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f9204d = this.f9203c;
            int i10 = 0;
            int i11 = 0;
            while (this.f9204d > 0) {
                byte bA = a();
                if (bA == 0) {
                    if (i10 == 0) {
                        return -1;
                    }
                    if (i11 == 0) {
                        i11 = i10;
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i10 == 0) {
                        return 1;
                    }
                    if (i11 == 0) {
                        i11 = i10;
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i11 == i10) {
                                return -1;
                            }
                            i10--;
                            break;
                        case 16:
                        case 17:
                            if (i11 == i10) {
                                return 1;
                            }
                            i10--;
                            break;
                        case 18:
                            i10++;
                            break;
                        default:
                            if (i11 == 0) {
                                i11 = i10;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    static {
        n nVar = o.f9217c;
        f9189d = nVar;
        f9190e = Character.toString((char) 8206);
        f9191f = Character.toString((char) 8207);
        f9192g = new a(false, 2, nVar);
        f9193h = new a(true, 2, nVar);
    }

    a(boolean z10, int i10, n nVar) {
        this.f9194a = z10;
        this.f9195b = i10;
        this.f9196c = nVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0147a().a();
    }

    static boolean e(Locale locale) {
        return p.a(locale) == 1;
    }

    private String f(CharSequence charSequence, n nVar) {
        boolean zIsRtl = nVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f9194a && (zIsRtl || b(charSequence) == 1)) {
            return f9190e;
        }
        if (this.f9194a) {
            return (!zIsRtl || b(charSequence) == -1) ? f9191f : "";
        }
        return "";
    }

    private String g(CharSequence charSequence, n nVar) {
        boolean zIsRtl = nVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.f9194a && (zIsRtl || a(charSequence) == 1)) {
            return f9190e;
        }
        if (this.f9194a) {
            return (!zIsRtl || a(charSequence) == -1) ? f9191f : "";
        }
        return "";
    }

    public boolean d() {
        return (this.f9195b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f9196c, true);
    }

    public CharSequence i(CharSequence charSequence, n nVar, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = nVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z10) {
            spannableStringBuilder.append((CharSequence) g(charSequence, zIsRtl ? o.f9216b : o.f9215a));
        }
        if (zIsRtl != this.f9194a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) f(charSequence, zIsRtl ? o.f9216b : o.f9215a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f9196c, true);
    }

    public String k(String str, n nVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return i(str, nVar, z10).toString();
    }
}
