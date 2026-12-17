package u2;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z1 f20215a = new z1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Layout.Alignment f20216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Layout.Alignment f20217c;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (m9.t.a(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (m9.t.a(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f20216b = alignment;
        f20217c = alignment2;
    }

    private z1() {
    }

    public final Layout.Alignment a(int i10) {
        if (i10 == 0) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (i10 == 1) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (i10 == 2) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (i10 != 3) {
            return i10 != 4 ? Layout.Alignment.ALIGN_NORMAL : f20217c;
        }
        return f20216b;
    }
}
