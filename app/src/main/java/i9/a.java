package i9;

import q9.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends h9.a {

    /* JADX INFO: renamed from: i9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0211a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0211a f11953a = new C0211a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f11954b;

        static {
            Integer num = null;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f11954b = num2;
        }

        private C0211a() {
        }
    }

    private final boolean d(int i10) {
        Integer num = C0211a.f11954b;
        return num == null || num.intValue() >= i10;
    }

    @Override // g9.a
    public c b() {
        return d(34) ? new r9.a() : super.b();
    }
}
