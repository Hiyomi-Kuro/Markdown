package u2;

import android.graphics.RectF;
import android.text.Layout.TextInclusionStrategy;
import android.text.SegmentFinder;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f20146a = new f();

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(l9.p pVar, RectF rectF, RectF rectF2) {
        return ((Boolean) pVar.u(rectF, rectF2)).booleanValue();
    }

    public final int[] c(b2 b2Var, RectF rectF, int i10, final l9.p pVar) {
        SegmentFinder segmentFinderA;
        if (i10 == 1) {
            segmentFinderA = v2.a.f20790a.a(new v2.j(b2Var.G(), b2Var.I()));
        } else {
            d.a();
            segmentFinderA = a.a(c.a(b2Var.G(), b2Var.H()));
        }
        return b2Var.i().getRangeForRect(rectF, segmentFinderA, new TextInclusionStrategy() { // from class: u2.e
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return f.b(pVar, rectF2, rectF3);
            }
        });
    }
}
