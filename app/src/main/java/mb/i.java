package mb;

import ca.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yb.c1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f14474a = new i();

    private i() {
    }

    private final b b(List list, h0 h0Var, z9.l lVar) {
        List listJ0 = z8.u.J0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listJ0.iterator();
        while (it.hasNext()) {
            g gVarF = f(this, it.next(), null, 2, null);
            if (gVarF != null) {
                arrayList.add(gVarF);
            }
        }
        if (h0Var == null) {
            return new b(arrayList, new h(lVar));
        }
        c1 c1VarP = h0Var.i().P(lVar);
        m9.t.d(c1VarP, "getPrimitiveArrayKotlinType(...)");
        return new z(arrayList, c1VarP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 d(z9.l lVar, h0 h0Var) {
        m9.t.e(h0Var, "it");
        c1 c1VarP = h0Var.i().P(lVar);
        m9.t.d(c1VarP, "getPrimitiveArrayKotlinType(...)");
        return c1VarP;
    }

    public static /* synthetic */ g f(i iVar, Object obj, h0 h0Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            h0Var = null;
        }
        return iVar.e(obj, h0Var);
    }

    public final b c(List list, r0 r0Var) {
        m9.t.e(list, "value");
        m9.t.e(r0Var, "type");
        return new z(list, r0Var);
    }

    public final g e(Object obj, h0 h0Var) {
        if (obj instanceof Byte) {
            return new d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new w(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new n(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new t(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new m(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new x((String) obj);
        }
        if (obj instanceof byte[]) {
            return b(z8.n.v0((byte[]) obj), h0Var, z9.l.BYTE);
        }
        if (obj instanceof short[]) {
            return b(z8.n.C0((short[]) obj), h0Var, z9.l.SHORT);
        }
        if (obj instanceof int[]) {
            return b(z8.n.z0((int[]) obj), h0Var, z9.l.INT);
        }
        if (obj instanceof long[]) {
            return b(z8.n.A0((long[]) obj), h0Var, z9.l.LONG);
        }
        if (obj instanceof char[]) {
            return b(z8.n.w0((char[]) obj), h0Var, z9.l.CHAR);
        }
        if (obj instanceof float[]) {
            return b(z8.n.y0((float[]) obj), h0Var, z9.l.FLOAT);
        }
        if (obj instanceof double[]) {
            return b(z8.n.x0((double[]) obj), h0Var, z9.l.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return b(z8.n.D0((boolean[]) obj), h0Var, z9.l.BOOLEAN);
        }
        if (obj == null) {
            return new u();
        }
        return null;
    }
}
