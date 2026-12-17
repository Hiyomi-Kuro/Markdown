package b3;

import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import t2.i2;
import t2.__NativeAlias_x2_2a5bd0;
import t2.z;
import u2.q0;
import x0.n5;
import x2.k0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_x2_2a5bd0 f6192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f6193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f6194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x2.h.b f6195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f3.e f6196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f6197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CharSequence f6198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q0 f6199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private t f6200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f6201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f6202l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public e(String str, __NativeAlias_x2_2a5bd0 x2Var, List list, List list2, x2.h.b bVar, f3.e eVar) {
        Object obj;
        List arrayList;
        this.f6191a = str;
        this.f6192b = x2Var;
        this.f6193c = list;
        this.f6194d = list2;
        this.f6195e = bVar;
        this.f6196f = eVar;
        i iVar = new i(1, eVar.getDensity());
        this.f6197g = iVar;
        this.f6201k = !f.c(x2Var) ? false : ((Boolean) o.f6220a.a().getValue()).booleanValue();
        this.f6202l = f.d(x2Var.B(), x2Var.u());
        l9.r rVar = new l9.r() { // from class: b3.d
            @Override // l9.r
            public final Object q(Object obj2, Object obj3, Object obj4, Object obj5) {
                return e.e(e.this, (x2.h) obj2, (x2.s) obj3, (x2.q) obj4, (x2.r) obj5);
            }
        };
        c3.g.e(iVar, x2Var.E());
        i2 i2VarM = x2Var.M();
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (((t2.e.d) obj).g() instanceof i2) {
                break;
            } else {
                i10++;
            }
        }
        i2 i2VarA = c3.g.a(iVar, i2VarM, rVar, eVar, obj != null);
        if (i2VarA != null) {
            int size2 = this.f6193c.size() + 1;
            arrayList = new ArrayList(size2);
            int i11 = 0;
            while (i11 < size2) {
                arrayList.add(i11 == 0 ? new t2.e.d(i2VarA, 0, this.f6191a.length()) : (t2.e.d) this.f6193c.get(i11 - 1));
                i11++;
            }
        } else {
            arrayList = this.f6193c;
        }
        CharSequence charSequenceA = c.a(this.f6191a, this.f6197g.getTextSize(), this.f6192b, arrayList, this.f6194d, this.f6196f, rVar, this.f6201k);
        this.f6198h = charSequenceA;
        this.f6199i = new q0(charSequenceA, this.f6197g, this.f6202l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface e(e eVar, x2.h hVar, x2.s sVar, x2.q qVar, x2.r rVar) {
        n5 n5VarA = eVar.f6195e.a(hVar, sVar, qVar.i(), rVar.k());
        if (n5VarA instanceof k0.a) {
            Object value = ((k0.a) n5VarA).getValue();
            m9.t.c(value, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) value;
        }
        t tVar = new t(n5VarA, eVar.f6200j);
        eVar.f6200j = tVar;
        return tVar.a();
    }

    @Override // t2.z
    public boolean a() {
        t tVar = this.f6200j;
        if (tVar != null ? tVar.b() : false) {
            return true;
        }
        return !this.f6201k && f.c(this.f6192b) && ((Boolean) o.f6220a.a().getValue()).booleanValue();
    }

    @Override // t2.z
    public float b() {
        return this.f6199i.j();
    }

    @Override // t2.z
    public float d() {
        return this.f6199i.i();
    }

    public final CharSequence f() {
        return this.f6198h;
    }

    public final q0 g() {
        return this.f6199i;
    }

    public final __NativeAlias_x2_2a5bd0 h() {
        return this.f6192b;
    }

    public final int i() {
        return this.f6202l;
    }

    public final i j() {
        return this.f6197g;
    }
}
