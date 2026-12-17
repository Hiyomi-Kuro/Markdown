package ac;

import ca.b1;
import ca.e0;
import ca.f1;
import ca.g1;
import ca.u;
import ca.z;
import fa.o0;
import fa.s;
import java.util.Collection;
import java.util.List;
import m9.t;
import yb.d2;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends o0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements z.a {
        private final ac.c f23278a;

        a(ac.c cVar) {
            this.f23278a = cVar;
        }

        @Override // ca.z.a
        public z.a a() {
            return this;
        }

        @Override // ca.z.a
        public z.a b(d2 d2Var) {
            t.e(d2Var, "substitution");
            return this;
        }

        @Override // ca.z.a
        public z.a c(ca.b bVar) {
            return this;
        }

        @Override // ca.z.a
        public z.a d(List list) {
            t.e(list, "parameters");
            return this;
        }

        @Override // ca.z.a
        public z.a e(da.h hVar) {
            t.e(hVar, "additionalAnnotations");
            return this;
        }

        @Override // ca.z.a
        public z.a f(b1 b1Var) {
            return this;
        }

        @Override // ca.z.a
        public z.a g() {
            return this;
        }

        @Override // ca.z.a
        public z.a h(b1 b1Var) {
            return this;
        }

        @Override // ca.z.a
        public z.a i(u uVar) {
            t.e(uVar, "visibility");
            return this;
        }

        @Override // ca.z.a
        public z.a j() {
            return this;
        }

        @Override // ca.z.a
        public z.a k(boolean z10) {
            return this;
        }

        @Override // ca.z.a
        public z.a l(ca.b.a aVar) {
            t.e(aVar, "kind");
            return this;
        }

        @Override // ca.z.a
        public z.a m(e0 e0Var) {
            t.e(e0Var, "modality");
            return this;
        }

        @Override // ca.z.a
        public z.a n(List list) {
            t.e(list, "parameters");
            return this;
        }

        @Override // ca.z.a
        public z.a o(r0 r0Var) {
            t.e(r0Var, "type");
            return this;
        }

        @Override // ca.z.a
        public z.a p() {
            return this;
        }

        @Override // ca.z.a
        public z.a q(ca.a.InterfaceC0120a interfaceC0120a, Object obj) {
            t.e(interfaceC0120a, "userDataKey");
            return this;
        }

        @Override // ca.z.a
        public z.a r(gb.f fVar) {
            t.e(fVar, "name");
            return this;
        }

        @Override // ca.z.a
        public z.a s(ca.m mVar) {
            t.e(mVar, "owner");
            return this;
        }

        @Override // ca.z.a
        public z.a t() {
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public f1 build() {
            return this.f23278a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ca.e eVar) {
        super(eVar, null, da.h.f9348e.b(), gb.f.o(b.ERROR_FUNCTION.f()), ca.b.a.DECLARATION, g1.f7161a);
        t.e(eVar, "containingDeclaration");
        X0(null, null, z8.u.l(), z8.u.l(), z8.u.l(), l.d(k.f979z, new String[0]), e0.OPEN, ca.t.f7189e);
    }

    @Override // fa.s, ca.b
    public void D0(Collection collection) {
        t.e(collection, "overriddenDescriptors");
    }

    @Override // fa.o0, fa.s
    protected s R0(ca.m mVar, z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        t.e(mVar, "newOwner");
        t.e(aVar, "kind");
        t.e(hVar, "annotations");
        t.e(g1Var, "source");
        return this;
    }

    @Override // fa.s, ca.a
    public Object T(ca.a.InterfaceC0120a interfaceC0120a) {
        t.e(interfaceC0120a, "key");
        return null;
    }

    @Override // fa.o0, ca.b
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public f1 B(ca.m mVar, e0 e0Var, u uVar, ca.b.a aVar, boolean z10) {
        t.e(mVar, "newOwner");
        t.e(e0Var, "modality");
        t.e(uVar, "visibility");
        t.e(aVar, "kind");
        return this;
    }

    @Override // fa.s, ca.z
    public boolean x() {
        return false;
    }

    @Override // fa.o0, fa.s, ca.z, ca.f1
    public z.a y() {
        return new a(this);
    }
}
