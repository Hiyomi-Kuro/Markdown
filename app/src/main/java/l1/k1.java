package l1;

import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.ui.platform.i4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.r {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o0 f13598q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ ViewStructure f13599r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var, ViewStructure viewStructure) {
            super(4);
            this.f13598q = o0Var;
            this.f13599r = viewStructure;
        }

        public final void a(int i10, int i11, int i12, int i13) {
            this.f13598q.r(this.f13599r, i10, i11, 0, 0, i12 - i10, i13 - i11);
        }

        @Override // l9.r
        public /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4) {
            a(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x01ad A[EDGE_INSN: B:176:0x01ad->B:66:0x01ad BREAK  A[LOOP:0: B:9:0x0041->B:64:0x018a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0188 A[DONT_INVERT, PHI: r21 r22 r23 r24 r25 r26 r27 r28 r29
  0x0188: PHI (r21v6 l1.z0) = (r21v5 l1.z0), (r21v7 l1.z0) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r22v6 boolean) = (r22v5 boolean), (r22v7 boolean) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r23v11 s2.a) = (r23v10 s2.a), (r23v12 s2.a) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r24v6 l1.b1) = (r24v5 l1.b1), (r24v7 l1.b1) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r25v6 java.lang.Boolean) = (r25v5 java.lang.Boolean), (r25v7 java.lang.Boolean) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r26v6 q2.f) = (r26v5 q2.f), (r26v7 q2.f) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r27v6 boolean) = (r27v5 boolean), (r27v7 boolean) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r28v6 java.lang.Integer) = (r28v5 java.lang.Integer), (r28v7 java.lang.Integer) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]
  0x0188: PHI (r29v6 t2.e) = (r29v5 t2.e), (r29v7 t2.e) binds: [B:10:0x004d, B:62:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x018a A[LOOP:0: B:9:0x0041->B:64:0x018a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x024d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(ViewStructure viewStructure, q2.m mVar, AutofillId autofillId, String str, r2.b bVar) {
        long j10;
        char c10;
        int i10;
        long j11;
        s2.a aVar;
        z0 z0Var;
        boolean z10;
        b1 b1Var;
        Boolean bool;
        q2.f fVar;
        boolean z11;
        Integer num;
        t2.e eVar;
        List list;
        Integer numValueOf;
        String strE;
        String[] strArrB;
        String[] strArrB2;
        p.o0 o0VarV;
        q2.w wVar;
        q2.w wVar2;
        p.o0 o0VarV2;
        s2.a aVar2;
        char c11;
        o0 o0Var = o0.f13600a;
        q2.w wVar3 = q2.w.f16720a;
        q2.j jVar = q2.j.f16671a;
        q2.k kVarC = mVar.c();
        if (kVarC == null || (o0VarV2 = kVarC.v()) == null) {
            j10 = 255;
            c10 = 7;
            i10 = 2;
            j11 = -9187201950435737472L;
            aVar = null;
            z0Var = null;
            z10 = false;
            b1Var = null;
            bool = null;
            fVar = null;
            z11 = false;
            num = null;
            eVar = null;
        } else {
            Object[] objArr = o0VarV2.f15416b;
            j10 = 255;
            Object[] objArr2 = o0VarV2.f15417c;
            long[] jArr = o0VarV2.f15415a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                c10 = 7;
                z0Var = null;
                z10 = false;
                aVar2 = null;
                b1Var = null;
                bool = null;
                fVar = null;
                z11 = false;
                num = null;
                eVar = null;
                i10 = 2;
                j11 = -9187201950435737472L;
                while (true) {
                    long j12 = jArr[i11];
                    Object[] objArr3 = objArr2;
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((j12 & 255) < 128) {
                                int i14 = (i11 << 3) + i13;
                                Object obj = objArr[i14];
                                Object obj2 = objArr3[i14];
                                q2.a0 a0Var = (q2.a0) obj;
                                c11 = '\b';
                                if (m9.t.a(a0Var, wVar3.c())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType");
                                    z0Var = (z0) obj2;
                                } else if (m9.t.a(a0Var, wVar3.d())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                    String str2 = (String) z8.u.d0((List) obj2);
                                    if (str2 != null) {
                                        o0Var.p(viewStructure, str2);
                                    }
                                } else if (m9.t.a(a0Var, wVar3.e())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType");
                                    b1Var = (b1) obj2;
                                } else if (m9.t.a(a0Var, wVar3.g())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString");
                                    eVar = (t2.e) obj2;
                                } else if (m9.t.a(a0Var, wVar3.i())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    o0Var.u(viewStructure, ((Boolean) obj2).booleanValue());
                                } else if (m9.t.a(a0Var, wVar3.x())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    num = (Integer) obj2;
                                } else if (m9.t.a(a0Var, wVar3.z())) {
                                    z11 = true;
                                } else if (m9.t.a(a0Var, wVar3.B())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role");
                                    fVar = (q2.f) obj2;
                                } else if (m9.t.a(a0Var, wVar3.D())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    bool = (Boolean) obj2;
                                } else if (m9.t.a(a0Var, wVar3.K())) {
                                    m9.t.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState");
                                    aVar2 = (s2.a) obj2;
                                } else if (m9.t.a(a0Var, jVar.l())) {
                                    o0Var.o(viewStructure, true);
                                } else if (m9.t.a(a0Var, jVar.n())) {
                                    o0Var.x(viewStructure, true);
                                } else if (m9.t.a(a0Var, jVar.t())) {
                                    o0Var.t(viewStructure, true);
                                } else if (m9.t.a(a0Var, jVar.y())) {
                                    z10 = true;
                                }
                            } else {
                                c11 = '\b';
                            }
                            j12 >>= c11;
                        }
                        if (i12 != 8) {
                            break;
                        }
                        if (i11 != length) {
                            break;
                        }
                        i11++;
                        objArr2 = objArr3;
                    } else if (i11 != length) {
                        break;
                    } else {
                        i11++;
                        objArr2 = objArr3;
                    }
                }
            } else {
                c10 = 7;
                i10 = 2;
                j11 = -9187201950435737472L;
                z0Var = null;
                z10 = false;
                aVar2 = null;
                b1Var = null;
                bool = null;
                fVar = null;
                z11 = false;
                num = null;
                eVar = null;
            }
            aVar = aVar2;
        }
        q2.k kVarA = q2.n.a(mVar);
        if (kVarA == null || (o0VarV = kVarA.v()) == null) {
            list = null;
        } else {
            Object[] objArr4 = o0VarV.f15416b;
            Object[] objArr5 = o0VarV.f15417c;
            long[] jArr2 = o0VarV.f15415a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i15 = 0;
                list = null;
                while (true) {
                    long j13 = jArr2[i15];
                    if ((((~j13) << c10) & j13 & j11) != j11) {
                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j13 & j10) < 128) {
                                int i18 = (i15 << 3) + i17;
                                Object obj3 = objArr4[i18];
                                Object obj4 = objArr5[i18];
                                q2.a0 a0Var2 = (q2.a0) obj3;
                                wVar2 = wVar3;
                                if (m9.t.a(a0Var2, wVar2.f())) {
                                    o0Var.s(viewStructure, false);
                                } else if (m9.t.a(a0Var2, wVar2.H())) {
                                    m9.t.c(obj4, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>");
                                    list = (List) obj4;
                                }
                            } else {
                                wVar2 = wVar3;
                            }
                            j13 >>= 8;
                            i17++;
                            wVar3 = wVar2;
                        }
                        wVar = wVar3;
                        if (i16 != 8) {
                            break;
                        }
                    } else {
                        wVar = wVar3;
                    }
                    if (i15 == length2) {
                        break;
                    }
                    i15++;
                    wVar3 = wVar;
                }
            } else {
                list = null;
            }
        }
        Integer numValueOf2 = Integer.valueOf(mVar.v());
        if (mVar.i() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        o0Var.i(viewStructure, autofillId, iIntValue);
        o0Var.v(viewStructure, iIntValue, str, null, null);
        if (z0Var != null) {
            numValueOf = Integer.valueOf(a1.b(z0Var));
        } else if (z10) {
            numValueOf = 1;
        } else {
            numValueOf = aVar != null ? Integer.valueOf(i10) : null;
        }
        if (numValueOf != null) {
            o0Var.j(viewStructure, numValueOf.intValue());
        }
        if (b1Var != null && (strArrB2 = c1.b(b1Var)) != null) {
            o0Var.h(viewStructure, strArrB2);
        }
        bVar.e().l(mVar.v(), new a(o0Var, viewStructure));
        if (bool != null) {
            o0Var.y(viewStructure, bool.booleanValue());
        }
        if (aVar != null) {
            o0Var.l(viewStructure, true);
            o0Var.m(viewStructure, aVar == s2.a.On);
        } else if (bool != null) {
            if (!(fVar == null ? false : q2.f.m(fVar.p(), q2.f.f16645b.h()))) {
                o0Var.l(viewStructure, true);
                o0Var.m(viewStructure, bool.booleanValue());
            }
        }
        boolean z12 = z11 || (b1Var != null && (strArrB = c1.b(b1Var)) != null && z8.n.K(strArrB, (String) z8.n.Q(c1.b(b1.f13551a.a()))));
        if (z12) {
            o0Var.q(viewStructure, true);
        }
        o0Var.A(viewStructure, mVar.p() ? 4 : 0);
        if (list != null) {
            int size = list.size();
            String str3 = "";
            for (int i19 = 0; i19 < size; i19++) {
                str3 = str3 + ((t2.e) list.get(i19)).h() + '\n';
            }
            o0Var.z(viewStructure, str3);
            o0Var.n(viewStructure, "android.widget.TextView");
        }
        if (mVar.k().isEmpty() && fVar != null && (strE = i4.e(fVar.p())) != null) {
            o0Var.n(viewStructure, strE);
        }
        if (z10) {
            o0Var.n(viewStructure, "android.widget.EditText");
            if (Build.VERSION.SDK_INT >= 28 && num != null) {
                s0.f13602a.a(viewStructure, num.intValue());
            }
            if (eVar != null) {
                o0Var.k(viewStructure, o0Var.b(eVar.h()));
            }
            if (z12) {
                o0Var.w(viewStructure, 129);
            }
        }
    }
}
