package com.oplus.nearx.track.internal.remoteconfig;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.StdId;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/a;", "", "<init>", "()V", "", "appId", "", "jsonData", "Lcom/oplus/aiunit/vision/n7l;", "stdId", "customClientId", DBTableConstants.UserBoundDeviceTable.IMEI, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLjava/lang/String;Lcom/oplus/aiunit/vision/n7l;Ljava/lang/String;Ljava/lang/String;)Z", "Ljava/lang/String;", "TAG", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class a {
    public static final a b = new a();

    /* renamed from: a, reason: from kotlin metadata */
    public static final String TAG = "CheckTestDeviceUtils";

    public static /* synthetic */ boolean b(a aVar, long j, String str, StdId stdId, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            stdId = pf8.m.a().c();
        }
        StdId stdId2 = stdId;
        if ((i & 8) != 0) {
            str2 = TrackApi.INSTANCE.h(j).o();
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            str3 = TrackApi.INSTANCE.h(j).l();
        }
        return aVar.a(j, str, stdId2, str4, str3);
    }

    public final boolean a(long appId, @NotNull String jsonData, @Nullable StdId stdId, @Nullable String customClientId, @Nullable String imei) {
        Intrinsics.checkParameterIsNotNull(jsonData, "jsonData");
        Logger loggerB = upn.b();
        String str = TAG;
        Logger.b(loggerB, str, "appId[" + appId + "] jsonData = " + jsonData, null, null, 12, null);
        boolean z = false;
        if (StringsKt.isBlank(jsonData)) {
            return false;
        }
        Logger.b(upn.b(), str, "appId[" + appId + "] customClientId=[" + customClientId + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        String ouid = "";
        String duid = (stdId == null || stdId.getDuid() == null) ? "" : stdId.getDuid();
        if (stdId != null && stdId.getOuid() != null) {
            ouid = stdId.getOuid();
        }
        List<DeviceInfo> listA = DeviceInfo.INSTANCE.a(jsonData);
        Logger.b(upn.b(), str, "deviceInfoList:" + listA, null, null, 12, null);
        for (DeviceInfo deviceInfo : listA) {
            if (deviceInfo.getImei().length() > 0 && Intrinsics.areEqual(deviceInfo.getImei(), imei)) {
                Logger.b(upn.b(), TAG, "appId[" + appId + "] imei match = true", null, null, 12, null);
            } else if (deviceInfo.getDuid().length() > 0 && Intrinsics.areEqual(deviceInfo.getDuid(), duid)) {
                Logger.b(upn.b(), TAG, "appId[" + appId + "] duid match = true", null, null, 12, null);
            } else if (deviceInfo.getOuid().length() > 0 && Intrinsics.areEqual(deviceInfo.getOuid(), ouid)) {
                Logger.b(upn.b(), TAG, "appId[" + appId + "] ouid match = true", null, null, 12, null);
            } else if (deviceInfo.getCustomClientId().length() > 0 && Intrinsics.areEqual(deviceInfo.getCustomClientId(), customClientId)) {
                Logger.b(upn.b(), TAG, "appId[" + appId + "] customClientId match = true", null, null, 12, null);
            }
            z = true;
        }
        Logger.b(upn.b(), TAG, "appId[" + appId + "] isTestDevice " + z, null, null, 12, null);
        if (z) {
            nv9 remoteConfigManager = TrackApi.INSTANCE.h(appId).getRemoteConfigManager();
            remoteConfigManager.release();
            RemoteGlobalConfigManager.g.h(true);
            remoteConfigManager.h(true);
        }
        return z;
    }
}
