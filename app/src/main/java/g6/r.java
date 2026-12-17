package g6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f10858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f10859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f10860c;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f10858a = true;
        f10859b = true;
        f10860c = i10 >= 28;
    }

    static View a(ViewGroup viewGroup, View view, View view2) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        a0.i(view, matrix);
        a0.j(viewGroup, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int iRound = Math.round(rectF.left);
        int iRound2 = Math.round(rectF.top);
        int iRound3 = Math.round(rectF.right);
        int iRound4 = Math.round(rectF.bottom);
        ImageView imageView = new ImageView(view.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap bitmapB = b(view, matrix, rectF, viewGroup);
        if (bitmapB != null) {
            imageView.setImageBitmap(bitmapB);
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
        imageView.layout(iRound, iRound2, iRound3, iRound4);
        return imageView;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    private static Bitmap b(View view, Matrix matrix, RectF rectF, ViewGroup viewGroup) {
        boolean detached = f10858a && !view.isAttachedToWindow();
        boolean groupAttached = f10858a && viewGroup != null && viewGroup.isAttachedToWindow();
        ViewGroup parent = null;
        int index = 0;
        if (f10859b && detached) {
            if (!groupAttached) return null;
            parent = (ViewGroup) view.getParent();
            index = parent.indexOfChild(view);
            viewGroup.getOverlay().add(view);
        }
        Bitmap bitmap = null;
        int width = Math.round(rectF.width());
        int height = Math.round(rectF.height());
        if (width > 0 && height > 0) {
            float scale = Math.min(1.0f, 1048576.0f / (width * height));
            int scaledWidth = Math.round(width * scale);
            int scaledHeight = Math.round(height * scale);
            matrix.postTranslate(-rectF.left, -rectF.top);
            matrix.postScale(scale, scale);
            if (f10860c) {
                Picture picture = new Picture();
                Canvas canvas = picture.beginRecording(scaledWidth, scaledHeight);
                canvas.concat(matrix);
                view.draw(canvas);
                picture.endRecording();
                bitmap = Bitmap.createBitmap(picture);
            } else {
                bitmap = Bitmap.createBitmap(scaledWidth, scaledHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmap);
                canvas.concat(matrix);
                view.draw(canvas);
            }
        }
        if (f10859b && detached) {
            viewGroup.getOverlay().remove(view);
            parent.addView(view, index);
        }
        return bitmap;
    }

    static Animator c(Animator animator, Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }
}
