package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.g;
import f3.i;
import j2.b1;
import kotlin.Metadata;
import l9.l;
import m9.k;
import m9.t;
import m9.v;
import r1.c1;
import r1.o1;
import r1.v3;
import u.__NativeAlias_w_51e698;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101¨\u00064"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Lj2/b1;", "Lr1/c1;", "Lf3/i;", "elevation", "Lr1/v3;", "shape", "", "clip", "Lr1/o1;", "ambientColor", "spotColor", "<init>", "(FLr1/v3;ZJJLm9/k;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/g;", "Ly8/n0;", "k", "()Ll9/l;", "j", "()Lr1/c1;", "node", "r", "(Lr1/c1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "F", "n", "()F", "c", "Lr1/v3;", "p", "()Lr1/v3;", "d", "Z", "m", "()Z", "e", "J", "l", "()J", "f", "q", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShadowGraphicsLayerElement extends b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final float elevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final v3 shape;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean clip;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final long ambientColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final long spotColor;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l {
        final /* synthetic */ ShadowGraphicsLayerElement q;

        a(ShadowGraphicsLayerElement shadowGraphicsLayerElement) {
            super(1);
            this.q = shadowGraphicsLayerElement;
        }

        public final void a(g gVar) {
            gVar.s(gVar.R0(this.q.getElevation()));
            gVar.v1(this.q.getShape());
            gVar.E(this.q.getClip());
            gVar.A(this.q.getAmbientColor());
            gVar.G(this.q.getSpotColor());
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((g) obj);
            return n0.f23721a;
        }
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float f10, v3 v3Var, boolean z10, long j10, long j11, k kVar) {
        this(f10, v3Var, z10, j10, j11);
    }

    private final l k() {
        return new a(this);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) other;
        return i.o(this.elevation, shadowGraphicsLayerElement.elevation) && t.a(this.shape, shadowGraphicsLayerElement.shape) && this.clip == shadowGraphicsLayerElement.clip && o1.m(this.ambientColor, shadowGraphicsLayerElement.ambientColor) && o1.m(this.spotColor, shadowGraphicsLayerElement.spotColor);
    }

    public int hashCode() {
        return (((((((i.p(this.elevation) * 31) + this.shape.hashCode()) * 31) + __NativeAlias_w_51e698.a(this.clip)) * 31) + o1.s(this.ambientColor)) * 31) + o1.s(this.spotColor);
    }

    @Override // j2.b1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c1 g() {
        return new c1(k());
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getAmbientColor() {
        return this.ambientColor;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final float getElevation() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final v3 getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getSpotColor() {
        return this.spotColor;
    }

     // j2.b1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void i(c1 node) {
        node.g2(k());
        node.f2();
    }

    public String toString() {
        return "ShadowGraphicsLayerElement(elevation=" + ((Object) i.q(this.elevation)) + ", shape=" + this.shape + ", clip=" + this.clip + ", ambientColor=" + ((Object) o1.t(this.ambientColor)) + ", spotColor=" + ((Object) o1.t(this.spotColor)) + ')';
    }

    private ShadowGraphicsLayerElement(float f10, v3 v3Var, boolean z10, long j10, long j11) {
        this.elevation = f10;
        this.shape = v3Var;
        this.clip = z10;
        this.ambientColor = j10;
        this.spotColor = j11;
    }


    @Override
    public void i(k1.n.c node) {
        i((r1.c1) node);
    }
}
