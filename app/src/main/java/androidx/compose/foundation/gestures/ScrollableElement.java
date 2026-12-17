package androidx.compose.foundation.gestures;

import j2.b1;
import kotlin.Metadata;
import m9.t;
import u.__NativeAlias_h1_51e698;
import u.__NativeAlias_w_51e698;
import w.__NativeAlias_b0_aff024;
import w.e1;
import w.f;
import w.g1;
import w.o0;
import x.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Lj2/b1;", "Lw/e1;", "Lw/g1;", "state", "Lw/o0;", "orientation", "Lu/h1;", "overscrollEffect", "", "enabled", "reverseDirection", "Lw/b0;", "flingBehavior", "Lx/l;", "interactionSource", "Lw/f;", "bringIntoViewSpec", "<init>", "(Lw/g1;Lw/o0;Lu/h1;ZZLw/b0;Lx/l;Lw/f;)V", "j", "()Lw/e1;", "node", "Ly8/n0;", "k", "(Lw/e1;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lw/g1;", "getState", "()Lw/g1;", "c", "Lw/o0;", "getOrientation", "()Lw/o0;", "d", "Lu/h1;", "getOverscrollEffect", "()Lu/h1;", "e", "Z", "getEnabled", "()Z", "f", "getReverseDirection", "g", "Lw/b0;", "getFlingBehavior", "()Lw/b0;", "h", "Lx/l;", "getInteractionSource", "()Lx/l;", "i", "Lw/f;", "getBringIntoViewSpec", "()Lw/f;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ScrollableElement extends b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final g1 state;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o0 orientation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final __NativeAlias_h1_51e698 overscrollEffect;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseDirection;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final __NativeAlias_b0_aff024 flingBehavior;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l interactionSource;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f bringIntoViewSpec;

    public ScrollableElement(g1 g1Var, o0 o0Var, __NativeAlias_h1_51e698 h1Var, boolean z10, boolean z11, __NativeAlias_b0_aff024 b0Var, l lVar, f fVar) {
        this.state = g1Var;
        this.orientation = o0Var;
        this.overscrollEffect = h1Var;
        this.enabled = z10;
        this.reverseDirection = z11;
        this.flingBehavior = b0Var;
        this.interactionSource = lVar;
        this.bringIntoViewSpec = fVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) other;
        return t.a(this.state, scrollableElement.state) && this.orientation == scrollableElement.orientation && t.a(this.overscrollEffect, scrollableElement.overscrollEffect) && this.enabled == scrollableElement.enabled && this.reverseDirection == scrollableElement.reverseDirection && t.a(this.flingBehavior, scrollableElement.flingBehavior) && t.a(this.interactionSource, scrollableElement.interactionSource) && t.a(this.bringIntoViewSpec, scrollableElement.bringIntoViewSpec);
    }

    public int hashCode() {
        int iHashCode = ((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31;
        __NativeAlias_h1_51e698 h1Var = this.overscrollEffect;
        int iHashCode2 = (((((iHashCode + (h1Var != null ? h1Var.hashCode() : 0)) * 31) + __NativeAlias_w_51e698.a(this.enabled)) * 31) + __NativeAlias_w_51e698.a(this.reverseDirection)) * 31;
        __NativeAlias_b0_aff024 b0Var = this.flingBehavior;
        int iHashCode3 = (iHashCode2 + (b0Var != null ? b0Var.hashCode() : 0)) * 31;
        l lVar = this.interactionSource;
        int iHashCode4 = (iHashCode3 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        f fVar = this.bringIntoViewSpec;
        return iHashCode4 + (fVar != null ? fVar.hashCode() : 0);
    }

    @Override // j2.b1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public e1 g() {
        return new e1(this.state, this.overscrollEffect, this.flingBehavior, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.bringIntoViewSpec);
    }

     // j2.b1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void i(e1 node) {
        node.W2(this.state, this.orientation, this.overscrollEffect, this.enabled, this.reverseDirection, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
    }


    @Override
    public void i(k1.n.c node) {
        i((w.e1) node);
    }
}
