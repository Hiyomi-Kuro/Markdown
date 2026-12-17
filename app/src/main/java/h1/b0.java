package h1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import x0.a3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Parcelable, m0, List, RandomAccess, n9.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private o0 f11350p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f11349q = new b(null);
    public static final Parcelable.Creator<b0> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Parcelable.ClassLoaderCreator {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object d(Parcel parcel, ClassLoader classLoader, int i10) {
            return parcel.readValue(classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b0 createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b0 createFromParcel(final Parcel parcel, final ClassLoader classLoader) {
            final ClassLoader effectiveClassLoader = classLoader == null ? a.class.getClassLoader() : classLoader;
            return c0.a(parcel.readInt(), new l9.l() { // from class: h1.a0
                @Override // l9.l
                public final Object m(Object obj) {
                    return b0.a.d(parcel, effectiveClassLoader, ((Integer) obj).intValue());
                }
            });
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b0[] newArray(int i10) {
            return new b0[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    public b0(a1.f fVar) {
        this.f11350p = c0.l(this, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(int i10, Collection collection, List list) {
        return list.addAll(i10, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(Collection collection, List list) {
        return list.retainAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f fVarAdd = fVarI.addPersistent(obj);
            if (m9.t.a(fVarAdd, fVarI)) {
                return false;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarAdd, true);
            }
            w.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(final int i10, final Collection collection) {
        return c0.k(this, new l9.l() { // from class: h1.z
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(b0.t(i10, collection, (List) obj));
            }
        });
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        l lVarC;
        o0 o0VarE = e();
        m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        k0 k0Var = (k0) o0VarE;
        synchronized (w.O()) {
            lVarC = l.f11412e.c();
            k0 k0Var2 = (k0) w.p0(k0Var, this, lVarC);
            synchronized (c0.b()) {
                k0Var2.l(a1.a.a());
                k0Var2.m(k0Var2.j() + 1);
                k0Var2.n(k0Var2.k() + 1);
            }
        }
        w.X(lVarC, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return c0.g(this).i().contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return c0.g(this).i().containsAll(collection);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // h1.m0
    public o0 e() {
        return this.f11350p;
    }

    @Override // java.util.List
    public Object get(int i10) {
        return c0.g(this).i().get(i10);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return c0.g(this).i().indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return c0.g(this).i().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return c0.g(this).i().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new j0(this, 0);
    }

    @Override // h1.m0
    public void p(o0 o0Var) {
        o0Var.g(e());
        m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.f11350p = (k0) o0Var;
    }

    @Override // h1.m0
    public /* synthetic */ o0 r(o0 o0Var, o0 o0Var2, o0 o0Var3) {
        return l0.a(this, o0Var, o0Var2, o0Var3);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return v(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f fVarRemoveAll = fVarI.removeAllPersistent(collection);
            if (m9.t.a(fVarRemoveAll, fVarI)) {
                return false;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarRemoveAll, true);
            }
            w.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(final Collection collection) {
        return c0.k(this, new l9.l() { // from class: h1.y
            @Override // l9.l
            public final Object m(Object obj) {
                return Boolean.valueOf(b0.x(collection, (List) obj));
            }
        });
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        Object obj2 = get(i10);
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f fVar = fVarI.set(i10, obj);
            if (m9.t.a(fVar, fVarI)) {
                return obj2;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVar, false);
            }
            w.X(lVarC, this);
        } while (!zF);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return u();
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            a3.a("fromIndex or toIndex are out of bounds");
        }
        return new p0(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return m9.j.a(this);
    }

    public String toString() {
        o0 o0VarE = e();
        m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((k0) w.K((k0) o0VarE)).i() + ")@" + hashCode();
    }

    public int u() {
        return c0.g(this).i().size();
    }

    public Object v(int i10) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        Object obj = get(i10);
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f fVarG = fVarI.g(i10);
            if (m9.t.a(fVarG, fVarI)) {
                return obj;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarG, true);
            }
            w.X(lVarC, this);
        } while (!zF);
        return obj;
    }

    public final void w(int i10, int i11) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f.a aVarBuilder = fVarI.builder();
            aVarBuilder.subList(i10, i11).clear();
            a1.f fVarBuild = aVarBuilder.build();
            if (m9.t.a(fVarBuild, fVarI)) {
                return;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarBuild, true);
            }
            w.X(lVarC, this);
        } while (!zF);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List listZ = z();
        int size = listZ.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeValue(listZ.get(i11));
        }
    }

    public final int y(Collection collection, int i10, int i11) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        int size = size();
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f.a aVarBuilder = fVarI.builder();
            aVarBuilder.subList(i10, i11).retainAll(collection);
            a1.f fVarBuild = aVarBuilder.build();
            if (m9.t.a(fVarBuild, fVarI)) {
                break;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarBuild, true);
            }
            w.X(lVarC, this);
        } while (!zF);
        return size - size();
    }

    public final List z() {
        return c0.g(this).i();
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f fVarAddAll = fVarI.addAllPersistent(collection);
            if (m9.t.a(fVarAddAll, fVarI)) {
                return false;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarAddAll, true);
            }
            w.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        return new j0(this, i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f fVarRemove = fVarI.removePersistent(obj);
            if (m9.t.a(fVarRemove, fVarI)) {
                return false;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarRemove, true);
            }
            w.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return m9.j.b(this, objArr);
    }

    public b0() {
        this(a1.a.a());
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        int iJ;
        a1.f fVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (c0.b()) {
                o0 o0VarE = e();
                m9.t.c(o0VarE, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                k0 k0Var = (k0) w.K((k0) o0VarE);
                iJ = k0Var.j();
                fVarI = k0Var.i();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            m9.t.b(fVarI);
            a1.f fVarAdd = fVarI.addPersistent(i10, obj);
            if (m9.t.a(fVarAdd, fVarI)) {
                return;
            }
            o0 o0VarE2 = e();
            m9.t.c(o0VarE2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            k0 k0Var2 = (k0) o0VarE2;
            synchronized (w.O()) {
                lVarC = l.f11412e.c();
                zF = c0.f((k0) w.p0(k0Var2, this, lVarC), iJ, fVarAdd, true);
            }
            w.X(lVarC, this);
        } while (!zF);
    }
}
