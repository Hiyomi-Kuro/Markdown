package w1;

import java.util.List;
import r1.j3;
import y8.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f21986a = new float[0];

    private static final void a(j3 j3Var, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        double d19 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d18 * d19) / 3.141592653589793d));
        double dCos = Math.cos(d16);
        double dSin = Math.sin(d16);
        double dCos2 = Math.cos(d17);
        double dSin2 = Math.sin(d17);
        double d20 = -d12;
        double d21 = d20 * dCos;
        double d22 = d13 * dSin;
        double d23 = (d21 * dSin2) - (d22 * dCos2);
        double d24 = d20 * dSin;
        double d25 = d13 * dCos;
        double d26 = (dSin2 * d24) + (dCos2 * d25);
        double d27 = d18 / ((double) iCeil);
        double d28 = d17;
        double d29 = d26;
        double d30 = d23;
        int i10 = 0;
        double d31 = d14;
        double d32 = d15;
        while (i10 < iCeil) {
            double d33 = d28 + d27;
            double dSin3 = Math.sin(d33);
            double dCos3 = Math.cos(d33);
            int i11 = i10;
            double d34 = (d10 + ((d12 * dCos) * dCos3)) - (d22 * dSin3);
            double d35 = d19;
            double d36 = d11 + (d12 * dSin * dCos3) + (d25 * dSin3);
            double d37 = (d21 * dSin3) - (d22 * dCos3);
            double d38 = (dSin3 * d24) + (dCos3 * d25);
            double d39 = d33 - d28;
            int i12 = iCeil;
            double dTan = Math.tan(d39 / ((double) 2));
            double dSin4 = (Math.sin(d39) * (Math.sqrt(d35 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            j3Var.k((float) (d31 + (d30 * dSin4)), (float) (d32 + (d29 * dSin4)), (float) (d34 - (dSin4 * d37)), (float) (d36 - (dSin4 * d38)), (float) d34, (float) d36);
            dSin = dSin;
            d27 = d27;
            d31 = d34;
            d32 = d36;
            i10 = i11 + 1;
            d28 = d33;
            d29 = d38;
            iCeil = i12;
            d30 = d37;
            dCos = dCos;
            d19 = d35;
        }
    }

    private static final void b(j3 j3Var, double d10, double d11, double d12, double d13, double d14, double d15, double d16, boolean z10, boolean z11) {
        double d17;
        double d18;
        double d19 = (d16 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d19);
        double dSin = Math.sin(d19);
        double d20 = ((d10 * dCos) + (d11 * dSin)) / d14;
        double d21 = (((-d10) * dSin) + (d11 * dCos)) / d15;
        double d22 = ((d12 * dCos) + (d13 * dSin)) / d14;
        double d23 = (((-d12) * dSin) + (d13 * dCos)) / d15;
        double d24 = d20 - d22;
        double d25 = d21 - d23;
        double d26 = 2;
        double d27 = (d20 + d22) / d26;
        double d28 = (d21 + d23) / d26;
        double d29 = (d24 * d24) + (d25 * d25);
        if (d29 == 0.0d) {
            return;
        }
        double d30 = (1.0d / d29) - 0.25d;
        if (d30 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d29) / 1.99999d);
            b(j3Var, d10, d11, d12, d13, d14 * dSqrt, d15 * dSqrt, d16, z10, z11);
            return;
        }
        double dSqrt2 = Math.sqrt(d30);
        double d31 = d24 * dSqrt2;
        double d32 = dSqrt2 * d25;
        if (z10 == z11) {
            d17 = d27 - d32;
            d18 = d28 + d31;
        } else {
            d17 = d27 + d32;
            d18 = d28 - d31;
        }
        double dAtan2 = Math.atan2(d21 - d18, d20 - d17);
        double dAtan3 = Math.atan2(d23 - d18, d22 - d17) - dAtan2;
        if (z11 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d33 = d17 * d14;
        double d34 = d18 * d15;
        a(j3Var, (d33 * dCos) - (d34 * dSin), (d33 * dSin) + (d34 * dCos), d14, d15, d10, d11, d19, dAtan2, dAtan3);
    }

    public static final j3 c(List list, j3 path) {
        int fill = path.h();
        path.l(); path.f(fill);
        float x = 0, y = 0, startX = 0, startY = 0, controlX = 0, controlY = 0;
        h previous = h.b.f21933c;
        for (int i = 0; i < list.size(); i++) {
            h node = (h) list.get(i);
            float nextControlX = x, nextControlY = y;
            if (node instanceof h.b) {
                path.close(); x = startX; y = startY;
            } else if (node instanceof h.n) {
                h.n v = (h.n) node; path.d(v.c(), v.d());
                x += v.c(); y += v.d(); startX = x; startY = y;
            } else if (node instanceof h.f) {
                h.f v = (h.f) node; path.j(v.c(), v.d());
                x = v.c(); y = v.d(); startX = x; startY = y;
            } else if (node instanceof h.m) {
                h.m v = (h.m) node; path.p(v.c(), v.d()); x += v.c(); y += v.d();
            } else if (node instanceof h.e) {
                h.e v = (h.e) node; path.q(v.c(), v.d()); x = v.c(); y = v.d();
            } else if (node instanceof h.l) {
                h.l v = (h.l) node; path.p(v.c(), 0); x += v.c();
            } else if (node instanceof h.d) {
                h.d v = (h.d) node; path.q(v.c(), y); x = v.c();
            } else if (node instanceof h.r) {
                h.r v = (h.r) node; path.p(0, v.c()); y += v.c();
            } else if (node instanceof h.s) {
                h.s v = (h.s) node; path.q(x, v.c()); y = v.c();
            } else if (node instanceof h.k) {
                h.k v = (h.k) node; path.e(v.c(), v.f(), v.d(), v.g(), v.e(), v.h());
                nextControlX = x + v.d(); nextControlY = y + v.g(); x += v.e(); y += v.h();
            } else if (node instanceof h.c) {
                h.c v = (h.c) node; path.k(v.c(), v.f(), v.d(), v.g(), v.e(), v.h());
                nextControlX = v.d(); nextControlY = v.g(); x = v.e(); y = v.h();
            } else if (node instanceof h.p) {
                h.p v = (h.p) node;
                float dx = previous.a() ? x - controlX : 0, dy = previous.a() ? y - controlY : 0;
                path.e(dx, dy, v.c(), v.e(), v.d(), v.f());
                nextControlX = x + v.c(); nextControlY = y + v.e(); x += v.d(); y += v.f();
            } else if (node instanceof h.C0376h) {
                h.C0376h v = (h.C0376h) node;
                float cx = previous.a() ? 2 * x - controlX : x, cy = previous.a() ? 2 * y - controlY : y;
                path.k(cx, cy, v.c(), v.e(), v.d(), v.f());
                nextControlX = v.c(); nextControlY = v.e(); x = v.d(); y = v.f();
            } else if (node instanceof h.o) {
                h.o v = (h.o) node; path.b(v.c(), v.e(), v.d(), v.f());
                nextControlX = x + v.c(); nextControlY = y + v.e(); x += v.d(); y += v.f();
            } else if (node instanceof h.g) {
                h.g v = (h.g) node; path.g(v.c(), v.e(), v.d(), v.f());
                nextControlX = v.c(); nextControlY = v.e(); x = v.d(); y = v.f();
            } else if (node instanceof h.q) {
                h.q v = (h.q) node;
                float dx = previous.b() ? x - controlX : 0, dy = previous.b() ? y - controlY : 0;
                path.b(dx, dy, v.c(), v.d()); nextControlX = x + dx; nextControlY = y + dy;
                x += v.c(); y += v.d();
            } else if (node instanceof h.i) {
                h.i v = (h.i) node;
                float cx = previous.b() ? 2 * x - controlX : x, cy = previous.b() ? 2 * y - controlY : y;
                path.g(cx, cy, v.c(), v.d()); nextControlX = cx; nextControlY = cy; x = v.c(); y = v.d();
            } else if (node instanceof h.j) {
                h.j v = (h.j) node; float nx = x + v.c(), ny = y + v.d();
                b(path, x, y, nx, ny, v.e(), v.g(), v.f(), v.h(), v.i()); x = nx; y = ny;
            } else if (node instanceof h.a) {
                h.a v = (h.a) node;
                b(path, x, y, v.c(), v.d(), v.e(), v.g(), v.f(), v.h(), v.i()); x = v.c(); y = v.d();
            } else throw new t();
            if (node.a() || node.b()) { controlX = nextControlX; controlY = nextControlY; }
            else { controlX = x; controlY = y; }
            previous = node;
        }
        return path;
    }

}
