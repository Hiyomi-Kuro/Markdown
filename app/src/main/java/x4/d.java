package x4;

import android.view.ViewGroup;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ViewGroup f23111q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.fragment.app.i iVar, ViewGroup viewGroup) {
        super(iVar, "Attempting to use <fragment> tag to add fragment " + iVar + " to container " + viewGroup);
        t.e(iVar, "fragment");
        this.f23111q = viewGroup;
    }
}
