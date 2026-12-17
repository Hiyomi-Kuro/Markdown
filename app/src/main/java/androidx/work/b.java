package androidx.work;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import k6.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5828b = k.f("Data");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f5829c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map f5830a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map f5831a = new HashMap();

        public b a() {
            b bVar = new b(this.f5831a);
            b.<RuntimeException>k(bVar);
            return bVar;
        }

        public a b(String str, Object obj) {
            if (obj == null) {
                this.f5831a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                this.f5831a.put(str, obj);
                return this;
            }
            if (cls == boolean[].class) {
                this.f5831a.put(str, b.a((boolean[]) obj));
                return this;
            }
            if (cls == byte[].class) {
                this.f5831a.put(str, b.b((byte[]) obj));
                return this;
            }
            if (cls == int[].class) {
                this.f5831a.put(str, b.e((int[]) obj));
                return this;
            }
            if (cls == long[].class) {
                this.f5831a.put(str, b.f((long[]) obj));
                return this;
            }
            if (cls == float[].class) {
                this.f5831a.put(str, b.d((float[]) obj));
                return this;
            }
            if (cls != double[].class) {
                throw new IllegalArgumentException(String.format("Key %s has invalid type %s", str, cls));
            }
            this.f5831a.put(str, b.c((double[]) obj));
            return this;
        }

        public a c(b bVar) {
            d(bVar.f5830a);
            return this;
        }

        public a d(Map map) {
            for (Object entryObject : map.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                b((String) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public a e(String str, boolean z10) {
            this.f5831a.put(str, Boolean.valueOf(z10));
            return this;
        }

        public a f(String str, String str2) {
            this.f5831a.put(str, str2);
            return this;
        }
    }

    public b(b bVar) {
        this.f5830a = new HashMap(bVar.f5830a);
    }

    public static Boolean[] a(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i10 = 0; i10 < zArr.length; i10++) {
            boolArr[i10] = Boolean.valueOf(zArr[i10]);
        }
        return boolArr;
    }

    public static Byte[] b(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = Byte.valueOf(bArr[i10]);
        }
        return bArr2;
    }

    public static Double[] c(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            dArr2[i10] = Double.valueOf(dArr[i10]);
        }
        return dArr2;
    }

    public static Float[] d(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = Float.valueOf(fArr[i10]);
        }
        return fArr2;
    }

    public static Integer[] e(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            numArr[i10] = Integer.valueOf(iArr[i10]);
        }
        return numArr;
    }

    public static Long[] f(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i10 = 0; i10 < jArr.length; i10++) {
            lArr[i10] = Long.valueOf(jArr[i10]);
        }
        return lArr;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0031 A[EXC_TOP_SPLITTER, PHI: r3
  0x0031: PHI (r3v8 java.io.ObjectInputStream) = (r3v7 java.io.ObjectInputStream), (r3v10 java.io.ObjectInputStream) binds: [B:31:0x0056, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static b g(byte[] bArr) throws Throwable {
        if (bArr.length > 10240) {
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        }
        HashMap map = new HashMap();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream = null;
        try {
            objectInputStream = new ObjectInputStream(byteArrayInputStream);
            for (int count = objectInputStream.readInt(); count > 0; count--) {
                map.put(objectInputStream.readUTF(), objectInputStream.readObject());
            }
        } catch (IOException | ClassNotFoundException error) {
            Log.e(f5828b, "Error in Data#fromByteArray: ", error);
        } catch (Throwable failure) {
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException closeError) {
                    Log.e(f5828b, "Error in Data#fromByteArray: ", closeError);
                }
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException closeError) {
                Log.e(f5828b, "Error in Data#fromByteArray: ", closeError);
            }
            throw failure;
        }
        if (objectInputStream != null) {
            try {
                objectInputStream.close();
            } catch (IOException closeError) {
                Log.e(f5828b, "Error in Data#fromByteArray: ", closeError);
            }
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException closeError) {
            Log.e(f5828b, "Error in Data#fromByteArray: ", closeError);
        }
        return new b(map);
    }

    public static <T extends Throwable> byte[] k(b bVar) throws T {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeInt(bVar.j());
            for (Object entryObject : bVar.f5830a.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                objectOutputStream.writeUTF((String) entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException closeError) {
                Log.e(f5828b, "Error in Data#toByteArray: ", closeError);
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException closeError) {
                Log.e(f5828b, "Error in Data#toByteArray: ", closeError);
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException error) {
            Log.e(f5828b, "Error in Data#toByteArray: ", error);
            byte[] bytes = byteArrayOutputStream.toByteArray();
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException closeError) {
                    Log.e(f5828b, "Error in Data#toByteArray: ", closeError);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException closeError) {
                Log.e(f5828b, "Error in Data#toByteArray: ", closeError);
            }
            return bytes;
        } catch (Throwable failure) {
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException closeError) {
                    Log.e(f5828b, "Error in Data#toByteArray: ", closeError);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException closeError) {
                Log.e(f5828b, "Error in Data#toByteArray: ", closeError);
            }
            throw (T) failure;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        Set<String> setKeySet = this.f5830a.keySet();
        if (!setKeySet.equals(bVar.f5830a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f5830a.get(str);
            Object obj3 = bVar.f5830a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    public Map h() {
        return Collections.unmodifiableMap(this.f5830a);
    }

    public int hashCode() {
        return this.f5830a.hashCode() * 31;
    }

    public String i(String str) {
        Object obj = this.f5830a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public int j() {
        return this.f5830a.size();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Data {");
        if (!this.f5830a.isEmpty()) {
            for (String str : (java.util.Set<String>) this.f5830a.keySet()) {
                sb2.append(str);
                sb2.append(" : ");
                Object obj = this.f5830a.get(str);
                if (obj instanceof Object[]) {
                    sb2.append(Arrays.toString((Object[]) obj));
                } else {
                    sb2.append(obj);
                }
                sb2.append(", ");
            }
        }
        sb2.append("}");
        return sb2.toString();
    }

    public b(Map map) {
        this.f5830a = new HashMap(map);
    }
}
