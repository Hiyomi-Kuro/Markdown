package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2886d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2887e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static h f2888f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BreakIterator f2889c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final h a(Locale locale) {
            if (h.f2888f == null) {
                h.f2888f = new h(locale, null);
            }
            h hVar = h.f2888f;
            m9.t.c(hVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
            return hVar;
        }

        private a() {
        }
    }

    public /* synthetic */ h(Locale locale, m9.k kVar) {
        this(locale);
    }

    private final boolean i(int i10) {
        if (i10 <= 0 || !j(i10 - 1)) {
            return false;
        }
        return i10 == d().length() || !j(i10);
    }

    private final boolean j(int i10) {
        if (i10 < 0 || i10 >= d().length()) {
            return false;
        }
        return Character.isLetterOrDigit(d().codePointAt(i10));
    }

    private final boolean k(int i10) {
        if (j(i10)) {
            return i10 == 0 || !j(i10 - 1);
        }
        return false;
    }

    private final void l(Locale locale) {
        this.f2889c = BreakIterator.getWordInstance(locale);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i10) {
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (!j(i10) && !k(i10)) {
            BreakIterator breakIterator = this.f2889c;
            if (breakIterator == null) {
                m9.t.r("impl");
                breakIterator = null;
            }
            i10 = breakIterator.following(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f2889c;
        if (breakIterator2 == null) {
            m9.t.r("impl");
            breakIterator2 = null;
        }
        int iFollowing = breakIterator2.following(i10);
        if (iFollowing == -1 || !i(iFollowing)) {
            return null;
        }
        return c(i10, iFollowing);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i10) {
        int length = d().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        while (i10 > 0 && !j(i10 - 1) && !i(i10)) {
            BreakIterator breakIterator = this.f2889c;
            if (breakIterator == null) {
                m9.t.r("impl");
                breakIterator = null;
            }
            i10 = breakIterator.preceding(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f2889c;
        if (breakIterator2 == null) {
            m9.t.r("impl");
            breakIterator2 = null;
        }
        int iPreceding = breakIterator2.preceding(i10);
        if (iPreceding == -1 || !k(iPreceding)) {
            return null;
        }
        return c(iPreceding, i10);
    }

    @Override // androidx.compose.ui.platform.b
    public void e(String str) {
        super.e(str);
        BreakIterator breakIterator = this.f2889c;
        if (breakIterator == null) {
            m9.t.r("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    private h(Locale locale) {
        l(locale);
    }
}
