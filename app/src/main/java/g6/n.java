package g6;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import f4.u0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f10845a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal f10846b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList f10847c = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        l f10848p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ViewGroup f10849q;

        /* JADX INFO: renamed from: g6.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0185a extends m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p.a f10850a;

            C0185a(p.a aVar) {
                this.f10850a = aVar;
            }

            @Override // g6.l.f
            public void c(l lVar) {
                ((ArrayList) this.f10850a.get(a.this.f10849q)).remove(lVar);
                lVar.R(this);
            }
        }

        a(l lVar, ViewGroup viewGroup) {
            this.f10848p = lVar;
            this.f10849q = viewGroup;
        }

        private void a() {
            this.f10849q.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f10849q.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!n.f10847c.remove(this.f10849q)) {
                return true;
            }
            p.a aVarB = n.b();
            ArrayList arrayList = (ArrayList) aVarB.get(this.f10849q);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVarB.put(this.f10849q, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f10848p);
            this.f10848p.a(new C0185a(aVarB));
            this.f10848p.m(this.f10849q, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).T(this.f10849q);
                }
            }
            this.f10848p.Q(this.f10849q);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            n.f10847c.remove(this.f10849q);
            ArrayList arrayList = (ArrayList) n.b().get(this.f10849q);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).T(this.f10849q);
                }
            }
            this.f10848p.n(true);
        }
    }

    public static void a(ViewGroup viewGroup, l lVar) {
        if (f10847c.contains(viewGroup) || !u0.T(viewGroup)) {
            return;
        }
        f10847c.add(viewGroup);
        if (lVar == null) {
            lVar = f10845a;
        }
        l lVarClone = lVar.clone();
        d(viewGroup, lVarClone);
        k.b(viewGroup, null);
        c(viewGroup, lVarClone);
    }

    static p.a b() {
        p.a aVar;
        WeakReference weakReference = (WeakReference) f10846b.get();
        if (weakReference != null && (aVar = (p.a) weakReference.get()) != null) {
            return aVar;
        }
        p.a aVar2 = new p.a();
        f10846b.set(new WeakReference(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, l lVar) {
        if (lVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(lVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, l lVar) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l) it.next()).P(viewGroup);
            }
        }
        if (lVar != null) {
            lVar.m(viewGroup, true);
        }
        k.a(viewGroup);
    }
}
