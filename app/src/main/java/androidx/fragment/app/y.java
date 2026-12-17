package androidx.fragment.app;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f4611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f4612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f4613c;

    static {
        y yVar = new y();
        f4611a = yVar;
        f4612b = new z();
        f4613c = yVar.b();
    }

    private y() {
    }

    public static final void a(androidx.fragment.app.i iVar, androidx.fragment.app.i iVar2, boolean z10, migration.probe.alias.__NativeAliasFragmentMap aVar, boolean z11) {
        m9.t.e(iVar, "inFragment");
        m9.t.e(iVar2, "outFragment");
        m9.t.e(aVar, "sharedElements");
        if (z10) {
            iVar2.v();
        } else {
            iVar.v();
        }
    }

    private final a0 b() {
        try {
            m9.t.c(g6.e.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (a0) g6.e.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void c(migration.probe.alias.__NativeAliasFragmentMap aVar, migration.probe.alias.__NativeAliasFragmentMap aVar2) {
        m9.t.e(aVar, "<this>");
        m9.t.e(aVar2, "namedViews");
        int size = aVar.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!aVar2.containsKey((String) aVar.j(size))) {
                aVar.h(size);
            }
        }
    }

    public static final void d(List list, int i10) {
        m9.t.e(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i10);
        }
    }
}
