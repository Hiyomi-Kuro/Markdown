package v7;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Dialog f20858p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f20859q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f20860r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f20861s;

    public a(Dialog dialog, Rect rect) {
        this.f20858p = dialog;
        this.f20859q = rect.left;
        this.f20860r = rect.top;
        this.f20861s = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f20859q + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f20860r + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.f20861s;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f20858p.onTouchEvent(motionEventObtain);
    }
}
