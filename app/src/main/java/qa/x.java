package qa;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f17033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f17034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f17035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f17036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f17037e;

    static {
        c cVar = c.VALUE_PARAMETER;
        List listO = z8.u.o(c.FIELD, c.METHOD_RETURN_TYPE, cVar, c.TYPE_PARAMETER_BOUNDS, c.TYPE_USE);
        f17033a = listO;
        List listE = z8.u.e(cVar);
        f17034b = listE;
        gb.c cVarK = k0.k();
        ya.l lVar = ya.l.NOT_NULL;
        Map mapL = z8.p0.l(y8.c0.a(cVarK, new w(new ya.m(lVar, false, 2, null), listO, false, true)), y8.c0.a(k0.i(), new w(new ya.m(lVar, false, 2, null), listO, false, true)), y8.c0.a(k0.j(), new w(new ya.m(ya.l.FORCE_FLEXIBILITY, false, 2, null), listO, false, true, 4, null)));
        f17035c = mapL;
        Map mapL2 = z8.p0.l(y8.c0.a(k0.d(), new w(new ya.m(lVar, false, 2, null), listE, false, false, 12, null)), y8.c0.a(k0.e(), new w(new ya.m(ya.l.NULLABLE, false, 2, null), listE, false, false, 12, null)));
        f17036d = mapL2;
        f17037e = z8.p0.o(mapL, mapL2);
    }

    public static final Map a() {
        return f17037e;
    }

    public static final Map b() {
        return f17035c;
    }
}
