package androidx.room;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class j implements c6.c {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Context f5638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f5639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final File f5640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f5641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c6.c f5642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.room.a f5643u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5644v;

    j(Context context, String str, File file, int i10, c6.c cVar) {
        this.f5638p = context;
        this.f5639q = str;
        this.f5640r = file;
        this.f5641s = i10;
        this.f5642t = cVar;
    }

    private void a(File file) throws Throwable {
        ReadableByteChannel channel;
        if (this.f5639q != null) {
            channel = Channels.newChannel(this.f5638p.getAssets().open(this.f5639q));
        } else {
            if (this.f5640r == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f5640r).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f5638p.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        y5.d.a(channel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private void c() {
        String databaseName = getDatabaseName();
        File databasePath = this.f5638p.getDatabasePath(databaseName);
        androidx.room.a aVar = this.f5643u;
        y5.a aVar2 = new y5.a(databaseName, this.f5638p.getFilesDir(), aVar == null || aVar.f5543j);
        try {
            aVar2.b();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    aVar2.c();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            if (this.f5643u == null) {
                aVar2.c();
                return;
            }
            try {
                int iC = y5.c.c(databasePath);
                int i10 = this.f5641s;
                if (iC == i10) {
                    aVar2.c();
                    return;
                }
                if (this.f5643u.a(iC, i10)) {
                    aVar2.c();
                    return;
                }
                if (this.f5638p.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to copy database file.", e11);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar2.c();
                return;
            } catch (IOException e12) {
                Log.w("ROOM", "Unable to read database version.", e12);
                aVar2.c();
                return;
            }
        } catch (Throwable th) {
            aVar2.c();
            throw __r977Rethrow(th);
        }
    }

    @Override // c6.c
    public synchronized c6.b C() {
        try {
            if (!this.f5644v) {
                c();
                this.f5644v = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f5642t.C();
    }

    void b(androidx.room.a aVar) {
        this.f5643u = aVar;
    }

    @Override // c6.c, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f5642t.close();
        this.f5644v = false;
    }

    @Override // c6.c
    public String getDatabaseName() {
        return this.f5642t.getDatabaseName();
    }

    @Override // c6.c
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f5642t.setWriteAheadLoggingEnabled(z10);
    }
}
