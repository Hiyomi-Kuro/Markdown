package com.aparajita.capacitor.securestorage;

import android.content.SharedPreferences;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.security.auth.x500.X500Principal;
import kotlin.uuid.Uuid;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b(name = "SecureStorage")
public class SecureStorage extends u0 {
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";
    private static final int BASE64_FLAGS = 3;
    private static final String CIPHER_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final Character DATA_IV_SEPARATOR = 16;
    private static final String SHARED_PREFERENCES = "WSSecureStorageSharedPreferences";
    private KeyStore keyStore;

    private void clearKeyStore(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        ArrayList<String> keysWithPrefix = getKeysWithPrefix(str);
        KeyStore keyStore = getKeyStore();
        Iterator<String> it = keysWithPrefix.iterator();
        while (it.hasNext()) {
            removeAlias(keyStore, it.next());
        }
    }

    private String decryptString(String str, String str2) throws a, GeneralSecurityException, IOException {
        String[] strArrSplit = str.split(DATA_IV_SEPARATOR.toString());
        if (strArrSplit.length != 2) {
            throw new a(a.EnumC0122a.invalidData);
        }
        byte[] bArrDecode = Base64.decode(strArrSplit[0], 3);
        byte[] bArrDecode2 = Base64.decode(strArrSplit[1], 3);
        KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) getKeyStore().getEntry(str2, null);
        if (secretKeyEntry == null) {
            return null;
        }
        SecretKey secretKey = secretKeyEntry.getSecretKey();
        Cipher cipher = Cipher.getInstance(CIPHER_TRANSFORMATION);
        cipher.init(2, secretKey, new GCMParameterSpec(Uuid.SIZE_BITS, bArrDecode2));
        return new String(cipher.doFinal(bArrDecode), StandardCharsets.UTF_8);
    }

    private String encryptString(String str, String str2) throws GeneralSecurityException, IOException {
        Cipher cipher = Cipher.getInstance(CIPHER_TRANSFORMATION);
        cipher.init(1, getSecretKey(str2));
        byte[] iv = cipher.getIV();
        return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 3) + DATA_IV_SEPARATOR + Base64.encodeToString(iv, 3);
    }

    private String getDataFromKeyStore(String str) throws a, GeneralSecurityException, IOException {
        try {
            String string = getPrefs().getString(str, null);
            if (string != null) {
                return decryptString(string, str);
            }
            return null;
        } catch (ClassCastException unused) {
            throw new a(a.EnumC0122a.invalidData);
        }
    }

    private String getDataParam(v0 v0Var) {
        String strN = v0Var.n("data");
        if (strN != null) {
            return strN;
        }
        a.b(v0Var, a.EnumC0122a.invalidData);
        return null;
    }

    private String getKeyParam(v0 v0Var) {
        String strN = v0Var.n("prefixedKey");
        if (strN != null && !strN.isEmpty()) {
            return strN;
        }
        a.b(v0Var, a.EnumC0122a.missingKey);
        return null;
    }

    private KeyStore getKeyStore() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (this.keyStore == null) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
            this.keyStore = keyStore;
            keyStore.load(null);
        }
        return this.keyStore;
    }

    private ArrayList<String> getKeysWithPrefix(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        ArrayList<String> arrayList = new ArrayList<>();
        Enumeration<String> enumerationAliases = getKeyStore().aliases();
        while (enumerationAliases.hasMoreElements()) {
            String strNextElement = enumerationAliases.nextElement();
            if (strNextElement.startsWith(str)) {
                arrayList.add(strNextElement);
            }
        }
        return arrayList;
    }

    private SharedPreferences getPrefs() {
        return getContext().getSharedPreferences(SHARED_PREFERENCES, 0);
    }

    private SecretKey getSecretKey(String str) throws GeneralSecurityException, IOException {
        AlgorithmParameterSpec algorithmParameterSpecBuild;
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", ANDROID_KEY_STORE);
        KeyStore.SecretKeyEntry secretKeyEntry = null;
        try {
            secretKeyEntry = (KeyStore.SecretKeyEntry) getKeyStore().getEntry(str, null);
        } catch (UnrecoverableKeyException unused) {
        }
        if (secretKeyEntry != null) {
            return secretKeyEntry.getSecretKey();
        }
        if (Build.VERSION.SDK_INT >= 23) {
            algorithmParameterSpecBuild = v6.d.a(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build();
        } else {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 1);
            algorithmParameterSpecBuild = new KeyPairGeneratorSpec.Builder(getContext()).setAlias(str).setSubject(new X500Principal("CN=" + str)).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
        }
        keyGenerator.init(algorithmParameterSpecBuild);
        return keyGenerator.generateKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearItemsWithPrefix$3(v0 v0Var) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        clearKeyStore(v0Var.o("_prefix", ""));
        v0Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getPrefixedKeys$4(v0 v0Var) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        JSONArray jSONArray = new JSONArray((Collection) getKeysWithPrefix(v0Var.o("prefix", "")));
        j0 j0Var = new j0();
        j0Var.put("keys", jSONArray);
        v0Var.x(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$internalGetItem$1(String str, v0 v0Var) throws a, GeneralSecurityException, IOException {
        Object dataFromKeyStore = getDataFromKeyStore(str);
        j0 j0Var = new j0();
        if (dataFromKeyStore == null) {
            dataFromKeyStore = JSONObject.NULL;
        }
        j0Var.put("data", dataFromKeyStore);
        v0Var.x(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$internalRemoveItem$2(String str, v0 v0Var) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        boolean zRemoveDataFromKeyStore = removeDataFromKeyStore(str);
        j0 j0Var = new j0();
        j0Var.put("success", zRemoveDataFromKeyStore);
        v0Var.x(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$internalSetItem$0(String str, String str2, v0 v0Var) throws GeneralSecurityException, IOException {
        storeDataInKeyStore(str, str2);
        v0Var.w();
    }

    private boolean removeAlias(KeyStore keyStore, String str) throws KeyStoreException {
        if (!keyStore.containsAlias(str)) {
            return false;
        }
        keyStore.deleteEntry(str);
        getPrefs().edit().remove(str).apply();
        return true;
    }

    private boolean removeDataFromKeyStore(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        return removeAlias(getKeyStore(), str);
    }

    private void storeDataInKeyStore(String str, String str2) throws GeneralSecurityException, IOException {
        getPrefs().edit().putString(str, encryptString(str2, str)).apply();
    }

    private void tryStorageOp(v0 v0Var, g gVar) {
        a e10;
        try {
            gVar.run();
        } catch (a e11) {
            e10 = e11;
            e10.d(v0Var);
        } catch (IOException | GeneralSecurityException e12) {
            e10 = new a(a.EnumC0122a.osError, e12);
            e10.d(v0Var);
        } catch (Exception e13) {
            e10 = new a(a.EnumC0122a.unknownError, e13);
            e10.d(v0Var);
        }
    }

    @a1
    public void clearItemsWithPrefix(final v0 v0Var) {
        tryStorageOp(v0Var, new g() { // from class: com.aparajita.capacitor.securestorage.f
            @Override // com.aparajita.capacitor.securestorage.g
            public final void run() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
                SecureStorage.this.lambda$clearItemsWithPrefix$3(v0Var);
            }
        });
    }

    @a1
    public void getPrefixedKeys(final v0 v0Var) {
        tryStorageOp(v0Var, new g() { // from class: com.aparajita.capacitor.securestorage.c
            @Override // com.aparajita.capacitor.securestorage.g
            public final void run() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
                SecureStorage.this.lambda$getPrefixedKeys$4(v0Var);
            }
        });
    }

    @a1
    public void internalGetItem(final v0 v0Var) {
        final String keyParam = getKeyParam(v0Var);
        if (keyParam == null) {
            return;
        }
        tryStorageOp(v0Var, new g() { // from class: com.aparajita.capacitor.securestorage.b
            @Override // com.aparajita.capacitor.securestorage.g
            public final void run() throws a, GeneralSecurityException, IOException {
                SecureStorage.this.lambda$internalGetItem$1(keyParam, v0Var);
            }
        });
    }

    @a1
    public void internalRemoveItem(final v0 v0Var) {
        final String keyParam = getKeyParam(v0Var);
        if (keyParam == null) {
            return;
        }
        tryStorageOp(v0Var, new g() { // from class: com.aparajita.capacitor.securestorage.e
            @Override // com.aparajita.capacitor.securestorage.g
            public final void run() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
                SecureStorage.this.lambda$internalRemoveItem$2(keyParam, v0Var);
            }
        });
    }

    @a1
    public void internalSetItem(final v0 v0Var) {
        final String dataParam;
        final String keyParam = getKeyParam(v0Var);
        if (keyParam == null || (dataParam = getDataParam(v0Var)) == null) {
            return;
        }
        tryStorageOp(v0Var, new g() { // from class: com.aparajita.capacitor.securestorage.d
            @Override // com.aparajita.capacitor.securestorage.g
            public final void run() throws GeneralSecurityException, IOException {
                SecureStorage.this.lambda$internalSetItem$0(keyParam, dataParam, v0Var);
            }
        });
    }
}
