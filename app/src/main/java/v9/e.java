package v9;

import bb.j;
import bb.u;
import ca.f1;
import fb.h;
import kotlin.Metadata;
import l9.p;
import m9.q;
import m9.t;
import t9.f;
import ub.l0;
import w9.l;
import w9.l1;
import w9.y3;
import y8.i;
import y8.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class a extends q implements p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f20862y = new a();

        a() {
            super(2, l0.class, "loadFunction", "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final f1 y(l0 l0Var, j jVar) {
            t.e(l0Var, "p0");
            t.e(jVar, "p1");
            return l0Var.v(jVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y((l0) obj, (j) obj2);
        }
    }

    public static final f a(i iVar) {
        t.e(iVar, "<this>");
        Metadata metadata = (Metadata) iVar.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrD1 = metadata.d1();
        if (strArrD1.length == 0) {
            strArrD1 = null;
        }
        if (strArrD1 == null) {
            return null;
        }
        v vVarJ = h.j(strArrD1, metadata.d2());
        fb.e eVar = (fb.e) vVarJ.a();
        j jVar = (j) vVarJ.b();
        db.c cVar = new db.c(metadata.mv(), (metadata.xi() & 8) != 0);
        Class<?> cls = iVar.getClass();
        u uVarF0 = jVar.F0();
        t.d(uVarF0, "getTypeTable(...)");
        return new l1(l.f22256s, (f1) y3.h(cls, jVar, eVar, new db.h(uVarF0), cVar, a.f20862y));
    }
}
