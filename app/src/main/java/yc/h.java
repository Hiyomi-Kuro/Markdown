package yc;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import l9.l;
import m9.t;
import m9.u0;
import y8.n0;
import y8.o;
import y8.p;
import y8.s;
import z8.k0;
import z8.n;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends cd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t9.c f24051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f24052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f24053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f24054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f24055e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f24056a;

        public a(Iterable iterable) {
            this.f24056a = iterable;
        }

        @Override // z8.k0
        public Object a(Object obj) {
            return ((b) ((Map.Entry) obj).getValue()).a().n();
        }

        @Override // z8.k0
        public Iterator b() {
            return this.f24056a.iterator();
        }
    }

    public h(final String str, t9.c cVar, t9.c[] cVarArr, b[] bVarArr) {
        t.e(str, "serialName");
        t.e(cVar, "baseClass");
        t.e(cVarArr, "subclasses");
        t.e(bVarArr, "subclassSerializers");
        this.f24051a = cVar;
        this.f24052b = u.l();
        this.f24053c = p.b(s.PUBLICATION, new l9.a() { // from class: yc.e
            @Override // l9.a
            public final Object b() {
                return h.n(str, h.this);
            }
        });
        if (cVarArr.length != bVarArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + j().c() + " should be marked @Serializable");
        }
        Map mapR = p0.r(n.R0(cVarArr, bVarArr));
        this.f24054d = mapR;
        a aVar = new a(mapR.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = aVar.b();
        while (itB.hasNext()) {
            Object next = itB.next();
            Object objA = aVar.a(next);
            Object obj = linkedHashMap.get(objA);
            if (obj == null) {
                linkedHashMap.containsKey(objA);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str2 = (String) objA;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + j() + "' have the same serial name '" + str2 + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objA, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p0.e(linkedHashMap.size()));
        for (Map.Entry entry3 : (java.util.Set<Map.Entry>) linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (b) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f24055e = linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f n(String str, final h hVar) {
        return ad.k.c(str, ad.c.a.f997a, new ad.f[0], new l() { // from class: yc.f
            @Override // l9.l
            public final Object m(Object obj) {
                return h.o(hVar, (ad.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 o(final h hVar, ad.a aVar) {
        t.e(aVar, "$this$buildSerialDescriptor");
        ad.a.b(aVar, "type", zc.a.y(u0.f14430a).a(), null, false, 12, null);
        ad.a.b(aVar, "value", ad.k.c("kotlinx.serialization.Sealed<" + hVar.j().c() + Typography.greater, ad.l.a.f1023a, new ad.f[0], new l() { // from class: yc.g
            @Override // l9.l
            public final Object m(Object obj) {
                return h.p(hVar, (ad.a) obj);
            }
        }), null, false, 12, null);
        aVar.h(hVar.f24052b);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 p(h hVar, ad.a aVar) {
        t.e(aVar, "$this$buildSerialDescriptor");
        for (Map.Entry entry : (java.util.Set<Map.Entry>) hVar.f24055e.entrySet()) {
            ad.a.b(aVar, (String) entry.getKey(), ((b) entry.getValue()).a(), null, false, 12, null);
        }
        return n0.f23721a;
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return (ad.f) this.f24053c.getValue();
    }

    @Override // cd.b
    public yc.a h(bd.d dVar, String str) {
        t.e(dVar, "decoder");
        b bVar = (b) this.f24055e.get(str);
        return bVar != null ? bVar : super.h(dVar, str);
    }

    @Override // cd.b
    public j i(bd.j jVar, Object obj) {
        t.e(jVar, "encoder");
        t.e(obj, "value");
        b bVar = (b) this.f24054d.get(m9.p0.b(obj.getClass()));
        j bVarI = bVar != null ? bVar : super.i(jVar, obj);
        if (bVarI != null) {
            return bVarI;
        }
        return null;
    }

    @Override // cd.b
    public t9.c j() {
        return this.f24051a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(String str, t9.c cVar, t9.c[] cVarArr, b[] bVarArr, Annotation[] annotationArr) {
        this(str, cVar, cVarArr, bVarArr);
        t.e(str, "serialName");
        t.e(cVar, "baseClass");
        t.e(cVarArr, "subclasses");
        t.e(bVarArr, "subclassSerializers");
        t.e(annotationArr, "classAnnotations");
        this.f24052b = n.d(annotationArr);
    }
}
