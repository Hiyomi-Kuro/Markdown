package p0;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import i0.v0;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c9.i f15435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q0 f15437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a3.i f15438d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextClassifier f15440f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xc.a f15439e = xc.c.b(false, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x0.g2 f15441g = x0.a5.f(null, x0.a5.n());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f15442h = new Object();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        final a0 A;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15443s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15444t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15445u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        long f15446v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f15447w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f15449y;

        a(a0 a0Var, c9.e eVar) {
            super(eVar);
            this.A = a0Var;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15447w = obj;
            this.f15449y |= IntCompanionObject.MIN_VALUE;
            return this.A.l(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        final a0 A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15450t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f15451u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ CharSequence f15453w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f15454x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0 a0Var, CharSequence charSequence, long j10, c9.e eVar) {
            super(2, eVar);
            this.A = a0Var;
            this.f15453w = charSequence;
            this.f15454x = j10;
        }

        public final Object D(TextClassifier textClassifier, c9.e eVar) {
            return ((b) a(textClassifier, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.A, this.f15453w, this.f15454x, eVar);
            bVar.f15451u = obj;
            return bVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(__NativeAlias_s_f187ce.a(obj), (c9.e) obj2);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15450t;
            if (i10 == 0) {
                y8.y.b(obj);
                TextClassifier textClassifierA = __NativeAlias_s_f187ce.a(this.f15451u);
                a0 a0Var = this.A;
                CharSequence charSequence = this.f15453w;
                long j10 = this.f15454x;
                this.f15450t = 1;
                if (a0Var.l(charSequence, j10, textClassifierA, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {

        final a0 A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15455t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15456u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f15457v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.p f15459x;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15460t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ TextClassifier f15461u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ l9.p f15462v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(TextClassifier textClassifier, l9.p pVar, c9.e eVar) {
                super(2, eVar);
                this.f15461u = textClassifier;
                this.f15462v = pVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(oc.j0 j0Var, c9.e eVar) {
                return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return D((oc.j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new a(this.f15461u, this.f15462v, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f15460t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    return obj;
                }
                y8.y.b(obj);
                TextClassifier textClassifier = this.f15461u;
                if (textClassifier == null) {
                    return null;
                }
                l9.p pVar = this.f15462v;
                this.f15460t = 1;
                Object objU = pVar.u(textClassifier, this);
                return objU == objF ? objF : objU;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15463t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ a0 f15464u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a0 a0Var, c9.e eVar) {
                super(2, eVar);
                this.f15464u = a0Var;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(oc.j0 j0Var, c9.e eVar) {
                return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return D((oc.j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new b(this.f15464u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f15463t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                TextClassifier textClassifierA = __NativeAlias_j2_f187ce.f15580a.a(this.f15464u.f15436b, this.f15464u.f15437c);
                this.f15464u.f15440f = textClassifierA;
                return textClassifierA;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a0 a0Var, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.A = a0Var;
            this.f15459x = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((c) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new c(this.A, this.f15459x, eVar);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0094 A[RETURN] */
        @Override // e9.a
        public final Object z(Object obj) {
            a0 a0Var;
            xc.a aVar;
            TextClassifier textClassifierA = null;
            Object objF = d9.b.f();
            int i10 = this.f15457v;
            if (i10 == 3) {
                y8.y.b(obj);
                return obj;
            }
            if (i10 != 0 && i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (i10 == 2) {
                aVar = (xc.a) this.f15455t;
                try {
                    y8.y.b(obj);
                } catch (Throwable th) {
                    aVar.c(null);
                    throw th;
                }
                try {
                    textClassifierA = __NativeAlias_s_f187ce.a(obj);
                } catch (Throwable th2) {
                    aVar.c(null);
                    throw th2;
                }
            } else {
                if (i10 == 1) {
                    a0Var = (a0) this.f15456u;
                    aVar = (xc.a) this.f15455t;
                    y8.y.b(obj);
                } else {
                    y8.y.b(obj);
                    aVar = this.A.f15439e;
                    a0Var = this.A;
                    this.f15455t = aVar;
                    this.f15456u = a0Var;
                    this.f15457v = 1;
                    Object objD = aVar.d(null, this);
                    if (objD == objF) {
                        return objF;
                    }
                }
                boolean z10 = false;
                Object objC = null;
                try {
                    textClassifierA = a0Var.f15440f;
                    if (textClassifierA == null || textClassifierA.isDestroyed()) {
                        b bVar = new b(a0Var, null);
                        this.f15455t = aVar;
                        this.f15456u = null;
                        this.f15457v = 2;
                        objC = oc.r2.c(300L, bVar, this);
                        z10 = true;
                    }
                } catch (Throwable th3) {
                    aVar.c(null);
                    throw th3;
                }
                if (z10) {
                    if (objC == objF) {
                        return objF;
                    }
                    try {
                        textClassifierA = __NativeAlias_s_f187ce.a(objC);
                    } catch (Throwable th4) {
                        aVar.c(null);
                        throw th4;
                    }
                }
            }
            aVar.c(null);
            a aVar3 = new a(textClassifierA, this.f15459x, null);
            this.f15455t = null;
            this.f15456u = null;
            this.f15457v = 3;
            Object objC2 = oc.r2.c(200L, aVar3, this);
            if (objC2 == objF) {
                return objF;
            }
            return objC2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {
        final /* synthetic */ long A;
        final /* synthetic */ a0 B;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15465t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15466u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f15467v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        long f15468w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f15469x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private /* synthetic */ Object f15470y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ CharSequence f15471z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(CharSequence charSequence, long j10, a0 a0Var, c9.e eVar) {
            super(2, eVar);
            this.f15471z = charSequence;
            this.A = j10;
            this.B = a0Var;
        }

        public final Object D(TextClassifier textClassifier, c9.e eVar) {
            return ((d) a(textClassifier, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = new d(this.f15471z, this.A, this.B, eVar);
            dVar.f15470y = obj;
            return dVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(__NativeAlias_s_f187ce.a(obj), (c9.e) obj2);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            long j10;
            a0 a0Var;
            xc.a aVar;
            CharSequence charSequence;
            long j11;
            TextSelection textSelectionA;
            Object objF = d9.b.f();
            int i10 = this.f15469x;
            if (i10 == 0) {
                y8.y.b(obj);
                TextClassifier textClassifierA = __NativeAlias_s_f187ce.a(this.f15470y);
                l0.a();
                TextSelection.Request.Builder defaultLocales = k0.a(this.f15471z, t2.v2.l(this.A), t2.v2.k(this.A)).setDefaultLocales(this.B.m());
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 31) {
                    defaultLocales.setIncludeTextClassification(true);
                }
                TextSelection textSelectionSuggestSelection = textClassifierA.suggestSelection(defaultLocales.build());
                long jB = t2.w2.b(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
                if (i11 < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                    a0 a0Var2 = this.B;
                    CharSequence charSequence2 = this.f15471z;
                    this.f15468w = jB;
                    this.f15469x = 2;
                    if (a0Var2.l(charSequence2, jB, textClassifierA, this) != objF) {
                        j10 = jB;
                        j11 = j10;
                    }
                } else {
                    xc.a aVar2 = this.B.f15439e;
                    a0Var = this.B;
                    CharSequence charSequence3 = this.f15471z;
                    this.f15470y = textSelectionSuggestSelection;
                    this.f15465t = aVar2;
                    this.f15466u = a0Var;
                    this.f15467v = charSequence3;
                    this.f15468w = jB;
                    this.f15469x = 1;
                    if (aVar2.d(null, this) != objF) {
                        aVar = aVar2;
                        charSequence = charSequence3;
                        j11 = jB;
                        textSelectionA = textSelectionSuggestSelection;
                        TextClassification textClassification = textSelectionA.getTextClassification();
                        m9.t.b(textClassification);
                        a0Var.p(new a2(charSequence, j11, textClassification, null));
                        y8.n0 n0Var = y8.n0.f23721a;
                    }
                }
                return objF;
            }
            if (i10 == 1) {
                long j12 = this.f15468w;
                CharSequence charSequence4 = (CharSequence) this.f15467v;
                a0Var = (a0) this.f15466u;
                aVar = (xc.a) this.f15465t;
                textSelectionA = __NativeAlias_j0_f187ce.a(this.f15470y);
                y8.y.b(obj);
                j11 = j12;
                charSequence = charSequence4;
                try {
                    TextClassification textClassification2 = textSelectionA.getTextClassification();
                    m9.t.b(textClassification2);
                    a0Var.p(new a2(charSequence, j11, textClassification2, null));
                    y8.n0 n0Var2 = y8.n0.f23721a;
                } finally {
                    aVar.c(null);
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f15468w;
                y8.y.b(obj);
                j11 = j10;
            }
            return t2.v2.b(j11);
        }
    }

    public a0(c9.i iVar, Context context, q0 q0Var, a3.i iVar2) {
        this.f15435a = iVar;
        this.f15436b = context;
        this.f15437c = q0Var;
        this.f15438d = iVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(CharSequence text, long range, TextClassifier classifier, c9.e continuation) {
        a state;
        if (continuation instanceof a && ((((a) continuation).f15449y & IntCompanionObject.MIN_VALUE) != 0)) {
            state = (a) continuation;
            state.f15449y &= ~IntCompanionObject.MIN_VALUE;
        } else state = new a(this, continuation);
        Object result = state.f15447w;
        Object suspended = d9.b.f();
        xc.a lock;
        TextClassification classified;
        if (state.f15449y == 2) {
            range = state.f15446v;
            lock = (xc.a) state.f15445u;
            classified = w.a(state.f15444t);
            text = (CharSequence) state.f15443s;
            try { y8.y.b(result); }
            catch (Throwable failure) { lock.c(null); throw failure; }
        } else {
            if (state.f15449y == 0) {
                y8.y.b(result);
                lock = this.f15439e;
                state.f15443s = text; state.f15444t = classifier;
                state.f15445u = lock; state.f15446v = range; state.f15449y = 1;
                if (lock.d(null, state) == suspended) return suspended;
            } else if (state.f15449y == 1) {
                range = state.f15446v; lock = (xc.a) state.f15445u;
                classifier = __NativeAlias_s_f187ce.a(state.f15444t);
                text = (CharSequence) state.f15443s;
                y8.y.b(result);
            } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            try {
                a2 cached = n();
                if (cached != null && o0.g(cached, text, range)) return y8.n0.f23721a;
            } finally { lock.c(null); }
            z.a();
            classified = classifier.classifyText(__NativeAlias_y_f187ce.a(text, t2.v2.l(range), t2.v2.k(range)).setDefaultLocales(m()).build());
            lock = this.f15439e;
            state.f15443s = text; state.f15444t = classified;
            state.f15445u = lock; state.f15446v = range; state.f15449y = 2;
            if (lock.d(null, state) == suspended) return suspended;
        }
        try { p(new a2(text, range, classified, null)); return y8.n0.f23721a; }
        finally { lock.c(null); }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocaleList m() {
        LocaleList localeListC;
        a3.i iVar = this.f15438d;
        if (iVar != null && (localeListC = __NativeAlias_j2_f187ce.f15580a.c(iVar)) != null) {
            return localeListC;
        }
        x.a();
        return n0.o2.a(new Locale[]{a3.h.f21b.a().a()});
    }

    private final a2 n() {
        return (a2) this.f15441g.getValue();
    }

    private final Object o(l9.p pVar, c9.e eVar) {
        return oc.i.g(this.f15435a, new c(this, pVar, null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(a2 a2Var) {
        this.f15441g.setValue(a2Var);
    }

    @Override // p0.r
    public Object a(CharSequence charSequence, long j10, c9.e eVar) {
        return (charSequence.length() == 0 || t2.v2.h(j10)) ? y8.n0.f23721a : o(new b(this, charSequence, j10, null), eVar);
    }

    @Override // p0.r
    public Object b(CharSequence charSequence, long j10, c9.e eVar) {
        if (charSequence.length() == 0 || t2.v2.h(j10)) {
            return null;
        }
        return o(new d(charSequence, j10, this, null), eVar);
    }

    public final void k(f0.a aVar, CharSequence charSequence, long j10, l9.l lVar) {
        TextClassification textClassificationQ = q(charSequence, j10);
        if (textClassificationQ == null) {
            lVar.m(aVar);
            return;
        }
        if (!textClassificationQ.getActions().isEmpty()) {
            f0.c.c(aVar, this.f15442h, textClassificationQ, 0);
        } else if (__NativeAlias_j2_f187ce.f15580a.b(textClassificationQ)) {
            f0.c.c(aVar, this.f15442h, textClassificationQ, -1);
        }
        lVar.m(aVar);
        List actions = textClassificationQ.getActions();
        int size = actions.size();
        for (int i10 = 0; i10 < size; i10++) {
            v0.a(actions.get(i10));
            if (i10 > 0) {
                f0.c.c(aVar, this.f15442h, textClassificationQ, i10);
            }
        }
    }

    public final TextClassification q(CharSequence charSequence, long j10) {
        if (!xc.a.C0396a.b(this.f15439e, null, 1, null)) {
            return null;
        }
        a2 a2VarN = n();
        TextClassification textClassificationC = (a2VarN == null || !o0.g(a2VarN, charSequence, j10)) ? null : a2VarN.c();
        xc.a.C0396a.c(this.f15439e, null, 1, null);
        return textClassificationC;
    }
}
