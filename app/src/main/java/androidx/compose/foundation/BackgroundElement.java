package androidx.compose.foundation;

import j2.b1;
import j2.w;
import kotlin.Metadata;
import m9.t;
import r1.d1;
import r1.o1;
import r1.v3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Lj2/b1;", "Landroidx/compose/foundation/c;", "Lr1/o1;", "color", "Lr1/d1;", "brush", "", "alpha", "Lr1/v3;", "shape", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/y2;", "Ly8/n0;", "inspectorInfo", "<init>", "(JLr1/d1;FLr1/v3;Ll9/l;Lm9/k;)V", "j", "()Landroidx/compose/foundation/c;", "node", "k", "(Landroidx/compose/foundation/c;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "J", "c", "Lr1/d1;", "d", "F", "e", "Lr1/v3;", "f", "Ll9/l;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class BackgroundElement extends b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long color;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final d1 brush;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float alpha;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final v3 shape;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l9.l inspectorInfo;

    public /* synthetic */ BackgroundElement(long j10, d1 d1Var, float f10, v3 v3Var, l9.l lVar, m9.k kVar) {
        this(j10, d1Var, f10, v3Var, lVar);
    }

    public boolean equals(Object other) {
        BackgroundElement backgroundElement = other instanceof BackgroundElement ? (BackgroundElement) other : null;
        return backgroundElement != null && o1.m(this.color, backgroundElement.color) && t.a(this.brush, backgroundElement.brush) && this.alpha == backgroundElement.alpha && t.a(this.shape, backgroundElement.shape);
    }

    public int hashCode() {
        int iS = o1.s(this.color) * 31;
        d1 d1Var = this.brush;
        return ((((iS + (d1Var != null ? d1Var.hashCode() : 0)) * 31) + Float.floatToIntBits(this.alpha)) * 31) + this.shape.hashCode();
    }

    @Override // j2.b1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public androidx.compose.foundation.c g() {
        return new androidx.compose.foundation.c(this.color, this.brush, this.alpha, this.shape, null);
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void i(androidx.compose.foundation.c node) {
        node.k2(this.color);
        node.j2(this.brush);
        node.e(this.alpha);
        node.v1(this.shape);
        w.a(node);
    }

    @Override
    public void i(k1.n.c node) {
        i((androidx.compose.foundation.c) node);
    }

    public /* synthetic */ BackgroundElement(long j10, d1 d1Var, float f10, v3 v3Var, l9.l lVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? o1.f17182b.e() : j10, (i10 & 2) != 0 ? null : d1Var, f10, v3Var, lVar, null);
    }

    private BackgroundElement(long j10, d1 d1Var, float f10, v3 v3Var, l9.l lVar) {
        this.color = j10;
        this.brush = d1Var;
        this.alpha = f10;
        this.shape = v3Var;
        this.inspectorInfo = lVar;
    }
}
