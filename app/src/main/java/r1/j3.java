package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17162a = a.f17163a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f17163a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        CounterClockwise,
        Clockwise;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f17167s = f9.b.a(values());
    }

    void a(j3 j3Var, long j10);

    void b(float f10, float f11, float f12, float f13);

    boolean c();

    void close();

    void d(float f10, float f11);

    void e(float f10, float f11, float f12, float f13, float f14, float f15);

    void f(int i10);

    void g(float f10, float f11, float f12, float f13);

    q1.g getBounds();

    int h();

    void i(q1.i iVar, b bVar);

    boolean isEmpty();

    void j(float f10, float f11);

    void k(float f10, float f11, float f12, float f13, float f14, float f15);

    void l();

    boolean m(j3 j3Var, j3 j3Var2, int i10);

    void n(long j10);

    void o(q1.g gVar, b bVar);

    void p(float f10, float f11);

    void q(float f10, float f11);

    void reset();
}
