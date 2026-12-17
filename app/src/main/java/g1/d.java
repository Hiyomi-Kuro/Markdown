package g1;

import h1.x;
import java.util.Arrays;
import m9.t;
import x0.a5;
import x0.b1;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f10646a = 36;

    public static final String c(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final Object d(Object[] objArr, k kVar, String str, l9.a aVar, x0.o oVar, int i10, int i11) {
        Object[] objArr2;
        final Object obj;
        Object objC;
        if ((i11 & 2) != 0) {
            kVar = n.f();
        }
        final k kVar2 = kVar;
        int i12 = i11 & 4;
        Object objB = null;
        if (i12 != 0) {
            str = null;
        }
        if (y.L()) {
            y.U(441892779, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)");
        }
        long jB = x0.i.b(oVar, 0);
        if (str == null || str.length() == 0) {
            str = Long.toString(jB, lc.a.a(f10646a));
            t.d(str, "toString(...)");
        }
        final String str2 = str;
        t.c(kVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final g gVar = (g) oVar.A(j.g());
        Object objG = oVar.g();
        x0.o.a aVar2 = x0.o.f22761a;
        if (objG == aVar2.a()) {
            if (gVar != null && (objC = gVar.c(str2)) != null) {
                objB = kVar2.a(objC);
            }
            if (objB == null) {
                objB = aVar.b();
            }
            objArr2 = objArr;
            Object fVar = new f(kVar2, gVar, str2, objB, objArr2);
            oVar.L(fVar);
            objG = fVar;
        } else {
            objArr2 = objArr;
        }
        final f fVar2 = (f) objG;
        Object objC2 = fVar2.c(objArr2);
        if (objC2 == null) {
            objC2 = aVar.b();
        }
        boolean zL = oVar.l(fVar2) | ((((i10 & 112) ^ 48) > 32 && oVar.l(kVar2)) || (i10 & 48) == 32) | oVar.l(gVar) | oVar.U(str2) | oVar.l(objC2) | oVar.l(objArr2);
        Object objG2 = oVar.g();
        if (zL || objG2 == aVar2.a()) {
            final Object[] objArr3 = objArr2;
            obj = objC2;
            Object obj2 = new l9.a() { // from class: g1.c
                @Override // l9.a
                public final Object b() {
                    return d.g(fVar2, kVar2, gVar, str2, obj, objArr3);
                }
            };
            oVar.L(obj2);
            objG2 = obj2;
        } else {
            obj = objC2;
        }
        b1.e((l9.a) objG2, oVar, 0);
        if (y.L()) {
            y.T();
        }
        return obj;
    }

    public static final Object e(Object[] objArr, k kVar, l9.a aVar, x0.o oVar, int i10) {
        if (y.L()) {
            y.U(674689872, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:180)");
        }
        Object objD = d(Arrays.copyOf(objArr, objArr.length), kVar, null, aVar, oVar, (i10 & 112) | 384 | ((i10 << 3) & 7168), 0);
        if (y.L()) {
            y.T();
        }
        return objD;
    }

    public static final Object f(Object[] objArr, l9.a aVar, x0.o oVar, int i10) {
        if (y.L()) {
            y.U(1564532345, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:135)");
        }
        Object objD = d(Arrays.copyOf(objArr, objArr.length), n.f(), null, aVar, oVar, ((i10 << 6) & 7168) | 384, 0);
        if (y.L()) {
            y.T();
        }
        return objD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 g(f fVar, k kVar, g gVar, String str, Object obj, Object[] objArr) {
        fVar.f(kVar, gVar, str, obj, objArr);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(g gVar, Object obj) {
        String strC;
        if (obj == null || gVar.a(obj)) {
            return;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (xVar.c() == a5.h() || xVar.c() == a5.n() || xVar.c() == a5.k()) {
                strC = "MutableState containing " + xVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strC = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strC = c(obj);
        }
        throw new IllegalArgumentException(strC);
    }
}
