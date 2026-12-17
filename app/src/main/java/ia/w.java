package ia;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends y implements xa.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Field f12012a;

    public w(Field field) {
        m9.t.e(field, "member");
        this.f12012a = field;
    }

    @Override // xa.n
    public boolean I() {
        return U().isEnumConstant();
    }

    @Override // xa.n
    public boolean Q() {
        return false;
    }

    @Override // ia.y
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Field U() {
        return this.f12012a;
    }

    @Override // xa.n
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public e0 getType() {
        e0.a aVar = e0.f11976a;
        Type genericType = U().getGenericType();
        m9.t.d(genericType, "getGenericType(...)");
        return aVar.a(genericType);
    }
}
