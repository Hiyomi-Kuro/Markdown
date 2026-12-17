package g3;

import f3.o;
import p.f1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f10667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile f1 f10668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f10669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10670e;

    static {
        b bVar = new b();
        f10666a = bVar;
        f10667b = new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        f10668c = new f1(0, 1, null);
        Object[] objArr = new Object[0];
        f10669d = objArr;
        synchronized (objArr) {
            bVar.h(f10668c, 1.15f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            bVar.h(f10668c, 1.3f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            bVar.h(f10668c, 1.5f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            bVar.h(f10668c, 1.8f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            bVar.h(f10668c, 2.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            n0 n0Var = n0.f23721a;
        }
        if ((bVar.e(f10668c.k(0)) - 0.01f > 1.03f ? 1 : 0) == 0) {
            o.b("You should only apply non-linear scaling to font scales > 1");
        }
        f10670e = 8;
    }

    private b() {
    }

    private final a a(a aVar, a aVar2, float f10) {
        float[] fArr = f10667b;
        float[] fArr2 = new float[fArr.length];
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f11 = f10667b[i10];
            fArr2[i10] = d.f10675a.b(aVar.b(f11), aVar2.b(f11), f10);
        }
        return new c(f10667b, fArr2);
    }

    private final a c(float f10) {
        return (a) f10668c.f(d(f10));
    }

    private final int d(float f10) {
        return (int) (f10 * 100.0f);
    }

    private final float e(int i10) {
        return i10 / 100.0f;
    }

    private final void g(float f10, a aVar) {
        synchronized (f10669d) {
            f1 f1VarC;
            try {
                f1VarC = f10668c.clone();
            } catch (CloneNotSupportedException thrown) {
                kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(thrown));
                throw new AssertionError(thrown);
            }
            f10666a.h(f1VarC, f10, aVar);
            f10668c = f1VarC;
            n0 n0Var = n0.f23721a;
        }
    }

    private final void h(f1 f1Var, float f10, a aVar) {
        f1Var.l(d(f10), aVar);
    }

    public final a b(float f10) {
        a cVar;
        float f11;
        if (!f(f10)) {
            return null;
        }
        a aVarC = f10666a.c(f10);
        if (aVarC != null) {
            return aVarC;
        }
        int i10 = f10668c.i(d(f10));
        if (i10 >= 0) {
            return (a) f10668c.n(i10);
        }
        int i11 = -(i10 + 1);
        int i12 = i11 - 1;
        if (i11 >= f10668c.m()) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f10});
            g(f10, cVar2);
            return cVar2;
        }
        if (i12 < 0) {
            float[] fArr = f10667b;
            cVar = new c(fArr, fArr);
            f11 = 1.0f;
        } else {
            float fE = e(f10668c.k(i12));
            cVar = (a) f10668c.n(i12);
            f11 = fE;
        }
        a aVarA = a(cVar, (a) f10668c.n(i11), d.f10675a.a(0.0f, 1.0f, f11, e(f10668c.k(i11)), f10));
        g(f10, aVarA);
        return aVarA;
    }

    public final boolean f(float f10) {
        return f10 >= 1.03f;
    }
}
