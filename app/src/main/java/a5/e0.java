package a5;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f162g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f163h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f169f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a5.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0002a extends e9.d {

            /* JADX INFO: synthetic captured owner */
            final /* synthetic */ a f173v;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f170s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f171t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f172u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f174w;

            C0002a(a aVar, c9.e eVar) {
                super(eVar);
                this.f173v = aVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f172u = obj;
                this.f174w |= IntCompanionObject.MIN_VALUE;
                return this.f173v.a(null, 0, this);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object a(Context context, int i10, c9.e eVar) {
            C0002a c0002a;
            d5.e eVarW;
            if (eVar instanceof C0002a) {
                c0002a = (C0002a) eVar;
                int i11 = c0002a.f174w;
                if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                    c0002a.f174w = i11 - IntCompanionObject.MIN_VALUE;
                } else {
                    c0002a = new C0002a(this, eVar);
                }
            } else {
                c0002a = new C0002a(this, eVar);
            }
            Object objA = c0002a.f172u;
            Object objF = d9.b.f();
            int i12 = c0002a.f174w;
            try {
                if (i12 == 0) {
                    y8.y.b(objA);
                    k5.b bVar = k5.b.f13236a;
                    j0 j0Var = j0.f277a;
                    String strF = f1.f(i10);
                    c0002a.f170s = context;
                    c0002a.f171t = i10;
                    c0002a.f174w = 1;
                    objA = bVar.a(context, j0Var, strF, c0002a);
                    if (objA == objF) {
                        return objF;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c0002a.f171t;
                    context = (Context) c0002a.f170s;
                    y8.y.b(objA);
                }
                eVarW = (d5.e) objA;
            } catch (Throwable failure) {
                if (failure instanceof p4.d) {
                    p4.d corruptedState = (p4.d) failure;
                    Log.e("GlanceAppWidget", "Set of layout structures for App Widget id " + i10 + " is corrupted", corruptedState);
                    eVarW = d5.e.W();
                } else if (failure instanceof IOException) {
                    IOException ioFailure = (IOException) failure;
                    Log.e("GlanceAppWidget", "I/O error reading set of layout structures for App Widget id " + i10, ioFailure);
                    eVarW = d5.e.W();
                } else {
                    throw failure;
                }
            }
            Context context2 = context;
            int i13 = i10;
            List<d5.f> listX = eVarW.X();
            LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(listX, 10)), 16));
            for (d5.f fVar : listX) {
                y8.v vVarA = y8.c0.a(fVar.S(), e9.b.c(fVar.T()));
                linkedHashMap.put(vVarA.c(), vVarA.d());
            }
            Map mapV = z8.p0.v(linkedHashMap);
            return new e0(context2, mapV, eVarW.Y(), i13, null, z8.u.M0(mapV.values()), 16, null);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: synthetic captured owner */
        final /* synthetic */ e0 f177v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f175t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f176u;

        b(e0 e0Var, c9.e eVar) {
            super(2, eVar);
            this.f177v = e0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(d5.e eVar, c9.e eVar2) {
            return ((b) a(eVar, eVar2)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((d5.e) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f177v, eVar);
            bVar.f176u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f175t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            androidx.glance.appwidget.protobuf.t.a aVarO = ((d5.e) this.f176u).O();
            e0 e0Var = this.f177v;
            d5.e.a aVar = (d5.e.a) aVarO;
            aVar.v(aVar.u());
            aVar.t();
            for (Object objEntry : e0Var.f165b.entrySet()) {
                Map.Entry entry = (Map.Entry) objEntry;
                d5.g gVar = (d5.g) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (e0Var.f168e.contains(e9.b.c(iIntValue))) {
                    d5.f.a aVarU = d5.f.U();
                    aVarU.s(gVar);
                    aVarU.t(iIntValue);
                    aVar.s(aVarU);
                }
            }
            return aVar.j();
        }
    }

    private e0(Context context, Map map, int i10, int i11, Set set, Set set2) {
        this.f164a = context;
        this.f165b = map;
        this.f166c = i10;
        this.f167d = i11;
        this.f168e = set;
        this.f169f = set2;
    }

    public final int c(y4.i iVar) {
        d5.g gVarB = f1.b(this.f164a, iVar);
        synchronized (this) {
            Integer num = (Integer) this.f165b.get(gVarB);
            if (num != null) {
                int iIntValue = num.intValue();
                this.f168e.add(Integer.valueOf(iIntValue));
                return iIntValue;
            }
            int iB = this.f166c;
            while (this.f169f.contains(Integer.valueOf(iB))) {
                iB = (iB + 1) % h0.b();
                if (iB == this.f166c) {
                    throw new IllegalArgumentException("Cannot assign a valid layout index to the new layout: no free index left.");
                }
            }
            this.f166c = (iB + 1) % h0.b();
            this.f168e.add(Integer.valueOf(iB));
            this.f169f.add(Integer.valueOf(iB));
            this.f165b.put(gVarB, Integer.valueOf(iB));
            return iB;
        }
    }

    public final Object d(c9.e eVar) {
        Object objE = k5.b.f13236a.e(this.f164a, j0.f277a, f1.f(this.f167d), new b(this, null), eVar);
        return objE == d9.b.f() ? objE : y8.n0.f23721a;
    }

    /* synthetic */ e0(Context context, Map map, int i10, int i11, Set set, Set set2, int i12, m9.k kVar) {
        this(context, map, i10, i11, (i12 & 16) != 0 ? new LinkedHashSet() : set, (i12 & 32) != 0 ? new LinkedHashSet() : set2);
    }
}
