package s6;

import android.net.Uri;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f18270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f18271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f18272d;

        static {
            int[] iArr = new int[k6.o.values().length];
            f18272d = iArr;
            try {
                iArr[k6.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18272d[k6.o.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[k6.l.values().length];
            f18271c = iArr2;
            try {
                iArr2[k6.l.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18271c[k6.l.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18271c[k6.l.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18271c[k6.l.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18271c[k6.l.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[k6.a.values().length];
            f18270b = iArr3;
            try {
                iArr3[k6.a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18270b[k6.a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[k6.t.a.values().length];
            f18269a = iArr4;
            try {
                iArr4[k6.t.a.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18269a[k6.t.a.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18269a[k6.t.a.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18269a[k6.t.a.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18269a[k6.t.a.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18269a[k6.t.a.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public static int a(k6.a aVar) {
        int i10 = a.f18270b[aVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new IllegalArgumentException("Could not convert " + aVar + " to int");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static k6.c b(byte[] bArr) throws Throwable {
        Throwable th;
        ObjectInputStream objectInputStream;
        IOException e10;
        k6.c cVar = new k6.c();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int i10 = objectInputStream.readInt(); i10 > 0; i10--) {
                            cVar.a(Uri.parse(objectInputStream.readUTF()), objectInputStream.readBoolean());
                        }
                    } catch (IOException e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        if (objectInputStream != null) {
                        }
                        byteArrayInputStream.close();
                        return cVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e14) {
                objectInputStream = null;
                e10 = e14;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                    objectInputStream2.close();
                }
                byteArrayInputStream.close();
                throw th;
            }
            try {
                objectInputStream.close();
            } catch (IOException e15) {
                e15.printStackTrace();
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException e16) {
                e16.printStackTrace();
            }
        }
        return cVar;
    }

    public static byte[] c(k6.c cVar) throws Throwable {
        if (cVar.c() == 0) {
            return null;
        }

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        } catch (IOException constructionFailure) {
            constructionFailure.printStackTrace();
        } catch (Throwable constructionFailure) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException closeFailure) {
                closeFailure.printStackTrace();
            }
            throw constructionFailure;
        }

        if (objectOutputStream != null) {
            try {
                objectOutputStream.writeInt(cVar.c());
                for (k6.c.a aVar : (java.lang.Iterable<k6.c.a>) cVar.b()) {
                    objectOutputStream.writeUTF(aVar.a().toString());
                    objectOutputStream.writeBoolean(aVar.b());
                }
            } catch (IOException writeFailure) {
                writeFailure.printStackTrace();
            } catch (Throwable writeFailure) {
                try {
                    objectOutputStream.close();
                } catch (IOException closeFailure) {
                    closeFailure.printStackTrace();
                }
                try {
                    byteArrayOutputStream.close();
                } catch (IOException closeFailure) {
                    closeFailure.printStackTrace();
                }
                throw writeFailure;
            }
            try {
                objectOutputStream.close();
            } catch (IOException closeFailure) {
                closeFailure.printStackTrace();
            }
        }

        try {
            byteArrayOutputStream.close();
        } catch (IOException closeFailure) {
            closeFailure.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static k6.a d(int i10) {
        if (i10 == 0) {
            return k6.a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return k6.a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to BackoffPolicy");
    }

    public static k6.l e(int i10) {
        if (i10 == 0) {
            return k6.l.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return k6.l.CONNECTED;
        }
        if (i10 == 2) {
            return k6.l.UNMETERED;
        }
        if (i10 == 3) {
            return k6.l.NOT_ROAMING;
        }
        if (i10 == 4) {
            return k6.l.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i10 == 5) {
            return k6.l.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to NetworkType");
    }

    public static k6.o f(int i10) {
        if (i10 == 0) {
            return k6.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return k6.o.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to OutOfQuotaPolicy");
    }

    public static k6.t.a g(int i10) {
        if (i10 == 0) {
            return k6.t.a.ENQUEUED;
        }
        if (i10 == 1) {
            return k6.t.a.RUNNING;
        }
        if (i10 == 2) {
            return k6.t.a.SUCCEEDED;
        }
        if (i10 == 3) {
            return k6.t.a.FAILED;
        }
        if (i10 == 4) {
            return k6.t.a.BLOCKED;
        }
        if (i10 == 5) {
            return k6.t.a.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to State");
    }

    public static int h(k6.l lVar) {
        int i10 = a.f18271c[lVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && lVar == k6.l.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + lVar + " to int");
    }

    public static int i(k6.o oVar) {
        int i10 = a.f18272d[oVar.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new IllegalArgumentException("Could not convert " + oVar + " to int");
    }

    public static int j(k6.t.a aVar) {
        switch (a.f18269a[aVar.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new IllegalArgumentException("Could not convert " + aVar + " to int");
        }
    }
}
