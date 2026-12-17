package c6;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface b extends Closeable {
    Cursor D(String str);

    void G();

    String J();

    boolean Q();

    Cursor W(e eVar);

    void e();

    List h();

    boolean isOpen();

    void j(String str);

    f n(String str);

    Cursor s(e eVar, CancellationSignal cancellationSignal);

    void x();

    void z(String str, Object[] objArr);
}
