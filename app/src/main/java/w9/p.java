package w9;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f22287a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Field field) {
            super(null);
            m9.t.e(field, "field");
            this.f22287a = field;
        }

        @Override // w9.p
        public String a() {
            StringBuilder sb2 = new StringBuilder();
            String name = this.f22287a.getName();
            m9.t.d(name, "getName(...)");
            sb2.append(qa.i0.b(name));
            sb2.append("()");
            Class<?> type = this.f22287a.getType();
            m9.t.d(type, "getType(...)");
            sb2.append(ia.f.f(type));
            return sb2.toString();
        }

        public final Field b() {
            return this.f22287a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f22288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f22289b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method method, Method method2) {
            super(null);
            m9.t.e(method, "getterMethod");
            this.f22288a = method;
            this.f22289b = method2;
        }

        @Override // w9.p
        public String a() {
            return w3.d(this.f22288a);
        }

        public final Method b() {
            return this.f22288a;
        }

        public final Method c() {
            return this.f22289b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ca.y0 f22290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final bb.o f22291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final eb.a.d f22292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final db.d f22293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final db.h f22294e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f22295f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private static m9.k validateArguments(ca.y0 y0Var, bb.o oVar, eb.a.d dVar, db.d dVar2, db.h hVar) {
            m9.t.e(y0Var, "descriptor");
            m9.t.e(oVar, "proto");
            m9.t.e(dVar, "signature");
            m9.t.e(dVar2, "nameResolver");
            m9.t.e(hVar, "typeTable");
            return null;
        }

        public c(ca.y0 y0Var, bb.o oVar, eb.a.d dVar, db.d dVar2, db.h hVar) {
            super(validateArguments(y0Var, oVar, dVar, dVar2, hVar));
            String str;
            this.f22290a = y0Var;
            this.f22291b = oVar;
            this.f22292c = dVar;
            this.f22293d = dVar2;
            this.f22294e = hVar;
            if (dVar.G()) {
                str = dVar2.getString(dVar.B().x()) + dVar2.getString(dVar.B().w());
            } else {
                fb.d.a aVarD = fb.h.d(fb.h.f10520a, oVar, dVar2, hVar, false, 8, null);
                if (aVarD == null) {
                    throw new i3("No field signature for property: " + y0Var);
                }
                String strB = aVarD.b();
                str = qa.i0.b(strB) + c() + "()" + aVarD.c();
            }
            this.f22295f = str;
        }

        private final String c() {
            String string;
            ca.m mVarB = this.f22290a.b();
            m9.t.d(mVarB, "getContainingDeclaration(...)");
            if (m9.t.a(this.f22290a.h(), ca.t.f7188d) && (mVarB instanceof wb.m)) {
                bb.c cVarK1 = ((wb.m) mVarB).k1();
                ib.i.f fVar = eb.a.f9715i;
                m9.t.d(fVar, "classModuleName");
                Integer num = (Integer) db.f.a(cVarK1, fVar);
                if (num == null || (string = this.f22293d.getString(num.intValue())) == null) {
                    string = "main";
                }
                return Typography.dollar + gb.g.b(string);
            }
            if (!m9.t.a(this.f22290a.h(), ca.t.f7185a) || !(mVarB instanceof ca.n0)) {
                return "";
            }
            ca.y0 y0Var = this.f22290a;
            m9.t.c(y0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            wb.s sVarF0 = ((wb.n0) y0Var).f0();
            if (!(sVarF0 instanceof za.r)) {
                return "";
            }
            za.r rVar = (za.r) sVarF0;
            if (rVar.f() == null) {
                return "";
            }
            return Typography.dollar + rVar.h().f();
        }

        @Override // w9.p
        public String a() {
            return this.f22295f;
        }

        public final ca.y0 b() {
            return this.f22290a;
        }

        public final db.d d() {
            return this.f22293d;
        }

        public final bb.o e() {
            return this.f22291b;
        }

        public final eb.a.d f() {
            return this.f22292c;
        }

        public final db.h g() {
            return this.f22294e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n.e f22296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n.e f22297b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(n.e eVar, n.e eVar2) {
            super(null);
            m9.t.e(eVar, "getterSignature");
            this.f22296a = eVar;
            this.f22297b = eVar2;
        }

        @Override // w9.p
        public String a() {
            return this.f22296a.a();
        }

        public final n.e b() {
            return this.f22296a;
        }

        public final n.e c() {
            return this.f22297b;
        }
    }

    public /* synthetic */ p(m9.k kVar) {
        this();
    }

    public abstract String a();

    private p() {
    }
}
