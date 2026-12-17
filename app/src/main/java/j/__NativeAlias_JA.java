package j;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.v0;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.f1;
import p.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class __NativeAlias_JA extends j.d implements v3.b {
    private c D;
    private g E;
    private int F;
    private int G;
    private boolean H;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animatable f12249a;

        b(Animatable animatable) {
            super();
            this.f12249a = animatable;
        }

        @Override // j.a.g
        public void c() {
            this.f12249a.start();
        }

        @Override // j.a.g
        public void d() {
            this.f12249a.stop();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c extends j.d.a {
        x K;
        f1 L;

        c(c cVar, __NativeAlias_JA aVar, Resources resources) {
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
            } else {
                this.K = new x();
                this.L = new f1();
            }
        }

        private static long D(int i10, int i11) {
            return ((long) i11) | (((long) i10) << 32);
        }

        int B(int[] iArr, Drawable drawable, int i10) {
            int iZ = super.z(iArr, drawable);
            this.L.l(iZ, Integer.valueOf(i10));
            return iZ;
        }

        int C(int i10, int i11, Drawable drawable, boolean z10) {
            int iA = super.a(drawable);
            long jD = D(i10, i11);
            long j10 = z10 ? 8589934592L : 0L;
            long j11 = iA;
            this.K.a(jD, Long.valueOf(j11 | j10));
            if (z10) {
                this.K.a(D(i11, i10), Long.valueOf(4294967296L | j11 | j10));
            }
            return iA;
        }

        int E(int i10) {
            if (i10 < 0) {
                return 0;
            }
            return ((Integer) this.L.g(i10, 0)).intValue();
        }

        int F(int[] iArr) {
            int iA = super.A(iArr);
            return iA >= 0 ? iA : super.A(StateSet.WILD_CARD);
        }

        int G(int i10, int i11) {
            return (int) ((Long) this.K.g(D(i10, i11), -1L)).longValue();
        }

        boolean H(int i10, int i11) {
            return (((Long) this.K.g(D(i10, i11), -1L)).longValue() & 4294967296L) != 0;
        }

        boolean I(int i10, int i11) {
            return (((Long) this.K.g(D(i10, i11), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new __NativeAlias_JA(this, null);
        }

        @Override // j.d.a, j.b.d
        void r() {
            try {
                this.K = this.K.clone();
                this.L = this.L.clone();
            } catch (CloneNotSupportedException impossible) {
                // Both sparse-array owners implement Cloneable; keep the impossible checked path explicit.
                throw new AssertionError(impossible);
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new __NativeAlias_JA(this, resources);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.e f12250a;

        d(androidx.vectordrawable.graphics.drawable.e eVar) {
            super();
            this.f12250a = eVar;
        }

        @Override // j.a.g
        public void c() {
            this.f12250a.start();
        }

        @Override // j.a.g
        public void d() {
            this.f12250a.stop();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ObjectAnimator f12251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12252b;

        e(AnimationDrawable animationDrawable, boolean z10, boolean z11) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i10 = z10 ? numberOfFrames - 1 : 0;
            int i11 = z10 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z10);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i10, i11);
            k.b.a(objectAnimatorOfInt, true);
            objectAnimatorOfInt.setDuration(fVar.a());
            objectAnimatorOfInt.setInterpolator(fVar);
            this.f12252b = z11;
            this.f12251a = objectAnimatorOfInt;
        }

        @Override // j.a.g
        public boolean a() {
            return this.f12252b;
        }

        @Override // j.a.g
        public void b() {
            this.f12251a.reverse();
        }

        @Override // j.a.g
        public void c() {
            this.f12251a.start();
        }

        @Override // j.a.g
        public void d() {
            this.f12251a.cancel();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class f implements TimeInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f12253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12255c;

        f(AnimationDrawable animationDrawable, boolean z10) {
            b(animationDrawable, z10);
        }

        int a() {
            return this.f12255c;
        }

        int b(AnimationDrawable animationDrawable, boolean z10) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f12254b = numberOfFrames;
            int[] iArr = this.f12253a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f12253a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f12253a;
            int i10 = 0;
            for (int i11 = 0; i11 < numberOfFrames; i11++) {
                int duration = animationDrawable.getDuration(z10 ? (numberOfFrames - i11) - 1 : i11);
                iArr2[i11] = duration;
                i10 += duration;
            }
            this.f12255c = i10;
            return i10;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            int i10 = (int) ((f10 * this.f12255c) + 0.5f);
            int i11 = this.f12254b;
            int[] iArr = this.f12253a;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = iArr[i12];
                if (i10 < i13) {
                    break;
                }
                i10 -= i13;
                i12++;
            }
            return (i12 / i11) + (i12 < i11 ? i10 / this.f12255c : 0.0f);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class g {
        private g() {
        }

        g(__NativeAlias_Accessor ignored) {
            this();
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    private static abstract class __NativeAlias_Accessor {
    }

    public __NativeAlias_JA() {
        this(null, null);
    }

    public static __NativeAlias_JA l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            __NativeAlias_JA aVar = new __NativeAlias_JA();
            aVar.m(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    p(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    q(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void o() {
        onStateChange(getState());
    }

    private int p(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayK = t3.k.k(resources, theme, attributeSet, k.e.f13041h);
        int resourceId = typedArrayK.getResourceId(k.e.f13042i, 0);
        int resourceId2 = typedArrayK.getResourceId(k.e.f13043j, -1);
        Drawable drawableJ = resourceId2 > 0 ? v0.h().j(context, resourceId2) : null;
        typedArrayK.recycle();
        int[] iArrJ = j(attributeSet);
        if (drawableJ == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableJ = xmlPullParser.getName().equals("vector") ? androidx.vectordrawable.graphics.drawable.j.c(resources, xmlPullParser, attributeSet, theme) : k.c.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableJ != null) {
            return this.D.B(iArrJ, drawableJ, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayK = t3.k.k(resources, theme, attributeSet, k.e.f13044k);
        int resourceId = typedArrayK.getResourceId(k.e.f13047n, -1);
        int resourceId2 = typedArrayK.getResourceId(k.e.f13046m, -1);
        int resourceId3 = typedArrayK.getResourceId(k.e.f13045l, -1);
        Drawable drawableJ = resourceId3 > 0 ? v0.h().j(context, resourceId3) : null;
        boolean z10 = typedArrayK.getBoolean(k.e.f13048o, false);
        typedArrayK.recycle();
        if (drawableJ == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableJ = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.e.b(context, resources, xmlPullParser, attributeSet, theme) : k.c.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableJ == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.D.C(resourceId, resourceId2, drawableJ, z10);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    private boolean r(int i10) {
        int iC;
        int iG;
        g bVar;
        g gVar = this.E;
        if (gVar == null) {
            iC = c();
        } else {
            if (i10 == this.F) {
                return true;
            }
            if (i10 == this.G && gVar.a()) {
                gVar.b();
                this.F = this.G;
                this.G = i10;
                return true;
            }
            iC = this.F;
            gVar.d();
        }
        this.E = null;
        this.G = -1;
        this.F = -1;
        c cVar = this.D;
        int iE = cVar.E(iC);
        int iE2 = cVar.E(i10);
        if (iE2 == 0 || iE == 0 || (iG = cVar.G(iE, iE2)) < 0) {
            return false;
        }
        boolean zI = cVar.I(iE, iE2);
        g(iG);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.H(iE, iE2), zI);
        } else {
            if (!(current instanceof androidx.vectordrawable.graphics.drawable.e)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((androidx.vectordrawable.graphics.drawable.e) current);
        }
        bVar.c();
        this.E = bVar;
        this.G = iC;
        this.F = i10;
        return true;
    }

    private void s(TypedArray typedArray) {
        c cVar = this.D;
        cVar.f12272d |= k.c.b(typedArray);
        cVar.x(typedArray.getBoolean(k.e.f13037d, cVar.f12277i));
        cVar.t(typedArray.getBoolean(k.e.f13038e, cVar.f12280l));
        cVar.u(typedArray.getInt(k.e.f13039f, cVar.A));
        cVar.v(typedArray.getInt(k.e.f13040g, cVar.B));
        setDither(typedArray.getBoolean(k.e.f13035b, cVar.f12292x));
    }

    @Override // j.d, j.b
    void h(j.b.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.D = (c) dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // j.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.E;
        if (gVar != null) {
            gVar.d();
            this.E = null;
            g(this.F);
            this.F = -1;
            this.G = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    c b() {
        return new c(this.D, this, null);
    }

    public void m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayK = t3.k.k(resources, theme, attributeSet, k.e.f13034a);
        setVisible(typedArrayK.getBoolean(k.e.f13036c, true), true);
        s(typedArrayK);
        i(resources);
        typedArrayK.recycle();
        n(context, resources, xmlPullParser, attributeSet, theme);
        o();
    }

    @Override // j.d, j.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.H && super.mutate() == this) {
            this.D.r();
            this.H = true;
        }
        return this;
    }

    @Override // j.d, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int iF = this.D.F(iArr);
        boolean z10 = iF != c() && (r(iF) || g(iF));
        Drawable current = getCurrent();
        return current != null ? current.setState(iArr) | z10 : z10;
    }

    @Override // j.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        g gVar = this.E;
        if (gVar != null && (visible || z11)) {
            if (z10) {
                gVar.c();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    __NativeAlias_JA(c cVar, Resources resources) {
        super(null);
        this.F = -1;
        this.G = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
