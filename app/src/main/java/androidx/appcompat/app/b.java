package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b extends w implements DialogInterface {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final AlertController f1114u;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.f f1115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1116b;

        public a(Context context) {
            this(context, b.m(context, 0));
        }

        public b a() {
            b bVar = new b(this.f1115a.f1070a, this.f1116b);
            this.f1115a.a(bVar.f1114u);
            bVar.setCancelable(this.f1115a.f1087r);
            if (this.f1115a.f1087r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f1115a.f1088s);
            bVar.setOnDismissListener(this.f1115a.f1089t);
            DialogInterface.OnKeyListener onKeyListener = this.f1115a.f1090u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public Context b() {
            return this.f1115a.f1070a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1115a;
            fVar.f1092w = listAdapter;
            fVar.f1093x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f1115a.f1076g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f1115a.f1073d = drawable;
            return this;
        }

        public a f(DialogInterface.OnKeyListener onKeyListener) {
            this.f1115a.f1090u = onKeyListener;
            return this;
        }

        public a g(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1115a;
            fVar.f1092w = listAdapter;
            fVar.f1093x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }

        public a h(CharSequence charSequence) {
            this.f1115a.f1075f = charSequence;
            return this;
        }

        public a(Context context, int i10) {
            this.f1115a = new AlertController.f(new ContextThemeWrapper(context, b.m(context, i10)));
            this.f1116b = i10;
        }
    }

    protected b(Context context, int i10) {
        super(context, m(context, i10));
        this.f1114u = new AlertController(getContext(), this, getWindow());
    }

    static int m(Context context, int i10) {
        if (((i10 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(h.a.f11083l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView l() {
        return this.f1114u.d();
    }

    @Override // androidx.appcompat.app.w, c.r, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1114u.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f1114u.g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f1114u.h(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.w, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f1114u.q(charSequence);
    }
}
