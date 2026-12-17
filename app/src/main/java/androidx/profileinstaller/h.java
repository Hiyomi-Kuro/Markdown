package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.e f5109a = androidx.concurrent.futures.e.q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5110b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f5111c = null;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f5112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f5113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f5114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f5115d;

        b(int i10, int i11, long j10, long j11) {
            this.f5112a = i10;
            this.f5113b = i11;
            this.f5114c = j10;
            this.f5115d = j11;
        }

        static b a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }

        void b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f5112a);
                dataOutputStream.writeInt(this.f5113b);
                dataOutputStream.writeLong(this.f5114c);
                dataOutputStream.writeLong(this.f5115d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f5113b == bVar.f5113b && this.f5114c == bVar.f5114c && this.f5112a == bVar.f5112a && this.f5115d == bVar.f5115d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f5113b), Long.valueOf(this.f5114c), Integer.valueOf(this.f5112a), Long.valueOf(this.f5115d));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f5116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f5118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f5119d;

        c(int i10, boolean z10, boolean z11, boolean z12) {
            this.f5116a = i10;
            this.f5118c = z11;
            this.f5117b = z10;
            this.f5119d = z12;
        }
    }

    private static long a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i10, boolean z10, boolean z11, boolean z12) {
        c cVar = new c(i10, z10, z11, z12);
        f5111c = cVar;
        f5109a.o(cVar);
        return f5111c;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    static c c(Context context, boolean force) {
        c cached = f5111c;
        if (!force && cached != null) return cached;
        synchronized (f5110b) {
            cached = f5111c;
            if (!force && cached != null) return cached;

            boolean baseline;
            try (AssetFileDescriptor asset = context.getAssets().openFd("dexopt/baseline.prof")) {
                baseline = asset.getLength() > 0;
            } catch (IOException failure) {
                baseline = false;
            }

            int sdk = Build.VERSION.SDK_INT;
            if (sdk < 28 || sdk == 30) return b(262144, false, false, baseline);

            File reference = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
            long referenceLength = reference.length();
            boolean hasReference = reference.exists() && referenceLength > 0;
            File current = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
            long currentLength = current.length();
            boolean hasCurrent = current.exists() && currentLength > 0;

            long update;
            try {
                update = a(context);
            } catch (PackageManager.NameNotFoundException failure) {
                return b(65536, hasReference, hasCurrent, baseline);
            }

            File marker = new File(context.getFilesDir(), "profileInstalled");
            b previous = null;
            if (marker.exists()) {
                try {
                    previous = b.a(marker);
                } catch (IOException failure) {
                    return b(131072, hasReference, hasCurrent, baseline);
                }
            }

            int status;
            if (previous != null && previous.f5114c == update && previous.f5113b != 2) {
                status = previous.f5113b;
            } else if (!baseline) {
                status = 327680;
            } else if (hasReference) {
                status = 1;
            } else if (hasCurrent) {
                status = 2;
            } else {
                status = 0;
            }
            if (force && hasCurrent && status != 1) status = 2;
            if (previous != null && previous.f5113b == 2 && status == 1
                    && referenceLength < previous.f5115d) status = 3;

            b next = new b(1, status, update, currentLength);
            if (previous == null || !previous.equals(next)) {
                try {
                    next.b(marker);
                } catch (IOException failure) {
                    status = 196608;
                }
            }
            return b(status, hasReference, hasCurrent, baseline);
        }
    }

}
