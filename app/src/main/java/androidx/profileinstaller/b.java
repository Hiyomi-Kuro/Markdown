package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f5078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f5079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.c f5080c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f5082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f5084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5085h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c[] f5087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f5088k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5086i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f5081d = d();

    public b(AssetManager assetManager, Executor executor, f.c cVar, String str, String str2, String str3, File file) {
        this.f5078a = assetManager;
        this.f5079b = executor;
        this.f5080c = cVar;
        this.f5083f = str;
        this.f5084g = str2;
        this.f5085h = str3;
        this.f5082e = file;
    }

    private b b(c[] cVarArr, byte[] bArr) {
        try {
            InputStream inputStreamG = g(this.f5078a, this.f5085h);
            if (inputStreamG == null) {
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
                return null;
            }
            try {
                this.f5087j = g.r(inputStreamG, g.p(inputStreamG, g.f5108b), bArr, cVarArr);
                inputStreamG.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e10) {
            this.f5080c.b(9, e10);
        } catch (IOException e11) {
            this.f5080c.b(7, e11);
        } catch (IllegalStateException e12) {
            this.f5087j = null;
            this.f5080c.b(8, e12);
        }
        return null;
    }

    private void c() {
        if (!this.f5086i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    private static byte[] d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 24) {
            return null;
        }
        if (i10 >= 31) {
            return i.f5120a;
        }
        switch (i10) {
            case 24:
            case 25:
                return i.f5124e;
            case 26:
                return i.f5123d;
            case 27:
                return i.f5122c;
            case 28:
            case 29:
            case 30 /* 30 */:
                return i.f5121b;
            default:
                return null;
        }
    }

    private InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.f5084g);
        } catch (FileNotFoundException e10) {
            this.f5080c.b(6, e10);
            return null;
        } catch (IOException e11) {
            this.f5080c.b(7, e11);
            return null;
        }
    }

    private InputStream g(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f5080c.a(5, null);
            }
            return null;
        }
    }

    private c[] i(InputStream inputStream) {
        try {
            try {
                try {
                    c[] cVarArrX = g.x(inputStream, g.p(inputStream, g.f5107a), this.f5083f);
                    try {
                        inputStream.close();
                        return cVarArrX;
                    } catch (IOException e10) {
                        this.f5080c.b(7, e10);
                        return cVarArrX;
                    }
                } catch (IllegalStateException e11) {
                    this.f5080c.b(8, e11);
                    try {
                        inputStream.close();
                    } catch (IOException e12) {
                        this.f5080c.b(7, e12);
                    }
                    return null;
                }
            } catch (IOException e13) {
                this.f5080c.b(7, e13);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.f5080c.b(7, e14);
            }
            throw __r977Rethrow(th);
        }
    }

    private static boolean j() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 24) {
            return false;
        }
        return i10 >= 31 || i10 == 24 || i10 == 25;
    }

    private void k(final int i10, final Object obj) {
        this.f5079b.execute(new Runnable() { // from class: u5.b
            @Override // java.lang.Runnable
            public final void run() {
                b.this.f5080c.b(i10, obj);
            }
        });
    }

    public boolean e() {
        if (this.f5081d == null) {
            k(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f5082e.exists()) {
            try {
                if (!this.f5082e.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!this.f5082e.canWrite()) {
            k(4, null);
            return false;
        }
        this.f5086i = true;
        return true;
    }

    public b h() {
        b bVarB;
        c();
        if (this.f5081d != null) {
            InputStream inputStreamF = f(this.f5078a);
            if (inputStreamF != null) {
                this.f5087j = i(inputStreamF);
            }
            c[] cVarArr = this.f5087j;
            if (cVarArr != null && j() && (bVarB = b(cVarArr, this.f5081d)) != null) {
                return bVarB;
            }
        }
        return this;
    }

    public b l() {
        c[] cVarArr = this.f5087j;
        byte[] bArr = this.f5081d;
        if (cVarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    g.F(byteArrayOutputStream, bArr);
                    if (!g.C(byteArrayOutputStream, bArr, cVarArr)) {
                        this.f5080c.b(5, null);
                        this.f5087j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f5088k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f5087j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f5080c.b(7, e10);
            } catch (IllegalStateException e11) {
                this.f5080c.b(8, e11);
            }
        }
        return this;
    }

    public boolean m() {
        byte[] bArr = this.f5088k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f5082e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                d.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.f5088k = null;
                                this.f5087j = null;
                                return true;
                            } catch (Throwable th) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (FileNotFoundException e10) {
                k(6, e10);
                this.f5088k = null;
                this.f5087j = null;
                return false;
            } catch (IOException e11) {
                k(7, e11);
                this.f5088k = null;
                this.f5087j = null;
                return false;
            }
        } catch (Throwable th9) {
            this.f5088k = null;
            this.f5087j = null;
            throw th9;
        }
    }
}
