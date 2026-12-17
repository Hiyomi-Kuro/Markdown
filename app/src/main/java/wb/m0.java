package wb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class m0 extends w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ca.n0 f22415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f22416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final gb.c f22417i;

    private static final class SuperArguments {
        final ub.p provider;
        final List functions;
        final List properties;
        final List typeAliases;
        final l9.a classNames;

        SuperArguments(ub.p provider, List functions, List properties, List typeAliases, l9.a classNames) {
            this.provider = provider;
            this.functions = functions;
            this.properties = properties;
            this.typeAliases = typeAliases;
            this.classNames = classNames;
        }
    }

    private static SuperArguments prepareSuperArguments(ca.n0 n0Var, bb.m mVar, db.d dVar, db.a aVar, s sVar, ub.n nVar, String str, l9.a aVar2) {
        m9.t.e(n0Var, "packageDescriptor");
        m9.t.e(mVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(aVar, "metadataVersion");
        m9.t.e(nVar, "components");
        m9.t.e(str, "debugName");
        m9.t.e(aVar2, "classNames");
        bb.u typeTable = mVar.V();
        m9.t.d(typeTable, "getTypeTable(...)");
        db.h typeTableWrapper = new db.h(typeTable);
        db.j.a versionRequirements = db.j.f9462b;
        bb.x requirementTable = mVar.W();
        m9.t.d(requirementTable, "getVersionRequirementTable(...)");
        ub.p provider = nVar.a(n0Var, dVar, typeTableWrapper, versionRequirements.a(requirementTable), aVar, sVar);
        List functions = mVar.O();
        m9.t.d(functions, "getFunctionList(...)");
        List properties = mVar.R();
        m9.t.d(properties, "getPropertyList(...)");
        List typeAliases = mVar.U();
        m9.t.d(typeAliases, "getTypeAliasList(...)");
        return new SuperArguments(provider, functions, properties, typeAliases, aVar2);
    }

    public m0(ca.n0 n0Var, bb.m mVar, db.d dVar, db.a aVar, s sVar, ub.n nVar, String str, l9.a aVar2) {
        this(prepareSuperArguments(n0Var, mVar, dVar, aVar, sVar, nVar, str, aVar2), n0Var, str);
    }

    private m0(SuperArguments arguments, ca.n0 n0Var, String str) {
        super(arguments.provider, arguments.functions, arguments.properties, arguments.typeAliases, arguments.classNames);
        this.f22415g = n0Var;
        this.f22416h = str;
        this.f22417i = n0Var.e();
    }

    @Override // rb.l, rb.n
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List f(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        Collection collectionM = m(dVar, lVar, ka.d.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterableL = s().c().l();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            z8.u.B(arrayList, ((ea.b) it.next()).a(this.f22417i));
        }
        return z8.u.u0(collectionM, arrayList);
    }

    public void C(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        ja.a.b(s().c().p(), bVar, this.f22415g, fVar);
    }

    @Override // wb.w, rb.l, rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        C(fVar, bVar);
        return super.e(fVar, bVar);
    }

    @Override // wb.w
    protected void j(Collection collection, l9.l lVar) {
        m9.t.e(collection, "result");
        m9.t.e(lVar, "nameFilter");
    }

    @Override // wb.w
    protected gb.b p(gb.f fVar) {
        m9.t.e(fVar, "name");
        return new gb.b(this.f22417i, fVar);
    }

    public String toString() {
        return this.f22416h;
    }

    @Override // wb.w
    protected Set v() {
        return x0.d();
    }

    @Override // wb.w
    protected Set w() {
        return x0.d();
    }

    @Override // wb.w
    protected Set x() {
        return x0.d();
    }

    @Override // wb.w
    protected boolean z(gb.f fVar) {
        m9.t.e(fVar, "name");
        if (super.z(fVar)) {
            return true;
        }
        Iterable iterableL = s().c().l();
        if ((iterableL instanceof Collection) && ((Collection) iterableL).isEmpty()) {
            return false;
        }
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            if (((ea.b) it.next()).c(this.f22417i, fVar)) {
                return true;
            }
        }
        return false;
    }
}
