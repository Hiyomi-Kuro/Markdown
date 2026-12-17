package y5;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f23646e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f23647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f23648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileChannel f23650d;

    public a(String str, File file, boolean z10) {
        File file2 = new File(file, str + ".lck");
        this.f23647a = file2;
        this.f23648b = a(file2.getAbsolutePath());
        this.f23649c = z10;
    }

    private static Lock a(String str) {
        Lock reentrantLock;
        Map map = f23646e;
        synchronized (map) {
            try {
                reentrantLock = (Lock) map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return reentrantLock;
    }

    public void b() {
        this.f23648b.lock();
        if (this.f23649c) {
            try {
                FileChannel channel = new FileOutputStream(this.f23647a).getChannel();
                this.f23650d = channel;
                channel.lock();
            } catch (IOException e10) {
                throw new IllegalStateException("Unable to grab copy lock.", e10);
            }
        }
    }

    public void c() {
        FileChannel fileChannel = this.f23650d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f23648b.unlock();
    }
}
