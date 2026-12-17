package r1;

import android.graphics.ColorFilter;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends androidx.compose.ui.graphics.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17234d;

    public /* synthetic */ y0(long j10, int i10, ColorFilter colorFilter, m9.k kVar) {
        this(j10, i10, colorFilter);
    }

    public final int b() {
        return this.f17234d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return o1.m(this.f17233c, y0Var.f17233c) && androidx.compose.ui.graphics.c.E(this.f17234d, y0Var.f17234d);
    }

    public int hashCode() {
        return (o1.s(this.f17233c) * 31) + androidx.compose.ui.graphics.c.F(this.f17234d);
    }

    public String toString() {
        return "BlendModeColorFilter(color=" + ((Object) o1.t(this.f17233c)) + ", blendMode=" + ((Object) androidx.compose.ui.graphics.c.G(this.f17234d)) + ')';
    }

    public /* synthetic */ y0(long j10, int i10, m9.k kVar) {
        this(j10, i10);
    }

    private y0(long j10, int i10, ColorFilter colorFilter) {
        super(colorFilter);
        this.f17233c = j10;
        this.f17234d = i10;
    }

    private y0(long j10, int i10) {
        this(j10, i10, f0.a(j10, i10), null);
    }
}
