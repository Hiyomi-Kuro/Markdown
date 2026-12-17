package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class k extends f.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f4276k = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {
        public Typeface a(Context context, a4.k.b bVar) {
            return a4.k.a(context, null, new a4.k.b[]{bVar});
        }

        public a4.k.a b(Context context, a4.i iVar) throws PackageManager.NameNotFoundException {
            return a4.k.b(context, null, iVar);
        }

        public void c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements f.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a4.i f4278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f4279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f4280d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Handler f4281e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f4282f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ThreadPoolExecutor f4283g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        f.i f4284h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ContentObserver f4285i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f4286j;

        b(Context context, a4.i iVar, a aVar) {
            e4.h.h(context, "Context cannot be null");
            e4.h.h(iVar, "FontRequest cannot be null");
            this.f4277a = context.getApplicationContext();
            this.f4278b = iVar;
            this.f4279c = aVar;
        }

        private void b() {
            synchronized (this.f4280d) {
                try {
                    this.f4284h = null;
                    ContentObserver contentObserver = this.f4285i;
                    if (contentObserver != null) {
                        this.f4279c.c(this.f4277a, contentObserver);
                        this.f4285i = null;
                    }
                    Handler handler = this.f4281e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f4286j);
                    }
                    this.f4281e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f4283g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f4282f = null;
                    this.f4283g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private a4.k.b e() {
            try {
                a4.k.a aVarB = this.f4279c.b(this.f4277a, this.f4278b);
                if (aVarB.e() == 0) {
                    a4.k.b[] bVarArrC = aVarB.c();
                    if (bVarArrC == null || bVarArrC.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return bVarArrC[0];
                }
                throw new RuntimeException("fetchFonts failed (" + aVarB.e() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @Override // androidx.emoji2.text.f.h
        public void a(f.i iVar) {
            e4.h.h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f4280d) {
                this.f4284h = iVar;
            }
            d();
        }

        void c() {
            synchronized (this.f4280d) {
                try {
                    if (this.f4284h == null) {
                        return;
                    }
                    try {
                        a4.k.b bVarE = e();
                        int iB = bVarE.b();
                        if (iB == 2) {
                            synchronized (this.f4280d) {
                            }
                        }
                        if (iB != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                        }
                        try {
                            z3.o.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceA = this.f4279c.a(this.f4277a, bVarE);
                            ByteBuffer byteBufferF = u3.s.f(this.f4277a, null, bVarE.d());
                            if (byteBufferF == null || typefaceA == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            n nVarB = n.b(typefaceA, byteBufferF);
                            z3.o.b();
                            synchronized (this.f4280d) {
                                try {
                                    f.i iVar = this.f4284h;
                                    if (iVar != null) {
                                        iVar.b(nVarB);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            b();
                        } catch (Throwable th2) {
                            z3.o.b();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        synchronized (this.f4280d) {
                            try {
                                f.i iVar2 = this.f4284h;
                                if (iVar2 != null) {
                                    iVar2.a(th3);
                                }
                                b();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }

        void d() {
            synchronized (this.f4280d) {
                try {
                    if (this.f4284h == null) {
                        return;
                    }
                    if (this.f4282f == null) {
                        ThreadPoolExecutor threadPoolExecutorB = c.b("emojiCompat");
                        this.f4283g = threadPoolExecutorB;
                        this.f4282f = threadPoolExecutorB;
                    }
                    this.f4282f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Executor executor) {
            synchronized (this.f4280d) {
                this.f4282f = executor;
            }
        }
    }

    public k(Context context, a4.i iVar) {
        super(new b(context, iVar, f4276k));
    }

    public k c(Executor executor) {
        ((b) a()).f(executor);
        return this;
    }
}
