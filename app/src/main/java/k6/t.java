package k6;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f13320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f13321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.b f13322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f13323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.work.b f13324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13325f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean a() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public t(UUID uuid, a aVar, androidx.work.b bVar, List list, androidx.work.b bVar2, int i10) {
        this.f13320a = uuid;
        this.f13321b = aVar;
        this.f13322c = bVar;
        this.f13323d = new HashSet(list);
        this.f13324e = bVar2;
        this.f13325f = i10;
    }

    public a a() {
        return this.f13321b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f13325f == tVar.f13325f && this.f13320a.equals(tVar.f13320a) && this.f13321b == tVar.f13321b && this.f13322c.equals(tVar.f13322c) && this.f13323d.equals(tVar.f13323d)) {
            return this.f13324e.equals(tVar.f13324e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.f13320a.hashCode() * 31) + this.f13321b.hashCode()) * 31) + this.f13322c.hashCode()) * 31) + this.f13323d.hashCode()) * 31) + this.f13324e.hashCode()) * 31) + this.f13325f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f13320a + "', mState=" + this.f13321b + ", mOutputData=" + this.f13322c + ", mTags=" + this.f13323d + ", mProgress=" + this.f13324e + '}';
    }
}
