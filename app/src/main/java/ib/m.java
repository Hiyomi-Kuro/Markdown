package ib;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class m extends AbstractList implements RandomAccess, n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final n f12082q = new m().n();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f12083p;

    public m() {
        this.f12083p = new ArrayList();
    }

    private static d h(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        return obj instanceof String ? d.p((String) obj) : d.l((byte[]) obj);
    }

    private static String j(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof d ? ((d) obj).C() : j.b((byte[]) obj);
    }

    @Override // ib.n
    public List a() {
        return Collections.unmodifiableList(this.f12083p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f12083p.clear();
        this.modCount++;
    }


    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        this.f12083p.add(i10, str);
        this.modCount++;
    }

    @Override // ib.n
    public d k(int i10) {
        Object obj = this.f12083p.get(i10);
        d dVarH = h(obj);
        if (dVarH != obj) {
            this.f12083p.set(i10, dVarH);
        }
        return dVarH;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f12083p.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String strC = dVar.C();
            if (dVar.v()) {
                this.f12083p.set(i10, strC);
            }
            return strC;
        }
        byte[] bArr = (byte[]) obj;
        String strB = j.b(bArr);
        if (j.a(bArr)) {
            this.f12083p.set(i10, strB);
        }
        return strB;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        Object objRemove = this.f12083p.remove(i10);
        this.modCount++;
        return j(objRemove);
    }

    @Override // ib.n
    public n n() {
        return new w(this);
    }

    @Override // ib.n
    public void o(d dVar) {
        this.f12083p.add(dVar);
        this.modCount++;
    }


    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        return j(this.f12083p.set(i10, str));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f12083p.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        if (collection instanceof n) {
            collection = ((n) collection).a();
        }
        boolean zAddAll = this.f12083p.addAll(i10, collection);
        this.modCount++;
        return zAddAll;
    }

    public m(n nVar) {
        this.f12083p = new ArrayList(nVar.size());
        addAll(nVar);
    }
}
