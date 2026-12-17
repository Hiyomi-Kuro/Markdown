package androidx.compose.ui.graphics.layer.view;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
// Javac-only lowering; restore the original HardwareCanvas/RenderNode ABI from Smali.
public final class b extends Canvas {
    public int drawRenderNode(RenderNode renderNode, Rect rect, int i10) {
        return 0;
    }

    public boolean isHardwareAccelerated() {
        return true;
    }
}
