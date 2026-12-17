package g0;

import android.view.textclassifier.TextClassification;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextClassification f10637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10638c;

    public h(Object obj, TextClassification textClassification, int i10) {
        super(obj);
        this.f10637b = textClassification;
        this.f10638c = i10;
    }

    public final int b() {
        return this.f10638c;
    }

    public final TextClassification c() {
        return this.f10637b;
    }

    public String toString() {
        return "TextContextMenuRemoteActionItem(key=" + a() + ", textClassification=" + this.f10637b + ", index=" + this.f10638c + ')';
    }
}
