package d3;

import android.graphics.Paint;
import r1.x3;
import r1.y3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final Paint.Cap a(int i10) {
        x3.a aVar = x3.f17229a;
        if (x3.e(i10, aVar.a())) {
            return Paint.Cap.BUTT;
        }
        if (x3.e(i10, aVar.b())) {
            return Paint.Cap.ROUND;
        }
        return x3.e(i10, aVar.c()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    public static final Paint.Join b(int i10) {
        y3.a aVar = y3.f17237a;
        if (y3.e(i10, aVar.b())) {
            return Paint.Join.MITER;
        }
        if (y3.e(i10, aVar.c())) {
            return Paint.Join.ROUND;
        }
        return y3.e(i10, aVar.a()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }
}
