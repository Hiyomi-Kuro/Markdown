package rd;

import a5.__NativeAlias_x0_0e8c43;
import a5.y;
import a5.z;
import android.content.Context;
import e9.l;
import kd.g;
import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import m9.t;
import y4.n;
import y8.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f17579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final __NativeAlias_x0_0e8c43 f17580g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17581s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17582t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f17583u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f17585w;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17583u = obj;
            this.f17585w |= IntCompanionObject.MIN_VALUE;
            return c.this.i(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(0, 1, null);
        t.e(gVar, "defaultQuickActionKind");
        this.f17579f = new e(gVar);
        this.f17580g = __NativeAlias_x0_0e8c43.a.f730a;
    }

    @Override // a5.y
    public __NativeAlias_x0_0e8c43 d() {
        return this.f17580g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // a5.y
    public Object i(Context context, n nVar, c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f17585w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f17585w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f17583u;
        Object objF = d9.b.f();
        int i11 = aVar.f17585w;
        if (i11 == 0) {
            y8.y.b(obj);
            p pVarB = b.f17577a.b();
            aVar.f17581s = l.a(context);
            aVar.f17582t = l.a(nVar);
            aVar.f17585w = 1;
            if (z.a(this, pVarB, aVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
        }
        throw new k();
    }

    @Override // a5.y
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public e e() {
        return this.f17579f;
    }
}
