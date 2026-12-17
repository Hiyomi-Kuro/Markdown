package androidx.core.widget;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Parcel;
import android.util.Base64;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import kotlin.Metadata;
import m9.t;
import m9.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0003\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "onGetViewFactory", "(Landroid/content/Intent;)Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "p", "a", "b", "c", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RemoteViewsCompatService extends RemoteViewsService {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f3868d = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f3869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3871c;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {

            /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0055a extends v implements l9.l {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                public static final C0055a f3872q = new C0055a();

                C0055a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final h.b m(Parcel parcel) {
                    t.e(parcel, "it");
                    return new h.b(parcel);
                }

                @Override
                public Object m(Object codexArg1) {
                    return m((Parcel) codexArg1);
                }
            }

            /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0056b extends v implements l9.l {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                public static final C0056b f3873q = new C0056b();

                C0056b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final RemoteViewsCompatService.b m(Parcel parcel) {
                    t.e(parcel, "it");
                    return new RemoteViewsCompatService.b(parcel);
                }

                @Override
                public Object m(Object codexArg1) {
                    return m((Parcel) codexArg1);
                }
            }

            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            public final Object a(byte[] bArr, l9.l lVar) {
                t.e(bArr, "bytes");
                t.e(lVar, "creator");
                Parcel parcelObtain = Parcel.obtain();
                t.d(parcelObtain, "obtain()");
                try {
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    return lVar.m(parcelObtain);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final Object b(String str, l9.l lVar) {
                t.e(str, "hexString");
                t.e(lVar, "creator");
                byte[] bArrDecode = Base64.decode(str, 0);
                t.d(bArrDecode, "decode(hexString, Base64.DEFAULT)");
                return a(bArrDecode, lVar);
            }

            public final String c(int i10, int i11) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10);
                sb2.append(':');
                sb2.append(i11);
                return sb2.toString();
            }

            public final SharedPreferences d(Context context) {
                t.e(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.core.widget.prefs.RemoteViewsCompat", 0);
                t.d(sharedPreferences, "context.getSharedPrefere…S_FILENAME, MODE_PRIVATE)");
                return sharedPreferences;
            }

            public final Long e(Context context) {
                t.e(context, "context");
                try {
                    return Long.valueOf(s3.a.a(context.getPackageManager().getPackageInfo(context.getPackageName(), 0)));
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.e("RemoteViewsCompatServic", "Couldn't retrieve version code for " + context.getPackageManager(), e10);
                    return null;
                }
            }

            public final h.b f(Context context, int i10, int i11) {
                t.e(context, "context");
                String string = d(context).getString(c(i10, i11), null);
                if (string == null) {
                    Log.w("RemoteViewsCompatServic", "No collection items were stored for widget " + i10);
                    return null;
                }
                b bVar = (b) b(string, C0056b.f3873q);
                if (!t.a(Build.VERSION.INCREMENTAL, bVar.f3870b)) {
                    Log.w("RemoteViewsCompatServic", "Android version code has changed, not using stored collection items for widget " + i10);
                    return null;
                }
                Long lE = e(context);
                if (lE == null) {
                    Log.w("RemoteViewsCompatServic", "Couldn't get version code, not using stored collection items for widget " + i10);
                    return null;
                }
                if (lE.longValue() != bVar.f3871c) {
                    Log.w("RemoteViewsCompatServic", "App version code has changed, not using stored collection items for widget " + i10);
                    return null;
                }
                try {
                    return (h.b) a(bVar.f3869a, C0055a.f3872q);
                } catch (Throwable th) {
                    Log.e("RemoteViewsCompatServic", "Unable to deserialize stored collection items for widget " + i10, th);
                    return null;
                }
            }

            private a() {
            }
        }

        public b(Parcel parcel) {
            t.e(parcel, "parcel");
            byte[] bArr = new byte[parcel.readInt()];
            this.f3869a = bArr;
            parcel.readByteArray(bArr);
            String string = parcel.readString();
            t.b(string);
            this.f3870b = string;
            this.f3871c = parcel.readLong();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f3874e = new a(null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final h.b f3875f = new h.b(new long[0], new RemoteViews[0], false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h.b f3879d;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            private a() {
            }
        }

        public c(Context context, int i10, int i11) {
            t.e(context, "mContext");
            this.f3876a = context;
            this.f3877b = i10;
            this.f3878c = i11;
            this.f3879d = f3875f;
        }

        private final void b() {
            h.b bVarF = b.f3868d.f(this.f3876a, this.f3877b, this.f3878c);
            if (bVarF == null) {
                bVarF = f3875f;
            }
            this.f3879d = bVarF;
        }

        public Void a() {
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getCount() {
            return this.f3879d.a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public long getItemId(int i10) {
            try {
                return this.f3879d.b(i10);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return -1L;
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public /* bridge */ /* synthetic */ RemoteViews getLoadingView() {
            a();
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public RemoteViews getViewAt(int i10) {
            try {
                return this.f3879d.c(i10);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.f3876a.getPackageName(), b4.a.f6231a);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getViewTypeCount() {
            return this.f3879d.d();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public boolean hasStableIds() {
            return this.f3879d.e();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onCreate() {
            b();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDataSetChanged() {
            b();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDestroy() {
        }
    }

    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        t.e(intent, "intent");
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int intExtra2 = intent.getIntExtra("androidx.core.widget.extra.view_id", -1);
        if (intExtra2 != -1) {
            return new c(this, intExtra, intExtra2);
        }
        throw new IllegalStateException("No view id was present in the intent");
    }
}
