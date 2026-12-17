package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import f4.u0;
import g4.k0;
import g4.l0;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l extends f4.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final RecyclerView f5505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f5506e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends f4.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final l f5507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f5508e = new WeakHashMap();

        public a(l lVar) {
            this.f5507d = lVar;
        }

        @Override // f4.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            f4.a aVar = (f4.a) this.f5508e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // f4.a
        public l0 b(View view) {
            f4.a aVar = (f4.a) this.f5508e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // f4.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            f4.a aVar = (f4.a) this.f5508e.get(view);
            if (aVar != null) {
                aVar.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // f4.a
        public void g(View view, k0 k0Var) {
            if (this.f5507d.o() || this.f5507d.f5505d.getLayoutManager() == null) {
                super.g(view, k0Var);
                return;
            }
            this.f5507d.f5505d.getLayoutManager().R0(view, k0Var);
            f4.a aVar = (f4.a) this.f5508e.get(view);
            if (aVar != null) {
                aVar.g(view, k0Var);
            } else {
                super.g(view, k0Var);
            }
        }

        @Override // f4.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            f4.a aVar = (f4.a) this.f5508e.get(view);
            if (aVar != null) {
                aVar.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // f4.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            f4.a aVar = (f4.a) this.f5508e.get(viewGroup);
            return aVar != null ? aVar.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // f4.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (this.f5507d.o() || this.f5507d.f5505d.getLayoutManager() == null) {
                return super.j(view, i10, bundle);
            }
            f4.a aVar = (f4.a) this.f5508e.get(view);
            if (aVar != null) {
                if (aVar.j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.j(view, i10, bundle)) {
                return true;
            }
            return this.f5507d.f5505d.getLayoutManager().l1(view, i10, bundle);
        }

        @Override // f4.a
        public void l(View view, int i10) {
            f4.a aVar = (f4.a) this.f5508e.get(view);
            if (aVar != null) {
                aVar.l(view, i10);
            } else {
                super.l(view, i10);
            }
        }

        @Override // f4.a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            f4.a aVar = (f4.a) this.f5508e.get(view);
            if (aVar != null) {
                aVar.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        f4.a n(View view) {
            return (f4.a) this.f5508e.remove(view);
        }

        void o(View view) {
            f4.a aVarN = u0.n(view);
            if (aVarN == null || aVarN == this) {
                return;
            }
            this.f5508e.put(view, aVarN);
        }
    }

    public l(RecyclerView recyclerView) {
        this.f5505d = recyclerView;
        f4.a aVarN = n();
        if (aVarN == null || !(aVarN instanceof a)) {
            this.f5506e = new a(this);
        } else {
            this.f5506e = (a) aVarN;
        }
    }

    @Override // f4.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().N0(accessibilityEvent);
        }
    }

    @Override // f4.a
    public void g(View view, k0 k0Var) {
        super.g(view, k0Var);
        if (o() || this.f5505d.getLayoutManager() == null) {
            return;
        }
        this.f5505d.getLayoutManager().Q0(k0Var);
    }

    @Override // f4.a
    public boolean j(View view, int i10, Bundle bundle) {
        if (super.j(view, i10, bundle)) {
            return true;
        }
        if (o() || this.f5505d.getLayoutManager() == null) {
            return false;
        }
        return this.f5505d.getLayoutManager().j1(i10, bundle);
    }

    public f4.a n() {
        return this.f5506e;
    }

    boolean o() {
        return this.f5505d.l0();
    }
}
