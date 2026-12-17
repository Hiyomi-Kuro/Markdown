package d4;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m implements Spannable {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f9206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f9207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f9209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f9210e;

        /* JADX INFO: renamed from: d4.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static class C0148a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f9211a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f9212b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f9213c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f9214d;

            public C0148a(TextPaint textPaint) {
                this.f9211a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f9213c = 1;
                    this.f9214d = 1;
                } else {
                    this.f9214d = 0;
                    this.f9213c = 0;
                }
                this.f9212b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            public a a() {
                return new a(this.f9211a, this.f9212b, this.f9213c, this.f9214d);
            }

            public C0148a b(int i10) {
                this.f9213c = i10;
                return this;
            }

            public C0148a c(int i10) {
                this.f9214d = i10;
                return this;
            }

            public C0148a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f9212b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f9210e = c.a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f9210e = null;
            }
            this.f9206a = textPaint;
            this.f9207b = textDirectionHeuristic;
            this.f9208c = i10;
            this.f9209d = i11;
        }

        public boolean a(a aVar) {
            int i10 = Build.VERSION.SDK_INT;
            if ((i10 >= 23 && (this.f9208c != aVar.b() || this.f9209d != aVar.c())) || this.f9206a.getTextSize() != aVar.e().getTextSize() || this.f9206a.getTextScaleX() != aVar.e().getTextScaleX() || this.f9206a.getTextSkewX() != aVar.e().getTextSkewX() || this.f9206a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f9206a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f9206a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i10 >= 24) {
                if (!this.f9206a.getTextLocales().equals(aVar.e().getTextLocales())) {
                    return false;
                }
            } else if (!this.f9206a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            if (this.f9206a.getTypeface() == null) {
                return aVar.e().getTypeface() == null;
            }
            return this.f9206a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f9208c;
        }

        public int c() {
            return this.f9209d;
        }

        public TextDirectionHeuristic d() {
            return this.f9207b;
        }

        public TextPaint e() {
            return this.f9206a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f9207b == aVar.d();
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? e4.c.b(Float.valueOf(this.f9206a.getTextSize()), Float.valueOf(this.f9206a.getTextScaleX()), Float.valueOf(this.f9206a.getTextSkewX()), Float.valueOf(this.f9206a.getLetterSpacing()), Integer.valueOf(this.f9206a.getFlags()), this.f9206a.getTextLocales(), this.f9206a.getTypeface(), Boolean.valueOf(this.f9206a.isElegantTextHeight()), this.f9207b, Integer.valueOf(this.f9208c), Integer.valueOf(this.f9209d)) : e4.c.b(Float.valueOf(this.f9206a.getTextSize()), Float.valueOf(this.f9206a.getTextScaleX()), Float.valueOf(this.f9206a.getTextSkewX()), Float.valueOf(this.f9206a.getLetterSpacing()), Integer.valueOf(this.f9206a.getFlags()), this.f9206a.getTextLocale(), this.f9206a.getTypeface(), Boolean.valueOf(this.f9206a.isElegantTextHeight()), this.f9207b, Integer.valueOf(this.f9208c), Integer.valueOf(this.f9209d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f9206a.getTextSize());
            sb2.append(", textScaleX=" + this.f9206a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f9206a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f9206a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f9206a.isElegantTextHeight());
            if (i10 >= 24) {
                sb2.append(", textLocale=" + this.f9206a.getTextLocales());
            } else {
                sb2.append(", textLocale=" + this.f9206a.getTextLocale());
            }
            sb2.append(", typeface=" + this.f9206a.getTypeface());
            if (i10 >= 26) {
                sb2.append(", variationSettings=" + this.f9206a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f9207b);
            sb2.append(", breakStrategy=" + this.f9208c);
            sb2.append(", hyphenationFrequency=" + this.f9209d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f9206a = params.getTextPaint();
            this.f9207b = params.getTextDirection();
            this.f9208c = params.getBreakStrategy();
            this.f9209d = params.getHyphenationFrequency();
            this.f9210e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
