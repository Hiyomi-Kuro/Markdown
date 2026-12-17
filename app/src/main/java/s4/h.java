package s4;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UInt;
import p4.a0;
import y8.n0;
import y8.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f18178a = new h();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18179a;

        static {
            int[] iArr = new int[r4.h.b.values().length];
            try {
                iArr[r4.h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r4.h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r4.h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[r4.h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[r4.h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[r4.h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[r4.h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[r4.h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[r4.h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f18179a = iArr;
        }
    }

    private h() {
    }

    private final void d(String str, r4.h hVar, c cVar) throws p4.d {
        r4.h.b bVarG0 = hVar.g0();
        switch (bVarG0 == null ? -1 : a.f18179a[bVarG0.ordinal()]) {
            case UInt.MAX_VALUE /* -1 */:
                throw new p4.d("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new t();
            case 1:
                cVar.i(i.a(str), Boolean.valueOf(hVar.X()));
                return;
            case 2:
                cVar.i(i.d(str), Float.valueOf(hVar.b0()));
                return;
            case 3:
                cVar.i(i.c(str), Double.valueOf(hVar.a0()));
                return;
            case 4:
                cVar.i(i.e(str), Integer.valueOf(hVar.c0()));
                return;
            case 5:
                cVar.i(i.f(str), Long.valueOf(hVar.d0()));
                return;
            case 6:
                f.a aVarG = i.g(str);
                String strE0 = hVar.e0();
                m9.t.d(strE0, "value.string");
                cVar.i(aVarG, strE0);
                return;
            case 7:
                f.a aVarH = i.h(str);
                List listT = hVar.f0().T();
                m9.t.d(listT, "value.stringSet.stringsList");
                cVar.i(aVarH, u.N0(listT));
                return;
            case 8:
                f.a aVarB = i.b(str);
                byte[] bArrY = hVar.Y().y();
                m9.t.d(bArrY, "value.bytes.toByteArray()");
                cVar.i(aVarB, bArrY);
                return;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                throw new p4.d("Value not set.", null, 2, null);
        }
    }

    private final r4.h f(Object obj) {
        if (obj instanceof Boolean) {
            androidx.datastore.preferences.protobuf.t tVarJ = r4.h.h0().r(((Boolean) obj).booleanValue()).j();
            m9.t.d(tVarJ, "newBuilder().setBoolean(value).build()");
            return (r4.h) tVarJ;
        }
        if (obj instanceof Float) {
            androidx.datastore.preferences.protobuf.t tVarJ2 = r4.h.h0().u(((Number) obj).floatValue()).j();
            m9.t.d(tVarJ2, "newBuilder().setFloat(value).build()");
            return (r4.h) tVarJ2;
        }
        if (obj instanceof Double) {
            androidx.datastore.preferences.protobuf.t tVarJ3 = r4.h.h0().t(((Number) obj).doubleValue()).j();
            m9.t.d(tVarJ3, "newBuilder().setDouble(value).build()");
            return (r4.h) tVarJ3;
        }
        if (obj instanceof Integer) {
            androidx.datastore.preferences.protobuf.t tVarJ4 = r4.h.h0().v(((Number) obj).intValue()).j();
            m9.t.d(tVarJ4, "newBuilder().setInteger(value).build()");
            return (r4.h) tVarJ4;
        }
        if (obj instanceof Long) {
            androidx.datastore.preferences.protobuf.t tVarJ5 = r4.h.h0().w(((Number) obj).longValue()).j();
            m9.t.d(tVarJ5, "newBuilder().setLong(value).build()");
            return (r4.h) tVarJ5;
        }
        if (obj instanceof String) {
            androidx.datastore.preferences.protobuf.t tVarJ6 = r4.h.h0().x((String) obj).j();
            m9.t.d(tVarJ6, "newBuilder().setString(value).build()");
            return (r4.h) tVarJ6;
        }
        if (obj instanceof Set) {
            r4.h.a aVarH0 = r4.h.h0();
            r4.g.a aVarU = r4.g.U();
            m9.t.c(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            androidx.datastore.preferences.protobuf.t tVarJ7 = aVarH0.y(aVarU.r((Set) obj)).j();
            m9.t.d(tVarJ7, "newBuilder()\n           …                 .build()");
            return (r4.h) tVarJ7;
        }
        if (obj instanceof byte[]) {
            androidx.datastore.preferences.protobuf.t tVarJ8 = r4.h.h0().s(androidx.datastore.preferences.protobuf.f.m((byte[]) obj)).j();
            m9.t.d(tVarJ8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (r4.h) tVarJ8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // p4.a0
    public Object b(InputStream inputStream, c9.e eVar) {
        try {
        r4.f fVarA = r4.d.f17281a.a(inputStream);
        c cVarC = g.c(new f.b[0]);
        Map mapR = fVarA.R();
        m9.t.d(mapR, "preferencesProto.preferencesMap");
        for (Map.Entry entry : (java.util.Set<Map.Entry>) mapR.entrySet()) {
            String str = (String) entry.getKey();
            r4.h hVar = (r4.h) entry.getValue();
            h hVar2 = f18178a;
            m9.t.d(str, "name");
            m9.t.d(hVar, "value");
            hVar2.d(str, hVar, cVarC);
        }
        return cVarC.d();
        } catch (p4.d failure) { throw y8.y.nativeRethrow(failure); }
    }

    @Override // p4.a0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f a() {
        return g.b();
    }

    public Object g(f fVar, OutputStream outputStream, c9.e eVar) {
        Map mapA = fVar.a();
        r4.f.a aVarU = r4.f.U();
        for (Map.Entry entry : (java.util.Set<Map.Entry>) mapA.entrySet()) {
            aVarU.r(((f.a) entry.getKey()).a(), f(entry.getValue()));
        }
        try { ((r4.f) aVarU.j()).i(outputStream); }
        catch (java.io.IOException failure) { throw y8.y.nativeRethrow(failure); }
        return n0.f23721a;
    }

    @Override
    public Object c(Object serializer, OutputStream outputStream, c9.e context) {
        return g((f) serializer, outputStream, context);
    }
}
