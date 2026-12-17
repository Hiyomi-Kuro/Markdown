package xd;

import android.content.Intent;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface h {
    androidx.appcompat.app.c getActivity();

    ExecutorService getThreadPool();

    Object onMessage(String str, Object obj);

    void startActivityForResult(org.apache.cordova.b bVar, Intent intent, int i10);
}
