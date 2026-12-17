package lc;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f14207q = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Pattern f14208p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public n(Pattern pattern) {
        m9.t.e(pattern, "nativePattern");
        this.f14208p = pattern;
    }

    public static /* synthetic */ k b(n nVar, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return nVar.a(charSequence, i10);
    }

    public final k a(CharSequence charSequence, int i10) {
        m9.t.e(charSequence, "input");
        Matcher matcher = this.f14208p.matcher(charSequence);
        m9.t.d(matcher, "matcher(...)");
        return o.e(matcher, i10, charSequence);
    }

    public final k c(CharSequence charSequence) {
        m9.t.e(charSequence, "input");
        Matcher matcher = this.f14208p.matcher(charSequence);
        m9.t.d(matcher, "matcher(...)");
        return o.f(matcher, charSequence);
    }

    public final boolean d(CharSequence charSequence) {
        m9.t.e(charSequence, "input");
        return this.f14208p.matcher(charSequence).matches();
    }

    public final String e(CharSequence charSequence, String str) {
        m9.t.e(charSequence, "input");
        m9.t.e(str, "replacement");
        String strReplaceAll = this.f14208p.matcher(charSequence).replaceAll(str);
        m9.t.d(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String f(CharSequence charSequence, l9.l lVar) {
        m9.t.e(charSequence, "input");
        m9.t.e(lVar, "transform");
        int iIntValue = 0;
        k kVarB = b(this, charSequence, 0, 2, null);
        if (kVarB == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(charSequence, iIntValue, kVarB.c().u().intValue());
            sb2.append((CharSequence) lVar.m(kVarB));
            iIntValue = kVarB.c().t().intValue() + 1;
            kVarB = kVarB.next();
            if (iIntValue >= length) {
                break;
            }
        } while (kVarB != null);
        if (iIntValue < length) {
            sb2.append(charSequence, iIntValue, length);
        }
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public String toString() {
        String string = this.f14208p.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    private static Pattern checkedPattern(String str) {
        m9.t.e(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        m9.t.d(patternCompile, "compile(...)");
        return patternCompile;
    }

    public n(String str) {
        this(checkedPattern(str));
    }
}
