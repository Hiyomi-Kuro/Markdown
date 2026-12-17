package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import f4.c1;
import f4.d1;
import f4.e1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class __NativeAlias_h_1bc17e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f1329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d1 f1330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1331e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1328b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e1 f1332f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList f1327a = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends e1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1333a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1334b = 0;

        a() {
        }

        @Override // f4.d1
        public void b(View view) {
            int i10 = this.f1334b + 1;
            this.f1334b = i10;
            if (i10 == __NativeAlias_h_1bc17e.this.f1327a.size()) {
                d1 d1Var = __NativeAlias_h_1bc17e.this.f1330d;
                if (d1Var != null) {
                    d1Var.b(null);
                }
                d();
            }
        }

        @Override // f4.e1, f4.d1
        public void c(View view) {
            if (this.f1333a) {
                return;
            }
            this.f1333a = true;
            d1 d1Var = __NativeAlias_h_1bc17e.this.f1330d;
            if (d1Var != null) {
                d1Var.c(null);
            }
        }

        void d() {
            this.f1334b = 0;
            this.f1333a = false;
            __NativeAlias_h_1bc17e.this.b();
        }
    }

    public void a() {
        if (this.f1331e) {
            Iterator it = this.f1327a.iterator();
            while (it.hasNext()) {
                ((c1) it.next()).c();
            }
            this.f1331e = false;
        }
    }

    void b() {
        this.f1331e = false;
    }

    public __NativeAlias_h_1bc17e c(c1 c1Var) {
        if (!this.f1331e) {
            this.f1327a.add(c1Var);
        }
        return this;
    }

    public __NativeAlias_h_1bc17e d(c1 c1Var, c1 c1Var2) {
        this.f1327a.add(c1Var);
        c1Var2.i(c1Var.d());
        this.f1327a.add(c1Var2);
        return this;
    }

    public __NativeAlias_h_1bc17e e(long j10) {
        if (!this.f1331e) {
            this.f1328b = j10;
        }
        return this;
    }

    public __NativeAlias_h_1bc17e f(Interpolator interpolator) {
        if (!this.f1331e) {
            this.f1329c = interpolator;
        }
        return this;
    }

    public __NativeAlias_h_1bc17e g(d1 d1Var) {
        if (!this.f1331e) {
            this.f1330d = d1Var;
        }
        return this;
    }

    public void h() {
        if (this.f1331e) {
            return;
        }
        for (c1 c1Var : (java.lang.Iterable<c1>) this.f1327a) {
            long j10 = this.f1328b;
            if (j10 >= 0) {
                c1Var.e(j10);
            }
            Interpolator interpolator = this.f1329c;
            if (interpolator != null) {
                c1Var.f(interpolator);
            }
            if (this.f1330d != null) {
                c1Var.g(this.f1332f);
            }
            c1Var.k();
        }
        this.f1331e = true;
    }
}
