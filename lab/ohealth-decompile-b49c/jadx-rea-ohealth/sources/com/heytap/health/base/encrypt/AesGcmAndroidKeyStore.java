package com.heytap.health.base.encrypt;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.base.text.GsonUtil;
import com.oplus.aiunit.vision.KeystoreKeyInfo;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.j25;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o6b;
import com.oplus.aiunit.vision.pqc;
import com.tencent.mmkv.MMKV;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ)\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0013J\u0019\u0010#\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010$J\u0019\u0010(\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010$J\u0019\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010$J!\u0010*\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b*\u0010\u000fR\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R$\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00100R\u001e\u00105\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00104¨\u00066"}, d2 = {"Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", "", "<init>", "()V", "", "keyAlias", "ssoid", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;)Z", "aliasKey", "contentToEncrypt", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "alias", "", "q", "(Ljava/lang/String;)V", "o", "t", "Ljavax/crypto/SecretKey;", "d", "(Ljava/lang/String;)Ljavax/crypto/SecretKey;", "n", "message", "r", "(Ljava/lang/String;Ljava/lang/String;)V", "spKey", "se", "siv", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/String;", "e", "k", "j", "g", "f", CmcdData.STREAM_TYPE_LIVE, "Ljava/security/KeyStore;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/security/KeyStore;", "mStore", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "pCache", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "Landroidx/datastore/core/DataStore;", "dataStore", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AesGcmAndroidKeyStore {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static volatile MMKV e;

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public volatile KeyStore mStore;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public volatile ConcurrentHashMap<String, String> pCache;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public volatile DataStore<Preferences> dataStore;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore$a;", "", "<init>", "()V", "Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", "", "TAG", "Ljava/lang/String;", "TRANSFORMATION", "ANDROID_KEY_STORE", "IV_KEY_NAME", "KEY_STORE_MODULE", "KEY_STORE_KEY_INFO_MODULE", "KEY_STORE_ERROR", "Lcom/tencent/mmkv/MMKV;", "keyStoreSp", "Lcom/tencent/mmkv/MMKV;", "DATA_STORE_DATABASE_PLATFORM", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.base.encrypt.AesGcmAndroidKeyStore$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore$a$a;", "", "<init>", "()V", "Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", "b", "Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", "instance", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.base.encrypt.AesGcmAndroidKeyStore$a$a, reason: collision with other inner class name */
        public static final class C0318a {

            @NotNull
            public static final C0318a a = new C0318a();

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public static final AesGcmAndroidKeyStore instance = new AesGcmAndroidKeyStore(null);

            @NotNull
            public final AesGcmAndroidKeyStore a() {
                return instance;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AesGcmAndroidKeyStore a() {
            return C0318a.a.a();
        }

        public Companion() {
        }
    }

    public /* synthetic */ AesGcmAndroidKeyStore(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    @NotNull
    public static final AesGcmAndroidKeyStore i() {
        return INSTANCE.a();
    }

    @Nullable
    public final synchronized String b(@NotNull String aliasKey, @Nullable String ssoid) {
        Intrinsics.checkNotNullParameter(aliasKey, "aliasKey");
        f2b.o("AesGcmAndroidKeyStore", "deCryptData() enter");
        String strL = l(aliasKey, ssoid);
        ConcurrentHashMap<String, String> concurrentHashMap = this.pCache;
        Intrinsics.checkNotNull(concurrentHashMap);
        String str = concurrentHashMap.get(strL);
        if (str != null && str.length() != 0) {
            f2b.o("AesGcmAndroidKeyStore", "from cache");
            f2b.c("AesGcmAndroidKeyStore", "from cache, alias:" + strL);
            return str;
        }
        try {
            KeyStore keyStore = this.mStore;
            Intrinsics.checkNotNull(keyStore);
            keyStore.load(null);
            KeyStore keyStore2 = this.mStore;
            Intrinsics.checkNotNull(keyStore2);
            SecretKey secretKey = (SecretKey) keyStore2.getKey(strL, null);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            if (secretKey == null) {
                f2b.o("AesGcmAndroidKeyStore", "deCryptData key is null");
                f2b.c("AesGcmAndroidKeyStore", "deCryptData() key is null, alias:" + strL);
                if (!i1f.c()) {
                    return null;
                }
                p(strL);
                throw new KeystoreNotFoundKeyInfoError("deCryptData() key is null, not found alias in keystore");
            }
            String strH = h(strL);
            f2b.c("AesGcmAndroidKeyStore", "de encrypted iv:" + strH + ", alias:" + strL);
            String strE = e(strL);
            if (i1f.c()) {
                f2b.c("AesGcmAndroidKeyStore", "de encrypted data:" + strE + ", alias:" + strL);
            } else {
                f2b.o("AesGcmAndroidKeyStore", "de encrypted data:" + strE);
            }
            if (strH != null && strH.length() != 0 && strE != null && strE.length() != 0) {
                cipher.init(2, secretKey, new GCMParameterSpec(128, Base64.decode(strH, 2)));
                byte[] bArrDoFinal = cipher.doFinal(Base64.decode(strE, 2));
                Intrinsics.checkNotNull(bArrDoFinal);
                String str2 = new String(bArrDoFinal, Charsets.UTF_8);
                ConcurrentHashMap<String, String> concurrentHashMap2 = this.pCache;
                Intrinsics.checkNotNull(concurrentHashMap2);
                concurrentHashMap2.put(strL, str2);
                f2b.o("AesGcmAndroidKeyStore", "deCryptData end");
                return str2;
            }
            f2b.o("AesGcmAndroidKeyStore", "deCryptData data is null");
            if (i1f.c()) {
                p(strL);
                pqc.c().a("DATA_PLATFORM_KEY", "data_platform decrypt iv or data is null").b();
            } else {
                r("data_platform decrypt iv or data is null", aliasKey);
            }
            return null;
        } catch (Exception e2) {
            f2b.g("AesGcmAndroidKeyStore", "deCryptData e:" + e2);
            if (i1f.c()) {
                p(strL);
                pqc.c().a("DATA_PLATFORM_KEY", "data_platform decrypt fail e:" + e2).b();
            } else {
                r("data_platform decrypt fail e:" + e2, aliasKey);
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff A[Catch: all -> 0x0094, TryCatch #1 {all -> 0x0094, blocks: (B:17:0x008d, B:27:0x00a2, B:29:0x00d1, B:30:0x00da, B:39:0x016a, B:33:0x00e3, B:35:0x00ff, B:36:0x0154), top: B:43:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0154 A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #1 {all -> 0x0094, blocks: (B:17:0x008d, B:27:0x00a2, B:29:0x00d1, B:30:0x00da, B:39:0x016a, B:33:0x00e3, B:35:0x00ff, B:36:0x0154), top: B:43:0x0001 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String c(@NotNull String aliasKey, @NotNull String contentToEncrypt, @Nullable String ssoid) throws Throwable {
        AesGcmAndroidKeyStore aesGcmAndroidKeyStore;
        Throwable th;
        AesGcmAndroidKeyStore aesGcmAndroidKeyStore2;
        Exception exc;
        try {
            try {
                Intrinsics.checkNotNullParameter(aliasKey, "aliasKey");
                Intrinsics.checkNotNullParameter(contentToEncrypt, "contentToEncrypt");
                String strL = l(aliasKey, ssoid);
                try {
                    KeyStore keyStore = this.mStore;
                    Intrinsics.checkNotNull(keyStore);
                    keyStore.load(null);
                    KeyStore keyStore2 = this.mStore;
                    Intrinsics.checkNotNull(keyStore2);
                    SecretKey secretKeyD = (SecretKey) keyStore2.getKey(strL, null);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    if (secretKeyD == null) {
                        try {
                            f2b.c("AesGcmAndroidKeyStore", "key is null generate new key encrypt, alias:" + strL);
                            f2b.o("AesGcmAndroidKeyStore", "key is null generate new key encrypt");
                            secretKeyD = d(strL);
                        } catch (Exception e2) {
                            exc = e2;
                            aesGcmAndroidKeyStore2 = this;
                            f2b.g("AesGcmAndroidKeyStore", "enCryptData e:" + exc);
                            if (i1f.c()) {
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            aesGcmAndroidKeyStore = this;
                            throw th;
                        }
                    }
                    cipher.init(1, secretKeyD);
                    Charset UTF_8 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                    byte[] bytes = contentToEncrypt.getBytes(UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] bArrDoFinal = cipher.doFinal(bytes);
                    f2b.o("AesGcmAndroidKeyStore", "enCryptData saved to keystore");
                    byte[] iv = cipher.getIV();
                    String strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
                    String strEncodeToString2 = Base64.encodeToString(iv, 2);
                    if (this.dataStore != null) {
                        aesGcmAndroidKeyStore2 = this;
                        try {
                            BuildersKt__BuildersKt.runBlocking$default(null, new AesGcmAndroidKeyStore$enCryptData$1(aesGcmAndroidKeyStore2, strL, strEncodeToString, strEncodeToString2, null), 1, null);
                        } catch (Exception e3) {
                            e = e3;
                            exc = e;
                            f2b.g("AesGcmAndroidKeyStore", "enCryptData e:" + exc);
                            if (i1f.c()) {
                                aesGcmAndroidKeyStore2.r("data_platform encrypt fail e:" + exc, aliasKey);
                            } else {
                                MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
                                Context contextA = jf8.a();
                                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                                companion.a(contextA, "KeystoreKeyInfoModule").t(strL + "_error", "enc e:" + exc);
                                pqc.c().a("DATA_PLATFORM_KEY", "data_platform encrypt fail e:" + exc).b();
                            }
                            return null;
                        }
                    } else {
                        aesGcmAndroidKeyStore2 = this;
                    }
                    MMKV mmkv = e;
                    Intrinsics.checkNotNull(mmkv);
                    mmkv.putString(strL, strEncodeToString);
                    MMKV mmkv2 = e;
                    Intrinsics.checkNotNull(mmkv2);
                    mmkv2.putString(strL + "IV", strEncodeToString2);
                    ConcurrentHashMap<String, String> concurrentHashMap = aesGcmAndroidKeyStore2.pCache;
                    Intrinsics.checkNotNull(concurrentHashMap);
                    concurrentHashMap.put(strL, contentToEncrypt);
                    if (i1f.c()) {
                        Intrinsics.checkNotNull(strEncodeToString);
                        Intrinsics.checkNotNull(strEncodeToString2);
                        aesGcmAndroidKeyStore2.s(strL, strEncodeToString, strEncodeToString2);
                    }
                    f2b.o("AesGcmAndroidKeyStore", "enCryptData end");
                    return strEncodeToString;
                } catch (Exception e4) {
                    e = e4;
                    aesGcmAndroidKeyStore2 = this;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            aesGcmAndroidKeyStore = this;
            th = th;
            throw th;
        }
    }

    public final SecretKey d(String keyAlias) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        KeyGenParameterSpec.Builder invalidatedByBiometricEnrollment = new KeyGenParameterSpec.Builder(keyAlias, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setIsStrongBoxBacked(false).setUserAuthenticationRequired(false).setInvalidatedByBiometricEnrollment(false);
        Intrinsics.checkNotNullExpressionValue(invalidatedByBiometricEnrollment, "setInvalidatedByBiometricEnrollment(...)");
        keyGenerator.init(invalidatedByBiometricEnrollment.build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    public final String e(String spKey) {
        return i1f.c() ? g(spKey) : f(spKey);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public final String f(String spKey) throws InterruptedException {
        if (this.dataStore == null) {
            MMKV mmkv = e;
            Intrinsics.checkNotNull(mmkv);
            return mmkv.getString(spKey, "");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BuildersKt__BuildersKt.runBlocking$default(null, new AesGcmAndroidKeyStore$getDataPreferDataStore$1(this, objectRef, spKey, null), 1, null);
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence == null || charSequence.length() == 0) {
            f2b.o("AesGcmAndroidKeyStore", "esp get data empty");
            MMKV mmkv2 = e;
            Intrinsics.checkNotNull(mmkv2);
            ?? string = mmkv2.getString(spKey, "");
            objectRef.element = string;
            if (string != 0) {
            }
        }
        return (String) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String g(String spKey) throws InterruptedException {
        MMKV mmkv = e;
        String string = mmkv != null ? mmkv.getString(spKey, "") : null;
        if (string != null && string.length() != 0) {
            return string;
        }
        if (this.dataStore == null) {
            f2b.o("AesGcmAndroidKeyStore", "esp get data is null or empty");
            return string;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BuildersKt__BuildersKt.runBlocking$default(null, new AesGcmAndroidKeyStore$getDataPreferMmkv$1(this, objectRef, spKey, null), 1, null);
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence == null || charSequence.length() == 0) {
            f2b.o("AesGcmAndroidKeyStore", "esp get data empty");
            return null;
        }
        MMKV mmkv2 = e;
        if (mmkv2 != null) {
            mmkv2.putString(spKey, (String) objectRef.element);
        }
        return (String) objectRef.element;
    }

    public final String h(String spKey) {
        return i1f.c() ? k(spKey) : j(spKey);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public final String j(String spKey) throws InterruptedException {
        if (this.dataStore == null) {
            MMKV mmkv = e;
            Intrinsics.checkNotNull(mmkv);
            return mmkv.getString(spKey + "IV", "");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BuildersKt__BuildersKt.runBlocking$default(null, new AesGcmAndroidKeyStore$getIvPreferDataStore$1(this, objectRef, spKey, null), 1, null);
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence == null || charSequence.length() == 0) {
            f2b.o("AesGcmAndroidKeyStore", "esp get iv empty");
            MMKV mmkv2 = e;
            Intrinsics.checkNotNull(mmkv2);
            ?? string = mmkv2.getString(spKey + "IV", "");
            objectRef.element = string;
            if (string != 0) {
            }
        }
        return (String) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String k(String spKey) throws InterruptedException {
        String string;
        MMKV mmkv = e;
        if (mmkv != null) {
            string = mmkv.getString(spKey + "IV", "");
        } else {
            string = null;
        }
        if (string != null && string.length() != 0) {
            return string;
        }
        if (this.dataStore == null) {
            f2b.o("AesGcmAndroidKeyStore", "esp get iv is null or empty");
            return string;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BuildersKt__BuildersKt.runBlocking$default(null, new AesGcmAndroidKeyStore$getIvPreferMmkv$1(this, objectRef, spKey, null), 1, null);
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence == null || charSequence.length() == 0) {
            f2b.o("AesGcmAndroidKeyStore", "esp get iv empty");
            return null;
        }
        MMKV mmkv2 = e;
        if (mmkv2 != null) {
            mmkv2.putString(spKey + "IV", (String) objectRef.element);
        }
        return (String) objectRef.element;
    }

    public final String l(String aliasKey, String ssoid) {
        String[] strArr = cla.a;
        if (CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length)).contains(aliasKey) || ssoid == null || ssoid.length() == 0) {
            return aliasKey;
        }
        return o6b.g(ssoid) + aliasKey;
    }

    public final synchronized boolean m(@NotNull String keyAlias, @Nullable String ssoid) {
        try {
            Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
            f2b.o("AesGcmAndroidKeyStore", "hasKey enter");
            String strL = l(keyAlias, ssoid);
            try {
                try {
                    try {
                        KeyStore keyStore = this.mStore;
                        Intrinsics.checkNotNull(keyStore);
                        keyStore.load(null);
                        KeyStore keyStore2 = this.mStore;
                        Intrinsics.checkNotNull(keyStore2);
                        boolean zContainsAlias = keyStore2.containsAlias(strL);
                        if (!zContainsAlias) {
                            f2b.o("AesGcmAndroidKeyStore", "hasKey is false");
                            if (i1f.c()) {
                                pqc.c().a("DATA_PLATFORM_KEY", "data_platform has key from keystore is false").b();
                            } else {
                                r("data_platform has key from keystore is false", keyAlias);
                            }
                        }
                        return zContainsAlias;
                    } catch (NoSuchAlgorithmException e2) {
                        f2b.g("AesGcmAndroidKeyStore", "hasKey e: " + e2.getMessage());
                        f2b.o("AesGcmAndroidKeyStore", "hasKey false");
                        return false;
                    }
                } catch (KeyStoreException e3) {
                    f2b.g("AesGcmAndroidKeyStore", "hasKey e: " + e3.getMessage());
                    f2b.o("AesGcmAndroidKeyStore", "hasKey false");
                    return false;
                }
            } catch (IOException e4) {
                f2b.g("AesGcmAndroidKeyStore", "hasKey e: " + e4.getMessage());
                f2b.o("AesGcmAndroidKeyStore", "hasKey false");
                return false;
            } catch (CertificateException e5) {
                f2b.g("AesGcmAndroidKeyStore", "hasKey e: " + e5.getMessage());
                f2b.o("AesGcmAndroidKeyStore", "hasKey false");
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void n() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (c0f.g(contextA)) {
            Context contextA2 = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
            this.dataStore = j25.a(contextA2);
        }
    }

    public final void o() {
        if (e != null) {
            MMKV mmkv = e;
            Intrinsics.checkNotNull(mmkv);
            mmkv.lock();
        }
    }

    public final void p(String spKey) {
        String strH = h(spKey);
        String strE = e(spKey);
        MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        f2b.g("AesGcmAndroidKeyStore", "iv:" + strH + ", data:" + strE + ", infoList:" + companion.a(contextA, "KeystoreKeyInfoModule").o(spKey, ""));
        Context contextA2 = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
        MultiProgressDataStoreRepository multiProgressDataStoreRepositoryA = companion.a(contextA2, "KeystoreKeyInfoModule");
        StringBuilder sb = new StringBuilder();
        sb.append(spKey);
        sb.append("_error");
        f2b.g("AesGcmAndroidKeyStore", "enc e:" + multiProgressDataStoreRepositoryA.n(sb.toString()));
    }

    public final void q(@Nullable String alias) throws KeyStoreException {
        KeyStore keyStore = this.mStore;
        Intrinsics.checkNotNull(keyStore);
        keyStore.deleteEntry(alias);
    }

    public final void r(String message, String keyAlias) {
        if (Intrinsics.areEqual(keyAlias, "db_key")) {
            pqc.c().a("DATA_PLATFORM_KEY", message).b();
        }
    }

    public final void s(String spKey, String se, String siv) {
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        MultiProgressDataStoreRepository.Companion companion = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        String strO = companion.a(contextA, "KeystoreKeyInfoModule").o(spKey, "");
        if (strO.length() == 0) {
            arrayList.add(new KeystoreKeyInfo(jCurrentTimeMillis, se, siv));
        } else {
            List listC = GsonUtil.c(strO, KeystoreKeyInfo.class);
            if (listC == null) {
                listC = CollectionsKt.emptyList();
            }
            arrayList.addAll(listC);
            arrayList.add(new KeystoreKeyInfo(jCurrentTimeMillis, se, siv));
        }
        Context contextA2 = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
        companion.a(contextA2, "KeystoreKeyInfoModule").t(spKey, GsonUtil.e(arrayList));
    }

    public final void t() {
        if (e != null) {
            MMKV mmkv = e;
            Intrinsics.checkNotNull(mmkv);
            mmkv.unlock();
        }
    }

    public AesGcmAndroidKeyStore() {
        synchronized (AesGcmAndroidKeyStore.class) {
            try {
                try {
                    this.pCache = new ConcurrentHashMap<>();
                    this.mStore = KeyStore.getInstance("AndroidKeyStore");
                    synchronized (this) {
                        try {
                            e = MMKV.s("AndroidKeyStore", 2);
                        } catch (Exception e2) {
                            f2b.g("AesGcmAndroidKeyStore", e2.getMessage());
                        }
                        n();
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception e3) {
                    f2b.g("AesGcmAndroidKeyStore", e3.getMessage());
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
