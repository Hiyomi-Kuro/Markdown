package a5;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j0 implements k5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f277a = new j0();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f278q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f279r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, String str) {
            super(0);
            this.f278q = context;
            this.f279r = str;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File b() {
            return o4.a.a(this.f278q, this.f279r);
        }
    }

    private j0() {
    }

    @Override // k5.c
    public File a(Context context, String str) {
        return o4.a.a(context, str);
    }

    @Override // k5.c
    public Object b(Context context, String str, c9.e eVar) {
        return p4.j.c(p4.j.f15948a, d5.k.f9278a, null, null, null, new a(context, str), 14, null);
    }
}
