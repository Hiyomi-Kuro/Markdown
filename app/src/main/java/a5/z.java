package a5;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f768s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f769t;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f768s = obj;
            this.f769t |= IntCompanionObject.MIN_VALUE;
            return z.a(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(y yVar, l9.p pVar, c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f769t;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f769t = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f768s;
        Object objF = d9.b.f();
        int i11 = aVar.f769t;
        if (i11 == 0) {
            y8.y.b(obj);
            o oVar = (o) aVar.getContext().c(o.f367a);
            if (oVar == null) {
                throw new IllegalStateException("provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance");
            }
            aVar.f769t = 1;
            if (oVar.I(pVar, aVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
        }
        throw new y8.k();
    }
}
