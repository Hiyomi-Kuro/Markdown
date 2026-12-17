package e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class p {
    static {
        q.a aVar = q.f9640a;
    }

    public static q a(final q qVar, q qVar2) {
        boolean z10 = qVar2 instanceof c;
        if (z10 && (qVar instanceof c)) {
            c cVar = (c) qVar2;
            return new c(cVar.e(), m.d(cVar.f(), new l9.a() { // from class: e3.n
                @Override // l9.a
                public final Object b() {
                    return Float.valueOf(p.c(qVar));
                }
            }));
        }
        if (!z10 || (qVar instanceof c)) {
            return (z10 || !(qVar instanceof c)) ? qVar2.b(new l9.a() { // from class: e3.o
                @Override // l9.a
                public final Object b() {
                    return p.d(qVar);
                }
            }) : qVar;
        }
        return qVar2;
    }

    public static q b(q qVar, l9.a aVar) {
        return !m9.t.a(qVar, q.b.f9642b) ? qVar : (q) aVar.b();
    }

    public static float c(q qVar) {
        return ((c) qVar).f();
    }

    public static q d(q qVar) {
        return qVar;
    }
}
