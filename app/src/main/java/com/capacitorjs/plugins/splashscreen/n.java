package com.capacitorjs.plugins.splashscreen;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Handler;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import c4.s;
import com.getcapacitor.l0;
import f4.g1;
import f4.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f7512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f7513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressBar f7514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WindowManager f7515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7516e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7517f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f7518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f7519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q f7520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f7521j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f7522a;

        a(s sVar) {
            this.f7522a = sVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            n.this.f7517f = false;
            this.f7522a.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ r f7524p;

        b(r rVar) {
            this.f7524p = rVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(r rVar) {
            if (rVar.d()) {
                n.this.f7516e = false;
                n.this.f7521j = null;
                n.this.f7519h.getViewTreeObserver().removeOnPreDrawListener(this);
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (n.this.f7516e || n.this.f7517f) {
                return false;
            }
            n.this.f7516e = true;
            Handler handler = new Handler(n.this.f7518g.getMainLooper());
            final r rVar = this.f7524p;
            handler.postDelayed(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.o
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b(rVar);
                }
            }, this.f7524p.c().intValue());
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f7526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.capacitorjs.plugins.splashscreen.b f7528c;

        c(r rVar, boolean z10, com.capacitorjs.plugins.splashscreen.b bVar) {
            this.f7526a = rVar;
            this.f7527b = z10;
            this.f7528c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(r rVar, boolean z10, com.capacitorjs.plugins.splashscreen.b bVar) {
            n.this.v(rVar.b().intValue(), z10);
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            n.this.f7516e = true;
            if (!this.f7526a.d()) {
                com.capacitorjs.plugins.splashscreen.b bVar = this.f7528c;
                if (bVar != null) {
                    bVar.a();
                    return;
                }
                return;
            }
            Handler handler = new Handler(n.this.f7518g.getMainLooper());
            final r rVar = this.f7526a;
            final boolean z10 = this.f7527b;
            final com.capacitorjs.plugins.splashscreen.b bVar2 = this.f7528c;
            handler.postDelayed(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.p
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.b(rVar, z10, bVar2);
                }
            }, this.f7526a.c().intValue());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements Animator.AnimatorListener {
        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            n.this.T(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            n.this.T(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    n(Context context, q qVar) {
        this.f7518g = context;
        this.f7520i = qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(androidx.appcompat.app.c cVar) {
        Dialog dialog = this.f7512a;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        if (!cVar.isFinishing() && !cVar.isDestroyed()) {
            this.f7512a.dismiss();
        }
        this.f7512a = null;
        this.f7517f = false;
        this.f7516e = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(androidx.appcompat.app.c cVar) {
        g1.b(cVar.getWindow(), false);
        WindowInsetsController windowInsetsController = this.f7513b.getWindowInsetsController();
        windowInsetsController.hide(u1.m.h());
        windowInsetsController.setSystemBarsBehavior(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(androidx.appcompat.app.c cVar) {
        g1.b(cVar.getWindow(), false);
        this.f7513b.getWindowInsetsController().hide(u1.m.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(final androidx.appcompat.app.c cVar, r rVar, Animator.AnimatorListener animatorListener) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 17;
        layoutParams.flags = cVar.getWindow().getAttributes().flags;
        layoutParams.format = -3;
        try {
            this.f7515d.addView(this.f7513b, layoutParams);
            if (this.f7520i.k()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    cVar.runOnUiThread(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            n.this.B(cVar);
                        }
                    });
                } else {
                    K();
                }
            } else if (this.f7520i.j()) {
                if (Build.VERSION.SDK_INT >= 30) {
                    cVar.runOnUiThread(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            n.this.C(cVar);
                        }
                    });
                } else {
                    J();
                }
            }
            this.f7513b.setAlpha(0.0f);
            this.f7513b.animate().alpha(1.0f).setInterpolator(new LinearInterpolator()).setDuration(rVar.a().intValue()).setListener(animatorListener).start();
            this.f7513b.setVisibility(0);
            ProgressBar progressBar = this.f7514c;
            if (progressBar != null) {
                progressBar.setVisibility(4);
                if (this.f7514c.getParent() != null) {
                    this.f7515d.removeView(this.f7514c);
                }
                layoutParams.height = -2;
                layoutParams.width = -2;
                this.f7515d.addView(this.f7514c, layoutParams);
                if (this.f7520i.m()) {
                    this.f7514c.setAlpha(0.0f);
                    this.f7514c.animate().alpha(1.0f).setInterpolator(new LinearInterpolator()).setDuration(rVar.a().intValue()).start();
                    this.f7514c.setVisibility(0);
                }
            }
        } catch (IllegalArgumentException | IllegalStateException unused) {
            l0.a("Could not add splash view");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(androidx.appcompat.app.c cVar, boolean z10, com.capacitorjs.plugins.splashscreen.b bVar) {
        y(cVar, z10);
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(final androidx.appcompat.app.c cVar, r rVar, final boolean z10, final com.capacitorjs.plugins.splashscreen.b bVar) {
        int identifier;
        if (this.f7520i.k()) {
            this.f7512a = new Dialog(cVar, com.capacitorjs.plugins.splashscreen.a.f7484c);
        } else if (this.f7520i.j()) {
            this.f7512a = new Dialog(cVar, com.capacitorjs.plugins.splashscreen.a.f7483b);
        } else {
            this.f7512a = new Dialog(cVar, com.capacitorjs.plugins.splashscreen.a.f7482a);
        }
        if (this.f7520i.e() != null) {
            identifier = this.f7518g.getResources().getIdentifier(this.f7520i.e(), "layout", this.f7518g.getPackageName());
            if (identifier == 0) {
                l0.n("Layout not found, using default");
            }
        } else {
            identifier = 0;
        }
        if (identifier != 0) {
            this.f7512a.setContentView(identifier);
        } else {
            Drawable drawableU = u();
            LinearLayout linearLayout = new LinearLayout(this.f7518g);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            if (drawableU != null) {
                linearLayout.setBackground(drawableU);
            }
            this.f7512a.setContentView(linearLayout);
        }
        this.f7512a.setCancelable(false);
        if (!this.f7512a.isShowing()) {
            this.f7512a.show();
        }
        this.f7516e = true;
        if (rVar.d()) {
            new Handler(this.f7518g.getMainLooper()).postDelayed(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.d
                @Override // java.lang.Runnable
                public final void run() {
                    n.this.E(cVar, z10, bVar);
                }
            }, rVar.c().intValue());
        } else if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean G() {
        return this.f7516e || this.f7517f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(s sVar) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(sVar.a(), (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(this.f7520i.c().intValue());
        objectAnimatorOfFloat.addListener(new a(sVar));
        objectAnimatorOfFloat.start();
        this.f7517f = true;
        this.f7516e = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(androidx.appcompat.app.c cVar, r rVar) {
        c4.g gVarC = c4.g.c(cVar);
        gVarC.d(new c4.g.d() { // from class: com.capacitorjs.plugins.splashscreen.j
            @Override // c4.g.d
            public final boolean a() {
                return n.this.G();
            }
        });
        if (this.f7520i.c().intValue() > 0) {
            gVarC.e(new c4.g.e() { // from class: com.capacitorjs.plugins.splashscreen.k
                @Override // c4.g.e
                public final void a(s sVar) {
                    n.this.H(sVar);
                }
            });
        }
        this.f7519h = cVar.findViewById(R.id.content);
        this.f7521j = new b(rVar);
        this.f7519h.getViewTreeObserver().addOnPreDrawListener(this.f7521j);
    }

    private void J() {
        this.f7513b.setSystemUiVisibility(4);
    }

    private void K() {
        this.f7513b.setSystemUiVisibility(5894);
    }

    private void L(ImageView imageView) {
        imageView.setDrawingCacheEnabled(true);
    }

    private void P(final androidx.appcompat.app.c cVar, final r rVar, com.capacitorjs.plugins.splashscreen.b bVar, boolean z10) {
        this.f7515d = (WindowManager) cVar.getSystemService("window");
        if (cVar.isFinishing()) {
            return;
        }
        t();
        if (this.f7516e) {
            bVar.a();
        } else {
            final c cVar2 = new c(rVar, z10, bVar);
            new Handler(this.f7518g.getMainLooper()).post(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.e
                @Override // java.lang.Runnable
                public final void run() {
                    n.this.D(cVar, rVar, cVar2);
                }
            });
        }
    }

    private void Q(final androidx.appcompat.app.c cVar, final r rVar, final com.capacitorjs.plugins.splashscreen.b bVar, final boolean z10) {
        if (cVar == null || cVar.isFinishing()) {
            return;
        }
        if (this.f7516e) {
            bVar.a();
        } else {
            cVar.runOnUiThread(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.g
                @Override // java.lang.Runnable
                public final void run() {
                    n.this.F(cVar, rVar, z10, bVar);
                }
            });
        }
    }

    private void S(final androidx.appcompat.app.c cVar, final r rVar) {
        if (cVar == null || cVar.isFinishing()) {
            return;
        }
        cVar.runOnUiThread(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.h
            @Override // java.lang.Runnable
            public final void run() {
                n.this.I(cVar, rVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(boolean z10) {
        ProgressBar progressBar = this.f7514c;
        if (progressBar != null && progressBar.getParent() != null) {
            this.f7514c.setVisibility(4);
            if (z10) {
                this.f7515d.removeView(this.f7514c);
            }
        }
        View view = this.f7513b;
        if (view != null && view.getParent() != null) {
            this.f7513b.setVisibility(4);
            this.f7515d.removeView(this.f7513b);
        }
        if ((Build.VERSION.SDK_INT >= 30 && this.f7520i.j()) || this.f7520i.k()) {
            g1.b(((Activity) this.f7518g).getWindow(), true);
        }
        this.f7517f = false;
        this.f7516e = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void t() {
        int identifier;
        if (this.f7513b == null) {
            if (this.f7520i.e() != null) {
                identifier = this.f7518g.getResources().getIdentifier(this.f7520i.e(), "layout", this.f7518g.getPackageName());
                if (identifier == 0) {
                    l0.n("Layout not found, defaulting to ImageView");
                }
            } else {
                identifier = 0;
            }
            if (identifier != 0) {
                LayoutInflater layoutInflater = ((Activity) this.f7518g).getLayoutInflater();
                FrameLayout frameLayout = new FrameLayout(this.f7518g);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f7513b = layoutInflater.inflate(identifier, (ViewGroup) frameLayout, false);
            } else {
                Drawable drawableU = u();
                if (drawableU == null) {
                    return;
                }
                if (drawableU instanceof Animatable) {
                    ((Animatable) drawableU).start();
                }
                if (drawableU instanceof LayerDrawable) {
                    LayerDrawable layerDrawable = (LayerDrawable) drawableU;
                    for (int i10 = 0; i10 < layerDrawable.getNumberOfLayers(); i10++) {
                        Object drawable = layerDrawable.getDrawable(i10);
                        if (drawable instanceof Animatable) {
                            ((Animatable) drawable).start();
                        }
                    }
                }
                ImageView imageView = new ImageView(this.f7518g);
                this.f7513b = imageView;
                if (Build.VERSION.SDK_INT >= 28) {
                    imageView.setLayerType(1, null);
                } else {
                    L(imageView);
                }
                imageView.setScaleType(this.f7520i.g());
                imageView.setImageDrawable(drawableU);
            }
            this.f7513b.setFitsSystemWindows(true);
            if (this.f7520i.a() != null) {
                this.f7513b.setBackgroundColor(this.f7520i.a().intValue());
            }
        }
        if (this.f7514c == null) {
            if (this.f7520i.i() != null) {
                this.f7514c = new ProgressBar(this.f7518g, null, this.f7520i.i().intValue());
            } else {
                this.f7514c = new ProgressBar(this.f7518g);
            }
            this.f7514c.setIndeterminate(true);
            Integer numH = this.f7520i.h();
            if (numH != null) {
                this.f7514c.setIndeterminateTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}, new int[]{-16842910}, new int[]{-16842912}, new int[]{R.attr.state_pressed}}, new int[]{numH.intValue(), numH.intValue(), numH.intValue(), numH.intValue()}));
            }
        }
    }

    private Drawable u() {
        try {
            return this.f7518g.getResources().getDrawable(this.f7518g.getResources().getIdentifier(this.f7520i.f(), "drawable", this.f7518g.getPackageName()), this.f7518g.getTheme());
        } catch (Resources.NotFoundException unused) {
            l0.n("No splash screen found, not displaying");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(final int i10, boolean z10) {
        if (z10 && this.f7516e) {
            l0.a("SplashScreen was automatically hidden after the launch timeout. You should call `SplashScreen.hide()` as soon as your web app is loaded (or increase the timeout).Read more at https://capacitorjs.com/docs/apis/splash-screen#hiding-the-splash-screen");
        }
        if (this.f7517f) {
            return;
        }
        if (this.f7521j != null) {
            if (i10 != 200) {
                l0.n("fadeOutDuration parameter doesn't work on initial splash screen, use launchFadeOutDuration configuration option");
            }
            this.f7516e = false;
            View view = this.f7519h;
            if (view != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(this.f7521j);
            }
            this.f7521j = null;
            return;
        }
        View view2 = this.f7513b;
        if (view2 == null || view2.getParent() == null) {
            return;
        }
        this.f7517f = true;
        final d dVar = new d();
        new Handler(this.f7518g.getMainLooper()).post(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.f
            @Override // java.lang.Runnable
            public final void run() {
                n.this.z(i10, dVar);
            }
        });
    }

    private void y(final androidx.appcompat.app.c cVar, boolean z10) {
        if (z10 && this.f7516e) {
            l0.a("SplashScreen was automatically hidden after the launch timeout. You should call `SplashScreen.hide()` as soon as your web app is loaded (or increase the timeout).Read more at https://capacitorjs.com/docs/apis/splash-screen#hiding-the-splash-screen");
        }
        if (this.f7517f) {
            return;
        }
        if (this.f7521j == null) {
            this.f7517f = true;
            cVar.runOnUiThread(new Runnable() { // from class: com.capacitorjs.plugins.splashscreen.i
                @Override // java.lang.Runnable
                public final void run() {
                    n.this.A(cVar);
                }
            });
            return;
        }
        this.f7516e = false;
        View view = this.f7519h;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.f7521j);
        }
        this.f7521j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(int i10, Animator.AnimatorListener animatorListener) {
        ProgressBar progressBar = this.f7514c;
        if (progressBar != null) {
            progressBar.setAlpha(1.0f);
            this.f7514c.animate().alpha(0.0f).setInterpolator(new LinearInterpolator()).setDuration(i10).start();
        }
        this.f7513b.setAlpha(1.0f);
        this.f7513b.animate().alpha(0.0f).setInterpolator(new LinearInterpolator()).setDuration(i10).setListener(animatorListener).start();
    }

    public void M() {
        T(true);
    }

    public void N() {
        T(true);
    }

    public void O(androidx.appcompat.app.c cVar, r rVar, com.capacitorjs.plugins.splashscreen.b bVar) {
        if (this.f7520i.n()) {
            Q(cVar, rVar, bVar, false);
        } else {
            P(cVar, rVar, bVar, false);
        }
    }

    public void R(androidx.appcompat.app.c cVar) {
        if (this.f7520i.d().intValue() == 0) {
            return;
        }
        r rVar = new r();
        rVar.h(this.f7520i.d());
        rVar.e(this.f7520i.l());
        try {
            S(cVar, rVar);
        } catch (Exception unused) {
            l0.n("Android 12 Splash API failed... using previous method.");
            this.f7521j = null;
            rVar.f(this.f7520i.b());
            if (this.f7520i.n()) {
                Q(cVar, rVar, null, true);
            } else {
                P(cVar, rVar, null, true);
            }
        }
    }

    public void w(r rVar) {
        v(rVar.b().intValue(), false);
    }

    public void x(androidx.appcompat.app.c cVar) {
        y(cVar, false);
    }
}
