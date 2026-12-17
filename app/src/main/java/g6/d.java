package g6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d extends m0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10778a;

        a(View view) {
            this.f10778a = view;
        }

        @Override // g6.l.f
        public void c(l lVar) {
            a0.g(this.f10778a, 1.0f);
            a0.a(this.f10778a);
            lVar.R(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f10780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10781b = false;

        b(View view) {
            this.f10780a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a0.g(this.f10780a, 1.0f);
            if (this.f10781b) {
                this.f10780a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (u0.P(this.f10780a) && this.f10780a.getLayerType() == 0) {
                this.f10781b = true;
                this.f10780a.setLayerType(2, null);
            }
        }
    }

    public d(int i10) {
        k0(i10);
    }

    private Animator l0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        a0.g(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) a0.f10742b, f11);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(view));
        return objectAnimatorOfFloat;
    }

    private static float m0(s sVar, float f10) {
        Float f11;
        return (sVar == null || (f11 = (Float) sVar.f10861a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // g6.m0
    public Animator g0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float fM0 = m0(sVar, 0.0f);
        return l0(view, fM0 != 1.0f ? fM0 : 0.0f, 1.0f);
    }

    @Override // g6.m0
    public Animator i0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        a0.e(view);
        return l0(view, m0(sVar, 1.0f), 0.0f);
    }

    @Override // g6.m0, g6.l
    public void l(s sVar) {
        super.l(sVar);
        sVar.f10861a.put("android:fade:transitionAlpha", Float.valueOf(a0.c(sVar.f10862b)));
    }

    public d() {
    }
}
