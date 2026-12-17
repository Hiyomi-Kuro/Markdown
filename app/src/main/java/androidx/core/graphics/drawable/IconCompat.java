package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import kotlin.UInt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f3843k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f3845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f3846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f3847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f3850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f3851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f3853j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        static String b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        static Uri c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        static Icon d(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f3844a) {
                case UInt.MAX_VALUE /* -1 */:
                    return (Icon) iconCompat.f3845b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f3845b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.g(), iconCompat.f3848e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f3845b, iconCompat.f3848e, iconCompat.f3849f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f3845b);
                    break;
                case 5:
                    iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.a((Bitmap) iconCompat.f3845b, false)) : b.a((Bitmap) iconCompat.f3845b);
                    break;
                case 6:
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.h());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.h());
                        }
                        InputStream inputStreamI = iconCompat.i(context);
                        if (inputStreamI == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.h());
                        }
                        if (i10 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(inputStreamI), false));
                        } else {
                            iconCreateWithBitmap = b.a(BitmapFactory.decodeStream(inputStreamI));
                        }
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f3850g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f3851h;
            if (mode != IconCompat.f3843k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {
        static Icon a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static Uri c(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f3844a = -1;
        this.f3846c = null;
        this.f3847d = null;
        this.f3848e = 0;
        this.f3849f = 0;
        this.f3850g = null;
        this.f3851h = f3843k;
        this.f3852i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        e4.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.f3845b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Bitmap bitmap) {
        e4.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f3845b = bitmap;
        return iconCompat;
    }

    public static IconCompat d(Context context, int i10) {
        e4.c.c(context);
        return e(context.getResources(), context.getPackageName(), i10);
    }

    public static IconCompat e(Resources resources, String str, int i10) {
        e4.c.c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f3848e = i10;
        if (resources != null) {
            try {
                iconCompat.f3845b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f3845b = str;
        }
        iconCompat.f3853j = str;
        return iconCompat;
    }

    private static String n(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public int f() {
        int i10 = this.f3844a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.a(this.f3845b);
        }
        if (i10 == 2) {
            return this.f3848e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String g() {
        int i10 = this.f3844a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.b(this.f3845b);
        }
        if (i10 == 2) {
            String str = this.f3853j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f3845b).split(":", -1)[0] : this.f3853j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public Uri h() {
        int i10 = this.f3844a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.c(this.f3845b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f3845b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream i(Context context) {
        Uri uriH = h();
        String scheme = uriH.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriH);
            } catch (Exception e10) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriH, e10);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f3845b));
        } catch (FileNotFoundException e11) {
            Log.w("IconCompat", "Unable to load image from path: " + uriH, e11);
            return null;
        }
    }

    public void j() {
        this.f3851h = PorterDuff.Mode.valueOf(this.f3852i);
        switch (this.f3844a) {
            case UInt.MAX_VALUE /* -1 */:
                Parcelable parcelable = this.f3847d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f3845b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f3847d;
                if (parcelable2 != null) {
                    this.f3845b = parcelable2;
                    return;
                }
                byte[] bArr = this.f3846c;
                this.f3845b = bArr;
                this.f3844a = 3;
                this.f3848e = 0;
                this.f3849f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f3846c, Charset.forName("UTF-16"));
                this.f3845b = str;
                if (this.f3844a == 2 && this.f3853j == null) {
                    this.f3853j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f3845b = this.f3846c;
                return;
        }
    }

    public void k(boolean z10) {
        this.f3852i = this.f3851h.name();
        switch (this.f3844a) {
            case UInt.MAX_VALUE /* -1 */:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f3847d = (Parcelable) this.f3845b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f3847d = (Parcelable) this.f3845b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f3845b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f3846c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f3846c = ((String) this.f3845b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f3846c = (byte[]) this.f3845b;
                return;
            case 4:
            case 6:
                this.f3846c = this.f3845b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Icon l() {
        return m(null);
    }

    public Icon m(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.d(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public String toString() {
        if (this.f3844a == -1) {
            return String.valueOf(this.f3845b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(n(this.f3844a));
        switch (this.f3844a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f3845b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f3845b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f3853j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(f())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f3848e);
                if (this.f3849f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f3849f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f3845b);
                break;
        }
        if (this.f3850g != null) {
            sb2.append(" tint=");
            sb2.append(this.f3850g);
        }
        if (this.f3851h != f3843k) {
            sb2.append(" mode=");
            sb2.append(this.f3851h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    IconCompat(int i10) {
        this.f3846c = null;
        this.f3847d = null;
        this.f3848e = 0;
        this.f3849f = 0;
        this.f3850g = null;
        this.f3851h = f3843k;
        this.f3852i = null;
        this.f3844a = i10;
    }
}
