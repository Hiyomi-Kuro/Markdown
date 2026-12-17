package x9;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f23173a = new l();

    private l() {
    }

    @Override // x9.h
    public List a() {
        return u.l();
    }

    @Override // x9.h
    public /* bridge */ /* synthetic */ Member b() {
        return (Member) (Object) f();
    }

    @Override // x9.h
    public Object c(Object[] objArr) {
        t.e(objArr, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // x9.h
    public /* bridge */ boolean d() {
        return e();
    }

    public boolean e() {
        return false;
    }

    public Void f() {
        return null;
    }

    @Override // x9.h
    public Type g() {
        Class cls = Void.TYPE;
        t.d(cls, "TYPE");
        return cls;
    }
}
