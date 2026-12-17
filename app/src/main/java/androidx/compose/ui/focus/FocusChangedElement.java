package androidx.compose.ui.focus;

import j2.b1;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/focus/FocusChangedElement;", "Lj2/b1;", "Landroidx/compose/ui/focus/c;", "Lkotlin/Function1;", "Lp1/o;", "Ly8/n0;", "onFocusChanged", "<init>", "(Ll9/l;)V", "j", "()Landroidx/compose/ui/focus/c;", "node", "k", "(Landroidx/compose/ui/focus/c;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Ll9/l;", "getOnFocusChanged", "()Ll9/l;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class FocusChangedElement extends b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l9.l onFocusChanged;

    public FocusChangedElement(l9.l lVar) {
        this.onFocusChanged = lVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FocusChangedElement) && this.onFocusChanged == ((FocusChangedElement) other).onFocusChanged;
    }

    public int hashCode() {
        return this.onFocusChanged.hashCode();
    }

    @Override // j2.b1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public androidx.compose.ui.focus.c g() {
        return new androidx.compose.ui.focus.c(this.onFocusChanged);
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void i(androidx.compose.ui.focus.c node) {
        node.e2(this.onFocusChanged);
    }

    @Override
    public void i(k1.n.c node) {
        i((androidx.compose.ui.focus.c) node);
    }
}
