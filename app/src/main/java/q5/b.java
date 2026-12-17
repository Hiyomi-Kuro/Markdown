package q5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import m9.k;
import m9.t;
import rc.r;
import y8.c0;
import y8.v;
import z3.d;
import z5.f;
import z5.j;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f16820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f16821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f.b f16822e;

    public b(Map map) {
        t.e(map, "initialState");
        this.f16818a = z8.p0.v(map);
        this.f16819b = new LinkedHashMap();
        this.f16820c = new LinkedHashMap();
        this.f16821d = new LinkedHashMap();
        this.f16822e = new f.b() { // from class: q5.a
            @Override // z5.f.b
            public final Bundle a() {
                return b.c(b.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle c(b bVar) {
        v[] vVarArr;
        for (Object entryObject : p0.t(bVar.f16821d).entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            bVar.d((String) entry.getKey(), ((r) entry.getValue()).getValue());
        }
        for (Object entryObject2 : p0.t(bVar.f16819b).entrySet()) {
            Map.Entry entry2 = (Map.Entry) entryObject2;
            bVar.d((String) entry2.getKey(), ((f.b) entry2.getValue()).a());
        }
        Map map = bVar.f16818a;
        if (map.isEmpty()) {
            vVarArr = new v[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Object entryObject3 : map.entrySet()) {
                Map.Entry entry3 = (Map.Entry) entryObject3;
                arrayList.add(c0.a((String) entry3.getKey(), entry3.getValue()));
            }
            vVarArr = (v[]) arrayList.toArray(new v[0]);
        }
        Bundle bundleA = d.a((v[]) Arrays.copyOf(vVarArr, vVarArr.length));
        j.a(bundleA);
        return bundleA;
    }

    public final f.b b() {
        return this.f16822e;
    }

    public final void d(String str, Object obj) {
        t.e(str, "key");
        this.f16818a.put(str, obj);
        r rVar = (r) this.f16820c.get(str);
        if (rVar != null) {
            rVar.setValue(obj);
        }
        r rVar2 = (r) this.f16821d.get(str);
        if (rVar2 != null) {
            rVar2.setValue(obj);
        }
    }

    public /* synthetic */ b(Map map, int i10, k kVar) {
        this((i10 & 1) != 0 ? p0.i() : map);
    }
}
