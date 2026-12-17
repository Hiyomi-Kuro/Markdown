package fa;

import ca.b1;
import ca.g1;
import ca.l1;
import ca.s1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import yb.d2;
import yb.f2;
import yb.m2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import yb.d2;
import yb.f2;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s extends n implements ca.z {
    private ca.u A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private Collection N;
    private volatile l9.a O;
    private final ca.z P;
    private final ca.b.a Q;
    private ca.z R;
    protected Map S;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f10433t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f10434u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private yb.r0 f10435v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f10436w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b1 f10437x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b1 f10438y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ca.e0 f10439z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements l9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f2 f10440p;

        a(f2 f2Var) {
            this.f10440p = f2Var;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection b() {
            ic.j jVar = new ic.j();
            Iterator it = s.this.f().iterator();
            while (it.hasNext()) {
                jVar.add(((ca.z) it.next()).c(this.f10440p));
            }
            return jVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements l9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ List f10442p;

        b(List list) {
            this.f10442p = list;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List b() {
            return this.f10442p;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public class c implements ca.z.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected d2 f10443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected ca.m f10444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected ca.e0 f10445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected ca.u f10446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected ca.z f10447e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected ca.b.a f10448f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected List f10449g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected List f10450h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected b1 f10451i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected b1 f10452j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected yb.r0 f10453k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected gb.f f10454l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected boolean f10455m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected boolean f10456n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected boolean f10457o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected boolean f10458p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f10459q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f10460r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private da.h f10461s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f10462t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Map f10463u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Boolean f10464v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        protected boolean f10465w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ s f10466x;

        public c(s sVar, d2 d2Var, ca.m mVar, ca.e0 e0Var, ca.u uVar, ca.b.a aVar, List list, List list2, b1 b1Var, yb.r0 r0Var, gb.f fVar) {
            if (d2Var == null) {
                u(0);
            }
            if (mVar == null) {
                u(1);
            }
            if (e0Var == null) {
                u(2);
            }
            if (uVar == null) {
                u(3);
            }
            if (aVar == null) {
                u(4);
            }
            if (list == null) {
                u(5);
            }
            if (list2 == null) {
                u(6);
            }
            if (r0Var == null) {
                u(7);
            }
            this.f10466x = sVar;
            this.f10447e = null;
            this.f10452j = sVar.f10438y;
            this.f10455m = true;
            this.f10456n = false;
            this.f10457o = false;
            this.f10458p = false;
            this.f10459q = sVar.C0();
            this.f10460r = null;
            this.f10461s = null;
            this.f10462t = sVar.I0();
            this.f10463u = new LinkedHashMap();
            this.f10464v = null;
            this.f10465w = false;
            this.f10443a = d2Var;
            this.f10444b = mVar;
            this.f10445c = e0Var;
            this.f10446d = uVar;
            this.f10448f = aVar;
            this.f10449g = list;
            this.f10450h = list2;
            this.f10451i = b1Var;
            this.f10453k = r0Var;
            this.f10454l = fVar;
        }

        private static /* synthetic */ void u(int i10) {
            String str;
            int i11;
            switch (i10) {
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30 /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i10) {
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30 /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    i11 = 2;
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i11 = 3;
                    break;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30 /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i10) {
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    objArr[1] = "setOwner";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30 /* 30 */:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i10) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30 /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i10) {
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30 /* 30 */:
                case 31:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public c e(da.h hVar) {
            if (hVar == null) {
                u(35);
            }
            this.f10461s = hVar;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c k(boolean z10) {
            this.f10455m = z10;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public c f(b1 b1Var) {
            this.f10452j = b1Var;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public c a() {
            this.f10458p = true;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public c h(b1 b1Var) {
            this.f10451i = b1Var;
            return this;
        }

        public c G(boolean z10) {
            this.f10464v = Boolean.valueOf(z10);
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public c j() {
            this.f10462t = true;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public c p() {
            this.f10459q = true;
            return this;
        }

        public c J(boolean z10) {
            this.f10465w = z10;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public c l(ca.b.a aVar) {
            if (aVar == null) {
                u(14);
            }
            this.f10448f = aVar;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public c m(ca.e0 e0Var) {
            if (e0Var == null) {
                u(10);
            }
            this.f10445c = e0Var;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public c r(gb.f fVar) {
            if (fVar == null) {
                u(17);
            }
            this.f10454l = fVar;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public c c(ca.b bVar) {
            this.f10447e = (ca.z) bVar;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c s(ca.m mVar) {
            if (mVar == null) {
                u(8);
            }
            this.f10444b = mVar;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public c g() {
            this.f10457o = true;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public c o(yb.r0 r0Var) {
            if (r0Var == null) {
                u(23);
            }
            this.f10453k = r0Var;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public c t() {
            this.f10456n = true;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public c b(d2 d2Var) {
            if (d2Var == null) {
                u(37);
            }
            this.f10443a = d2Var;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public c n(List list) {
            if (list == null) {
                u(21);
            }
            this.f10460r = list;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public c d(List list) {
            if (list == null) {
                u(19);
            }
            this.f10449g = list;
            return this;
        }

        @Override // ca.z.a
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public c i(ca.u uVar) {
            if (uVar == null) {
                u(12);
            }
            this.f10446d = uVar;
            return this;
        }

        @Override // ca.z.a
        public ca.z build() {
            return this.f10466x.S0(this);
        }

        @Override // ca.z.a
        public ca.z.a q(ca.a.InterfaceC0120a interfaceC0120a, Object obj) {
            if (interfaceC0120a == null) {
                u(39);
            }
            this.f10463u.put(interfaceC0120a, obj);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected s(ca.m mVar, ca.z zVar, da.h hVar, gb.f fVar, ca.b.a aVar, g1 g1Var) {
        super(mVar, hVar, fVar, g1Var);
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (fVar == null) {
            M(2);
        }
        if (aVar == null) {
            M(3);
        }
        if (g1Var == null) {
            M(4);
        }
        this.A = ca.t.f7193i;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = true;
        this.M = false;
        this.N = null;
        this.O = null;
        this.R = null;
        this.S = null;
        this.P = zVar == null ? this : zVar;
        this.Q = aVar;
    }

    private static /* synthetic */ void M(int i10) {
        String str;
        int i11;
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i11 = 2;
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30 /* 30 */:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "visibility";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[1] = "initialize";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[2] = "setVisibility";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30 /* 30 */:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    private g1 T0(boolean z10, ca.z zVar) {
        g1 g1VarN;
        if (z10) {
            if (zVar == null) {
                zVar = a();
            }
            g1VarN = zVar.n();
        } else {
            g1VarN = g1.f7161a;
        }
        if (g1VarN == null) {
            M(27);
        }
        return g1VarN;
    }

    public static List U0(ca.z zVar, List list, f2 f2Var) {
        if (list == null) {
            M(28);
        }
        if (f2Var == null) {
            M(29);
        }
        return V0(zVar, list, f2Var, false, false, null);
    }

    public static List V0(ca.z zVar, List list, f2 f2Var, boolean z10, boolean z11, boolean[] zArr) {
        if (list == null) {
            M(30);
        }
        if (f2Var == null) {
            M(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s1 s1Var = (s1) it.next();
            yb.r0 type = s1Var.getType();
            m2 m2Var = m2.IN_VARIANCE;
            yb.r0 r0VarQ = f2Var.q(type, m2Var);
            yb.r0 r0VarM0 = s1Var.m0();
            yb.r0 r0VarQ2 = r0VarM0 == null ? null : f2Var.q(r0VarM0, m2Var);
            if (r0VarQ == null) {
                return null;
            }
            if ((r0VarQ != s1Var.getType() || r0VarM0 != r0VarQ2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(u0.Q0(zVar, z10 ? null : s1Var, s1Var.getIndex(), s1Var.getAnnotations(), s1Var.getName(), r0VarQ, s1Var.y0(), s1Var.d0(), s1Var.b0(), r0VarQ2, z11 ? s1Var.n() : g1.f7161a, s1Var instanceof u0.b ? new b(((u0.b) s1Var).V0()) : null));
        }
        return arrayList;
    }

    private void Z0() {
        l9.a aVar = this.O;
        if (aVar != null) {
            this.N = (Collection) aVar.b();
            this.O = null;
        }
    }

    private void g1(boolean z10) {
        this.J = z10;
    }

    private void h1(boolean z10) {
        this.I = z10;
    }

    private void j1(ca.z zVar) {
        this.R = zVar;
    }

    @Override // ca.z
    public boolean C0() {
        return this.I;
    }

    public boolean D() {
        return this.D;
    }

    public void D0(Collection collection) {
        if (collection == null) {
            M(17);
        }
        this.N = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((ca.z) it.next()).I0()) {
                this.J = true;
                return;
            }
        }
    }

    @Override // ca.z
    public boolean I0() {
        return this.J;
    }

    @Override // ca.d0
    public boolean K0() {
        return this.H;
    }

    @Override // ca.a
    public boolean L() {
        return this.M;
    }

    @Override // ca.z
    public boolean N0() {
        if (this.C) {
            return true;
        }
        Iterator it = a().f().iterator();
        while (it.hasNext()) {
            if (((ca.z) it.next()).N0()) {
                return true;
            }
        }
        return false;
    }

    @Override // ca.d0
    public boolean O() {
        return this.G;
    }

    public ca.z Q0(ca.m mVar, ca.e0 e0Var, ca.u uVar, ca.b.a aVar, boolean z10) {
        ca.z zVarBuild = y().s(mVar).m(e0Var).i(uVar).l(aVar).k(z10).build();
        if (zVarBuild == null) {
            M(26);
        }
        return zVarBuild;
    }

    public boolean R() {
        return this.F;
    }

    protected abstract s R0(ca.m mVar, ca.z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var);

    @Override // ca.z
    public boolean S() {
        if (this.B) {
            return true;
        }
        Iterator it = a().f().iterator();
        while (it.hasNext()) {
            if (((ca.z) it.next()).S()) {
                return true;
            }
        }
        return false;
    }

    protected ca.z S0(c cVar) {
        n0 n0Var;
        if (cVar == null) {
            M(25);
        }
        boolean[] zArr = new boolean[1];
        da.h hVarA = cVar.f10461s != null ? da.j.a(getAnnotations(), cVar.f10461s) : getAnnotations();
        ca.m mVar = cVar.f10444b;
        ca.z zVar = cVar.f10447e;
        s sVarR0 = R0(mVar, zVar, cVar.f10448f, cVar.f10454l, hVarA, T0(cVar.f10457o, zVar));
        List typeParameters = cVar.f10460r == null ? getTypeParameters() : cVar.f10460r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        f2 f2VarC = yb.c0.c(typeParameters, cVar.f10443a, sVarR0, arrayList, zArr);
        b1 b1Var = null;
        if (f2VarC == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!cVar.f10450h.isEmpty()) {
            int i10 = 0;
            for (b1 b1Var2 : (java.lang.Iterable<b1>) cVar.f10450h) {
                yb.r0 r0VarQ = f2VarC.q(b1Var2.getType(), m2.IN_VARIANCE);
                if (r0VarQ == null) {
                    return null;
                }
                int i11 = i10 + 1;
                arrayList2.add(kb.h.b(sVarR0, r0VarQ, ((sb.f) b1Var2.getValue()).a(), b1Var2.getAnnotations(), i10));
                zArr[0] = zArr[0] | (r0VarQ != b1Var2.getType());
                i10 = i11;
            }
        }
        b1 b1Var3 = cVar.f10451i;
        if (b1Var3 != null) {
            yb.r0 r0VarQ2 = f2VarC.q(b1Var3.getType(), m2.IN_VARIANCE);
            if (r0VarQ2 == null) {
                return null;
            }
            n0 n0Var2 = new n0(sVarR0, new sb.d(sVarR0, r0VarQ2, cVar.f10451i.getValue()), cVar.f10451i.getAnnotations());
            zArr[0] = (r0VarQ2 != cVar.f10451i.getType()) | zArr[0];
            n0Var = n0Var2;
        } else {
            n0Var = null;
        }
        b1 b1Var4 = cVar.f10452j;
        if (b1Var4 != null) {
            b1 b1VarC = b1Var4.c(f2VarC);
            if (b1VarC == null) {
                return null;
            }
            zArr[0] = zArr[0] | (b1VarC != cVar.f10452j);
            b1Var = b1VarC;
        }
        List listV0 = V0(sVarR0, cVar.f10449g, f2VarC, cVar.f10458p, cVar.f10457o, zArr);
        if (listV0 == null) {
            return null;
        }
        yb.r0 r0VarQ3 = f2VarC.q(cVar.f10453k, m2.OUT_VARIANCE);
        if (r0VarQ3 == null) {
            return null;
        }
        boolean z10 = zArr[0] | (r0VarQ3 != cVar.f10453k);
        zArr[0] = z10;
        if (!z10 && cVar.f10465w) {
            return this;
        }
        sVarR0.X0(n0Var, b1Var, arrayList2, arrayList, listV0, r0VarQ3, cVar.f10445c, cVar.f10446d);
        sVarR0.l1(this.B);
        sVarR0.i1(this.C);
        sVarR0.d1(this.D);
        sVarR0.k1(this.E);
        sVarR0.o1(this.F);
        sVarR0.n1(this.K);
        sVarR0.c1(this.G);
        sVarR0.b1(this.H);
        sVarR0.e1(this.L);
        sVarR0.h1(cVar.f10459q);
        sVarR0.g1(cVar.f10462t);
        sVarR0.f1(cVar.f10464v != null ? cVar.f10464v.booleanValue() : this.M);
        if (!cVar.f10463u.isEmpty() || this.S != null) {
            Map map = cVar.f10463u;
            Map map2 = this.S;
            if (map2 != null) {
                for (Object entryObject : map2.entrySet()) {
                    Map.Entry entry = (Map.Entry) entryObject;
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                sVarR0.S = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                sVarR0.S = map;
            }
        }
        if (cVar.f10456n || g0() != null) {
            sVarR0.j1((g0() != null ? g0() : this).c(f2VarC));
        }
        if (cVar.f10455m && !a().f().isEmpty()) {
            if (cVar.f10443a.f()) {
                l9.a aVar = this.O;
                if (aVar != null) {
                    sVarR0.O = aVar;
                    return sVarR0;
                }
                sVarR0.D0(f());
                return sVarR0;
            }
            sVarR0.O = new a(f2VarC);
        }
        return sVarR0;
    }

    public Object T(ca.a.InterfaceC0120a interfaceC0120a) {
        Map map = this.S;
        if (map == null) {
            return null;
        }
        return map.get(interfaceC0120a);
    }

    public boolean W0() {
        return this.L;
    }

    public s X0(b1 b1Var, b1 b1Var2, List list, List list2, List list3, yb.r0 r0Var, ca.e0 e0Var, ca.u uVar) {
        if (list == null) {
            M(5);
        }
        if (list2 == null) {
            M(6);
        }
        if (list3 == null) {
            M(7);
        }
        if (uVar == null) {
            M(8);
        }
        this.f10433t = z8.u.J0(list2);
        this.f10434u = z8.u.J0(list3);
        this.f10435v = r0Var;
        this.f10439z = e0Var;
        this.A = uVar;
        this.f10437x = b1Var;
        this.f10438y = b1Var2;
        this.f10436w = list;
        for (int i10 = 0; i10 < list2.size(); i10++) {
            l1 l1Var = (l1) list2.get(i10);
            if (l1Var.getIndex() != i10) {
                throw new IllegalStateException(l1Var + " index is " + l1Var.getIndex() + " but position is " + i10);
            }
        }
        for (int i11 = 0; i11 < list3.size(); i11++) {
            s1 s1Var = (s1) list3.get(i11);
            if (s1Var.getIndex() != i11) {
                throw new IllegalStateException(s1Var + "index is " + s1Var.getIndex() + " but position is " + i11);
            }
        }
        return this;
    }

    protected c Y0(f2 f2Var) {
        if (f2Var == null) {
            M(24);
        }
        return new c(this, f2Var.k(), b(), q(), h(), k(), l(), v0(), n0(), g(), null);
    }

    @Override // fa.n, fa.m, ca.m
    public ca.z a() {
        ca.z zVar = this.P;
        ca.z zVarA = zVar == this ? this : zVar.a();
        if (zVarA == null) {
            M(20);
        }
        return zVarA;
    }

    public void a1(ca.a.InterfaceC0120a interfaceC0120a, Object obj) {
        if (this.S == null) {
            this.S = new LinkedHashMap();
        }
        this.S.put(interfaceC0120a, obj);
    }

    public void b1(boolean z10) {
        this.H = z10;
    }

    public void c1(boolean z10) {
        this.G = z10;
    }

    public void d1(boolean z10) {
        this.D = z10;
    }

    public void e1(boolean z10) {
        this.L = z10;
    }

    public Collection f() {
        Z0();
        Collection collection = this.N;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            M(14);
        }
        return collection;
    }

    public void f1(boolean z10) {
        this.M = z10;
    }

    @Override // ca.a
    public yb.r0 g() {
        return this.f10435v;
    }

    @Override // ca.z
    public ca.z g0() {
        return this.R;
    }

    @Override // ca.a
    public List getTypeParameters() {
        List list = this.f10433t;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // ca.q
    public ca.u h() {
        ca.u uVar = this.A;
        if (uVar == null) {
            M(16);
        }
        return uVar;
    }

    @Override // ca.a
    public b1 i0() {
        return this.f10438y;
    }

    public void i1(boolean z10) {
        this.C = z10;
    }

    @Override // ca.b
    public ca.b.a k() {
        ca.b.a aVar = this.Q;
        if (aVar == null) {
            M(21);
        }
        return aVar;
    }

    public void k1(boolean z10) {
        this.E = z10;
    }

    @Override // ca.a
    public List l() {
        List list = this.f10434u;
        if (list == null) {
            M(19);
        }
        return list;
    }

    public void l1(boolean z10) {
        this.B = z10;
    }

    public boolean m() {
        return this.E;
    }

    public void m1(yb.r0 r0Var) {
        if (r0Var == null) {
            M(11);
        }
        this.f10435v = r0Var;
    }

    @Override // ca.a
    public b1 n0() {
        return this.f10437x;
    }

    public void n1(boolean z10) {
        this.K = z10;
    }

    public void o1(boolean z10) {
        this.F = z10;
    }

    public void p1(ca.u uVar) {
        if (uVar == null) {
            M(10);
        }
        this.A = uVar;
    }

    @Override // ca.d0
    public ca.e0 q() {
        ca.e0 e0Var = this.f10439z;
        if (e0Var == null) {
            M(15);
        }
        return e0Var;
    }

    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    public Object s0(ca.o oVar, Object obj) {
        try {
            return oVar.e(this, obj);
        } catch (java.io.IOException exception) {
            throw throwUnchecked(exception);
        }
    }

    @Override // ca.a
    public List v0() {
        List list = this.f10436w;
        if (list == null) {
            M(13);
        }
        return list;
    }

    public boolean x() {
        return this.K;
    }

    public ca.z.a y() {
        c cVarY0 = Y0(f2.f23896b);
        if (cVarY0 == null) {
            M(23);
        }
        return cVarY0;
    }

    @Override // ca.z, ca.i1
    public ca.z c(f2 f2Var) {
        if (f2Var == null) {
            M(22);
        }
        return f2Var.l() ? this : Y0(f2Var).c(a()).g().J(true).build();
    }
}
