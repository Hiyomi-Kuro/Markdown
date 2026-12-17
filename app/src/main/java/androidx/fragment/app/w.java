package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<androidx.fragment.app.i> f4579a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, v> f4580b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, Bundle> f4581c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f4582d;

    w() {
    }

    void A(t tVar) {
        this.f4582d = tVar;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f4581c.put(str, bundle) : (Bundle) this.f4581c.remove(str);
    }

    void a(androidx.fragment.app.i iVar) {
        if (this.f4579a.contains(iVar)) {
            throw new IllegalStateException("Fragment already added: " + iVar);
        }
        synchronized (this.f4579a) {
            this.f4579a.add(iVar);
        }
        iVar.A = true;
    }

    void b() {
        this.f4580b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f4580b.get(str) != null;
    }

    void d(int i10) {
        for (v vVar : this.f4580b.values()) {
            if (vVar != null) {
                vVar.s(i10);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f4580b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (v vVar : this.f4580b.values()) {
                printWriter.print(str);
                if (vVar != null) {
                    androidx.fragment.app.i iVarK = vVar.k();
                    printWriter.println(iVarK);
                    iVarK.e(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f4579a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                androidx.fragment.app.i iVar = (androidx.fragment.app.i) this.f4579a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(iVar.toString());
            }
        }
    }

    androidx.fragment.app.i f(String str) {
        v vVar = (v) this.f4580b.get(str);
        if (vVar != null) {
            return vVar.k();
        }
        return null;
    }

    androidx.fragment.app.i g(int i10) {
        for (int size = this.f4579a.size() - 1; size >= 0; size--) {
            androidx.fragment.app.i iVar = (androidx.fragment.app.i) this.f4579a.get(size);
            if (iVar != null && iVar.M == i10) {
                return iVar;
            }
        }
        for (v vVar : this.f4580b.values()) {
            if (vVar != null) {
                androidx.fragment.app.i iVarK = vVar.k();
                if (iVarK.M == i10) {
                    return iVarK;
                }
            }
        }
        return null;
    }

    androidx.fragment.app.i h(String str) {
        if (str != null) {
            for (int size = this.f4579a.size() - 1; size >= 0; size--) {
                androidx.fragment.app.i iVar = (androidx.fragment.app.i) this.f4579a.get(size);
                if (iVar != null && str.equals(iVar.O)) {
                    return iVar;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (v vVar : this.f4580b.values()) {
            if (vVar != null) {
                androidx.fragment.app.i iVarK = vVar.k();
                if (str.equals(iVarK.O)) {
                    return iVarK;
                }
            }
        }
        return null;
    }

    androidx.fragment.app.i i(String str) {
        androidx.fragment.app.i iVarG;
        for (v vVar : this.f4580b.values()) {
            if (vVar != null && (iVarG = vVar.k().g(str)) != null) {
                return iVarG;
            }
        }
        return null;
    }

    int j(androidx.fragment.app.i iVar) {
        View view;
        View view2;
        ViewGroup viewGroup = iVar.W;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f4579a.indexOf(iVar);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            androidx.fragment.app.i iVar2 = (androidx.fragment.app.i) this.f4579a.get(i10);
            if (iVar2.W == viewGroup && (view2 = iVar2.X) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f4579a.size()) {
                return -1;
            }
            androidx.fragment.app.i iVar3 = (androidx.fragment.app.i) this.f4579a.get(iIndexOf);
            if (iVar3.W == viewGroup && (view = iVar3.X) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List<v> k() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f4580b.values()) {
            if (vVar != null) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    List<androidx.fragment.app.i> l() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f4580b.values()) {
            if (vVar != null) {
                arrayList.add(vVar.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap<String, Bundle> m() {
        return this.f4581c;
    }

    v n(String str) {
        return (v) this.f4580b.get(str);
    }

    List<androidx.fragment.app.i> o() {
        ArrayList arrayList;
        if (this.f4579a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f4579a) {
            arrayList = new ArrayList(this.f4579a);
        }
        return arrayList;
    }

    t p() {
        return this.f4582d;
    }

    Bundle q(String str) {
        return (Bundle) this.f4581c.get(str);
    }

    void r(v vVar) {
        androidx.fragment.app.i iVarK = vVar.k();
        if (c(iVarK.f4440u)) {
            return;
        }
        this.f4580b.put(iVarK.f4440u, vVar);
        if (iVarK.S) {
            if (iVarK.R) {
                this.f4582d.f(iVarK);
            } else {
                this.f4582d.p(iVarK);
            }
            iVarK.S = false;
        }
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + iVarK);
        }
    }

    void s(v vVar) {
        androidx.fragment.app.i iVarK = vVar.k();
        if (iVarK.R) {
            this.f4582d.p(iVarK);
        }
        if (this.f4580b.get(iVarK.f4440u) == vVar && ((v) this.f4580b.put(iVarK.f4440u, null)) != null && androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + iVarK);
        }
    }

    void t() {
        Iterator it = this.f4579a.iterator();
        while (it.hasNext()) {
            v vVar = (v) this.f4580b.get(((androidx.fragment.app.i) it.next()).f4440u);
            if (vVar != null) {
                vVar.m();
            }
        }
        for (v vVar2 : this.f4580b.values()) {
            if (vVar2 != null) {
                vVar2.m();
                androidx.fragment.app.i iVarK = vVar2.k();
                if (iVarK.B && !iVarK.b0()) {
                    if (iVarK.C && !this.f4581c.containsKey(iVarK.f4440u)) {
                        B(iVarK.f4440u, vVar2.q());
                    }
                    s(vVar2);
                }
            }
        }
    }

    void u(androidx.fragment.app.i iVar) {
        synchronized (this.f4579a) {
            this.f4579a.remove(iVar);
        }
        iVar.A = false;
    }

    void v() {
        this.f4580b.clear();
    }

    void w(List list) {
        this.f4579a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                androidx.fragment.app.i iVarF = f(str);
                if (iVarF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + iVarF);
                }
                a(iVarF);
            }
        }
    }

    void x(HashMap map) {
        this.f4581c.clear();
        this.f4581c.putAll(map);
    }

    ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f4580b.size());
        for (v vVar : this.f4580b.values()) {
            if (vVar != null) {
                androidx.fragment.app.i iVarK = vVar.k();
                B(iVarK.f4440u, vVar.q());
                arrayList.add(iVarK.f4440u);
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "Saved state of " + iVarK + ": " + iVarK.f4435q);
                }
            }
        }
        return arrayList;
    }

    ArrayList z() {
        synchronized (this.f4579a) {
            try {
                if (this.f4579a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f4579a.size());
                for (androidx.fragment.app.i iVar : this.f4579a) {
                    arrayList.add(iVar.f4440u);
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + iVar.f4440u + "): " + iVar);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
