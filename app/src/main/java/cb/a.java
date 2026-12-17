package cb;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import m9.k;
import m9.t;
import s9.f;
import z8.o0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends db.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0121a f7222g = new C0121a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f7223h = new a(1, 0, 7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f7224i = new a(new int[0]);

    /* JADX INFO: renamed from: cb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0121a {
        public /* synthetic */ C0121a(k kVar) {
            this();
        }

        public final a a(InputStream inputStream) throws java.io.IOException {
            t.e(inputStream, "stream");
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            f fVar = new f(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(u.w(fVar, 10));
            Iterator it = fVar.iterator();
            while (it.hasNext()) {
                ((o0) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrI0 = u.I0(arrayList);
            return new a(Arrays.copyOf(iArrI0, iArrI0.length));
        }

        private C0121a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int... iArr) {
        super(Arrays.copyOf(iArr, iArr.length));
        t.e(iArr, "numbers");
    }

    public boolean h() {
        return f(f7223h);
    }
}
