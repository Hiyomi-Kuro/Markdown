package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import f4.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c extends n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f5384s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f5385h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f5386i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f5387j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f5388k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList f5389l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList f5390m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList f5391n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList f5392o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f5393p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f5394q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList f5395r = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ ArrayList f5396p;

        a(ArrayList arrayList) {
            this.f5396p = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : (java.lang.Iterable<j>) this.f5396p) {
                c.this.S(jVar.f5430a, jVar.f5431b, jVar.f5432c, jVar.f5433d, jVar.f5434e);
            }
            this.f5396p.clear();
            c.this.f5390m.remove(this.f5396p);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ ArrayList f5398p;

        b(ArrayList arrayList) {
            this.f5398p = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5398p.iterator();
            while (it.hasNext()) {
                c.this.R((i) it.next());
            }
            this.f5398p.clear();
            c.this.f5391n.remove(this.f5398p);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class RunnableC0084c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ ArrayList f5400p;

        RunnableC0084c(ArrayList arrayList) {
            this.f5400p = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f5400p.iterator();
            while (it.hasNext()) {
                c.this.Q((RecyclerView.c0) it.next());
            }
            this.f5400p.clear();
            c.this.f5389l.remove(this.f5400p);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f5402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f5404c;

        d(RecyclerView.c0 c0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5402a = c0Var;
            this.f5403b = viewPropertyAnimator;
            this.f5404c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5403b.setListener(null);
            this.f5404c.setAlpha(1.0f);
            c.this.G(this.f5402a);
            c.this.f5394q.remove(this.f5402a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f5402a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f5406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f5407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5408c;

        e(RecyclerView.c0 c0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5406a = c0Var;
            this.f5407b = view;
            this.f5408c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5407b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5408c.setListener(null);
            c.this.A(this.f5406a);
            c.this.f5392o.remove(this.f5406a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f5406a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.c0 f5410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f5412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f5413d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5414e;

        f(RecyclerView.c0 c0Var, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f5410a = c0Var;
            this.f5411b = i10;
            this.f5412c = view;
            this.f5413d = i11;
            this.f5414e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f5411b != 0) {
                this.f5412c.setTranslationX(0.0f);
            }
            if (this.f5413d != 0) {
                this.f5412c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5414e.setListener(null);
            c.this.E(this.f5410a);
            c.this.f5393p.remove(this.f5410a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f5410a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f5416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f5418c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5416a = iVar;
            this.f5417b = viewPropertyAnimator;
            this.f5418c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5417b.setListener(null);
            this.f5418c.setAlpha(1.0f);
            this.f5418c.setTranslationX(0.0f);
            this.f5418c.setTranslationY(0.0f);
            c.this.C(this.f5416a.f5424a, true);
            c.this.f5395r.remove(this.f5416a.f5424a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f5416a.f5424a, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f5420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f5421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f5422c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f5420a = iVar;
            this.f5421b = viewPropertyAnimator;
            this.f5422c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f5421b.setListener(null);
            this.f5422c.setAlpha(1.0f);
            this.f5422c.setTranslationX(0.0f);
            this.f5422c.setTranslationY(0.0f);
            c.this.C(this.f5420a.f5425b, false);
            c.this.f5395r.remove(this.f5420a.f5425b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f5420a.f5425b, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.c0 f5430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5434e;

        j(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
            this.f5430a = c0Var;
            this.f5431b = i10;
            this.f5432c = i11;
            this.f5433d = i12;
            this.f5434e = i13;
        }
    }

    private void T(RecyclerView.c0 c0Var) {
        View view = c0Var.f5217a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f5394q.add(c0Var);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(c0Var, viewPropertyAnimatorAnimate, view)).start();
    }

    private void W(List list, RecyclerView.c0 c0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, c0Var) && iVar.f5424a == null && iVar.f5425b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.c0 c0Var = iVar.f5424a;
        if (c0Var != null) {
            Y(iVar, c0Var);
        }
        RecyclerView.c0 c0Var2 = iVar.f5425b;
        if (c0Var2 != null) {
            Y(iVar, c0Var2);
        }
    }

    private boolean Y(i iVar, RecyclerView.c0 c0Var) {
        boolean z10 = false;
        if (iVar.f5425b == c0Var) {
            iVar.f5425b = null;
        } else {
            if (iVar.f5424a != c0Var) {
                return false;
            }
            iVar.f5424a = null;
            z10 = true;
        }
        c0Var.f5217a.setAlpha(1.0f);
        c0Var.f5217a.setTranslationX(0.0f);
        c0Var.f5217a.setTranslationY(0.0f);
        C(c0Var, z10);
        return true;
    }

    private void Z(RecyclerView.c0 c0Var) {
        if (f5384s == null) {
            f5384s = new ValueAnimator().getInterpolator();
        }
        c0Var.f5217a.animate().setInterpolator(f5384s);
        j(c0Var);
    }

    void Q(RecyclerView.c0 c0Var) {
        View view = c0Var.f5217a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f5392o.add(c0Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(c0Var, view, viewPropertyAnimatorAnimate)).start();
    }

    void R(i iVar) {
        RecyclerView.c0 c0Var = iVar.f5424a;
        View view = c0Var == null ? null : c0Var.f5217a;
        RecyclerView.c0 c0Var2 = iVar.f5425b;
        View view2 = c0Var2 != null ? c0Var2.f5217a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f5395r.add(iVar.f5424a);
            duration.translationX(iVar.f5428e - iVar.f5426c);
            duration.translationY(iVar.f5429f - iVar.f5427d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f5395r.add(iVar.f5425b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void S(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
        View view = c0Var.f5217a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f5393p.add(c0Var);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(c0Var, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.c0) list.get(size)).f5217a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.c0 c0Var, List list) {
        return !list.isEmpty() || super.g(c0Var, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j(RecyclerView.c0 c0Var) {
        View view = c0Var.f5217a;
        view.animate().cancel();
        int size = this.f5387j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f5387j.get(size)).f5430a == c0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(c0Var);
                this.f5387j.remove(size);
            }
        }
        W(this.f5388k, c0Var);
        if (this.f5385h.remove(c0Var)) {
            view.setAlpha(1.0f);
            G(c0Var);
        }
        if (this.f5386i.remove(c0Var)) {
            view.setAlpha(1.0f);
            A(c0Var);
        }
        for (int size2 = this.f5391n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f5391n.get(size2);
            W(arrayList, c0Var);
            if (arrayList.isEmpty()) {
                this.f5391n.remove(size2);
            }
        }
        for (int size3 = this.f5390m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f5390m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList2.get(size4)).f5430a == c0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(c0Var);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f5390m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f5389l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f5389l.get(size5);
            if (arrayList3.remove(c0Var)) {
                view.setAlpha(1.0f);
                A(c0Var);
                if (arrayList3.isEmpty()) {
                    this.f5389l.remove(size5);
                }
            }
        }
        this.f5394q.remove(c0Var);
        this.f5392o.remove(c0Var);
        this.f5395r.remove(c0Var);
        this.f5393p.remove(c0Var);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k() {
        int size = this.f5387j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f5387j.get(size);
            View view = jVar.f5430a.f5217a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f5430a);
            this.f5387j.remove(size);
        }
        for (int size2 = this.f5385h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.c0) this.f5385h.get(size2));
            this.f5385h.remove(size2);
        }
        int size3 = this.f5386i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.c0 c0Var = (RecyclerView.c0) this.f5386i.get(size3);
            c0Var.f5217a.setAlpha(1.0f);
            A(c0Var);
            this.f5386i.remove(size3);
        }
        for (int size4 = this.f5388k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f5388k.get(size4));
        }
        this.f5388k.clear();
        if (p()) {
            for (int size5 = this.f5390m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f5390m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f5430a.f5217a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f5430a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f5390m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f5389l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f5389l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.c0 c0Var2 = (RecyclerView.c0) arrayList2.get(size8);
                    c0Var2.f5217a.setAlpha(1.0f);
                    A(c0Var2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f5389l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f5391n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f5391n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f5391n.remove(arrayList3);
                    }
                }
            }
            U(this.f5394q);
            U(this.f5393p);
            U(this.f5392o);
            U(this.f5395r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean p() {
        return (this.f5386i.isEmpty() && this.f5388k.isEmpty() && this.f5387j.isEmpty() && this.f5385h.isEmpty() && this.f5393p.isEmpty() && this.f5394q.isEmpty() && this.f5392o.isEmpty() && this.f5395r.isEmpty() && this.f5390m.isEmpty() && this.f5389l.isEmpty() && this.f5391n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u() {
        boolean zIsEmpty = this.f5385h.isEmpty();
        boolean zIsEmpty2 = this.f5387j.isEmpty();
        boolean zIsEmpty3 = this.f5388k.isEmpty();
        boolean zIsEmpty4 = this.f5386i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = this.f5385h.iterator();
        while (it.hasNext()) {
            T((RecyclerView.c0) it.next());
        }
        this.f5385h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f5387j);
            this.f5390m.add(arrayList);
            this.f5387j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                u0.h0(((j) arrayList.get(0)).f5430a.f5217a, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f5388k);
            this.f5391n.add(arrayList2);
            this.f5388k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                u0.h0(((i) arrayList2.get(0)).f5424a.f5217a, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f5386i);
        this.f5389l.add(arrayList3);
        this.f5386i.clear();
        RunnableC0084c runnableC0084c = new RunnableC0084c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            runnableC0084c.run();
        } else {
            u0.h0(((RecyclerView.c0) arrayList3.get(0)).f5217a, runnableC0084c, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.n
    public boolean w(RecyclerView.c0 c0Var) {
        Z(c0Var);
        c0Var.f5217a.setAlpha(0.0f);
        this.f5386i.add(c0Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean x(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2, int i10, int i11, int i12, int i13) {
        if (c0Var == c0Var2) {
            return y(c0Var, i10, i11, i12, i13);
        }
        float translationX = c0Var.f5217a.getTranslationX();
        float translationY = c0Var.f5217a.getTranslationY();
        float alpha = c0Var.f5217a.getAlpha();
        Z(c0Var);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        c0Var.f5217a.setTranslationX(translationX);
        c0Var.f5217a.setTranslationY(translationY);
        c0Var.f5217a.setAlpha(alpha);
        if (c0Var2 != null) {
            Z(c0Var2);
            c0Var2.f5217a.setTranslationX(-i14);
            c0Var2.f5217a.setTranslationY(-i15);
            c0Var2.f5217a.setAlpha(0.0f);
        }
        this.f5388k.add(new i(c0Var, c0Var2, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean y(RecyclerView.c0 c0Var, int i10, int i11, int i12, int i13) {
        View view = c0Var.f5217a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) c0Var.f5217a.getTranslationY());
        Z(c0Var);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            E(c0Var);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f5387j.add(new j(c0Var, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean z(RecyclerView.c0 c0Var) {
        Z(c0Var);
        this.f5385h.add(c0Var);
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.c0 f5424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.c0 f5425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5429f;

        private i(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2) {
            this.f5424a = c0Var;
            this.f5425b = c0Var2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f5424a + ", newHolder=" + this.f5425b + ", fromX=" + this.f5426c + ", fromY=" + this.f5427d + ", toX=" + this.f5428e + ", toY=" + this.f5429f + '}';
        }

        i(RecyclerView.c0 c0Var, RecyclerView.c0 c0Var2, int i10, int i11, int i12, int i13) {
            this(c0Var, c0Var2);
            this.f5426c = i10;
            this.f5427d = i11;
            this.f5428e = i12;
            this.f5429f = i13;
        }
    }
}
