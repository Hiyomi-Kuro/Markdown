package cd;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o0 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yc.b f7325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final yc.b f7326b;

    public /* synthetic */ o0(yc.b bVar, yc.b bVar2, m9.k kVar) {
        this(bVar, bVar2);
    }

    @Override // yc.b, yc.j, yc.a
    public abstract ad.f a();

    @Override // yc.j
    public void d(bd.j jVar, Object obj) {
        m9.t.e(jVar, "encoder");
        int iJ = j(obj);
        ad.f fVarA = a();
        bd.f fVarP = jVar.p(fVarA, iJ);
        Iterator itI = i(obj);
        int i10 = 0;
        while (itI.hasNext()) {
            Map.Entry entry = (Map.Entry) itI.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            fVarP.D(a(), i10, r(), key);
            i10 += 2;
            fVarP.D(a(), i11, s(), value);
        }
        fVarP.a(fVarA);
    }

    public final yc.b r() {
        return this.f7325a;
    }

    public final yc.b s() {
        return this.f7326b;
    }

    protected final void t(bd.d dVar, Map map, int i10, int i11) {
        m9.t.e(dVar, "decoder");
        m9.t.e(map, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        s9.d dVarO = s9.g.o(s9.g.p(0, i11 * 2), 2);
        int iH = dVarO.h();
        int iJ = dVarO.j();
        int iM = dVarO.m();
        if ((iM <= 0 || iH > iJ) && (iM >= 0 || iJ > iH)) {
            return;
        }
        while (true) {
            m(dVar, i10 + iH, map, false);
            if (iH == iJ) {
                return;
            } else {
                iH += iM;
            }
        }
    }

public void l(bd.d decoder, Object value, int index, int size) {
        t(decoder, (Map) value, index, size);
    }

    protected final void u(bd.d dVar, int i10, Map map, boolean z10) {
        int iR;
        m9.t.e(dVar, "decoder");
        m9.t.e(map, "builder");
        Object objC = bd.c.c(dVar, a(), i10, this.f7325a, null, 8, null);
        if (z10) {
            iR = dVar.r(a());
            if (iR != i10 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + iR).toString());
            }
        } else {
            iR = i10 + 1;
        }
        int i11 = iR;
        map.put(objC, (!map.containsKey(objC) || (this.f7326b.a().k() instanceof ad.d)) ? bd.c.c(dVar, a(), i11, this.f7326b, null, 8, null) : dVar.k(a(), i11, this.f7326b, z8.p0.j(map, objC)));
    }

public void m(bd.d decoder, int index, Object value, boolean flag) {
        u(decoder, index, (Map) value, flag);
    }

    private o0(yc.b bVar, yc.b bVar2) {
        super(null);
        this.f7325a = bVar;
        this.f7326b = bVar2;
    }
}
