package fc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f10533p;

    protected e(c cVar) {
        m9.t.e(cVar, "arrayMap");
        this.f10533p = cVar;
    }

    private final String p(c cVar, int i10, String str) {
        Object next;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i10 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Type: ");
        sb3.append(cVar.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        Map mapB = h().b();
        sb4.append("[");
        sb4.append('\n');
        ArrayList arrayList = new ArrayList(z8.u.w(cVar, 10));
        int i11 = 0;
        for (Object obj : cVar) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                z8.u.v();
            }
            Iterator it = mapB.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Number) ((Map.Entry) next).getValue()).intValue() != i11);
            sb4.append("  " + ((Map.Entry) next) + '[' + i11 + "]: " + obj);
            sb4.append('\n');
            arrayList.add(sb4);
            i11 = i12;
        }
        sb4.append("]");
        sb4.append('\n');
        sb2.append("Content: " + sb4.toString());
        sb2.append('\n');
        return sb2.toString();
    }

    @Override // fc.a
    protected final c e() {
        return this.f10533p;
    }

    @Override // fc.a
    protected final void j(String str, Object obj) {
        m9.t.e(str, "keyQualifiedName");
        m9.t.e(obj, "value");
        int iE = h().e(str);
        int iE2 = this.f10533p.e();
        if (iE2 == 0) {
            c cVar = this.f10533p;
            if (!(cVar instanceof i)) {
                throw new IllegalStateException(p(cVar, 0, "EmptyArrayMap"));
            }
            this.f10533p = new o(obj, iE);
            return;
        }
        if (iE2 == 1) {
            c cVar2 = this.f10533p;
            try {
                m9.t.c(cVar2, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                o oVar = (o) cVar2;
                if (oVar.j() == iE) {
                    this.f10533p = new o(obj, iE);
                    return;
                } else {
                    d dVar = new d();
                    dVar.h(oVar.j(), oVar.m());
                    this.f10533p = dVar;
                }
            } catch (ClassCastException e10) {
                throw new IllegalStateException(p(cVar2, 1, "OneElementArrayMap"), e10);
            }
        }
        this.f10533p.h(iE, obj);
    }

    private static i checkedDefaultArrayMap() {
        i iVar = i.f10546p;
        m9.t.c(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        return iVar;
    }

    public e() {
        this(checkedDefaultArrayMap());
    }
}
