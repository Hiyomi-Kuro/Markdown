package n0;

import android.view.View;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l9.l f14628a = a.f14629y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f14629y = new a();

        a() {
            super(1, d2.class, "<init>", "<init>(Landroid/view/View;)V", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final d2 y(View view) {
            return new d2(view);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return y((View) obj);
        }
    }

    public static final __NativeAlias_h2_d8273e b() {
        return new c();
    }

    public static final l9.l c() {
        return f14628a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(EditorInfo editorInfo) {
        if (androidx.emoji2.text.f.k()) {
            androidx.emoji2.text.f.c().x(editorInfo);
        }
    }
}
