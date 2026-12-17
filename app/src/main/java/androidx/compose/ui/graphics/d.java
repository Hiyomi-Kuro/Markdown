package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import m9.k;
import r1.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2452b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ColorFilter f2453a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ d b(a aVar, long j10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = c.f2426a.z();
            }
            return aVar.a(j10, i10);
        }

        public final d a(long j10, int i10) {
            return new y0(j10, i10, (k) null);
        }

        private a() {
        }
    }

    public d(ColorFilter colorFilter) {
        this.f2453a = colorFilter;
    }

    public final ColorFilter a() {
        return this.f2453a;
    }
}
