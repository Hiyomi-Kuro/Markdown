package ib;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f12017a = g.c();

    private p d(p pVar) throws k {
        if (pVar == null || pVar.d()) {
            return pVar;
        }
        throw e(pVar).a().i(pVar);
    }

    private v e(p pVar) {
        return pVar instanceof a ? ((a) pVar).e() : new v(pVar);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public p f(InputStream inputStream, g gVar) throws IOException {
        return d(h(inputStream, gVar));
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public p g(InputStream inputStream, g gVar) throws IOException {
        return d(i(inputStream, gVar));
    }

    @Override
    public Object a(InputStream stream, g registry) throws IOException { return g(stream, registry); }

    @Override
    public Object b(InputStream stream, g registry) throws IOException { return f(stream, registry); }

    public p h(InputStream inputStream, g gVar) throws k {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return i(new a.AbstractC0213a.C0214a(inputStream, e.A(i10, inputStream)), gVar);
        } catch (IOException e10) {
            throw new k(e10.getMessage());
        }
    }

    public p i(InputStream inputStream, g gVar) throws IOException {
        e eVarG = e.g(inputStream);
        p pVar = (p) c(eVarG, gVar);
        try {
            eVarG.a(0);
            return pVar;
        } catch (k e10) {
            throw e10.i(pVar);
        }
    }
}
