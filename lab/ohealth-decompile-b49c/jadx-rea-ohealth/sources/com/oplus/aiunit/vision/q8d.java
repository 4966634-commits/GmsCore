package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.device.ota.OTAUpdateTransportApi;
import com.heytap.health.device.ota.bean.OTASpBean;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTADeviceQueryManager;
import com.heytap.health.device.ota.cloud.OppoOtaUtils;
import com.heytap.health.device.ota.cloud.model.RespsInfo;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020*0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010(¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/q8d;", "", "<init>", "()V", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "deviceInfo", "Lcom/oplus/aiunit/vision/r8d;", "param", "Lcom/oplus/aiunit/vision/n8d;", "callback", "", TtmlNode.TAG_P, "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/oplus/aiunit/vision/r8d;Lcom/oplus/aiunit/vision/n8d;)V", "", "macAddress", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "k", "(Ljava/lang/String;Lcom/heytap/health/device/ota/bean/OTAVersion;)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)V", "language", "Lcom/oplus/aiunit/vision/p6d;", "n", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Ljava/lang/String;Lcom/oplus/aiunit/vision/p6d;)V", "o", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Ljava/lang/String;Lcom/oplus/aiunit/vision/n8d;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "targetLanguage", "Lcom/google/gson/JsonObject;", "f", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Ljava/lang/String;)Lcom/google/gson/JsonObject;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/oplus/aiunit/vision/r8d;Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "version", "j", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "Landroidx/collection/ArrayMap;", "b", "Landroidx/collection/ArrayMap;", "mVersionMap", "", "c", "mTimestampMap", "d", "mTransVersionMap", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTAVersionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTAVersionManager.kt\ncom/heytap/health/device/ota/check/OTAVersionManager\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n*L\n1#1,300:1\n26#2:301\n26#2:302\n26#2:303\n*S KotlinDebug\n*F\n+ 1 OTAVersionManager.kt\ncom/heytap/health/device/ota/check/OTAVersionManager\n*L\n46#1:301\n47#1:302\n48#1:303\n*E\n"})
/* loaded from: classes10.dex */
public final class q8d {

