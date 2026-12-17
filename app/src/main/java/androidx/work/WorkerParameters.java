package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import k6.f;
import k6.p;
import k6.w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f5791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f5792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f5793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f5794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f5796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u6.a f5797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private w f5798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p f5799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f f5800j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f5801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f5802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f5803c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f5801a = list;
            this.f5802b = list;
        }
    }

    public WorkerParameters(UUID uuid, b bVar, Collection collection, a aVar, int i10, Executor executor, u6.a aVar2, w wVar, p pVar, f fVar) {
        this.f5791a = uuid;
        this.f5792b = bVar;
        this.f5793c = new HashSet(collection);
        this.f5794d = aVar;
        this.f5795e = i10;
        this.f5796f = executor;
        this.f5797g = aVar2;
        this.f5798h = wVar;
        this.f5799i = pVar;
        this.f5800j = fVar;
    }

    public Executor a() {
        return this.f5796f;
    }

    public f b() {
        return this.f5800j;
    }

    public UUID c() {
        return this.f5791a;
    }

    public b d() {
        return this.f5792b;
    }

    public int e() {
        return this.f5795e;
    }

    public u6.a f() {
        return this.f5797g;
    }

    public w g() {
        return this.f5798h;
    }
}
