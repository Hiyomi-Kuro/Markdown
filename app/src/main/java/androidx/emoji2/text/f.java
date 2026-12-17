package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f4215o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Object f4216p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile f f4217q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f4219b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f4222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final h f4223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f4224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f4225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f4226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int[] f4227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f4228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f4229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f4230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final e f4231n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReadWriteLock f4218a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f4220c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f4221d = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile androidx.emoji2.text.i f4232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile n f4233c;

        /* JADX INFO: renamed from: androidx.emoji2.text.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class C0062a extends i {
            C0062a() {
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                a.this.f4235a.p(th);
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                a.this.f(nVar);
            }
        }

        a(f fVar) {
            super(fVar);
        }

        @Override // androidx.emoji2.text.f.b
        int a(CharSequence charSequence, int i10) {
            return this.f4232b.b(charSequence, i10);
        }

        @Override // androidx.emoji2.text.f.b
        int b(CharSequence charSequence, int i10) {
            return this.f4232b.c(charSequence, i10);
        }

        @Override // androidx.emoji2.text.f.b
        void c() {
            try {
                this.f4235a.f4223f.a(new C0062a());
            } catch (Throwable th) {
                this.f4235a.p(th);
            }
        }

        @Override // androidx.emoji2.text.f.b
        CharSequence d(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f4232b.j(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.f.b
        void e(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f4233c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f4235a.f4225h);
        }

        void f(n nVar) {
            if (nVar == null) {
                this.f4235a.p(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f4233c = nVar;
            n nVar2 = this.f4233c;
            j jVar = this.f4235a.f4224g;
            e eVar = this.f4235a.f4231n;
            f fVar = this.f4235a;
            this.f4232b = new androidx.emoji2.text.i(nVar2, jVar, eVar, fVar.f4226i, fVar.f4227j, androidx.emoji2.text.h.a());
            this.f4235a.q();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private abstract static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f4235a;

        b(f fVar) {
            this.f4235a = fVar;
        }

        abstract int a(CharSequence charSequence, int i10);

        abstract int b(CharSequence charSequence, int i10);

        abstract void c();

        abstract CharSequence d(CharSequence charSequence, int i10, int i11, int i12, boolean z10);

        abstract void e(EditorInfo editorInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f4236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f4237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f4238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f4239d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f4240e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Set f4241f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f4242g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f4243h = -16711936;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f4244i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        e f4245j = new androidx.emoji2.text.e();

        protected c(h hVar) {
            e4.h.h(hVar, "metadataLoader cannot be null.");
            this.f4236a = hVar;
        }

        protected final h a() {
            return this.f4236a;
        }

        public c b(int i10) {
            this.f4244i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d implements j {
        @Override // androidx.emoji2.text.f.j
        public androidx.emoji2.text.j a(__NativeAlias_p_e112dc pVar) {
            return new q(pVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface e {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class AbstractC0063f {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class g implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final List f4246p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Throwable f4247q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f4248r;

        g(AbstractC0063f abstractC0063f, int i10) {
            this(Arrays.asList((AbstractC0063f) e4.h.h(abstractC0063f, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f4246p.size();
            int i10 = 0;
            if (this.f4248r != 1) {
                while (i10 < size) {
                    ((AbstractC0063f) this.f4246p.get(i10)).a(this.f4247q);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    ((AbstractC0063f) this.f4246p.get(i10)).b();
                    i10++;
                }
            }
        }

        g(Collection collection, int i10) {
            this(collection, i10, null);
        }

        g(Collection collection, int i10, Throwable th) {
            e4.h.h(collection, "initCallbacks cannot be null");
            this.f4246p = new ArrayList(collection);
            this.f4248r = i10;
            this.f4247q = th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface h {
        void a(i iVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class i {
        public abstract void a(Throwable th);

        public abstract void b(n nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface j {
        androidx.emoji2.text.j a(__NativeAlias_p_e112dc pVar);
    }

    private f(c cVar) {
        this.f4225h = cVar.f4238c;
        this.f4226i = cVar.f4239d;
        this.f4227j = cVar.f4240e;
        this.f4228k = cVar.f4242g;
        this.f4229l = cVar.f4243h;
        this.f4223f = cVar.f4236a;
        this.f4230m = cVar.f4244i;
        this.f4231n = cVar.f4245j;
        p.b bVar = new p.b();
        this.f4219b = bVar;
        j jVar = cVar.f4237b;
        this.f4224g = jVar == null ? new d() : jVar;
        Set set = cVar.f4241f;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f4241f);
        }
        this.f4222e = new a(this);
        o();
    }

    public static f c() {
        f fVar;
        synchronized (f4215o) {
            fVar = f4217q;
            e4.h.i(fVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return fVar;
    }

    public static boolean h(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return androidx.emoji2.text.i.d(inputConnection, editable, i10, i11, z10);
    }

    public static boolean i(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.i.e(editable, i10, keyEvent);
    }

    public static f j(c cVar) {
        f fVar;
        f fVar2 = f4217q;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f4215o) {
            try {
                fVar = f4217q;
                if (fVar == null) {
                    fVar = new f(cVar);
                    f4217q = fVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static boolean k() {
        return f4217q != null;
    }

    private boolean m() {
        return g() == 1;
    }

    private void o() {
        this.f4218a.writeLock().lock();
        try {
            if (this.f4230m == 0) {
                this.f4220c = 0;
            }
            this.f4218a.writeLock().unlock();
            if (g() == 0) {
                this.f4222e.c();
            }
        } catch (Throwable th) {
            this.f4218a.writeLock().unlock();
            throw th;
        }
    }

    public int d(CharSequence charSequence, int i10) {
        e4.h.i(m(), "Not initialized yet");
        e4.h.h(charSequence, "charSequence cannot be null");
        return this.f4222e.a(charSequence, i10);
    }

    public int e() {
        return this.f4229l;
    }

    public int f(CharSequence charSequence, int i10) {
        e4.h.i(m(), "Not initialized yet");
        e4.h.h(charSequence, "charSequence cannot be null");
        return this.f4222e.b(charSequence, i10);
    }

    public int g() {
        this.f4218a.readLock().lock();
        try {
            return this.f4220c;
        } finally {
            this.f4218a.readLock().unlock();
        }
    }

    public boolean l() {
        return this.f4228k;
    }

    public void n() {
        e4.h.i(this.f4230m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m()) {
            return;
        }
        this.f4218a.writeLock().lock();
        try {
            if (this.f4220c == 0) {
                this.f4218a.writeLock().unlock();
                return;
            }
            this.f4220c = 0;
            this.f4218a.writeLock().unlock();
            this.f4222e.c();
        } catch (Throwable th) {
            this.f4218a.writeLock().unlock();
            throw th;
        }
    }

    void p(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f4218a.writeLock().lock();
        try {
            this.f4220c = 2;
            arrayList.addAll(this.f4219b);
            this.f4219b.clear();
            this.f4218a.writeLock().unlock();
            this.f4221d.post(new g(arrayList, this.f4220c, th));
        } catch (Throwable th2) {
            this.f4218a.writeLock().unlock();
            throw th2;
        }
    }

    void q() {
        ArrayList arrayList = new ArrayList();
        this.f4218a.writeLock().lock();
        try {
            this.f4220c = 1;
            arrayList.addAll(this.f4219b);
            this.f4219b.clear();
            this.f4218a.writeLock().unlock();
            this.f4221d.post(new g(arrayList, this.f4220c));
        } catch (Throwable th) {
            this.f4218a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence r(CharSequence charSequence) {
        return s(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence s(CharSequence charSequence, int i10, int i11) {
        return t(charSequence, i10, i11, IntCompanionObject.MAX_VALUE);
    }

    public CharSequence t(CharSequence charSequence, int i10, int i11, int i12) {
        return u(charSequence, i10, i11, i12, 0);
    }

    public CharSequence u(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        e4.h.i(m(), "Not initialized yet");
        e4.h.e(i10, "start cannot be negative");
        e4.h.e(i11, "end cannot be negative");
        e4.h.e(i12, "maxEmojiCount cannot be negative");
        e4.h.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        e4.h.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        e4.h.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f4225h : false;
        } else {
            z10 = true;
        }
        return this.f4222e.d(charSequence, i10, i11, i12, z10);
    }

    public void v(AbstractC0063f abstractC0063f) {
        e4.h.h(abstractC0063f, "initCallback cannot be null");
        this.f4218a.writeLock().lock();
        try {
            if (this.f4220c == 1 || this.f4220c == 2) {
                this.f4221d.post(new g(abstractC0063f, this.f4220c));
            } else {
                this.f4219b.add(abstractC0063f);
            }
        } finally {
            this.f4218a.writeLock().unlock();
        }
    }

    public void w(AbstractC0063f abstractC0063f) {
        e4.h.h(abstractC0063f, "initCallback cannot be null");
        this.f4218a.writeLock().lock();
        try {
            this.f4219b.remove(abstractC0063f);
        } finally {
            this.f4218a.writeLock().unlock();
        }
    }

    public void x(EditorInfo editorInfo) {
        if (!m() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f4222e.e(editorInfo);
    }
}
