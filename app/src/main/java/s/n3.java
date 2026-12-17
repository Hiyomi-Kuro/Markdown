package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f17787a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f17788b = new float[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x f17789c = new x(new int[2], new float[2], new float[][]{new float[2], new float[2]});

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m0[] f17790a;

        a(__NativeAlias_t_a0f149 tVar, float f10, float f11) {
            int iB = tVar.b();
            m0[] m0VarArr = new m0[iB];
            for (int i10 = 0; i10 < iB; i10++) {
                m0VarArr[i10] = new m0(f10, f11, tVar.a(i10));
            }
            this.f17790a = m0VarArr;
        }

        @Override // s.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m0 get(int i10) {
            return this.f17790a[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m0 f17791a;

        b(float f10, float f11) {
            this.f17791a = new m0(f10, f11, 0.0f, 4, null);
        }

        @Override // s.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m0 get(int i10) {
            return this.f17791a;
        }
    }

    public static final x b() {
        return f17789c;
    }

    public static final float[] c() {
        return f17788b;
    }

    public static final long e(q3 q3Var, long j10) {
        long jE = j10 - ((long) q3Var.e());
        long jF = q3Var.f();
        if (jE < 0) {
            jE = 0;
        }
        return jE > jF ? jF : jE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v f(__NativeAlias_t_a0f149 tVar, float f10, float f11) {
        return tVar != null ? new a(tVar, f10, f11) : new b(f10, f11);
    }

    public static final __NativeAlias_t_a0f149 g(m3 m3Var, long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return m3Var.d(j10 * 1000000, tVar, tVar2, tVar3);
    }

    public static final int[] d() {
        return f17787a;
    }

}
