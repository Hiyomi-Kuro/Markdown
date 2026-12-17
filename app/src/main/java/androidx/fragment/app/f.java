package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import f4.i0;
import f4.u0;
import f4.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends f0 {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f4355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private k.a f4357e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(f0.c cVar, z3.e eVar, boolean z10) {
            super(cVar, eVar);
            m9.t.e(cVar, "operation");
            m9.t.e(eVar, "signal");
            this.f4355c = z10;
        }

        public final k.a e(Context context) {
            m9.t.e(context, "context");
            if (this.f4356d) {
                return this.f4357e;
            }
            k.a aVarB = k.b(context, b().h(), b().g() == f0.c.b.VISIBLE, this.f4355c);
            this.f4357e = aVarB;
            this.f4356d = true;
            return aVarB;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f0.c f4358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z3.e f4359b;

        public b(f0.c cVar, z3.e eVar) {
            m9.t.e(cVar, "operation");
            m9.t.e(eVar, "signal");
            this.f4358a = cVar;
            this.f4359b = eVar;
        }

        public final void a() {
            this.f4358a.f(this.f4359b);
        }

        public final f0.c b() {
            return this.f4358a;
        }

        public final z3.e c() {
            return this.f4359b;
        }

        public final boolean d() {
            f0.c.b.a aVar = f0.c.b.f4391p;
            View view = this.f4358a.h().X;
            m9.t.d(view, "operation.fragment.mView");
            f0.c.b bVarA = aVar.a(view);
            f0.c.b bVarG = this.f4358a.g();
            if (bVarA == bVarG) {
                return true;
            }
            f0.c.b bVar = f0.c.b.VISIBLE;
            return (bVarA == bVar || bVarG == bVar) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f4360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f4361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f4362e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(f0.c cVar, z3.e eVar, boolean z10, boolean z11) {
            super(cVar, eVar);
            Object objN;
            m9.t.e(cVar, "operation");
            m9.t.e(eVar, "signal");
            f0.c.b bVarG = cVar.g();
            f0.c.b bVar = f0.c.b.VISIBLE;
            if (bVarG == bVar) {
                androidx.fragment.app.i iVarH = cVar.h();
                objN = z10 ? iVarH.L() : iVarH.u();
            } else {
                androidx.fragment.app.i iVarH2 = cVar.h();
                objN = z10 ? iVarH2.N() : iVarH2.y();
            }
            this.f4360c = objN;
            this.f4361d = cVar.g() == bVar ? z10 ? cVar.h().m() : cVar.h().l() : true;
            this.f4362e = z11 ? z10 ? cVar.h().P() : cVar.h().O() : null;
        }

        private final a0 f(Object obj) {
            if (obj == null) {
                return null;
            }
            a0 a0Var = y.f4612b;
            if (a0Var != null && a0Var.e(obj)) {
                return a0Var;
            }
            a0 a0Var2 = y.f4613c;
            if (a0Var2 != null && a0Var2.e(obj)) {
                return a0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().h() + " is not a valid framework Transition or AndroidX Transition");
        }

        public final a0 e() {
            a0 a0VarF = f(this.f4360c);
            a0 a0VarF2 = f(this.f4362e);
            if (a0VarF == null || a0VarF2 == null || a0VarF == a0VarF2) {
                return a0VarF == null ? a0VarF2 : a0VarF;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().h() + " returned Transition " + this.f4360c + " which uses a different Transition  type than its shared element transition " + this.f4362e).toString());
        }

        public final Object g() {
            return this.f4362e;
        }

        public final Object h() {
            return this.f4360c;
        }

        public final boolean i() {
            return this.f4362e != null;
        }

        public final boolean j() {
            return this.f4361d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Collection f4363q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Collection collection) {
            super(1);
            this.f4363q = collection;
        }

        public final Boolean a(Map.Entry entry) {
            m9.t.e(entry, "entry");
            return Boolean.valueOf(z8.u.V(this.f4363q, u0.L((View) entry.getValue())));
        }

        @Override // l9.l
        public final Object m(Object value) {
            return a((Map.Entry) value);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f4364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f0.c f4367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a f4368e;

        e(f owner, View view, boolean z10, f0.c cVar, a aVar) {
            this.f4364a = owner;
            this.f4365b = view;
            this.f4366c = z10;
            this.f4367d = cVar;
            this.f4368e = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m9.t.e(animator, "anim");
            this.f4364a.q().endViewTransition(this.f4365b);
            if (this.f4366c) {
                f0.c.b bVarG = this.f4367d.g();
                View view = this.f4365b;
                m9.t.d(view, "viewToAnimate");
                bVarG.f(view);
            }
            this.f4368e.a();
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f4367d + " has ended.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class AnimationAnimationListenerC0064f implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0.c f4369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f4370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f4371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a f4372d;

        AnimationAnimationListenerC0064f(f0.c cVar, f fVar, View view, a aVar) {
            this.f4369a = cVar;
            this.f4370b = fVar;
            this.f4371c = view;
            this.f4372d = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(f fVar, View view, a aVar) {
            m9.t.e(fVar, "this$0");
            m9.t.e(aVar, "$animationInfo");
            fVar.q().endViewTransition(view);
            aVar.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            m9.t.e(animation, "animation");
            ViewGroup viewGroupQ = this.f4370b.q();
            final f fVar = this.f4370b;
            final View view = this.f4371c;
            final a aVar = this.f4372d;
            viewGroupQ.post(new Runnable() { // from class: androidx.fragment.app.g
                @Override // java.lang.Runnable
                public final void run() {
                    f.AnimationAnimationListenerC0064f.b(fVar, view, aVar);
                }
            });
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f4369a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            m9.t.e(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            m9.t.e(animation, "animation");
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f4369a + " has reached onAnimationStart.");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup viewGroup) {
        super(viewGroup);
        m9.t.e(viewGroup, "container");
    }

    private final void D(f0.c cVar) {
        View view = cVar.h().X;
        f0.c.b bVarG = cVar.g();
        m9.t.d(view, "view");
        bVarG.f(view);
    }

    private final void E(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (y0.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                m9.t.d(childAt, "child");
                E(arrayList, childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(List list, f0.c cVar, f fVar) {
        m9.t.e(list, "$awaitingContainerChanges");
        m9.t.e(cVar, "$operation");
        m9.t.e(fVar, "this$0");
        if (list.contains(cVar)) {
            list.remove(cVar);
            fVar.D(cVar);
        }
    }

    private final void G(Map map, View view) {
        String strL = u0.L(view);
        if (strL != null) {
            map.put(strL, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    m9.t.d(childAt, "child");
                    G(map, childAt);
                }
            }
        }
    }

    private final void H(migration.probe.alias.__NativeAliasFragmentMap aVar, Collection collection) {
        Set setEntrySet = aVar.entrySet();
        m9.t.d(setEntrySet, "entries");
        z8.u.I(setEntrySet, new d(collection));
    }

    private final void I(List list, List list2, boolean z10, Map map) {
        Context context = q().getContext();
        ArrayList<a> arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.d()) {
                aVar.a();
            } else {
                m9.t.d(context, "context");
                k.a aVarE = aVar.e(context);
                if (aVarE == null) {
                    aVar.a();
                } else {
                    final Animator animator = aVarE.f4484b;
                    if (animator == null) {
                        arrayList.add(aVar);
                    } else {
                        final f0.c cVarB = aVar.b();
                        androidx.fragment.app.i iVarH = cVarB.h();
                        if (m9.t.a(map.get(cVarB), Boolean.TRUE)) {
                            if (androidx.fragment.app.q.F0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + iVarH + " as this Fragment was involved in a Transition.");
                            }
                            aVar.a();
                        } else {
                            boolean z12 = cVarB.g() == f0.c.b.GONE;
                            if (z12) {
                                list2.remove(cVarB);
                            }
                            View view = iVarH.X;
                            q().startViewTransition(view);
                            animator.addListener(new e(this, view, z12, cVarB, aVar));
                            animator.setTarget(view);
                            animator.start();
                            if (androidx.fragment.app.q.F0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + cVarB + " has started.");
                            }
                            aVar.c().b(new z3.e.a() { // from class: w4.b
                                @Override // z3.e.a
                                public final void onCancel() {
                                    androidx.fragment.app.f.J(animator, cVarB);
                                }
                            });
                            z11 = true;
                        }
                    }
                }
            }
        }
        for (final a aVar2 : arrayList) {
            final f0.c cVarB2 = aVar2.b();
            androidx.fragment.app.i iVarH2 = cVarB2.h();
            if (z10) {
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + iVarH2 + " as Animations cannot run alongside Transitions.");
                }
                aVar2.a();
            } else if (z11) {
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + iVarH2 + " as Animations cannot run alongside Animators.");
                }
                aVar2.a();
            } else {
                final View view2 = iVarH2.X;
                m9.t.d(context, "context");
                k.a aVarE2 = aVar2.e(context);
                if (aVarE2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Animation animation = aVarE2.f4483a;
                if (animation == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (cVarB2.g() != f0.c.b.REMOVED) {
                    view2.startAnimation(animation);
                    aVar2.a();
                } else {
                    q().startViewTransition(view2);
                    k.b bVar = new k.b(animation, q(), view2);
                    bVar.setAnimationListener(new AnimationAnimationListenerC0064f(cVarB2, this, view2, aVar2));
                    view2.startAnimation(bVar);
                    if (androidx.fragment.app.q.F0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + cVarB2 + " has started.");
                    }
                }
                aVar2.c().b(new z3.e.a() { // from class: androidx.fragment.app.d
                    @Override // z3.e.a
                    public final void onCancel() {
                        f.K(view2, f.this, aVar2, cVarB2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Animator animator, f0.c cVar) {
        m9.t.e(cVar, "$operation");
        animator.end();
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Animator from operation " + cVar + " has been canceled.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(View view, f fVar, a aVar, f0.c cVar) {
        m9.t.e(fVar, "this$0");
        m9.t.e(aVar, "$animationInfo");
        m9.t.e(cVar, "$operation");
        view.clearAnimation();
        fVar.q().endViewTransition(view);
        aVar.a();
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Animation from operation " + cVar + " has been cancelled.");
        }
    }

    private final Map L(List list, List list2, final boolean z10, final f0.c cVar, f0.c cVar2) {
        Object obj;
        View view;
        String str;
        String str2;
        Object obj2;
        String str3;
        Object obj3;
        View view2;
        Object obj4;
        ArrayList arrayList;
        Object obj5;
        f0.c cVar3;
        y8.v vVarA;
        int i10;
        f fVar = this;
        f0.c cVar4 = cVar2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj6 : list) {
            if (!((c) obj6).d()) {
                arrayList2.add(obj6);
            }
        }
        ArrayList<c> arrayList3 = new ArrayList();
        for (Object obj7 : arrayList2) {
            if (((c) obj7).e() != null) {
                arrayList3.add((c) obj7);
            }
        }
        a0 a0Var = null;
        for (c cVar5 : arrayList3) {
            a0 a0VarE = cVar5.e();
            if (a0Var != null && a0VarE != a0Var) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + cVar5.b().h() + " returned Transition " + cVar5.h() + " which uses a different Transition type than other Fragments.").toString());
            }
            a0Var = a0VarE;
        }
        if (a0Var == null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c cVar6 = (c) it.next();
                linkedHashMap.put(cVar6.b(), Boolean.FALSE);
                cVar6.a();
            }
            return linkedHashMap;
        }
        View view4 = new View(fVar.q().getContext());
        final Rect rect = new Rect();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        migration.probe.alias.__NativeAliasFragmentMap aVar = new migration.probe.alias.__NativeAliasFragmentMap();
        Iterator it2 = list.iterator();
        Object obj8 = null;
        View view5 = null;
        boolean z11 = false;
        while (true) {
            obj = obj8;
            view = view5;
            str = "FragmentManager";
            if (!it2.hasNext()) {
                break;
            }
            c cVar7 = (c) it2.next();
            if (!cVar7.i() || cVar == null || cVar4 == null) {
                view4 = view4;
                arrayList4 = arrayList4;
                linkedHashMap = linkedHashMap;
                arrayList5 = arrayList5;
                obj8 = obj;
                view5 = view;
                aVar = aVar;
            } else {
                Object objU = a0Var.u(a0Var.f(cVar7.g()));
                ArrayList arrayListQ = cVar4.h().Q();
                m9.t.d(arrayListQ, "lastIn.fragment.sharedElementSourceNames");
                ArrayList arrayListQ2 = cVar.h().Q();
                m9.t.d(arrayListQ2, "firstOut.fragment.sharedElementSourceNames");
                ArrayList arrayListR = cVar.h().R();
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                m9.t.d(arrayListR, "firstOut.fragment.sharedElementTargetNames");
                int size = arrayListR.size();
                View view6 = view4;
                int i11 = 0;
                while (i11 < size) {
                    int i12 = size;
                    int iIndexOf = arrayListQ.indexOf(arrayListR.get(i11));
                    ArrayList arrayList6 = arrayListR;
                    if (iIndexOf != -1) {
                        arrayListQ.set(iIndexOf, arrayListQ2.get(i11));
                    }
                    i11++;
                    size = i12;
                    arrayListR = arrayList6;
                }
                ArrayList arrayListR2 = cVar4.h().R();
                m9.t.d(arrayListR2, "lastIn.fragment.sharedElementTargetNames");
                if (z10) {
                    cVar.h().v();
                    cVar4.h().z();
                    vVarA = y8.c0.a(null, null);
                } else {
                    cVar.h().z();
                    cVar4.h().v();
                    vVarA = y8.c0.a(null, null);
                }
                androidx.appcompat.app.g0.a(vVarA.a());
                androidx.appcompat.app.g0.a(vVarA.b());
                int i13 = 0;
                for (int size2 = arrayListQ.size(); i13 < size2; size2 = size2) {
                    aVar.put((String) arrayListQ.get(i13), (String) arrayListR2.get(i13));
                    i13++;
                }
                if (androidx.fragment.app.q.F0(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    for (Iterator it3 = arrayListR2.iterator(); it3.hasNext(); it3 = it3) {
                        Log.v("FragmentManager", "Name: " + ((String) it3.next()));
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    for (Iterator it4 = arrayListQ.iterator(); it4.hasNext(); it4 = it4) {
                        Log.v("FragmentManager", "Name: " + ((String) it4.next()));
                    }
                }
                migration.probe.alias.__NativeAliasFragmentMap aVar2 = new migration.probe.alias.__NativeAliasFragmentMap();
                View view7 = cVar.h().X;
                m9.t.d(view7, "firstOut.fragment.mView");
                fVar.G(aVar2, view7);
                aVar2.o(arrayListQ);
                aVar.o(aVar2.keySet());
                final migration.probe.alias.__NativeAliasFragmentMap aVar3 = new migration.probe.alias.__NativeAliasFragmentMap();
                View view8 = cVar4.h().X;
                m9.t.d(view8, "lastIn.fragment.mView");
                fVar.G(aVar3, view8);
                aVar3.o(arrayListR2);
                aVar3.o(aVar.values());
                y.c(aVar, aVar3);
                Set setKeySet = aVar.keySet();
                m9.t.d(setKeySet, "sharedElementNameMapping.keys");
                fVar.H(aVar2, setKeySet);
                Collection collectionValues = aVar.values();
                m9.t.d(collectionValues, "sharedElementNameMapping.values");
                fVar.H(aVar3, collectionValues);
                if (aVar.isEmpty()) {
                    arrayList4.clear();
                    arrayList5.clear();
                    view5 = view;
                    linkedHashMap = linkedHashMap2;
                    view4 = view6;
                    obj8 = null;
                } else {
                    migration.probe.alias.__NativeAliasFragmentMap aVar4 = aVar;
                    y.a(cVar4.h(), cVar.h(), z10, aVar2, true);
                    final f0.c lastInForPreDraw = cVar4;
                    final f0.c firstOutForPreDraw = cVar;
                    i0.a(fVar.q(), new Runnable() { // from class: w4.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.fragment.app.f.P(lastInForPreDraw, firstOutForPreDraw, z10, aVar3);
                        }
                    });
                    arrayList4.addAll(aVar2.values());
                    if (arrayListQ.isEmpty()) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        View view9 = (View) aVar2.get((String) arrayListQ.get(0));
                        a0Var.p(objU, view9);
                        view = view9;
                    }
                    arrayList5.addAll(aVar3.values());
                    final View sharedElementForPreDraw = arrayListR2.isEmpty() ? null : (View) aVar3.get((String) arrayListR2.get(i10));
                    if (sharedElementForPreDraw != null) {
                        final a0 transitionForPreDraw = a0Var;
                        i0.a(fVar.q(), new Runnable() { // from class: w4.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                androidx.fragment.app.f.M(transitionForPreDraw, sharedElementForPreDraw, rect);
                            }
                        });
                        z11 = true;
                    }
                    a0Var.s(objU, view6, arrayList4);
                    ArrayList arrayList7 = arrayList5;
                    a0Var.n(objU, null, null, null, null, objU, arrayList7);
                    Boolean bool = Boolean.TRUE;
                    linkedHashMap2.put(cVar, bool);
                    linkedHashMap2.put(cVar4, bool);
                    view4 = view6;
                    obj8 = objU;
                    linkedHashMap = linkedHashMap2;
                    arrayList5 = arrayList7;
                    view5 = view;
                    aVar = aVar4;
                    arrayList4 = arrayList4;
                }
            }
        }
        ArrayList arrayList8 = arrayList4;
        migration.probe.alias.__NativeAliasFragmentMap aVar5 = aVar;
        ArrayList arrayList9 = arrayList5;
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        View view10 = view4;
        ArrayList arrayList10 = new ArrayList();
        Iterator it5 = list.iterator();
        Object objK = null;
        Object objK2 = null;
        while (it5.hasNext()) {
            c cVar8 = (c) it5.next();
            if (cVar8.d()) {
                linkedHashMap3.put(cVar8.b(), Boolean.FALSE);
                cVar8.a();
            } else {
                Object objF = a0Var.f(cVar8.h());
                f0.c cVarB = cVar8.b();
                boolean z12 = obj != null && (cVarB == cVar || cVarB == cVar4);
                if (objF != null) {
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    final ArrayList arrayList11 = new ArrayList();
                    View view11 = cVarB.h().X;
                    ArrayList arrayList12 = arrayList8;
                    m9.t.d(view11, "operation.fragment.mView");
                    fVar.E(arrayList11, view11);
                    if (z12) {
                        if (cVarB == cVar) {
                            arrayList11.removeAll(z8.u.N0(arrayList12));
                        } else {
                            arrayList11.removeAll(z8.u.N0(arrayList9));
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        a0Var.a(objF, view10);
                        obj3 = objK;
                        obj2 = objF;
                        obj5 = objK2;
                        cVar3 = cVarB;
                        str3 = str;
                        view = view;
                        linkedHashMap3 = linkedHashMap4;
                        view2 = view10;
                        obj4 = obj;
                        arrayList = arrayList9;
                    } else {
                        a0Var.b(objF, arrayList11);
                        Object obj9 = objK;
                        obj2 = objF;
                        str3 = str;
                        view = view;
                        linkedHashMap3 = linkedHashMap4;
                        obj3 = obj9;
                        view2 = view10;
                        obj4 = obj;
                        arrayList = arrayList9;
                        obj5 = objK2;
                        a0Var.n(obj2, objF, arrayList11, null, null, null, null);
                        if (cVarB.g() == f0.c.b.GONE) {
                            cVar3 = cVarB;
                            list2.remove(cVar3);
                            ArrayList arrayList13 = new ArrayList(arrayList11);
                            arrayList13.remove(cVar3.h().X);
                            a0Var.m(obj2, cVar3.h().X, arrayList13);
                            i0.a(q(), new Runnable() { // from class: w4.e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    androidx.fragment.app.f.N(arrayList11);
                                }
                            });
                        } else {
                            cVar3 = cVarB;
                        }
                    }
                    if (cVar3.g() == f0.c.b.VISIBLE) {
                        arrayList10.addAll(arrayList11);
                        if (z11) {
                            a0Var.o(obj2, rect);
                        }
                    } else {
                        a0Var.p(obj2, view);
                    }
                    linkedHashMap3.put(cVar3, Boolean.TRUE);
                    if (cVar8.j()) {
                        objK = a0Var.k(obj3, obj2, null);
                        objK2 = obj5;
                    } else {
                        objK2 = a0Var.k(obj5, obj2, null);
                        objK = obj3;
                    }
                    arrayList9 = arrayList;
                    arrayList8 = arrayList12;
                    str = str3;
                    fVar = this;
                    cVar4 = cVar2;
                    obj = obj4;
                    view10 = view2;
                } else if (!z12) {
                    linkedHashMap3.put(cVarB, Boolean.FALSE);
                    cVar8.a();
                }
            }
        }
        ArrayList arrayList14 = arrayList8;
        LinkedHashMap linkedHashMap5 = linkedHashMap3;
        String str4 = str;
        Object obj10 = obj;
        ArrayList arrayList15 = arrayList9;
        Object objJ = a0Var.j(objK, objK2, obj10);
        if (objJ == null) {
            return linkedHashMap5;
        }
        ArrayList<c> arrayList16 = new ArrayList();
        for (Object obj11 : list) {
            if (!((c) obj11).d()) {
                arrayList16.add((c) obj11);
            }
        }
        for (final c cVar9 : arrayList16) {
            Object objH = cVar9.h();
            final f0.c cVarB2 = cVar9.b();
            boolean z13 = obj10 != null && (cVarB2 == cVar || cVarB2 == cVar2);
            if (objH == null && !z13) {
                str2 = str4;
            } else if (u0.T(q())) {
                str2 = str4;
                a0Var.q(cVar9.b().h(), objJ, cVar9.c(), new Runnable() { // from class: androidx.fragment.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        f.O(cVar9, cVarB2);
                    }
                });
            } else {
                if (androidx.fragment.app.q.F0(2)) {
                    str2 = str4;
                    Log.v(str2, "SpecialEffectsController: Container " + q() + " has not been laid out. Completing operation " + cVarB2);
                } else {
                    str2 = str4;
                }
                cVar9.a();
            }
            str4 = str2;
        }
        String str5 = str4;
        if (!u0.T(q())) {
            return linkedHashMap5;
        }
        y.d(arrayList10, 4);
        ArrayList arrayListL = a0Var.l(arrayList15);
        if (androidx.fragment.app.q.F0(2)) {
            Log.v(str5, ">>>>> Beginning transition <<<<<");
            Log.v(str5, ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object obj12 : arrayList14) {
                m9.t.d(obj12, "sharedElementFirstOutViews");
                View view12 = (View) obj12;
                Log.v(str5, "View: " + view12 + " Name: " + u0.L(view12));
            }
            Log.v(str5, ">>>>> SharedElementLastInViews <<<<<");
            for (Object obj13 : arrayList15) {
                m9.t.d(obj13, "sharedElementLastInViews");
                View view13 = (View) obj13;
                Log.v(str5, "View: " + view13 + " Name: " + u0.L(view13));
            }
        }
        a0Var.c(q(), objJ);
        a0Var.r(q(), arrayList14, arrayList15, arrayListL, aVar5);
        y.d(arrayList10, 0);
        a0Var.t(obj10, arrayList14, arrayList15);
        return linkedHashMap5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(a0 a0Var, View view, Rect rect) {
        m9.t.e(a0Var, "$impl");
        m9.t.e(rect, "$lastInEpicenterRect");
        a0Var.h(view, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ArrayList arrayList) {
        m9.t.e(arrayList, "$transitioningViews");
        y.d(arrayList, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(c cVar, f0.c cVar2) {
        m9.t.e(cVar, "$transitionInfo");
        m9.t.e(cVar2, "$operation");
        cVar.a();
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Transition for operation " + cVar2 + " has completed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(f0.c cVar, f0.c cVar2, boolean z10, migration.probe.alias.__NativeAliasFragmentMap aVar) {
        m9.t.e(aVar, "$lastInViews");
        y.a(cVar.h(), cVar2.h(), z10, aVar, false);
    }

    private final void Q(List list) {
        androidx.fragment.app.i iVarH = ((f0.c) z8.u.m0(list)).h();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f0.c cVar = (f0.c) it.next();
            cVar.h().f4418a0.f4464c = iVarH.f4418a0.f4464c;
            cVar.h().f4418a0.f4465d = iVarH.f4418a0.f4465d;
            cVar.h().f4418a0.f4466e = iVarH.f4418a0.f4466e;
            cVar.h().f4418a0.f4467f = iVarH.f4418a0.f4467f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    @Override // androidx.fragment.app.f0
    public void j(List list, boolean z10) {
        Object obj;
        Object next;
        m9.t.e(list, "operations");
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            f0.c cVar = (f0.c) next;
            f0.c.b.a aVar = f0.c.b.f4391p;
            View view = cVar.h().X;
            m9.t.d(view, "operation.fragment.mView");
            f0.c.b bVarA = aVar.a(view);
            f0.c.b bVar = f0.c.b.VISIBLE;
            if (bVarA == bVar && cVar.g() != bVar) {
                break;
            }
        }
        f0.c cVar2 = (f0.c) next;
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            f0.c cVar3 = (f0.c) objPrevious;
            f0.c.b.a aVar2 = f0.c.b.f4391p;
            View view2 = cVar3.h().X;
            m9.t.d(view2, "operation.fragment.mView");
            f0.c.b bVarA2 = aVar2.a(view2);
            f0.c.b bVar2 = f0.c.b.VISIBLE;
            if (bVarA2 != bVar2 && cVar3.g() == bVar2) {
                obj = objPrevious;
                break;
            }
        }
        f0.c cVar4 = (f0.c) obj;
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Executing operations from " + cVar2 + " to " + cVar4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final List listL0 = z8.u.L0(list);
        Q(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final f0.c cVar5 = (f0.c) it2.next();
            z3.e eVar = new z3.e();
            cVar5.l(eVar);
            arrayList.add(new a(cVar5, eVar, z10));
            z3.e eVar2 = new z3.e();
            cVar5.l(eVar2);
            boolean z11 = false;
            if (z10) {
                if (cVar5 == cVar2) {
                    z11 = true;
                }
            } else if (cVar5 == cVar4) {
                z11 = true;
            }
            arrayList2.add(new c(cVar5, eVar2, z10, z11));
            cVar5.c(new Runnable() { // from class: w4.a
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.fragment.app.f.F(listL0, cVar5, androidx.fragment.app.f.this);
                }
            });
        }
        Map mapL = L(arrayList2, listL0, z10, cVar2, cVar4);
        I(arrayList, listL0, mapL.containsValue(Boolean.TRUE), mapL);
        Iterator it3 = listL0.iterator();
        while (it3.hasNext()) {
            D((f0.c) it3.next());
        }
        listL0.clear();
        if (androidx.fragment.app.q.F0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + cVar2 + " to " + cVar4);
        }
    }
}
