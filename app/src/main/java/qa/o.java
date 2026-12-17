package qa;

import ca.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    private static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "companionObject";
        } else if (i10 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i10 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i10 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i10 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(ca.b bVar) {
        ca.w wVarT0;
        if (bVar == null) {
            a(3);
        }
        if ((bVar instanceof y0) && (wVarT0 = ((y0) bVar).t0()) != null && wVarT0.getAnnotations().i(i0.f16909b)) {
            return true;
        }
        return bVar.getAnnotations().i(i0.f16909b);
    }

    public static boolean c(ca.m mVar) {
        if (mVar == null) {
            a(1);
        }
        return kb.i.x(mVar) && kb.i.w(mVar.b()) && !d((ca.e) mVar);
    }

    public static boolean d(ca.e eVar) {
        if (eVar == null) {
            a(2);
        }
        return z9.e.a(z9.d.f24361a, eVar);
    }

    public static boolean e(y0 y0Var) {
        if (y0Var == null) {
            a(0);
        }
        if (y0Var.k() == ca.b.a.FAKE_OVERRIDE) {
            return false;
        }
        if (c(y0Var.b())) {
            return true;
        }
        return kb.i.x(y0Var.b()) && b(y0Var);
    }
}
