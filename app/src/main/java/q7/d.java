package q7;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f16857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16859e;

    public d(long j10, long j11) {
        this.f16857c = null;
        this.f16858d = 0;
        this.f16859e = 1;
        this.f16855a = j10;
        this.f16856b = j11;
    }

    static d a(ValueAnimator valueAnimator) {
        d dVar = new d(valueAnimator.getStartDelay(), valueAnimator.getDuration(), e(valueAnimator));
        dVar.f16858d = valueAnimator.getRepeatCount();
        dVar.f16859e = valueAnimator.getRepeatMode();
        return dVar;
    }

    private static TimeInterpolator e(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
            return a.f16849b;
        }
        if (interpolator instanceof AccelerateInterpolator) {
            return a.f16850c;
        }
        return interpolator instanceof DecelerateInterpolator ? a.f16851d : interpolator;
    }

    public long b() {
        return this.f16855a;
    }

    public long c() {
        return this.f16856b;
    }

    public TimeInterpolator d() {
        TimeInterpolator timeInterpolator = this.f16857c;
        return timeInterpolator != null ? timeInterpolator : a.f16849b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (b() == dVar.b() && c() == dVar.c() && f() == dVar.f() && g() == dVar.g()) {
            return d().getClass().equals(dVar.d().getClass());
        }
        return false;
    }

    public int f() {
        return this.f16858d;
    }

    public int g() {
        return this.f16859e;
    }

    public int hashCode() {
        return (((((((((int) (b() ^ (b() >>> 32))) * 31) + ((int) (c() ^ (c() >>> 32)))) * 31) + d().getClass().hashCode()) * 31) + f()) * 31) + g();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + b() + " duration: " + c() + " interpolator: " + d().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public d(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f16858d = 0;
        this.f16859e = 1;
        this.f16855a = j10;
        this.f16856b = j11;
        this.f16857c = timeInterpolator;
    }
}
