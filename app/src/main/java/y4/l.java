package y4;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l5.i f23594b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23593a = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23595c = IntCompanionObject.MAX_VALUE;

    public final int d() {
        return this.f23595c;
    }

    public final l5.i e() {
        return this.f23594b;
    }

    public final String f() {
        return this.f23593a;
    }

    public final void g(int i10) {
        this.f23595c = i10;
    }

    public final void h(l5.i iVar) {
        this.f23594b = iVar;
    }

    public final void i(String str) {
        this.f23593a = str;
    }
}
