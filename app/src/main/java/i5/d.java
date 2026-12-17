package i5;

import java.util.List;
import l9.p;
import m9.v;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11925a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f11926b = new f("ContentDescription", a.f11928q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f11927c = new f("TestTag", b.f11929q);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f11928q = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List a(List list, List list2) {
            List listL0;
            if (list == null || (listL0 = u.L0(list)) == null) {
                return list2;
            }
            listL0.addAll(list2);
            return listL0;
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return a((List) obj, (List) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f11929q = new b();

        b() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String a(String str, String str2) {
            return str;
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return a((String) obj, (String) obj2);
        }
    }

    private d() {
    }

    public final f a() {
        return f11926b;
    }
}
