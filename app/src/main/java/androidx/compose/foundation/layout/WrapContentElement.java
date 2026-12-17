package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.WrapContentElement;
import f3.t;
import f3.v;
import j2.b1;
import kotlin.Metadata;
import u.__NativeAlias_w_51e698;
import z.x;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Lj2/b1;", "Landroidx/compose/foundation/layout/r;", "Lz/x;", "direction", "", "unbounded", "Lkotlin/Function2;", "Lf3/t;", "Lf3/v;", "Lf3/p;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Lz/x;ZLl9/p;Ljava/lang/Object;Ljava/lang/String;)V", "j", "()Landroidx/compose/foundation/layout/r;", "node", "Ly8/n0;", "k", "(Landroidx/compose/foundation/layout/r;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Lz/x;", "c", "Z", "d", "Ll9/p;", "e", "Ljava/lang/Object;", "f", "Ljava/lang/String;", "g", "a", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WrapContentElement extends b1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final x direction;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean unbounded;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l9.p alignmentCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Object align;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String inspectorName;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class Companion {
        public /* synthetic */ Companion(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f3.p e(k1.e.c cVar, t tVar, v vVar) {
            return f3.p.c(f3.p.d((((long) 0) << 32) | (4294967295L & ((long) cVar.a(0, (int) (tVar.h() & 4294967295L))))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f3.p g(k1.e eVar, t tVar, v vVar) {
            return f3.p.c(eVar.a(t.f10015b.a(), tVar.h(), vVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f3.p i(k1.e.b bVar, t tVar, v vVar) {
            return f3.p.c(f3.p.d((((long) bVar.a(0, (int) (tVar.h() >> 32), vVar)) << 32) | (((long) 0) & 4294967295L)));
        }

        public final WrapContentElement d(final k1.e.c cVar, boolean z10) {
            return new WrapContentElement(x.Vertical, z10, new l9.p() { // from class: z.r1
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return WrapContentElement.Companion.e(cVar, (f3.t) obj, (f3.v) obj2);
                }
            }, cVar, "wrapContentHeight");
        }

        public final WrapContentElement f(final k1.e eVar, boolean z10) {
            return new WrapContentElement(x.Both, z10, new l9.p() { // from class: z.s1
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return WrapContentElement.Companion.g(eVar, (f3.t) obj, (f3.v) obj2);
                }
            }, eVar, "wrapContentSize");
        }

        public final WrapContentElement h(final k1.e.b bVar, boolean z10) {
            return new WrapContentElement(x.Horizontal, z10, new l9.p() { // from class: z.q1
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return WrapContentElement.Companion.i(bVar, (f3.t) obj, (f3.v) obj2);
                }
            }, bVar, "wrapContentWidth");
        }

        private Companion() {
        }
    }

    public WrapContentElement(x xVar, boolean z10, l9.p pVar, Object obj, String str) {
        this.direction = xVar;
        this.unbounded = z10;
        this.alignmentCallback = pVar;
        this.align = obj;
        this.inspectorName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || WrapContentElement.class != other.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) other;
        return this.direction == wrapContentElement.direction && this.unbounded == wrapContentElement.unbounded && m9.t.a(this.align, wrapContentElement.align);
    }

    public int hashCode() {
        return (((this.direction.hashCode() * 31) + __NativeAlias_w_51e698.a(this.unbounded)) * 31) + this.align.hashCode();
    }

    @Override // j2.b1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public r g() {
        return new r(this.direction, this.unbounded, this.alignmentCallback);
    }

     // j2.b1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void i(r node) {
        node.h2(this.direction);
        node.i2(this.unbounded);
        node.g2(this.alignmentCallback);
    }


    @Override
    public void i(k1.n.c node) {
        i((androidx.compose.foundation.layout.r) node);
    }
}
