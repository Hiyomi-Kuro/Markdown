package g6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import f4.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l implements Cloneable {
    private static final int[] U = {2, 1, 3, 4};
    private static final g V = new a();
    private static ThreadLocal W = new ThreadLocal();
    private ArrayList I;
    private ArrayList J;
    private e R;
    private p.a S;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f10808p = getClass().getName();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f10809q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f10810r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TimeInterpolator f10811s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    ArrayList f10812t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    ArrayList f10813u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ArrayList f10814v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ArrayList f10815w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ArrayList f10816x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList f10817y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ArrayList f10818z = null;
    private ArrayList A = null;
    private ArrayList B = null;
    private ArrayList C = null;
    private ArrayList D = null;
    private t E = new t();
    private t F = new t();
    __NativeAlias_p_f6f0e8 G = null;
    private int[] H = U;
    boolean K = false;
    ArrayList L = new ArrayList();
    private int M = 0;
    private boolean N = false;
    private boolean O = false;
    private ArrayList P = null;
    private ArrayList Q = new ArrayList();
    private g T = V;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends g {
        a() {
        }

        @Override // g6.g
        public Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p.a f10819a;

        b(p.a aVar) {
            this.f10819a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10819a.remove(animator);
            l.this.L.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            l.this.L.add(animator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            l.this.r();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f10822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f10823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        s f10824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        o0 f10825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l f10826e;

        d(View view, String str, l lVar, o0 o0Var, s sVar) {
            this.f10822a = view;
            this.f10823b = str;
            this.f10824c = sVar;
            this.f10825d = o0Var;
            this.f10826e = lVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class e {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface f {
        void a(l lVar);

        void b(l lVar);

        void c(l lVar);

        void d(l lVar);

        void e(l lVar);
    }

    private static boolean J(s sVar, s sVar2, String str) {
        Object obj = sVar.f10861a.get(str);
        Object obj2 = sVar2.f10861a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void K(p.a aVar, p.a aVar2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) sparseArray.valueAt(i10);
            if (view2 != null && I(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && I(view)) {
                s sVar = (s) aVar.get(view2);
                s sVar2 = (s) aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.I.add(sVar);
                    this.J.add(sVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void L(p.a aVar, p.a aVar2) {
        s sVar;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View view = (View) aVar.f(size);
            if (view != null && I(view) && (sVar = (s) aVar2.remove(view)) != null && I(sVar.f10862b)) {
                this.I.add((s) aVar.h(size));
                this.J.add(sVar);
            }
        }
    }

    private void M(p.a aVar, p.a aVar2, p.x xVar, p.x xVar2) {
        View view;
        int iO = xVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            View view2 = (View) xVar.p(i10);
            if (view2 != null && I(view2) && (view = (View) xVar2.f(xVar.k(i10))) != null && I(view)) {
                s sVar = (s) aVar.get(view2);
                s sVar2 = (s) aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.I.add(sVar);
                    this.J.add(sVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void N(p.a aVar, p.a aVar2, p.a aVar3, p.a aVar4) {
        View view;
        int size = aVar3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) aVar3.j(i10);
            if (view2 != null && I(view2) && (view = (View) aVar4.get(aVar3.f(i10))) != null && I(view)) {
                s sVar = (s) aVar.get(view2);
                s sVar2 = (s) aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.I.add(sVar);
                    this.J.add(sVar2);
                    aVar.remove(view2);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void O(t tVar, t tVar2) {
        p.a aVar = new p.a(tVar.f10864a);
        p.a aVar2 = new p.a(tVar2.f10864a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.H;
            if (i10 >= iArr.length) {
                c(aVar, aVar2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                L(aVar, aVar2);
            } else if (i11 == 2) {
                N(aVar, aVar2, tVar.f10867d, tVar2.f10867d);
            } else if (i11 == 3) {
                K(aVar, aVar2, tVar.f10865b, tVar2.f10865b);
            } else if (i11 == 4) {
                M(aVar, aVar2, tVar.f10866c, tVar2.f10866c);
            }
            i10++;
        }
    }

    private void U(Animator animator, p.a aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            f(animator);
        }
    }

    private void c(p.a aVar, p.a aVar2) {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            s sVar = (s) aVar.j(i10);
            if (I(sVar.f10862b)) {
                this.I.add(sVar);
                this.J.add(null);
            }
        }
        for (int i11 = 0; i11 < aVar2.size(); i11++) {
            s sVar2 = (s) aVar2.j(i11);
            if (I(sVar2.f10862b)) {
                this.J.add(sVar2);
                this.I.add(null);
            }
        }
    }

    private static void d(t tVar, View view, s sVar) {
        tVar.f10864a.put(view, sVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (tVar.f10865b.indexOfKey(id2) >= 0) {
                tVar.f10865b.put(id2, null);
            } else {
                tVar.f10865b.put(id2, view);
            }
        }
        String strL = u0.L(view);
        if (strL != null) {
            if (tVar.f10867d.containsKey(strL)) {
                tVar.f10867d.put(strL, null);
            } else {
                tVar.f10867d.put(strL, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f10866c.i(itemIdAtPosition) < 0) {
                    u0.x0(view, true);
                    tVar.f10866c.l(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) tVar.f10866c.f(itemIdAtPosition);
                if (view2 != null) {
                    u0.x0(view2, false);
                    tVar.f10866c.l(itemIdAtPosition, null);
                }
            }
        }
    }

    private void j(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList arrayList = this.f10816x;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList arrayList2 = this.f10817y;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f10818z;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (((Class) this.f10818z.get(i10)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    s sVar = new s(view);
                    if (z10) {
                        l(sVar);
                    } else {
                        i(sVar);
                    }
                    sVar.f10863c.add(this);
                    k(sVar);
                    if (z10) {
                        d(this.E, view, sVar);
                    } else {
                        d(this.F, view, sVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.B;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList arrayList5 = this.C;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.D;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (((Class) this.D.get(i11)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                j(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    private static p.a z() {
        p.a aVar = (p.a) W.get();
        if (aVar != null) {
            return aVar;
        }
        p.a aVar2 = new p.a();
        W.set(aVar2);
        return aVar2;
    }

    public long A() {
        return this.f10809q;
    }

    public List B() {
        return this.f10812t;
    }

    public List C() {
        return this.f10814v;
    }

    public List D() {
        return this.f10815w;
    }

    public List E() {
        return this.f10813u;
    }

    public String[] F() {
        return null;
    }

    public s G(View view, boolean z10) {
        __NativeAlias_p_f6f0e8 pVar = this.G;
        if (pVar != null) {
            return pVar.G(view, z10);
        }
        return (s) (z10 ? this.E : this.F).f10864a.get(view);
    }

    public boolean H(s sVar, s sVar2) {
        if (sVar != null && sVar2 != null) {
            String[] strArrF = F();
            if (strArrF != null) {
                for (String str : strArrF) {
                    if (J(sVar, sVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = sVar.f10861a.keySet().iterator();
                while (it.hasNext()) {
                    if (J(sVar, sVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean I(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id2 = view.getId();
        ArrayList arrayList3 = this.f10816x;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList arrayList4 = this.f10817y;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f10818z;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((Class) this.f10818z.get(i10)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.A != null && u0.L(view) != null && this.A.contains(u0.L(view))) {
            return false;
        }
        if ((this.f10812t.size() == 0 && this.f10813u.size() == 0 && (((arrayList = this.f10815w) == null || arrayList.isEmpty()) && ((arrayList2 = this.f10814v) == null || arrayList2.isEmpty()))) || this.f10812t.contains(Integer.valueOf(id2)) || this.f10813u.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f10814v;
        if (arrayList6 != null && arrayList6.contains(u0.L(view))) {
            return true;
        }
        if (this.f10815w != null) {
            for (int i11 = 0; i11 < this.f10815w.size(); i11++) {
                if (((Class) this.f10815w.get(i11)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void P(View view) {
        if (this.O) {
            return;
        }
        for (int size = this.L.size() - 1; size >= 0; size--) {
            g6.a.b((Animator) this.L.get(size));
        }
        ArrayList arrayList = this.P;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.P.clone();
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((f) arrayList2.get(i10)).e(this);
            }
        }
        this.N = true;
    }

    void Q(ViewGroup viewGroup) {
        d dVar;
        this.I = new ArrayList();
        this.J = new ArrayList();
        O(this.E, this.F);
        p.a aVarZ = z();
        int size = aVarZ.size();
        o0 o0VarD = a0.d(viewGroup);
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = (Animator) aVarZ.f(i10);
            if (animator != null && (dVar = (d) aVarZ.get(animator)) != null && dVar.f10822a != null && o0VarD.equals(dVar.f10825d)) {
                s sVar = dVar.f10824c;
                View view = dVar.f10822a;
                s sVarG = G(view, true);
                s sVarV = v(view, true);
                if (sVarG == null && sVarV == null) {
                    sVarV = (s) this.F.f10864a.get(view);
                }
                if ((sVarG != null || sVarV != null) && dVar.f10826e.H(sVar, sVarV)) {
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        aVarZ.remove(animator);
                    }
                }
            }
        }
        q(viewGroup, this.E, this.F, this.I, this.J);
        V();
    }

    public l R(f fVar) {
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            arrayList.remove(fVar);
            if (this.P.size() == 0) {
                this.P = null;
            }
        }
        return this;
    }

    public l S(View view) {
        this.f10813u.remove(view);
        return this;
    }

    public void T(View view) {
        if (this.N) {
            if (!this.O) {
                for (int size = this.L.size() - 1; size >= 0; size--) {
                    g6.a.c((Animator) this.L.get(size));
                }
                ArrayList arrayList = this.P;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.P.clone();
                    int size2 = arrayList2.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((f) arrayList2.get(i10)).b(this);
                    }
                }
            }
            this.N = false;
        }
    }

    protected void V() {
        c0();
        p.a aVarZ = z();
        for (Object item : this.Q) {
            Animator animator = (Animator) item;
            if (aVarZ.containsKey(animator)) {
                c0();
                U(animator, aVarZ);
            }
        }
        this.Q.clear();
        r();
    }

    public l W(long j10) {
        this.f10810r = j10;
        return this;
    }

    public void X(e eVar) {
        this.R = eVar;
    }

    public l Y(TimeInterpolator timeInterpolator) {
        this.f10811s = timeInterpolator;
        return this;
    }

    public void Z(g gVar) {
        if (gVar == null) {
            this.T = V;
        } else {
            this.T = gVar;
        }
    }

    public l a(f fVar) {
        if (this.P == null) {
            this.P = new ArrayList();
        }
        this.P.add(fVar);
        return this;
    }

    public void a0(o oVar) {
    }

    public l b(View view) {
        this.f10813u.add(view);
        return this;
    }

    public l b0(long j10) {
        this.f10809q = j10;
        return this;
    }

    protected void c0() {
        if (this.M == 0) {
            ArrayList arrayList = this.P;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((f) arrayList2.get(i10)).d(this);
                }
            }
            this.O = false;
        }
        this.M++;
    }

    String d0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f10810r != -1) {
            str2 = str2 + "dur(" + this.f10810r + ") ";
        }
        if (this.f10809q != -1) {
            str2 = str2 + "dly(" + this.f10809q + ") ";
        }
        if (this.f10811s != null) {
            str2 = str2 + "interp(" + this.f10811s + ") ";
        }
        if (this.f10812t.size() <= 0 && this.f10813u.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f10812t.size() > 0) {
            for (int i10 = 0; i10 < this.f10812t.size(); i10++) {
                if (i10 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f10812t.get(i10);
            }
        }
        if (this.f10813u.size() > 0) {
            for (int i11 = 0; i11 < this.f10813u.size(); i11++) {
                if (i11 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f10813u.get(i11);
            }
        }
        return str3 + ")";
    }

    protected void f(Animator animator) {
        if (animator == null) {
            r();
            return;
        }
        if (s() >= 0) {
            animator.setDuration(s());
        }
        if (A() >= 0) {
            animator.setStartDelay(A() + animator.getStartDelay());
        }
        if (u() != null) {
            animator.setInterpolator(u());
        }
        animator.addListener(new c());
        animator.start();
    }

    protected void g() {
        for (int size = this.L.size() - 1; size >= 0; size--) {
            ((Animator) this.L.get(size)).cancel();
        }
        ArrayList arrayList = this.P;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.P.clone();
        int size2 = arrayList2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ((f) arrayList2.get(i10)).a(this);
        }
    }

    public abstract void i(s sVar);

    void k(s sVar) {
    }

    public abstract void l(s sVar);

    void m(ViewGroup viewGroup, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        p.a aVar;
        n(z10);
        if ((this.f10812t.size() > 0 || this.f10813u.size() > 0) && (((arrayList = this.f10814v) == null || arrayList.isEmpty()) && ((arrayList2 = this.f10815w) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f10812t.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f10812t.get(i10)).intValue());
                if (viewFindViewById != null) {
                    s sVar = new s(viewFindViewById);
                    if (z10) {
                        l(sVar);
                    } else {
                        i(sVar);
                    }
                    sVar.f10863c.add(this);
                    k(sVar);
                    if (z10) {
                        d(this.E, viewFindViewById, sVar);
                    } else {
                        d(this.F, viewFindViewById, sVar);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f10813u.size(); i11++) {
                View view = (View) this.f10813u.get(i11);
                s sVar2 = new s(view);
                if (z10) {
                    l(sVar2);
                } else {
                    i(sVar2);
                }
                sVar2.f10863c.add(this);
                k(sVar2);
                if (z10) {
                    d(this.E, view, sVar2);
                } else {
                    d(this.F, view, sVar2);
                }
            }
        } else {
            j(viewGroup, z10);
        }
        if (z10 || (aVar = this.S) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add(this.E.f10867d.remove((String) this.S.f(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.E.f10867d.put((String) this.S.j(i13), view2);
            }
        }
    }

    void n(boolean z10) {
        if (z10) {
            this.E.f10864a.clear();
            this.E.f10865b.clear();
            this.E.f10866c.b();
        } else {
            this.F.f10864a.clear();
            this.F.f10865b.clear();
            this.F.f10866c.b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: o */
    public l clone() {
        try {
            l lVar = (l) super.clone();
            lVar.Q = new ArrayList();
            lVar.E = new t();
            lVar.F = new t();
            lVar.I = null;
            lVar.J = null;
            return lVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator p(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    protected void q(ViewGroup viewGroup, t tVar, t tVar2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        s sVar;
        View view2;
        Animator animator2;
        p.a aVarZ = z();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            s sVar2 = (s) arrayList.get(i10);
            s sVar3 = (s) arrayList2.get(i10);
            if (sVar2 != null && !sVar2.f10863c.contains(this)) {
                sVar2 = null;
            }
            if (sVar3 != null && !sVar3.f10863c.contains(this)) {
                sVar3 = null;
            }
            if ((sVar2 != null || sVar3 != null) && (sVar2 == null || sVar3 == null || H(sVar2, sVar3))) {
                Animator animatorP = p(viewGroup, sVar2, sVar3);
                if (animatorP != null) {
                    if (sVar3 != null) {
                        View view3 = sVar3.f10862b;
                        String[] strArrF = F();
                        if (strArrF != null && strArrF.length > 0) {
                            sVar = new s(view3);
                            s sVar4 = (s) tVar2.f10864a.get(view3);
                            if (sVar4 != null) {
                                int i11 = 0;
                                while (i11 < strArrF.length) {
                                    Map map = sVar.f10861a;
                                    String[] strArr = strArrF;
                                    String str = strArr[i11];
                                    map.put(str, sVar4.f10861a.get(str));
                                    i11++;
                                    strArrF = strArr;
                                }
                            }
                            int size2 = aVarZ.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorP;
                                    break;
                                }
                                d dVar = (d) aVarZ.get((Animator) aVarZ.f(i12));
                                if (dVar.f10824c != null && dVar.f10822a == view3) {
                                    view2 = view3;
                                    if (dVar.f10823b.equals(w()) && dVar.f10824c.equals(sVar)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i12++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorP;
                            sVar = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = sVar2.f10862b;
                        animator = animatorP;
                        sVar = null;
                    }
                    if (animator != null) {
                        aVarZ.put(animator, new d(view, w(), this, a0.d(viewGroup), sVar));
                        this.Q.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                Animator animator3 = (Animator) this.Q.get(sparseIntArray.keyAt(i13));
                animator3.setStartDelay((((long) sparseIntArray.valueAt(i13)) - LongCompanionObject.MAX_VALUE) + animator3.getStartDelay());
            }
        }
    }

    protected void r() {
        int i10 = this.M - 1;
        this.M = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.P;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.P.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((f) arrayList2.get(i11)).c(this);
                }
            }
            for (int i12 = 0; i12 < this.E.f10866c.o(); i12++) {
                View view = (View) this.E.f10866c.p(i12);
                if (view != null) {
                    u0.x0(view, false);
                }
            }
            for (int i13 = 0; i13 < this.F.f10866c.o(); i13++) {
                View view2 = (View) this.F.f10866c.p(i13);
                if (view2 != null) {
                    u0.x0(view2, false);
                }
            }
            this.O = true;
        }
    }

    public long s() {
        return this.f10810r;
    }

    public e t() {
        return this.R;
    }

    public String toString() {
        return d0("");
    }

    public TimeInterpolator u() {
        return this.f10811s;
    }

    s v(View view, boolean z10) {
        __NativeAlias_p_f6f0e8 pVar = this.G;
        if (pVar != null) {
            return pVar.v(view, z10);
        }
        ArrayList arrayList = z10 ? this.I : this.J;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            s sVar = (s) arrayList.get(i10);
            if (sVar == null) {
                return null;
            }
            if (sVar.f10862b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (s) (z10 ? this.J : this.I).get(i10);
        }
        return null;
    }

    public String w() {
        return this.f10808p;
    }

    public g x() {
        return this.T;
    }

    public o y() {
        return null;
    }
}
