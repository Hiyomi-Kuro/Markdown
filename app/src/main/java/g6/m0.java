package g6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0 extends l {
    private static final String[] Y = {"android:visibility:visibility", "android:visibility:parent"};
    private int X = 3;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f10829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f10830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f10831c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f10829a = viewGroup;
            this.f10830b = view;
            this.f10831c = view2;
        }

        @Override // g6.m, g6.l.f
        public void b(l lVar) {
            if (this.f10830b.getParent() == null) {
                x.a(this.f10829a).c(this.f10830b);
            } else {
                m0.this.g();
            }
        }

        @Override // g6.l.f
        public void c(l lVar) {
            this.f10831c.setTag(i.f10804a, null);
            x.a(this.f10829a).d(this.f10830b);
            lVar.R(this);
        }

        @Override // g6.m, g6.l.f
        public void e(l lVar) {
            x.a(this.f10829a).d(this.f10830b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b extends AnimatorListenerAdapter implements l.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f10833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f10835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f10836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f10837e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f10838f = false;

        b(View view, int i10, boolean z10) {
            this.f10833a = view;
            this.f10834b = i10;
            this.f10835c = (ViewGroup) view.getParent();
            this.f10836d = z10;
            g(true);
        }

        private void f() {
            if (!this.f10838f) {
                a0.h(this.f10833a, this.f10834b);
                ViewGroup viewGroup = this.f10835c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f10836d || this.f10837e == z10 || (viewGroup = this.f10835c) == null) {
                return;
            }
            this.f10837e = z10;
            x.c(viewGroup, z10);
        }

        @Override // g6.l.f
        public void a(l lVar) {
        }

        @Override // g6.l.f
        public void b(l lVar) {
            g(true);
        }

        @Override // g6.l.f
        public void c(l lVar) {
            f();
            lVar.R(this);
        }

        @Override // g6.l.f
        public void d(l lVar) {
        }

        @Override // g6.l.f
        public void e(l lVar) {
            g(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10838f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f10838f) {
                return;
            }
            a0.h(this.f10833a, this.f10834b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f10838f) {
                return;
            }
            a0.h(this.f10833a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f10839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f10840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f10843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f10844f;

        c() {
        }
    }

    private void e0(s sVar) {
        sVar.f10861a.put("android:visibility:visibility", Integer.valueOf(sVar.f10862b.getVisibility()));
        sVar.f10861a.put("android:visibility:parent", sVar.f10862b.getParent());
        int[] iArr = new int[2];
        sVar.f10862b.getLocationOnScreen(iArr);
        sVar.f10861a.put("android:visibility:screenLocation", iArr);
    }

    private c f0(s sVar, s sVar2) {
        c cVar = new c();
        cVar.f10839a = false;
        cVar.f10840b = false;
        if (sVar == null || !sVar.f10861a.containsKey("android:visibility:visibility")) {
            cVar.f10841c = -1;
            cVar.f10843e = null;
        } else {
            cVar.f10841c = ((Integer) sVar.f10861a.get("android:visibility:visibility")).intValue();
            cVar.f10843e = (ViewGroup) sVar.f10861a.get("android:visibility:parent");
        }
        if (sVar2 == null || !sVar2.f10861a.containsKey("android:visibility:visibility")) {
            cVar.f10842d = -1;
            cVar.f10844f = null;
        } else {
            cVar.f10842d = ((Integer) sVar2.f10861a.get("android:visibility:visibility")).intValue();
            cVar.f10844f = (ViewGroup) sVar2.f10861a.get("android:visibility:parent");
        }
        if (sVar != null && sVar2 != null) {
            int i10 = cVar.f10841c;
            int i11 = cVar.f10842d;
            if (i10 != i11 || cVar.f10843e != cVar.f10844f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        cVar.f10840b = false;
                        cVar.f10839a = true;
                        return cVar;
                    }
                    if (i11 == 0) {
                        cVar.f10840b = true;
                        cVar.f10839a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f10844f == null) {
                        cVar.f10840b = false;
                        cVar.f10839a = true;
                        return cVar;
                    }
                    if (cVar.f10843e == null) {
                        cVar.f10840b = true;
                        cVar.f10839a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (sVar == null && cVar.f10842d == 0) {
                cVar.f10840b = true;
                cVar.f10839a = true;
                return cVar;
            }
            if (sVar2 == null && cVar.f10841c == 0) {
                cVar.f10840b = false;
                cVar.f10839a = true;
            }
        }
        return cVar;
    }

    @Override // g6.l
    public String[] F() {
        return Y;
    }

    @Override // g6.l
    public boolean H(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f10861a.containsKey("android:visibility:visibility") != sVar.f10861a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarF0 = f0(sVar, sVar2);
        return cVarF0.f10839a && (cVarF0.f10841c == 0 || cVarF0.f10842d == 0);
    }

    public abstract Animator g0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    public Animator h0(ViewGroup viewGroup, s sVar, int i10, s sVar2, int i11) {
        if ((this.X & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f10862b.getParent();
            if (f0(v(view, false), G(view, false)).f10839a) {
                return null;
            }
        }
        return g0(viewGroup, sVar2.f10862b, sVar, sVar2);
    }

    @Override // g6.l
    public void i(s sVar) {
        e0(sVar);
    }

    public abstract Animator i0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator j0(ViewGroup viewGroup, s sVar, int i10, s sVar2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.X & 2) != 2 || sVar == null) {
            return null;
        }
        View view3 = sVar.f10862b;
        View viewA = sVar2 != null ? sVar2.f10862b : null;
        View view4 = (View) view3.getTag(i.f10804a);
        if (view4 != null) {
            view2 = null;
            z11 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewA = null;
                    view = null;
                    z10 = true;
                }
            } else if (i11 == 4 || view3 == viewA) {
                view = viewA;
                z10 = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z10 = true;
            }
            if (z10) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (f0(G(view5, true), v(view5, true)).f10839a) {
                            int id2 = view5.getId();
                            if (view5.getParent() != null || id2 == -1 || viewGroup.findViewById(id2) == null || !this.K) {
                            }
                        } else {
                            viewA = r.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z11 = false;
                }
                view2 = view;
                z11 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z11 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            a0.h(view2, 0);
            Animator animatorI0 = i0(viewGroup, view2, sVar, sVar2);
            if (animatorI0 == null) {
                a0.h(view2, visibility);
                return animatorI0;
            }
            b bVar = new b(view2, i11, true);
            animatorI0.addListener(bVar);
            g6.a.a(animatorI0, bVar);
            a(bVar);
            return animatorI0;
        }
        if (!z11) {
            int[] iArr = (int[]) sVar.f10861a.get("android:visibility:screenLocation");
            int i12 = iArr[0];
            int i13 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
            x.a(viewGroup).c(view4);
        }
        Animator animatorI1 = i0(viewGroup, view4, sVar, sVar2);
        if (!z11) {
            if (animatorI1 == null) {
                x.a(viewGroup).d(view4);
                return animatorI1;
            }
            view3.setTag(i.f10804a, view4);
            a(new a(viewGroup, view4, view3));
        }
        return animatorI1;
    }

    public void k0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.X = i10;
    }

    @Override // g6.l
    public void l(s sVar) {
        e0(sVar);
    }

    @Override // g6.l
    public Animator p(ViewGroup viewGroup, s sVar, s sVar2) {
        c cVarF0 = f0(sVar, sVar2);
        if (!cVarF0.f10839a) {
            return null;
        }
        if (cVarF0.f10843e == null && cVarF0.f10844f == null) {
            return null;
        }
        return cVarF0.f10840b ? h0(viewGroup, sVar, cVarF0.f10841c, sVar2, cVarF0.f10842d) : j0(viewGroup, sVar, cVarF0.f10841c, sVar2, cVarF0.f10842d);
    }
}
