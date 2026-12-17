package y5;

import android.os.Build;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static void a(ReadableByteChannel readableByteChannel, FileChannel fileChannel) throws Throwable {
        try {
            if (Build.VERSION.SDK_INT <= 23) {
                InputStream input = Channels.newInputStream(readableByteChannel);
                OutputStream output = Channels.newOutputStream(fileChannel);
                byte[] buffer = new byte[4096];
                int count;
                while ((count = input.read(buffer)) > 0) {
                    output.write(buffer, 0, count);
                }
            } else {
                fileChannel.transferFrom(readableByteChannel, 0L, LongCompanionObject.MAX_VALUE);
            }
            fileChannel.force(false);
        } catch (Throwable failure) {
            try { readableByteChannel.close(); } catch (Throwable close) { failure.addSuppressed(close); }
            try { fileChannel.close(); } catch (Throwable close) { failure.addSuppressed(close); }
            throw failure;
        }
        readableByteChannel.close();
        fileChannel.close();
    }
}
