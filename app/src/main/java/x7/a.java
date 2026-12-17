package x7;

import android.content.Context;
import android.graphics.Color;
import c8.b;
import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f23124f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f23129e;

    public a(Context context) {
        this(b.b(context, p7.a.f16176o, false), u7.a.b(context, p7.a.f16175n, 0), u7.a.b(context, p7.a.f16174m, 0), u7.a.b(context, p7.a.f16172k, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i10) {
        return u3.a.k(i10, KotlinVersion.MAX_COMPONENT_VALUE) == this.f23128d;
    }

    public float a(float f10) {
        float f11 = this.f23129e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float fA = a(f10);
        int iAlpha = Color.alpha(i10);
        int iJ = u7.a.j(u3.a.k(i10, KotlinVersion.MAX_COMPONENT_VALUE), this.f23126b, fA);
        if (fA > 0.0f && (i11 = this.f23127c) != 0) {
            iJ = u7.a.i(iJ, u3.a.k(i11, f23124f));
        }
        return u3.a.k(iJ, iAlpha);
    }

    public int c(int i10, float f10) {
        return (this.f23125a && e(i10)) ? b(i10, f10) : i10;
    }

    public boolean d() {
        return this.f23125a;
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f23125a = z10;
        this.f23126b = i10;
        this.f23127c = i11;
        this.f23128d = i12;
        this.f23129e = f10;
    }
}
