package androidx.coordinatorlayout.widget;

import e4.e;
import e4.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p.e1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f3822a = new f(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f3823b = new e1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f3824c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet f3825d = new HashSet();

    private void e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f3823b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    private ArrayList f() {
        ArrayList arrayList = (ArrayList) this.f3822a.b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    private void j(ArrayList arrayList) {
        arrayList.clear();
        this.f3822a.a(arrayList);
    }

    public void a(Object obj, Object obj2) {
        if (!this.f3823b.containsKey(obj) || !this.f3823b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListF = (ArrayList) this.f3823b.get(obj);
        if (arrayListF == null) {
            arrayListF = f();
            this.f3823b.put(obj, arrayListF);
        }
        arrayListF.add(obj2);
    }

    public void b(Object obj) {
        if (this.f3823b.containsKey(obj)) {
            return;
        }
        this.f3823b.put(obj, null);
    }

    public void c() {
        int size = this.f3823b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f3823b.j(i10);
            if (arrayList != null) {
                j(arrayList);
            }
        }
        this.f3823b.clear();
    }

    public boolean d(Object obj) {
        return this.f3823b.containsKey(obj);
    }

    public List g(Object obj) {
        int size = this.f3823b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f3823b.j(i10);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f3823b.f(i10));
            }
        }
        return arrayList;
    }

    public ArrayList h() {
        this.f3824c.clear();
        this.f3825d.clear();
        int size = this.f3823b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f3823b.f(i10), this.f3824c, this.f3825d);
        }
        return this.f3824c;
    }

    public boolean i(Object obj) {
        int size = this.f3823b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f3823b.j(i10);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
