package androidx.compose.ui.platform;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_b2_7ca6ee extends androidx.compose.ui.platform.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final x0.g2 f2751x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2752y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f2754r;

        final __NativeAlias_b2_7ca6ee owner;

        a(__NativeAlias_b2_7ca6ee owner, int i10) {
            super(2);
            this.owner = owner;
            this.f2754r = i10;
        }

        public final void a(x0.o oVar, int i10) {
            this.owner.a(oVar, x0.l3.a(this.f2754r | 1));
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    public /* synthetic */ __NativeAlias_b2_7ca6ee(Context context, AttributeSet attributeSet, int i10, int i11, m9.k kVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    protected static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // androidx.compose.ui.platform.a
    public void a(x0.o oVar, int i10) {
        int i11;
        x0.o oVarP = oVar.p(420213850);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (oVarP.C((i11 & 3) != 2, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(420213850, i11, -1, "androidx.compose.ui.platform.ComposeView.Content (ComposeView.android.kt:429)");
            }
            l9.p pVar = (l9.p) this.f2751x.getValue();
            if (pVar == null) {
                oVarP.V(-1238798753);
            } else {
                oVarP.V(98586082);
                pVar.u(oVarP, 0);
            }
            oVarP.K();
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        x0.g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new a(this, i10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return __NativeAlias_b2_7ca6ee.class.getName();
    }

    @Override // androidx.compose.ui.platform.a
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f2752y;
    }

    public final void setContent(l9.p pVar) {
        this.f2752y = true;
        this.f2751x.setValue(pVar);
        if (isAttachedToWindow()) {
            d();
        }
    }

    public __NativeAlias_b2_7ca6ee(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2751x = x0.a5.f(null, x0.a5.n());
    }
}
