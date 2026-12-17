package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f5528p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final HashMap f5529q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final RemoteCallbackList f5530r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c.a f5531s = new b();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends RemoteCallbackList {
        a() {
        }


        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(androidx.room.b bVar, Object obj) {
            HashMap map = MultiInstanceInvalidationService.this.f5529q;
            Integer num = (Integer) obj;
            num.intValue();
            map.remove(num);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends c.a {
        b() {
        }

        @Override // androidx.room.c
        public int b(androidx.room.b bVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f5530r) {
                try {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                    int i10 = multiInstanceInvalidationService.f5528p + 1;
                    multiInstanceInvalidationService.f5528p = i10;
                    if (multiInstanceInvalidationService.f5530r.register(bVar, Integer.valueOf(i10))) {
                        MultiInstanceInvalidationService.this.f5529q.put(Integer.valueOf(i10), str);
                        return i10;
                    }
                    MultiInstanceInvalidationService.this.f5528p--;
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.room.c
        public void m(int i10, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f5530r) {
                try {
                    String str = (String) MultiInstanceInvalidationService.this.f5529q.get(Integer.valueOf(i10));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.f5530r.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            Integer num = (Integer) MultiInstanceInvalidationService.this.f5530r.getBroadcastCookie(i11);
                            int iIntValue = num.intValue();
                            String str2 = (String) MultiInstanceInvalidationService.this.f5529q.get(num);
                            if (i10 != iIntValue && str.equals(str2)) {
                                try {
                                    ((androidx.room.b) MultiInstanceInvalidationService.this.f5530r.getBroadcastItem(i11)).a(strArr);
                                } catch (RemoteException e10) {
                                    Log.w("ROOM", "Error invoking a remote callback", e10);
                                }
                            }
                        } catch (Throwable th) {
                            MultiInstanceInvalidationService.this.f5530r.finishBroadcast();
                            throw th;
                        }
                    }
                    MultiInstanceInvalidationService.this.f5530r.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.room.c
        public void p(androidx.room.b bVar, int i10) {
            synchronized (MultiInstanceInvalidationService.this.f5530r) {
                MultiInstanceInvalidationService.this.f5530r.unregister(bVar);
                MultiInstanceInvalidationService.this.f5529q.remove(Integer.valueOf(i10));
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f5531s;
    }
}
