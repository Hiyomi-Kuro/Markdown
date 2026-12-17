package u2;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a2 f20143a = new a2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f20144b = a(0, 0);

    public static final long a(int i10, int i11) {
        return e2.a((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint.FontMetricsInt h(b2 b2Var, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, w2.h[] hVarArr) {
        int iM = b2Var.m() - 1;
        if (b2Var.i().getLineStart(iM) != b2Var.i().getLineEnd(iM) || hVarArr == null || hVarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        w2.h hVar = (w2.h) z8.n.Q(hVarArr);
        spannableString.setSpan(hVar.b(0, spannableString.length(), (iM == 0 || !hVar.e()) ? hVar.e() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutA = v1.f20188a.a(spannableString, textPaint, IntCompanionObject.MAX_VALUE, (2072512 & 8) != 0 ? 0 : 0, (2072512 & 16) != 0 ? spannableString.length() : spannableString.length(), (2072512 & 32) != 0 ? m0.f20161a.b() : textDirectionHeuristic, (2072512 & 64) != 0 ? m0.f20161a.a() : null, (2072512 & Uuid.SIZE_BITS) != 0 ? IntCompanionObject.MAX_VALUE : 0, (2072512 & Spliterator.NONNULL) != 0 ? null : null, (2072512 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? IntCompanionObject.MAX_VALUE : 0, (2072512 & Spliterator.IMMUTABLE) != 0 ? 1.0f : 0.0f, (2072512 & 2048) != 0 ? 0.0f : 0.0f, (2072512 & 4096) != 0 ? 0 : 0, (2072512 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? false : b2Var.h(), (2072512 & Spliterator.SUBSIZED) != 0 ? true : b2Var.e(), (32768 & 2072512) != 0 ? 0 : 0, (65536 & 2072512) != 0 ? 0 : 0, (131072 & 2072512) != 0 ? 0 : 0, (262144 & 2072512) != 0 ? 0 : 0, (524288 & 2072512) != 0 ? null : null, (2072512 & 1048576) != 0 ? null : null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
        fontMetricsInt.top = staticLayoutA.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
        return fontMetricsInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(w2.h[] hVarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (w2.h hVar : hVarArr) {
            if (hVar.c() < 0) {
                iMax = Math.max(iMax, Math.abs(hVar.c()));
            }
            if (hVar.d() < 0) {
                iMax2 = Math.max(iMax, Math.abs(hVar.d()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f20144b : a(iMax, iMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w2.h[] j(b2 b2Var) {
        if (!(b2Var.G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceG = b2Var.G();
        m9.t.c(charSequenceG, "null cannot be cast to non-null type android.text.Spanned");
        if (!v0.a((Spanned) charSequenceG, w2.h.class) && b2Var.G().length() > 0) {
            return null;
        }
        CharSequence charSequenceG2 = b2Var.G();
        m9.t.c(charSequenceG2, "null cannot be cast to non-null type android.text.Spanned");
        return (w2.h[]) ((Spanned) charSequenceG2).getSpans(0, b2Var.G().length(), w2.h.class);
    }

    public static final TextDirectionHeuristic k(int i10) {
        if (i10 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i10 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i10 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i10 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i10 != 4) {
            return i10 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(b2 b2Var) {
        if (b2Var.h() || b2Var.J()) {
            return f20144b;
        }
        TextPaint paint = b2Var.i().getPaint();
        CharSequence text = b2Var.i().getText();
        Rect rectC = u0.c(paint, text, b2Var.i().getLineStart(0), b2Var.i().getLineEnd(0));
        int lineAscent = b2Var.i().getLineAscent(0);
        int i10 = rectC.top;
        int topPadding = i10 < lineAscent ? lineAscent - i10 : b2Var.i().getTopPadding();
        if (b2Var.m() != 1) {
            int iM = b2Var.m() - 1;
            rectC = u0.c(paint, text, b2Var.i().getLineStart(iM), b2Var.i().getLineEnd(iM));
        }
        int lineDescent = b2Var.i().getLineDescent(b2Var.m() - 1);
        int i11 = rectC.bottom;
        int bottomPadding = i11 > lineDescent ? i11 - lineDescent : b2Var.i().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f20144b : a(topPadding, bottomPadding);
    }

    public static final boolean m(Layout layout, int i10) {
        return layout.getEllipsisCount(i10) > 0;
    }

    public static final a2 e() {
        return f20143a;
    }

    public static final long g() {
        return f20144b;
    }

}
