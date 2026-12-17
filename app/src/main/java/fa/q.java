package fa;

import ca.g1;
import ca.q1;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class q extends j {
    private final da.h A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final u1 f10415x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final rb.k f10416y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final xb.i f10417z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class a extends rb.l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final xb.g f10418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final xb.g f10419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final xb.i f10420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q f10421e;

        /* JADX INFO: renamed from: fa.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0179a implements l9.l {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ q f10422p;

            C0179a(q qVar) {
                this.f10422p = qVar;
            }

            public Collection a(gb.f fVar) {
                return q.a.this.m(fVar);
            }

            @Override
            public Object m(Object value) {
                return a((gb.f) value);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class b implements l9.l {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ q f10424p;

            b(q qVar) {
                this.f10424p = qVar;
            }

            public Collection a(gb.f fVar) {
                return q.a.this.n(fVar);
            }

            @Override
            public Object m(Object value) {
                return a((gb.f) value);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class c implements l9.a {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ q f10426p;

            c(q qVar) {
                this.f10426p = qVar;
            }

            @Override // l9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection b() {
                return q.a.this.l();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class d extends kb.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Set f10428a;

            d(Set set) {
                this.f10428a = set;
            }

            private static /* synthetic */ void f(int i10) {
                Object[] objArr = new Object[3];
                if (i10 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i10 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i10 == 1 || i10 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kb.n
            public void a(ca.b bVar) {
                if (bVar == null) {
                    f(0);
                }
                kb.o.K(bVar, null);
                this.f10428a.add(bVar);
            }

            @Override // kb.m
            protected void e(ca.b bVar, ca.b bVar2) {
                if (bVar == null) {
                    f(1);
                }
                if (bVar2 == null) {
                    f(2);
                }
            }
        }

        public a(q qVar, xb.n nVar) {
            if (nVar == null) {
                h(0);
            }
            this.f10421e = qVar;
            this.f10418b = nVar.e(new C0179a(qVar));
            this.f10419c = nVar.e(new b(qVar));
            this.f10420d = nVar.f(new c(qVar));
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0024  */
        /* JADX WARN: Code duplicated, block: B:9:0x0014  */
        private static /* synthetic */ void h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        str = "@NotNull method %s.%s must not return null";
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        i11 = 2;
                        break;
                    default:
                        i11 = 3;
                        break;
                }
            } else {
                i11 = 2;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                case 4:
                case 5:
                case 8:
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    objArr[0] = "name";
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = "p";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection l() {
            HashSet hashSet = new HashSet();
            for (gb.f fVar : (Set<gb.f>) this.f10421e.f10417z.b()) {
                ka.d dVar = ka.d.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(d(fVar, dVar));
                hashSet.addAll(b(fVar, dVar));
            }
            return hashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection m(gb.f fVar) {
            if (fVar == null) {
                h(8);
            }
            return p(fVar, o().d(fVar, ka.d.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection n(gb.f fVar) {
            if (fVar == null) {
                h(4);
            }
            return p(fVar, o().b(fVar, ka.d.FOR_NON_TRACKED_SCOPE));
        }

        private rb.k o() {
            rb.k kVarU = ((yb.r0) this.f10421e.o().c().iterator().next()).u();
            if (kVarU == null) {
                h(9);
            }
            return kVarU;
        }

        private Collection p(gb.f fVar, Collection collection) {
            if (fVar == null) {
                h(10);
            }
            if (collection == null) {
                h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            kb.o.f13409f.v(fVar, collection, Collections.EMPTY_SET, this.f10421e, new d(linkedHashSet));
            return linkedHashSet;
        }

        @Override // rb.l, rb.k
        public Set a() {
            Set set = (Set) this.f10421e.f10417z.b();
            if (set == null) {
                h(17);
            }
            return set;
        }

        @Override // rb.l, rb.k
        public Collection b(gb.f fVar, ka.b bVar) {
            if (fVar == null) {
                h(1);
            }
            if (bVar == null) {
                h(2);
            }
            Collection collection = (Collection) this.f10419c.m(fVar);
            if (collection == null) {
                h(3);
            }
            return collection;
        }

        @Override // rb.l, rb.k
        public Set c() {
            Set set = (Set) this.f10421e.f10417z.b();
            if (set == null) {
                h(19);
            }
            return set;
        }

        @Override // rb.l, rb.k
        public Collection d(gb.f fVar, ka.b bVar) {
            if (fVar == null) {
                h(5);
            }
            if (bVar == null) {
                h(6);
            }
            Collection collection = (Collection) this.f10418b.m(fVar);
            if (collection == null) {
                h(7);
            }
            return collection;
        }

        @Override // rb.l, rb.n
        public Collection f(rb.d dVar, l9.l lVar) {
            if (dVar == null) {
                h(13);
            }
            if (lVar == null) {
                h(14);
            }
            Collection collection = (Collection) this.f10420d.b();
            if (collection == null) {
                h(15);
            }
            return collection;
        }

        @Override // rb.l, rb.k
        public Set g() {
            Set set = Collections.EMPTY_SET;
            if (set == null) {
                h(18);
            }
            return set;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private q(xb.n nVar, ca.e eVar, yb.r0 r0Var, gb.f fVar, xb.i iVar, da.h hVar, g1 g1Var) {
        super(nVar, eVar, fVar, g1Var, false);
        if (nVar == null) {
            G0(6);
        }
        if (eVar == null) {
            G0(7);
        }
        if (r0Var == null) {
            G0(8);
        }
        if (fVar == null) {
            G0(9);
        }
        if (iVar == null) {
            G0(10);
        }
        if (hVar == null) {
            G0(11);
        }
        if (g1Var == null) {
            G0(12);
        }
        this.A = hVar;
        this.f10415x = new yb.u(this, Collections.EMPTY_LIST, Collections.singleton(r0Var), nVar);
        this.f10416y = new a(this, nVar);
        this.f10417z = iVar;
    }

    private static /* synthetic */ void G0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "name";
                break;
            case 3:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static q R0(xb.n nVar, ca.e eVar, gb.f fVar, xb.i iVar, da.h hVar, g1 g1Var) {
        if (nVar == null) {
            G0(0);
        }
        if (eVar == null) {
            G0(1);
        }
        if (fVar == null) {
            G0(2);
        }
        if (iVar == null) {
            G0(3);
        }
        if (hVar == null) {
            G0(4);
        }
        if (g1Var == null) {
            G0(5);
        }
        return new q(nVar, eVar, eVar.w(), fVar, iVar, hVar, g1Var);
    }

    @Override // ca.e
    public boolean E() {
        return false;
    }

    @Override // ca.e
    public q1 F0() {
        return null;
    }

    @Override // ca.e
    public boolean I() {
        return false;
    }

    @Override // ca.d0
    public boolean K0() {
        return false;
    }

    @Override // ca.d0
    public boolean O() {
        return false;
    }

    @Override // ca.e
    public boolean O0() {
        return false;
    }

    @Override // ca.i
    public boolean P() {
        return false;
    }

    @Override // ca.e
    public ca.d U() {
        return null;
    }

    @Override // ca.e
    public rb.k V() {
        rb.k.b bVar = rb.k.b.f17382b;
        if (bVar == null) {
            G0(15);
        }
        return bVar;
    }

    @Override // ca.e
    public ca.e X() {
        return null;
    }

    @Override // da.a
    public da.h getAnnotations() {
        da.h hVar = this.A;
        if (hVar == null) {
            G0(21);
        }
        return hVar;
    }

    @Override // ca.e, ca.d0, ca.q
    public ca.u h() {
        ca.u uVar = ca.t.f7189e;
        if (uVar == null) {
            G0(20);
        }
        return uVar;
    }

    @Override // fa.z
    public rb.k h0(zb.g gVar) {
        if (gVar == null) {
            G0(13);
        }
        rb.k kVar = this.f10416y;
        if (kVar == null) {
            G0(14);
        }
        return kVar;
    }

    @Override // ca.e
    public ca.f k() {
        ca.f fVar = ca.f.ENUM_ENTRY;
        if (fVar == null) {
            G0(18);
        }
        return fVar;
    }

    @Override // ca.e
    public boolean m() {
        return false;
    }

    @Override // ca.h
    public u1 o() {
        u1 u1Var = this.f10415x;
        if (u1Var == null) {
            G0(17);
        }
        return u1Var;
    }

    @Override // ca.e, ca.d0
    public ca.e0 q() {
        ca.e0 e0Var = ca.e0.FINAL;
        if (e0Var == null) {
            G0(19);
        }
        return e0Var;
    }

    @Override // ca.e
    public Collection r() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            G0(16);
        }
        return list;
    }

    @Override // ca.e
    public boolean s() {
        return false;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // ca.e, ca.i
    public List z() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            G0(22);
        }
        return list;
    }
}
