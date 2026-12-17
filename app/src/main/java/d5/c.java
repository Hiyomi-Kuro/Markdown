package d5;

import androidx.glance.appwidget.protobuf.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum c implements u.a {
    UNKNOWN_DIMENSION_TYPE(0),
    EXACT(1),
    WRAP(2),
    FILL(3),
    EXPAND(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final u.b f9242w = new u.b() { // from class: d5.c.a
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f9244p;

    c(int i10) {
        this.f9244p = i10;
    }

    public final int b() {
        if (this != UNRECOGNIZED) {
            return this.f9244p;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