    @NotNull
    public static final q8d a = new q8d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ArrayMap<String, OTAVersion> mVersionMap = new ArrayMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ArrayMap<String, Long> mTimestampMap = new ArrayMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ArrayMap<String, String> mTransVersionMap = new ArrayMap<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RespsInfo apply(JsonObject jsonObject) {
            return OppoOtaUtils.c(jsonObject);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o6d apply(RespsInfo respsInfo) {
            return OppoOtaUtils.a(respsInfo);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ p6d i;

        public c(p6d p6dVar) {
            this.i = p6dVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(o6d otaDescription) {
            Intrinsics.checkNotNullParameter(otaDescription, "otaDescription");
            this.i.a(otaDescription);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ p6d i;

        public d(p6d p6dVar) {
            this.i = p6dVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g("OTAVersionManager", "request description error: " + throwable.getMessage());
            this.i.a(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/q8d$e", "Lcom/oplus/aiunit/vision/n8d;", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "b", "(Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "", "throwable", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;)V", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements n8d {
        public final /* synthetic */ n8d a;
        public final /* synthetic */ String b;
        public final /* synthetic */ DMProto$ConnectDeviceInfo c;

        public e(n8d n8dVar, String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            this.a = n8dVar;
            this.b = str;
            this.c = dMProto$ConnectDeviceInfo;
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void a(Throwable throwable) {
            this.a.a(throwable);
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void b(OTAVersion otaVersion) {
            if (otaVersion != null) {
                this.a.b(otaVersion);
                return;
            }
            String strD = bra.d();
            Intrinsics.checkNotNullExpressionValue(strD, "getLanguageNoCountry(...)");
            String strReplace$default = StringsKt.replace$default(strD, "_", "-", false, 4, (Object) null);
            if (StringsKt.equals(this.b, strReplace$default, true)) {
                this.a.b(null);
                return;
            }
            f2b.o("OTAVersionManager", "no new version with device language: " + this.b + ", retry with phone language: " + strReplace$default);
            q8d.p(this.c, new OTAVersionParam(false, false, false, strReplace$default, 7, null), this.a);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public static final f<T, R> i = new f<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RespsInfo apply(JsonObject originJsonObject) {
            Intrinsics.checkNotNullParameter(originJsonObject, "originJsonObject");
            return OppoOtaUtils.c(originJsonObject);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public static final g<T, R> i = new g<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OTAVersion apply(RespsInfo respsInfo) {
            Intrinsics.checkNotNullParameter(respsInfo, "respsInfo");
            return OppoOtaUtils.b(respsInfo);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public final /* synthetic */ String i;
        public final /* synthetic */ DMProto$ConnectDeviceInfo j;
        public final /* synthetic */ n8d k;
        public final /* synthetic */ OTAVersionParam l;

        public h(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, n8d n8dVar, OTAVersionParam oTAVersionParam) {
            this.i = str;
            this.j = dMProto$ConnectDeviceInfo;
            this.k = n8dVar;
            this.l = oTAVersionParam;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(OTAVersion otaVersion) {
            Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
            q8d.mTimestampMap.put(this.i, Long.valueOf(System.currentTimeMillis()));
            if (otaVersion.resultCode == 0) {
                f2b.o("OTAVersionManager", "requestVersion fail with msg: " + otaVersion.msg);
                yng.c().g(this.j.getDeviceBtMac());
                q8d.mVersionMap.put(this.i, null);
                this.k.b(null);
                return;
            }
            q8d.mVersionMap.put(this.i, otaVersion);
            q8d.a.l(this.j, this.l, otaVersion);
            this.k.b(otaVersion);
            if (mrd.a(this.j.getDeviceBtMac()).B3()) {
                OTADeviceQueryManager oTADeviceQueryManager = OTADeviceQueryManager.a;
                String deviceBtMac = this.j.getDeviceBtMac();
                Intrinsics.checkNotNullExpressionValue(deviceBtMac, "getDeviceBtMac(...)");
                oTADeviceQueryManager.b(deviceBtMac, this.l.getLanguage());
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public final /* synthetic */ DMProto$ConnectDeviceInfo i;
        public final /* synthetic */ String j;
        public final /* synthetic */ n8d k;

        public i(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, String str, n8d n8dVar) {
            this.i = dMProto$ConnectDeviceInfo;
            this.j = str;
            this.k = n8dVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g("OTAVersionManager", "request ota error: " + throwable.getMessage());
            yng.c().g(this.i.getDeviceBtMac());
            if (!(throwable instanceof HttpException) || 304 != ((HttpException) throwable).code()) {
                this.k.a(throwable);
                return;
            }
            q8d.mTimestampMap.put(this.j, Long.valueOf(System.currentTimeMillis()));
            q8d.mVersionMap.put(this.j, null);
            this.k.b(null);
        }
    }

    public static final boolean g(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    public static final boolean h(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    @JvmStatic
    public static final void k(@NotNull String macAddress, @NotNull OTAVersion otaVersion) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
        f2b.c("OTAVersionManager", "[onTransferSuccess] --> " + otaVersion);
        mTransVersionMap.put(macAddress, otaVersion.otaVersion);
    }

    @JvmStatic
    public static final void m(@NotNull String macAddress) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        mTransVersionMap.remove(macAddress);
    }

    @JvmStatic
    @SuppressLint({"CheckResult"})
    public static final void n(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull String language, @NotNull p6d callback) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("version", "3");
        jsonObject.addProperty("otaVersion", deviceInfo.getDeviceOtaVersion());
        String deviceUniqueId = mrd.a(deviceInfo.getDeviceBtMac()).getDeviceUniqueId();
        if (TextUtils.isEmpty(deviceUniqueId)) {
            f2b.v("OTAVersionManager", "device unique id is empty");
            deviceUniqueId = "";
        }
        jsonObject.addProperty(DBTableConstants.UserBoundDeviceTable.IMEI, deviceUniqueId);
        jsonObject.addProperty("language", language);
        jsonObject.addProperty("mode", Integer.valueOf(OppoOtaUtils.g()));
        jsonObject.addProperty("trackRegion", "");
        jsonObject.addProperty("uRegion", "");
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("otaPkgType", "1");
        jsonObject2.addProperty("version", deviceInfo.getDeviceOtaVersion());
        jsonArray.add(jsonObject2);
        jsonObject.add("modules", jsonArray);
        f2b.c("OTAVersionManager", "requestDescription jsonObject: " + jsonObject);
        JsonObject jsonObjectD = OppoOtaUtils.d(jsonObject);
        Intrinsics.checkNotNullExpressionValue(jsonObjectD, "createEncryptJsonObject(...)");
        ((bpd) ord.a(bpd.class)).b(jsonObjectD).e0(a.i).e0(b.i).D0(pz8.a()).b(new c(callback), new d(callback));
    }

    @JvmStatic
    @SuppressLint({"CheckResult"})
    public static final void p(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull OTAVersionParam param, @NotNull n8d callback) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = mTransVersionMap.get(deviceInfo.getDeviceBtMac());
        OTAVersion oTAVersion = null;
        if (str != null && !TextUtils.equals(str, deviceInfo.getDeviceOtaVersion())) {
            f2b.o("OTAVersionManager", "not complete after transfer, return null");
            callback.b(null);
            return;
        }
        q8d q8dVar = a;
        String deviceOtaVersion = deviceInfo.getDeviceOtaVersion();
        Intrinsics.checkNotNullExpressionValue(deviceOtaVersion, "getDeviceOtaVersion(...)");
        String strI = q8dVar.i(deviceOtaVersion, param.getLanguage());
        Long l = mTimestampMap.get(strI);
        if (l != null) {
            long jLongValue = l.longValue();
            if (!param.getForceRefresh() && System.currentTimeMillis() - jLongValue < 300000) {
                ArrayMap<String, OTAVersion> arrayMap = mVersionMap;
                f2b.c("OTAVersionManager", "return cache version: " + arrayMap.get(strI));
                OTAVersion oTAVersion2 = arrayMap.get(strI);
                if (oTAVersion2 != null) {
                    q8dVar.l(deviceInfo, param, oTAVersion2);
                    oTAVersion = oTAVersion2;
                }
                callback.b(oTAVersion);
                return;
            }
        }
        JsonObject jsonObjectF = q8dVar.f(deviceInfo, param.getLanguage());
        f2b.c("OTAVersionManager", "requestServerVersion jsonObject: " + jsonObjectF);
        JsonObject jsonObjectD = OppoOtaUtils.d(jsonObjectF);
        Intrinsics.checkNotNullExpressionValue(jsonObjectD, "createEncryptJsonObject(...)");
        ((bpd) ord.a(bpd.class)).a(jsonObjectD).e0(f.i).e0(g.i).D0(pz8.a()).b(new h(strI, deviceInfo, callback, param), new i(deviceInfo, strI, callback));
    }

    public final JsonObject f(DMProto$ConnectDeviceInfo deviceInfo, String targetLanguage) {
        String deviceOtaVersion;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("version", "3");
        String strE = ((Boolean) ur5.e(deviceInfo.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.o8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q8d.g((DeviceModel) obj));
            }
        })).booleanValue() ? OppoOtaUtils.e(deviceInfo.getDeviceSku(), deviceInfo.getDeviceModel()) : deviceInfo.getDeviceModel();
        String deviceSoftVersion = deviceInfo.getDeviceSoftVersion();
        if (((Boolean) ur5.e(deviceInfo.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.p8d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q8d.h((DeviceModel) obj));
            }
        })).booleanValue()) {
            deviceOtaVersion = strE + "_" + deviceInfo.getDeviceHardVersion() + "." + deviceSoftVersion;
        } else {
            deviceOtaVersion = deviceInfo.getDeviceOtaVersion();
        }
        String deviceUniqueId = mrd.a(deviceInfo.getDeviceBtMac()).getDeviceUniqueId();
        if (deviceUniqueId == null || deviceUniqueId.length() == 0) {
            f2b.v("OTAVersionManager", "device unique id is empty");
        }
        jsonObject.addProperty("otaPrefix", strE);
        jsonObject.addProperty("productName", strE);
        jsonObject.addProperty("otaVersion", deviceOtaVersion);
        jsonObject.addProperty("romVersion", deviceSoftVersion);
        if (deviceUniqueId == null) {
            deviceUniqueId = "";
        }
        jsonObject.addProperty(DBTableConstants.UserBoundDeviceTable.IMEI, deviceUniqueId);
        jsonObject.addProperty("mode", Integer.valueOf(OppoOtaUtils.g()));
        jsonObject.addProperty("language", targetLanguage);
        jsonObject.addProperty("time", Long.valueOf(System.currentTimeMillis()));
        jsonObject.addProperty("androidVersion", "unknown");
        jsonObject.addProperty("colorOSVersion", "unknown");
        jsonObject.addProperty("registrationId", "unknown");
        jsonObject.addProperty("type", "0");
        JsonArray jsonArray = new JsonArray();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("otaPkgType", "1");
        jsonObject2.addProperty("version", deviceOtaVersion);
        jsonArray.add(jsonObject2);
        jsonObject.add("modules", jsonArray);
        return jsonObject;
    }

    public final String i(String otaVersion, String language) {
        return otaVersion + "|" + language;
    }

    public final void j(DMProto$ConnectDeviceInfo deviceInfo, OTAVersion version) {
        if (!OTASpBean.newItem(deviceInfo.getDeviceBtMac()).isAutoDownload()) {
            f2b.c("OTAVersionManager", "not auto download");
            return;
        }
        if (!wrc.g(jf8.a())) {
            f2b.o("OTAVersionManager", "non wifi");
            return;
        }
        if (v6d.d(version.firmwareUrl) != null) {
            f2b.o("OTAVersionManager", "file has download");
            return;
        }
        f2b.c("OTAVersionManager", "start to download");
        OTAUpdateTransportApi.Companion companion = OTAUpdateTransportApi.INSTANCE;
        String deviceBtMac = deviceInfo.getDeviceBtMac();
        Intrinsics.checkNotNullExpressionValue(deviceBtMac, "getDeviceBtMac(...)");
        companion.j(deviceBtMac, version, true, null);
    }

    public final void l(DMProto$ConnectDeviceInfo deviceInfo, OTAVersionParam param, OTAVersion otaVersion) {
        yng.c().b(deviceInfo.getDeviceBtMac());
        if (param.getAutoDownload()) {
            j(deviceInfo, otaVersion);
        }
    }

    public final void o(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull String language, @NotNull n8d callback) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(callback, "callback");
        p(deviceInfo, new OTAVersionParam(false, false, false, language, 7, null), new e(callback, language, deviceInfo));
    }
}
