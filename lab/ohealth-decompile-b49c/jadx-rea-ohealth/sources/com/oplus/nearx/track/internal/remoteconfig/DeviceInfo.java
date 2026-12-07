package com.oplus.nearx.track.internal.remoteconfig;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0083\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/DeviceInfo;", "", "", DBTableConstants.UserBoundDeviceTable.IMEI, "duid", "ouid", "customClientId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/nearx/track/internal/remoteconfig/DeviceInfo;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImei", "getDuid", "getOuid", "getCustomClientId", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
final /* data */ class DeviceInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String customClientId;

    @NotNull
    private final String duid;

    @NotNull
    private final String imei;

    @NotNull
    private final String ouid;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/DeviceInfo$a;", "", "<init>", "()V", "", "jsonStr", "", "Lcom/oplus/nearx/track/internal/remoteconfig/DeviceInfo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/util/List;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.remoteconfig.DeviceInfo$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final List<DeviceInfo> a(@NotNull String jsonStr) {
            Object objM4889constructorimpl;
            Intrinsics.checkParameterIsNotNull(jsonStr, "jsonStr");
            ArrayList arrayList = new ArrayList();
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONArray jSONArray = new JSONArray(jsonStr);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String strOptString = jSONObject.optString(DBTableConstants.UserBoundDeviceTable.IMEI);
                    Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(DeviceInfo::imei.name)");
                    String strOptString2 = jSONObject.optString("duid");
                    Intrinsics.checkExpressionValueIsNotNull(strOptString2, "jsonObject.optString(DeviceInfo::duid.name)");
                    String strOptString3 = jSONObject.optString("ouid");
                    Intrinsics.checkExpressionValueIsNotNull(strOptString3, "jsonObject.optString(DeviceInfo::ouid.name)");
                    String strOptString4 = jSONObject.optString("customClientId");
                    Intrinsics.checkExpressionValueIsNotNull(strOptString4, "jsonObject.optString(Dev…nfo::customClientId.name)");
                    arrayList.add(new DeviceInfo(strOptString, strOptString2, strOptString3, strOptString4));
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                Logger.d(upn.b(), "TrackExt", thM4892exceptionOrNullimpl.toString(), null, null, 12, null);
            }
            return arrayList;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DeviceInfo(@NotNull String imei, @NotNull String duid, @NotNull String ouid, @NotNull String customClientId) {
        Intrinsics.checkParameterIsNotNull(imei, "imei");
        Intrinsics.checkParameterIsNotNull(duid, "duid");
        Intrinsics.checkParameterIsNotNull(ouid, "ouid");
        Intrinsics.checkParameterIsNotNull(customClientId, "customClientId");
        this.imei = imei;
        this.duid = duid;
        this.ouid = ouid;
        this.customClientId = customClientId;
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceInfo.imei;
        }
        if ((i & 2) != 0) {
            str2 = deviceInfo.duid;
        }
        if ((i & 4) != 0) {
            str3 = deviceInfo.ouid;
        }
        if ((i & 8) != 0) {
            str4 = deviceInfo.customClientId;
        }
        return deviceInfo.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getImei() {
        return this.imei;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDuid() {
        return this.duid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getOuid() {
        return this.ouid;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCustomClientId() {
        return this.customClientId;
    }

    @NotNull
    public final DeviceInfo copy(@NotNull String imei, @NotNull String duid, @NotNull String ouid, @NotNull String customClientId) {
        Intrinsics.checkParameterIsNotNull(imei, "imei");
        Intrinsics.checkParameterIsNotNull(duid, "duid");
        Intrinsics.checkParameterIsNotNull(ouid, "ouid");
        Intrinsics.checkParameterIsNotNull(customClientId, "customClientId");
        return new DeviceInfo(imei, duid, ouid, customClientId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) other;
        return Intrinsics.areEqual(this.imei, deviceInfo.imei) && Intrinsics.areEqual(this.duid, deviceInfo.duid) && Intrinsics.areEqual(this.ouid, deviceInfo.ouid) && Intrinsics.areEqual(this.customClientId, deviceInfo.customClientId);
    }

    @NotNull
    public final String getCustomClientId() {
        return this.customClientId;
    }

    @NotNull
    public final String getDuid() {
        return this.duid;
    }

    @NotNull
    public final String getImei() {
        return this.imei;
    }

    @NotNull
    public final String getOuid() {
        return this.ouid;
    }

    public int hashCode() {
        String str = this.imei;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.duid;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.ouid;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.customClientId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DeviceInfo(imei=" + this.imei + ", duid=" + this.duid + ", ouid=" + this.ouid + ", customClientId=" + this.customClientId + ")";
    }
}
