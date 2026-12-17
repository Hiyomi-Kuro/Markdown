package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0[] f2532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f2533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f2534e;

    public e(String str, f0[] f0VarArr) {
        this.f2531b = str;
        this.f2532c = f0VarArr;
        u.a aVar = u.f2633a;
        ArrayList arrayList = new ArrayList(f0VarArr.length);
        for (f0 f0Var : f0VarArr) {
            arrayList.add(f0Var.a());
        }
        u[] uVarArr = (u[]) arrayList.toArray(new u[0]);
        this.f2533d = w.b(aVar, (u[]) Arrays.copyOf(uVarArr, uVarArr.length));
        u.a aVar2 = u.f2633a;
        f0[] f0VarArr2 = this.f2532c;
        ArrayList arrayList2 = new ArrayList(f0VarArr2.length);
        for (f0 f0Var2 : f0VarArr2) {
            arrayList2.add(f0Var2.b());
        }
        u[] uVarArr2 = (u[]) arrayList2.toArray(new u[0]);
        this.f2534e = w.b(aVar2, (u[]) Arrays.copyOf(uVarArr2, uVarArr2.length));
    }

    @Override // androidx.compose.ui.layout.f0
    public u a() {
        return this.f2533d;
    }

    @Override // androidx.compose.ui.layout.f0
    public u b() {
        return this.f2534e;
    }

    public String toString() {
        String str = this.f2531b;
        return str == null ? z8.n.j0(this.f2532c, null, "innermostOf(", ")", 0, null, null, 57, null) : str;
    }
}
