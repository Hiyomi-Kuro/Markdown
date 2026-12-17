package d5;

import androidx.glance.appwidget.protobuf.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum j implements u.a {
    UNSPECIFIED_VERTICAL_ALIGNMENT(0),
    TOP(1),
    CENTER_VERTICALLY(2),
    BOTTOM(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final u.b f9275v = new u.b() { // from class: d5.j.a
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f9277p;

    j(int i10) {
        this.f9277p = i10;
    }

    public final int b() {
        if (this != UNRECOGNIZED) {
            return this.f9277p;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
