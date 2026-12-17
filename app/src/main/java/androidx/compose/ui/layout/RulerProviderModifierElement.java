package androidx.compose.ui.layout;

import j2.b1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/layout/RulerProviderModifierElement;", "Lj2/b1;", "Landroidx/compose/ui/layout/a0;", "Landroidx/compose/ui/layout/f;", "insetsListener", "<init>", "(Landroidx/compose/ui/layout/f;)V", "j", "()Landroidx/compose/ui/layout/a0;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "node", "Ly8/n0;", "k", "(Landroidx/compose/ui/layout/a0;)V", "b", "Landroidx/compose/ui/layout/f;", "getInsetsListener", "()Landroidx/compose/ui/layout/f;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class RulerProviderModifierElement extends b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f insetsListener;

    public RulerProviderModifierElement(f fVar) {
        this.insetsListener = fVar;
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        RulerProviderModifierElement rulerProviderModifierElement = other instanceof RulerProviderModifierElement ? (RulerProviderModifierElement) other : null;
        return (rulerProviderModifierElement != null ? rulerProviderModifierElement.insetsListener : null) == this.insetsListener;
    }

    public int hashCode() {
        return this.insetsListener.hashCode();
    }

    @Override // j2.b1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public a0 g() {
        return new a0(this.insetsListener);
    }

     // j2.b1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void i(a0 node) {
        node.i2(this.insetsListener);
    }


    @Override
    public void i(k1.n.c node) {
        i((androidx.compose.ui.layout.a0) node);
    }
}
