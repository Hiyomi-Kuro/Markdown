package j7;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends Exception {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final Status f12896p;

    public a(Status status) {
        super(status.b() + ": " + (status.c() != null ? status.c() : ""));
        this.f12896p = status;
    }
}
