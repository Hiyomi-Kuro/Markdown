package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static final __NativeAlias_p_a0f149 a(float f10) {
        return new __NativeAlias_p_a0f149(f10);
    }

    public static final q b(float f10, float f11) {
        return new q(f10, f11);
    }

    public static final r c(float f10, float f11, float f12) {
        return new r(f10, f11, f12);
    }

    public static final s d(float f10, float f11, float f12, float f13) {
        return new s(f10, f11, f12, f13);
    }

    public static final __NativeAlias_t_a0f149 e(__NativeAlias_t_a0f149 tVar) {
        __NativeAlias_t_a0f149 tVarG = g(tVar);
        int iB = tVarG.b();
        for (int i10 = 0; i10 < iB; i10++) {
            tVarG.e(i10, tVar.a(i10));
        }
        return tVarG;
    }

    public static final void f(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2) {
        int iB = tVar.b();
        for (int i10 = 0; i10 < iB; i10++) {
            tVar.e(i10, tVar2.a(i10));
        }
    }

    public static final __NativeAlias_t_a0f149 g(__NativeAlias_t_a0f149 tVar) {
        __NativeAlias_t_a0f149 tVarC = tVar.c();
        m9.t.c(tVarC, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return tVarC;
    }
}
