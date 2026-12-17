package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class __NativeAlias_p_e112dc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f4301d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f4303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f4304c = 0;

    __NativeAlias_p_e112dc(n nVar, int i10) {
        this.f4303b = nVar;
        this.f4302a = i10;
    }

    private t4.a g() {
        ThreadLocal threadLocal = f4301d;
        t4.a aVar = (t4.a) threadLocal.get();
        if (aVar == null) {
            aVar = new t4.a();
            threadLocal.set(aVar);
        }
        this.f4303b.d().j(aVar, this.f4302a);
        return aVar;
    }

    public void a(Canvas canvas, float f10, float f11, Paint paint) {
        Typeface typefaceG = this.f4303b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceG);
        canvas.drawText(this.f4303b.c(), this.f4302a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i10) {
        return g().h(i10);
    }

    public int c() {
        return g().i();
    }

    public int d() {
        return this.f4304c & 3;
    }

    public int e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public int i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    public boolean k() {
        return (this.f4304c & 4) > 0;
    }

    public void l(boolean z10) {
        int iD = d();
        if (z10) {
            this.f4304c = iD | 4;
        } else {
            this.f4304c = iD;
        }
    }

    public void m(boolean z10) {
        int i10 = this.f4304c & 4;
        this.f4304c = z10 ? i10 | 2 : i10 | 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(f()));
        sb2.append(", codepoints:");
        int iC = c();
        for (int i10 = 0; i10 < iC; i10++) {
            sb2.append(Integer.toHexString(b(i10)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
