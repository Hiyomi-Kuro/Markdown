package g6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import f4.u0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c extends l {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String[] f10744a0 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Property f10745b0 = new b(PointF.class, "boundsOrigin");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final Property f10746c0 = new C0183c(PointF.class, "topLeft");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final Property f10747d0 = new d(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final Property f10748e0 = new e(PointF.class, "bottomRight");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Property f10749f0 = new f(PointF.class, "topLeft");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Property f10750g0 = new g(PointF.class, "position");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static g6.j f10751h0 = new g6.j();
    private int[] X = new int[2];
    private boolean Y = false;
    private boolean Z = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f10752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f10753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f10754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f10755d;

        a(ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f10) {
            this.f10752a = viewGroup;
            this.f10753b = bitmapDrawable;
            this.f10754c = view;
            this.f10755d = f10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a0.b(this.f10752a).b(this.f10753b);
            a0.g(this.f10754c, this.f10755d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends Property {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f10757a;

        b(Class cls, String str) {
            super(cls, str);
            this.f10757a = new Rect();
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF a(Drawable drawable) {
            drawable.copyBounds(this.f10757a);
            Rect rect = this.f10757a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Object get(Object obj) {
            return a((Drawable) obj);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f10757a);
            this.f10757a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f10757a);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
            b((Drawable) obj, (PointF) obj2);
        }
    }

    /* JADX INFO: renamed from: g6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class C0183c extends Property {
        C0183c(Class cls, String str) {
            super(cls, str);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF a(k kVar) {
            return null;
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Object get(Object obj) {
            return a((k) obj);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(k kVar, PointF pointF) {
            kVar.c(pointF);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
            b((k) obj, (PointF) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF a(k kVar) {
            return null;
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Object get(Object obj) {
            return a((k) obj);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(k kVar, PointF pointF) {
            kVar.a(pointF);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
            b((k) obj, (PointF) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF a(View view) {
            return null;
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Object get(Object obj) {
            return a((View) obj);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(View view, PointF pointF) {
            a0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
            b((View) obj, (PointF) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class f extends Property {
        f(Class cls, String str) {
            super(cls, str);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF a(View view) {
            return null;
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Object get(Object obj) {
            return a((View) obj);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(View view, PointF pointF) {
            a0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
            b((View) obj, (PointF) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class g extends Property {
        g(Class cls, String str) {
            super(cls, str);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF a(View view) {
            return null;
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Object get(Object obj) {
            return a((View) obj);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void b(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            a0.f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
            b((View) obj, (PointF) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f10758a;
        private k mViewBounds;

        h(k kVar) {
            this.f10758a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f10761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f10762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10763d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f10764e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10765f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f10766g;

        i(View view, Rect rect, int i10, int i11, int i12, int i13) {
            this.f10761b = view;
            this.f10762c = rect;
            this.f10763d = i10;
            this.f10764e = i11;
            this.f10765f = i12;
            this.f10766g = i13;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f10760a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f10760a) {
                return;
            }
            u0.v0(this.f10761b, this.f10762c);
            a0.f(this.f10761b, this.f10763d, this.f10764e, this.f10765f, this.f10766g);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class j extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f10768a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f10769b;

        j(ViewGroup viewGroup) {
            this.f10769b = viewGroup;
        }

        @Override // g6.m, g6.l.f
        public void a(l lVar) {
            x.c(this.f10769b, false);
            this.f10768a = true;
        }

        @Override // g6.m, g6.l.f
        public void b(l lVar) {
            x.c(this.f10769b, true);
        }

        @Override // g6.l.f
        public void c(l lVar) {
            if (!this.f10768a) {
                x.c(this.f10769b, false);
            }
            lVar.R(this);
        }

        @Override // g6.m, g6.l.f
        public void e(l lVar) {
            x.c(this.f10769b, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f10771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f10772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f10774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f10775e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f10776f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f10777g;

        k(View view) {
            this.f10775e = view;
        }

        private void b() {
            a0.f(this.f10775e, this.f10771a, this.f10772b, this.f10773c, this.f10774d);
            this.f10776f = 0;
            this.f10777g = 0;
        }

        void a(PointF pointF) {
            this.f10773c = Math.round(pointF.x);
            this.f10774d = Math.round(pointF.y);
            int i10 = this.f10777g + 1;
            this.f10777g = i10;
            if (this.f10776f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f10771a = Math.round(pointF.x);
            this.f10772b = Math.round(pointF.y);
            int i10 = this.f10776f + 1;
            this.f10776f = i10;
            if (i10 == this.f10777g) {
                b();
            }
        }
    }

    private void e0(s sVar) {
        View view = sVar.f10862b;
        if (!u0.T(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        sVar.f10861a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        sVar.f10861a.put("android:changeBounds:parent", sVar.f10862b.getParent());
        if (this.Z) {
            sVar.f10862b.getLocationInWindow(this.X);
            sVar.f10861a.put("android:changeBounds:windowX", Integer.valueOf(this.X[0]));
            sVar.f10861a.put("android:changeBounds:windowY", Integer.valueOf(this.X[1]));
        }
        if (this.Y) {
            sVar.f10861a.put("android:changeBounds:clip", u0.v(view));
        }
    }

    private boolean f0(View view, View view2) {
        if (!this.Z) {
            return true;
        }
        s sVarV = v(view, true);
        if (sVarV == null) {
            return view == view2;
        }
        return view2 == sVarV.f10862b;
    }

    @Override // g6.l
    public String[] F() {
        return f10744a0;
    }

    @Override // g6.l
    public void i(s sVar) {
        e0(sVar);
    }

    @Override // g6.l
    public void l(s sVar) {
        e0(sVar);
    }

    @Override // g6.l
    public Animator p(ViewGroup viewGroup, s sVar, s sVar2) {
        Animator animator;
        int i10;
        int i11;
        Rect rect;
        Rect rect2;
        View view;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map map = sVar.f10861a;
        Map map2 = sVar2.f10861a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f10862b;
        if (f0(viewGroup2, viewGroup3)) {
            Rect rect3 = (Rect) sVar.f10861a.get("android:changeBounds:bounds");
            Rect rect4 = (Rect) sVar2.f10861a.get("android:changeBounds:bounds");
            int i12 = rect3.left;
            int i13 = rect4.left;
            int i14 = rect3.top;
            int i15 = rect4.top;
            int i16 = rect3.right;
            int i17 = rect4.right;
            int i18 = rect3.bottom;
            int i19 = rect4.bottom;
            int i20 = i16 - i12;
            animator = null;
            int i21 = i18 - i14;
            int i22 = i17 - i13;
            int i23 = i19 - i15;
            Rect rect5 = (Rect) sVar.f10861a.get("android:changeBounds:clip");
            Rect rect6 = (Rect) sVar2.f10861a.get("android:changeBounds:clip");
            if ((i20 == 0 || i21 == 0) && (i22 == 0 || i23 == 0)) {
                i10 = 0;
            } else {
                i10 = (i12 == i13 && i14 == i15) ? 0 : 1;
                if (i16 != i17 || i18 != i19) {
                    i10++;
                }
            }
            if ((rect5 != null && !rect5.equals(rect6)) || (rect5 == null && rect6 != null)) {
                i10++;
            }
            if (i10 > 0) {
                if (this.Y) {
                    a0.f(view2, i12, i14, Math.max(i20, i22) + i12, Math.max(i21, i23) + i14);
                    ObjectAnimator objectAnimatorA = (i12 == i13 && i14 == i15) ? null : g6.f.a(view2, f10750g0, x().a(i12, i14, i13, i15));
                    if (rect5 == null) {
                        i11 = 0;
                        rect = new Rect(0, 0, i20, i21);
                    } else {
                        i11 = 0;
                    }
                    if (rect6 == null) {
                        rect = rect5;
                        rect2 = new Rect(i11, i11, i22, i23);
                    } else {
                        rect = rect5;
                        rect2 = rect6;
                    }
                    if (rect.equals(rect2)) {
                        view = view2;
                        objectAnimator = null;
                    } else {
                        u0.v0(view2, rect);
                        g6.j jVar = f10751h0;
                        Object[] objArr = new Object[2];
                        objArr[i11] = rect;
                        objArr[1] = rect2;
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view2, "clipBounds", jVar, objArr);
                        view = view2;
                        objectAnimatorOfObject.addListener(new i(view2, rect6, i13, i15, i17, i19));
                        objectAnimator = objectAnimatorOfObject;
                    }
                    animatorC = r.c(objectAnimatorA, objectAnimator);
                } else {
                    a0.f(view2, i12, i14, i16, i18);
                    if (i10 != 2) {
                        animatorC = (i12 == i13 && i14 == i15) ? g6.f.a(view2, f10748e0, x().a(i16, i18, i17, i19)) : g6.f.a(view2, f10749f0, x().a(i12, i14, i13, i15));
                    } else if (i20 == i22 && i21 == i23) {
                        animatorC = g6.f.a(view2, f10750g0, x().a(i12, i14, i13, i15));
                    } else {
                        k kVar = new k(view2);
                        ObjectAnimator objectAnimatorA2 = g6.f.a(kVar, f10746c0, x().a(i12, i14, i13, i15));
                        ObjectAnimator objectAnimatorA3 = g6.f.a(kVar, f10747d0, x().a(i16, i18, i17, i19));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                        animatorSet.addListener(new h(kVar));
                        animatorC = animatorSet;
                    }
                    view = view2;
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    x.c(viewGroup4, true);
                    a(new j(viewGroup4));
                }
                return animatorC;
            }
        } else {
            animator = null;
            int iIntValue = ((Integer) sVar.f10861a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) sVar.f10861a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) sVar2.f10861a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) sVar2.f10861a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue != iIntValue3 || iIntValue2 != iIntValue4) {
                viewGroup.getLocationInWindow(this.X);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCreateBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                float fC = a0.c(view2);
                a0.g(view2, 0.0f);
                a0.b(viewGroup).a(bitmapDrawable);
                g6.g gVarX = x();
                int[] iArr = this.X;
                int i24 = iArr[0];
                int i25 = iArr[1];
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, g6.h.a(f10745b0, gVarX.a(iIntValue - i24, iIntValue2 - i25, iIntValue3 - i24, iIntValue4 - i25)));
                objectAnimatorOfPropertyValuesHolder.addListener(new a(viewGroup, bitmapDrawable, view2, fC));
                return objectAnimatorOfPropertyValuesHolder;
            }
        }
        return animator;
    }
}
