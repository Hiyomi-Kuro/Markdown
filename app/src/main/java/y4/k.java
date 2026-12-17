package y4;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f23592c;

    public k(int i10, boolean z10) {
        this.f23590a = i10;
        this.f23591b = z10;
        this.f23592c = new ArrayList();
    }

    protected final String d() {
        return lc.p.i(z8.u.k0(this.f23592c, ",\n", null, null, 0, null, null, 62, null), "  ");
    }

    public final List e() {
        return this.f23592c;
    }

    public final int f() {
        return this.f23590a;
    }

    public final boolean g() {
        return this.f23591b;
    }

    public final void h(int i10) {
        this.f23590a = i10;
    }

    public /* synthetic */ k(int i10, boolean z10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? IntCompanionObject.MAX_VALUE : i10, (i11 & 2) != 0 ? false : z10);
    }
}
