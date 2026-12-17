package f8;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10209b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f10208a;
            f10 += ((b) cVar).f10209b;
        }
        this.f10208a = cVar;
        this.f10209b = f10;
    }

    @Override // f8.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f10208a.a(rectF) + this.f10209b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10208a.equals(bVar.f10208a) && this.f10209b == bVar.f10209b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10208a, Float.valueOf(this.f10209b)});
    }
}
