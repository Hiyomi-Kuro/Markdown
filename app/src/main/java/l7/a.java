package l7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: l7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0259a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f13892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f13893b;

        /* synthetic */ C0259a(Object obj, c cVar) {
            b.a(obj);
            this.f13893b = obj;
            this.f13892a = new ArrayList();
        }

        public C0259a a(String str, Object obj) {
            List list = this.f13892a;
            b.a(str);
            list.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f13893b.getClass().getSimpleName());
            sb2.append('{');
            int size = this.f13892a.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) this.f13892a.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static C0259a c(Object obj) {
        return new C0259a(obj, null);
    }
}
