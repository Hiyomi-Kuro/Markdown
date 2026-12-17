package d2;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f9112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseLongArray f9113b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f9114c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f9115d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9116e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9117f = -1;

    private final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.f9113b.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.f9113b;
                long j10 = this.f9112a;
                this.f9112a = 1 + j10;
                sparseLongArray.put(pointerId, j10);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.f9113b.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.f9113b;
            long j11 = this.f9112a;
            this.f9112a = 1 + j11;
            sparseLongArray2.put(pointerId2, j11);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f9114c.put(pointerId2, true);
            }
        }
    }

    private final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.f9116e && source == this.f9117f) {
            return;
        }
        this.f9116e = toolType;
        this.f9117f = source;
        this.f9114c.clear();
        this.f9113b.clear();
    }

    private final g0 d(n0 n0Var, MotionEvent motionEvent, int i10, boolean z10) {
        long jY;
        long jA;
        int iE;
        long jC;
        int i11;
        long jF = f(motionEvent.getPointerId(i10));
        float pressure = motionEvent.getPressure(i10);
        float x10 = motionEvent.getX(i10);
        long j10 = 4294967295L;
        long jE = q1.e.e((((long) Float.floatToRawIntBits(motionEvent.getY(i10))) & 4294967295L) | (((long) Float.floatToRawIntBits(x10)) << 32));
        long jG = q1.e.g(jE, 0.0f, 0.0f, 3, null);
        if (i10 == 0) {
            float rawX = motionEvent.getRawX();
            jA = q1.e.e((((long) Float.floatToRawIntBits(motionEvent.getRawY())) & 4294967295L) | (((long) Float.floatToRawIntBits(rawX)) << 32));
            jY = n0Var.y(jA);
        } else if (Build.VERSION.SDK_INT >= 29) {
            jA = m.f9119a.a(motionEvent, i10);
            jY = n0Var.y(jA);
        } else {
            long jO = n0Var.o(jE);
            jY = jE;
            jA = jO;
        }
        int toolType = motionEvent.getToolType(i10);
        if (toolType == 0) {
            iE = m0.f9120a.e();
        } else if (toolType == 1) {
            iE = m0.f9120a.d();
        } else if (toolType == 2) {
            iE = m0.f9120a.c();
        } else if (toolType != 3) {
            iE = toolType != 4 ? m0.f9120a.e() : m0.f9120a.a();
        } else {
            iE = m0.f9120a.b();
        }
        ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
        int historySize = motionEvent.getHistorySize();
        int i12 = 0;
        while (i12 < historySize) {
            float historicalX = motionEvent.getHistoricalX(i10, i12);
            float historicalY = motionEvent.getHistoricalY(i10, i12);
            long j11 = j10;
            if ((Float.floatToRawIntBits(historicalX) & IntCompanionObject.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(historicalY) & IntCompanionObject.MAX_VALUE) >= 2139095040) {
                i11 = i12;
            } else {
                long jE2 = q1.e.e((((long) Float.floatToRawIntBits(historicalX)) << 32) | (((long) Float.floatToRawIntBits(historicalY)) & j11));
                i11 = i12;
                arrayList.add(new e(motionEvent.getHistoricalEventTime(i11), jE2, jE2, null));
            }
            i12 = i11 + 1;
            j10 = j11;
        }
        long j12 = j10;
        if (motionEvent.getActionMasked() == 8) {
            float axisValue = motionEvent.getAxisValue(10);
            jC = q1.e.e((((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f)) & j12) | (((long) Float.floatToRawIntBits(axisValue)) << 32));
        } else {
            jC = q1.e.f16606b.c();
        }
        long j13 = jC;
        return new g0(jF, motionEvent.getEventTime(), jA, jY, z10, pressure, iE, this.f9114c.get(motionEvent.getPointerId(i10), false), arrayList, j13, jG, null);
    }

    private final long f(int i10) {
        long jValueAt;
        int iIndexOfKey = this.f9113b.indexOfKey(i10);
        if (iIndexOfKey >= 0) {
            jValueAt = this.f9113b.valueAt(iIndexOfKey);
        } else {
            jValueAt = this.f9112a;
            this.f9112a = 1 + jValueAt;
            this.f9113b.put(i10, jValueAt);
        }
        return c0.a(jValueAt);
    }

    private final boolean g(MotionEvent motionEvent, int i10) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            if (motionEvent.getPointerId(i11) == i10) {
                return true;
            }
        }
        return false;
    }

    private final void h(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.f9114c.get(pointerId, false)) {
                this.f9113b.delete(pointerId);
                this.f9114c.delete(pointerId);
            }
        }
        if (this.f9113b.size() > motionEvent.getPointerCount()) {
            for (int size = this.f9113b.size() - 1; -1 < size; size--) {
                int iKeyAt = this.f9113b.keyAt(size);
                if (!g(motionEvent, iKeyAt)) {
                    this.f9113b.removeAt(size);
                    this.f9114c.delete(iKeyAt);
                }
            }
        }
    }

    public final f0 c(MotionEvent motionEvent, n0 n0Var) {
        int actionIndex;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.f9113b.clear();
            this.f9114c.clear();
            return null;
        }
        b(motionEvent);
        a(motionEvent);
        boolean z10 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z11 = actionMasked == 8;
        if (z10) {
            this.f9114c.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        this.f9115d.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i10 = 0;
        while (i10 < pointerCount) {
            this.f9115d.add(d(n0Var, motionEvent, i10, (z10 || i10 == actionIndex || (z11 && motionEvent.getButtonState() == 0)) ? false : true));
            i10++;
        }
        h(motionEvent);
        return new f0(motionEvent.getEventTime(), this.f9115d, motionEvent);
    }

    public final void e(int i10) {
        this.f9114c.delete(i10);
        this.f9113b.delete(i10);
    }
}
