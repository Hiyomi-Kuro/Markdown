package j1;

import java.util.ArrayList;
import java.util.List;
import x0.__NativeAlias_h1_2c7c1a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f12306a = new ArrayList();

    private final void a(__NativeAlias_h1_2c7c1a h1Var, Object obj) {
        c cVarB = b(h1Var, obj);
        if (cVarB != null) {
            this.f12306a.add(cVarB);
        }
    }

    private final c b(__NativeAlias_h1_2c7c1a h1Var, Object obj) {
        String strG = h1Var.g();
        w wVarE = strG != null ? x.e(strG) : null;
        if (wVarE == null) {
            return null;
        }
        if (obj == null) {
            return new c(wVarE, null);
        }
        ArrayList arrayListE = h1Var.e();
        if (arrayListE != null) {
            int size = arrayListE.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = arrayListE.get(i10);
                if (m9.t.a(obj2, obj)) {
                    break;
                }
                g(obj2);
            }
        }
        return new c(wVarE, 0);
    }

    private final boolean c(__NativeAlias_h1_2c7c1a h1Var, Object obj) {
        ArrayList arrayListE = h1Var.e();
        boolean z10 = false;
        if (arrayListE == null) {
            if (!h1Var.b()) {
                a(h1Var, null);
                return true;
            }
            int iD = h1Var.d();
            int iC = h1Var.c();
            if (obj instanceof Integer) {
                Number number = (Number) obj;
                int iIntValue = number.intValue();
                if ((iD <= iIntValue && iIntValue < iC) || (iD == iC && iD == number.intValue())) {
                    z10 = true;
                }
                if (z10) {
                    a(h1Var, null);
                }
            }
            return z10;
        }
        int size = arrayListE.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj2 = arrayListE.get(i10);
            if (obj2 instanceof x0.b) {
                if (m9.t.a(obj2, obj)) {
                    a(h1Var, obj2);
                    return true;
                }
            } else {
                if (!(obj2 instanceof __NativeAlias_h1_2c7c1a)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (c((__NativeAlias_h1_2c7c1a) obj2, obj)) {
                    a(h1Var, obj2);
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean e(__NativeAlias_h1_2c7c1a h1Var) {
        String strG = h1Var.g();
        return strG != null && lc.p.O(strG, "C", false, 2, null);
    }

    private final __NativeAlias_h1_2c7c1a g(Object obj) {
        if (obj instanceof x0.b) {
            return h((x0.b) obj);
        }
        if (obj instanceof __NativeAlias_h1_2c7c1a) {
            return (__NativeAlias_h1_2c7c1a) obj;
        }
        throw new IllegalStateException(("Unexpected child source info " + obj).toString());
    }

    public abstract int d(x0.b bVar);

    public final void f(__NativeAlias_h1_2c7c1a h1Var, Object obj) {
    }

    public abstract __NativeAlias_h1_2c7c1a h(x0.b bVar);

    public final List i() {
        return this.f12306a;
    }
}
