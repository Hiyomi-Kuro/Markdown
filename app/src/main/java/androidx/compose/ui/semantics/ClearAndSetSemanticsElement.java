package androidx.compose.ui.semantics;

import j2.b1;
import kotlin.Metadata;
import l9.l;
import q2.b;
import q2.k;
import q2.__NativeAlias_p_f237cb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/semantics/ClearAndSetSemanticsElement;", "Lj2/b1;", "Lq2/b;", "Lq2/p;", "Lkotlin/Function1;", "Lq2/b0;", "Ly8/n0;", "properties", "<init>", "(Ll9/l;)V", "j", "()Lq2/b;", "node", "k", "(Lq2/b;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Ll9/l;", "getProperties", "()Ll9/l;", "Lq2/k;", "c", "()Lq2/k;", "semanticsConfiguration", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClearAndSetSemanticsElement extends b1 implements __NativeAlias_p_f237cb {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l properties;

    public ClearAndSetSemanticsElement(l lVar) {
        this.properties = lVar;
    }


    public k c() {
        k kVar = new k();
        kVar.A(false);
        kVar.z(true);
        this.properties.m(kVar);
        return kVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ClearAndSetSemanticsElement) && this.properties == ((ClearAndSetSemanticsElement) other).properties;
    }

    public int hashCode() {
        return this.properties.hashCode();
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public q2.b j() {
        return new q2.b(false, true, this.properties);
    }

    @Override // j2.b1
    public /* bridge */ /* synthetic */ k1.n.c g() {
        return (k1.n.c) j();
    }

     // j2.b1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void i(q2.b node) {
        node.f2(this.properties);
    }


    @Override
    public void i(k1.n.c node) {
        i((q2.b) node);
    }
}
