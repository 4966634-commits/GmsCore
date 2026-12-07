package com.heytap.health.devicemanager.storage;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.heytap.wearable.oaf.proto.LocalStrore$AccountInfos;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.r6p;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/devicemanager/storage/StorageManager;", "", "<init>", "()V", "", "nodeId", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "connectDeviceInfo", "", "d", "(Ljava/lang/String;Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;)V", "b", "(Ljava/lang/String;)Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "c", "ssoid", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, "e", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getPREFIX_KEY_CONNECTION_INFO_STORE", "()Ljava/lang/String;", "PREFIX_KEY_CONNECTION_INFO_STORE", "Lcom/heytap/health/devicemanager/storage/Storage;", "Lcom/heytap/health/devicemanager/storage/Storage;", "mConnectionInfoStore", "Lcom/heytap/wearable/oaf/proto/LocalStrore$AccountInfos;", "mSsoidToAccountName", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StorageManager {

    @NotNull
    public static final StorageManager a = new StorageManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String PREFIX_KEY_CONNECTION_INFO_STORE = "_DMProto.CDevInfo";

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Storage<DMProto$ConnectDeviceInfo> mConnectionInfoStore = new Storage<>("_DMProto.CDevInfo", StorageManager$mConnectionInfoStore$1.INSTANCE, StorageManager$mConnectionInfoStore$2.INSTANCE);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Storage<LocalStrore$AccountInfos> mSsoidToAccountName = new Storage<>("_heytap_LocalStrore.AccountInfos", StorageManager$mSsoidToAccountName$1.INSTANCE, StorageManager$mSsoidToAccountName$2.INSTANCE);

    @Nullable
    public final String a(@NotNull String ssoid) {
        Map<String, String> ssodiToAccountNameMap;
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        LocalStrore$AccountInfos localStrore$AccountInfosA = mSsoidToAccountName.a("DEF_OAF_SSOID");
        if (localStrore$AccountInfosA == null || (ssodiToAccountNameMap = localStrore$AccountInfosA.getSsodiToAccountNameMap()) == null) {
            return null;
        }
        return ssodiToAccountNameMap.get(ssoid);
    }

    @Nullable
    public final DMProto$ConnectDeviceInfo b(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return mConnectionInfoStore.a(nodeId);
    }

    @Nullable
    public final DMProto$ConnectDeviceInfo c(@NotNull String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return mConnectionInfoStore.d(nodeId);
    }

    public final void d(@NotNull String nodeId, @NotNull DMProto$ConnectDeviceInfo connectDeviceInfo) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(connectDeviceInfo, "connectDeviceInfo");
        mConnectionInfoStore.f(nodeId, connectDeviceInfo);
    }

    public final void e(@NotNull String ssoid, @NotNull String accountName) {
        LocalStrore$AccountInfos.Builder builderNewBuilder;
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        r6p.d("StorageManager", "setAccountNameBySsoid");
        Storage<LocalStrore$AccountInfos> storage = mSsoidToAccountName;
        LocalStrore$AccountInfos localStrore$AccountInfosA = storage.a("DEF_OAF_SSOID");
        if (localStrore$AccountInfosA == null || (builderNewBuilder = localStrore$AccountInfosA.toBuilder()) == null) {
            builderNewBuilder = LocalStrore$AccountInfos.newBuilder();
        }
        storage.f("DEF_OAF_SSOID", builderNewBuilder.putSsodiToAccountName(ssoid, accountName).build());
    }
}
