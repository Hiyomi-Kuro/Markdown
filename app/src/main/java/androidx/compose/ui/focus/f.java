package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final q1.g a(View view, View view2) {
        e.a aVar = e.f2354a;
        view.getLocationInWindow(aVar.a());
        int i10 = aVar.a()[0];
        int i11 = aVar.a()[1];
        view2.getLocationInWindow(aVar.a());
        float f10 = i10 - aVar.a()[0];
        float f11 = i11 - aVar.a()[1];
        return new q1.g(f10, f11, view.getWidth() + f10, view.getHeight() + f11);
    }

    public static final boolean b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer c(int i10) {
        d.a aVar = d.f2344b;
        if (d.l(i10, aVar.h())) {
            return 33;
        }
        if (d.l(i10, aVar.a())) {
            return 130;
        }
        if (d.l(i10, aVar.d())) {
            return 17;
        }
        if (d.l(i10, aVar.g())) {
            return 66;
        }
        if (d.l(i10, aVar.e())) {
            return 2;
        }
        return d.l(i10, aVar.f()) ? 1 : null;
    }

    public static final d d(int i10) {
        if (i10 == 1) {
            return d.i(d.f2344b.f());
        }
        if (i10 == 2) {
            return d.i(d.f2344b.e());
        }
        if (i10 == 17) {
            return d.i(d.f2344b.d());
        }
        if (i10 == 33) {
            return d.i(d.f2344b.h());
        }
        if (i10 == 66) {
            return d.i(d.f2344b.g());
        }
        if (i10 != 130) {
            return null;
        }
        return d.i(d.f2344b.a());
    }

    public static final d e(KeyEvent keyEvent) {
        long jA = b2.d.a(keyEvent);
        b2.a.C0101a c0101a = b2.a.f6028a;
        if (b2.a.q(jA, c0101a.j())) {
            return d.i(d.f2344b.f());
        }
        if (b2.a.q(jA, c0101a.i())) {
            return d.i(d.f2344b.e());
        }
        if (b2.a.q(jA, c0101a.o())) {
            return d.i(b2.d.f(keyEvent) ? d.f2344b.f() : d.f2344b.e());
        }
        if (b2.a.q(jA, c0101a.e())) {
            return d.i(d.f2344b.g());
        }
        if (b2.a.q(jA, c0101a.d())) {
            return d.i(d.f2344b.d());
        }
        if (b2.a.q(jA, c0101a.f()) || b2.a.q(jA, c0101a.m())) {
            return d.i(d.f2344b.h());
        }
        if (b2.a.q(jA, c0101a.c()) || b2.a.q(jA, c0101a.l())) {
            return d.i(d.f2344b.a());
        }
        if (b2.a.q(jA, c0101a.b()) || b2.a.q(jA, c0101a.g()) || b2.a.q(jA, c0101a.k())) {
            return d.i(d.f2344b.b());
        }
        if (b2.a.q(jA, c0101a.a()) || b2.a.q(jA, c0101a.h())) {
            return d.i(d.f2344b.c());
        }
        return null;
    }

    public static final f3.v f(int i10) {
        if (i10 == 0) {
            return f3.v.Ltr;
        }
        if (i10 != 1) {
            return null;
        }
        return f3.v.Rtl;
    }
}
