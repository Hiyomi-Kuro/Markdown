package x4;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.fragment.app.i f23114q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f23115r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.fragment.app.i iVar, androidx.fragment.app.i iVar2, int i10) {
        super(iVar, "Attempting to nest fragment " + iVar + " within the view of parent fragment " + iVar2 + " via container with ID " + i10 + " without using parent's childFragmentManager");
        t.e(iVar, "fragment");
        t.e(iVar2, "expectedParentFragment");
        this.f23114q = iVar2;
        this.f23115r = i10;
    }
}
