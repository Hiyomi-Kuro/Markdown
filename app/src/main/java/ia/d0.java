package ia;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends y implements xa.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11974a;

    public d0(Object obj) {
        m9.t.e(obj, "recordComponent");
        this.f11974a = obj;
    }

    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // ia.y
    public Member U() {
        Method methodC;
        try {
            methodC = a.f11955a.c(this.f11974a);
        } catch (IllegalAccessException | InvocationTargetException exception) {
            throw throwUnchecked(exception);
        }
        if (methodC != null) {
            return methodC;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // xa.w
    public boolean a() {
        return false;
    }

    @Override // xa.w
    public xa.x getType() {
        Class clsD;
        try {
            clsD = a.f11955a.d(this.f11974a);
        } catch (IllegalAccessException | InvocationTargetException exception) {
            throw throwUnchecked(exception);
        }
        if (clsD != null) {
            return new s(clsD);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
