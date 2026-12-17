package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2758d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2759e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static c f2760f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BreakIterator f2761c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final c a(Locale locale) {
            if (c.f2760f == null) {
                c.f2760f = new c(locale, null);
            }
            c cVar = c.f2760f;
            m9.t.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
            return cVar;
        }

        private a() {
        }
    }

    public /* synthetic */ c(Locale locale, m9.k kVar) {
        this(locale);
    }

    private final void i(Locale locale) {
        this.f2761c = BreakIterator.getCharacterInstance(locale);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i10) {
        int length = d().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        do {
            BreakIterator breakIterator = this.f2761c;
            if (breakIterator == null) {
                m9.t.r("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f2761c;
                if (breakIterator2 == null) {
                    m9.t.r("impl");
                    breakIterator2 = null;
                }
                int iFollowing = breakIterator2.following(i10);
                if (iFollowing == -1) {
                    return null;
                }
                return c(i10, iFollowing);
            }
            BreakIterator breakIterator3 = this.f2761c;
            if (breakIterator3 == null) {
                m9.t.r("impl");
                breakIterator3 = null;
            }
            i10 = breakIterator3.following(i10);
        } while (i10 != -1);
        return null;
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
        do {
            BreakIterator breakIterator = this.f2761c;
            if (breakIterator == null) {
                m9.t.r("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f2761c;
                if (breakIterator2 == null) {
                    m9.t.r("impl");
                    breakIterator2 = null;
                }
                int iPreceding = breakIterator2.preceding(i10);
                if (iPreceding == -1) {
                    return null;
                }
                return c(iPreceding, i10);
            }
            BreakIterator breakIterator3 = this.f2761c;
            if (breakIterator3 == null) {
                m9.t.r("impl");
                breakIterator3 = null;
            }
            i10 = breakIterator3.preceding(i10);
        } while (i10 != -1);
        return null;
    }

    @Override // androidx.compose.ui.platform.b
    public void e(String str) {
        super.e(str);
        BreakIterator breakIterator = this.f2761c;
        if (breakIterator == null) {
            m9.t.r("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    private c(Locale locale) {
        i(locale);
    }
}
