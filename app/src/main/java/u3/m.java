package u3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class m extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class f20232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Constructor f20233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f20234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f20235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f20236f;

    m() {
    }

    private static boolean i(Object obj, String str, int i10, boolean z10) {
        l();
        try {
            try {
                return ((Boolean) f20234d.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        }
    }

    private static Typeface j(Object obj) {
        l();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f20232b, 1);
            Array.set(objNewInstance, 0, obj);
            try {
                return (Typeface) f20235e.invoke(null, objNewInstance);
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        }
    }

    private File k(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void l() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f20236f) {
            return;
        }
        f20236f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            method = null;
            cls = null;
            method2 = null;
        }
        f20233c = constructor;
        f20232b = cls;
        f20234d = method2;
        f20235e = method;
    }

    private static Object m() {
        l();
        try {
            return f20233c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // u3.r
    public Typeface a(Context context, t3.e.c cVar, Resources resources, int i10) {
        Object objM = m();
        for (t3.e.d dVar : cVar.a()) {
            File fileE = s.e(context);
            if (fileE == null) {
                return null;
            }
            try {
                if (!s.c(fileE, resources, dVar.b())) {
                    return null;
                }
                if (!i(objM, fileE.getPath(), dVar.e(), dVar.f())) {
                    return null;
                }
                fileE.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileE.delete();
            }
        }
        return j(objM);
    }

    @Override // u3.r
    public Typeface b(Context context, CancellationSignal cancellationSignal, a4.k.b[] bVarArr, int i10) {
        Typeface typefaceD;
        if (bVarArr.length < 1) {
            return null;
        }
        a4.k.b bVarH = h(bVarArr, i10);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(bVarH.d(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                File fileK = k(parcelFileDescriptorOpenFileDescriptor);
                if (fileK == null || !fileK.canRead()) {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        typefaceD = super.d(context, fileInputStream);
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    typefaceD = Typeface.createFromFile(fileK);
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceD;
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
