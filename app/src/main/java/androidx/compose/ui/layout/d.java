package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u[] f2525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f2526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f2527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0 f2528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f2529f;

    public d(u[] uVarArr) {
        this.f2525b = uVarArr;
        e0.a aVar = e0.f2535b;
        int length = uVarArr.length;
        e0[] e0VarArr = new e0[length];
        for (int i10 = 0; i10 < length; i10++) {
            e0VarArr[i10] = this.f2525b[i10].h();
        }
        this.f2526c = aVar.b(e0VarArr);
        c.a aVar2 = c.f2514b;
        int length2 = this.f2525b.length;
        c[] cVarArr = new c[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            cVarArr[i11] = this.f2525b[i11].s();
        }
        this.f2527d = aVar2.a(cVarArr);
        e0.a aVar3 = e0.f2535b;
        int length3 = this.f2525b.length;
        e0[] e0VarArr2 = new e0[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            e0VarArr2[i12] = this.f2525b[i12].o();
        }
        this.f2528e = aVar3.c(e0VarArr2);
        c.a aVar4 = c.f2514b;
        int length4 = this.f2525b.length;
        c[] cVarArr2 = new c[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            cVarArr2[i13] = this.f2525b[i13].r();
        }
        this.f2529f = aVar4.b(cVarArr2);
    }

    @Override // androidx.compose.ui.layout.u
    public e0 h() {
        return this.f2526c;
    }

    @Override // androidx.compose.ui.layout.u
    public e0 o() {
        return this.f2528e;
    }

    @Override // androidx.compose.ui.layout.u
    public c r() {
        return this.f2529f;
    }

    @Override // androidx.compose.ui.layout.u
    public c s() {
        return this.f2527d;
    }

    public String toString() {
        return z8.n.j0(this.f2525b, null, "innermostOf(", ")", 0, null, null, 57, null);
    }
}
