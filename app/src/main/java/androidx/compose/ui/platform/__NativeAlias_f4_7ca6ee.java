package androidx.compose.ui.platform;

import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_f4_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_f4_7ca6ee f2867a = new __NativeAlias_f4_7ca6ee();

    private __NativeAlias_f4_7ca6ee() {
    }

    public final int a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    public final int b(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    public final void c(RenderNode renderNode, int i10) {
        renderNode.setAmbientShadowColor(i10);
    }

    public final void d(RenderNode renderNode, int i10) {
        renderNode.setSpotShadowColor(i10);
    }
}
