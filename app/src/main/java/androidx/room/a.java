package androidx.room;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c6.c.InterfaceC0118c f5534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h.d f5537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f5538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h.JournalMode f5540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f5541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f5542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f5543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5545l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f5546m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f5547n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final File f5548o;

    public a(Context context, String str, c6.c.InterfaceC0118c interfaceC0118c, h.d dVar, List list, boolean z10, h.JournalMode cVar, Executor executor, Executor executor2, boolean z11, boolean z12, boolean z13, Set set, String str2, File file) {
        this.f5534a = interfaceC0118c;
        this.f5535b = context;
        this.f5536c = str;
        this.f5537d = dVar;
        this.f5538e = list;
        this.f5539f = z10;
        this.f5540g = cVar;
        this.f5541h = executor;
        this.f5542i = executor2;
        this.f5543j = z11;
        this.f5544k = z12;
        this.f5545l = z13;
        this.f5546m = set;
        this.f5547n = str2;
        this.f5548o = file;
    }

    public boolean a(int i10, int i11) {
        Set set;
        return (i10 <= i11 || !this.f5545l) && this.f5544k && ((set = this.f5546m) == null || !set.contains(Integer.valueOf(i10)));
    }
}
