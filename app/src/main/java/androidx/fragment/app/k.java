package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import f4.i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class k {
    private static int a(androidx.fragment.app.i iVar, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? iVar.I() : iVar.J();
        }
        return z10 ? iVar.t() : iVar.x();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    static a b(Context context, androidx.fragment.app.i iVar, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int iE = iVar.E();
        int iA = a(iVar, z10, z11);
        iVar.u1(0, 0, 0, 0);
        ViewGroup viewGroup = iVar.W;
        if (viewGroup != null && viewGroup.getTag(v4.b.f20828c) != null) {
            iVar.W.setTag(v4.b.f20828c, null);
        }
        ViewGroup viewGroup2 = iVar.W;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationN0 = iVar.n0(iE, z10, iA);
        if (animationN0 != null) {
            return new a(animationN0);
        }
        Animator animatorO0 = iVar.o0(iE, z10, iA);
        if (animatorO0 != null) {
            return new a(animatorO0);
        }
        if (iA == 0 && iE != 0) {
            iA = d(context, iE, z10);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                        if (animatorLoadAnimator != null) {
                            return new a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation_Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? v4.a.f20824e : v4.a.f20825f;
        }
        if (i10 == 8194) {
            return z10 ? v4.a.f20820a : v4.a.f20821b;
        }
        if (i10 == 8197) {
            return z10 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? v4.a.f20822c : v4.a.f20823d;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f4483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f4484b;

        a(Animation animation) {
            this.f4483a = animation;
            this.f4484b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f4483a = null;
            this.f4484b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final ViewGroup f4485p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final View f4486q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f4487r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f4488s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f4489t;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f4489t = true;
            this.f4485p = viewGroup;
            this.f4486q = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.f4489t = true;
            if (this.f4487r) {
                return !this.f4488s;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f4487r = true;
                i0.a(this.f4485p, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4487r || !this.f4489t) {
                this.f4485p.endViewTransition(this.f4486q);
                this.f4488s = true;
            } else {
                this.f4489t = false;
                this.f4485p.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f4489t = true;
            if (this.f4487r) {
                return !this.f4488s;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f4487r = true;
                i0.a(this.f4485p, this);
            }
            return true;
        }
    }
}
