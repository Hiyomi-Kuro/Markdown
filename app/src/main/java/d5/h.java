package d5;

import androidx.glance.appwidget.protobuf.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum h implements u.a {
    UNKNOWN_TYPE(0),
    ROW(1),
    COLUMN(2),
    BOX(3),
    TEXT(4),
    LAZY_COLUMN(5),
    LIST_ITEM(6),
    CHECK_BOX(7),
    BUTTON(8),
    SPACER(9),
    SWITCH(10),
    ANDROID_REMOTE_VIEWS(11),
    REMOTE_VIEWS_ROOT(12),
    IMAGE(13),
    LINEAR_PROGRESS_INDICATOR(14),
    CIRCULAR_PROGRESS_INDICATOR(15),
    LAZY_VERTICAL_GRID(16),
    VERTICAL_GRID_ITEM(17),
    RADIO_GROUP(18),
    RADIO_BUTTON(19),
    RADIO_ROW(20),
    RADIO_COLUMN(21),
    SIZE_BOX(22),
    UNRECOGNIZED(-1);

    private static final u.b O = new u.b() { // from class: d5.h.a
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f9263p;

    h(int i10) {
        this.f9263p = i10;
    }

    public final int b() {
        if (this != UNRECOGNIZED) {
            return this.f9263p;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
