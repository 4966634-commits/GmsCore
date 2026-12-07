package com.oplus.nearx.track.internal.storage.db.common.entity;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.c75;
import com.oplus.aiunit.vision.d75;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001'B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010#¨\u0006("}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "", "", "_id", "appId", "", AppConfig.CHANNEL, "customHead", "<init>", "(JJLjava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(JJLjava/lang/String;Ljava/lang/String;)Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "J", "get_id", "set_id", "(J)V", "getAppId", "setAppId", "Ljava/lang/String;", "getChannel", "setChannel", "(Ljava/lang/String;)V", "getCustomHead", "setCustomHead", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
@c75(tableName = "app_config")
/* loaded from: classes12.dex */
public final /* data */ class AppConfig {

    @NotNull
    public static final String APP_ID = "app_id";

    @NotNull
    public static final String CHANNEL = "channel";

    @NotNull
    public static final String CUSTOM_HEAD = "custom_head";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String ID = "_id";
    private long _id;

    @d75
    private long appId;

    @d75
    @NotNull
    private String channel;

    @d75
    @NotNull
    private String customHead;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig$a;", "", "<init>", "()V", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", DBTableConstants.BreathRateTable.CONFIG, "Lorg/json/JSONObject;", "b", "(Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;)Lorg/json/JSONObject;", "", "jsonString", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "APP_ID", "Ljava/lang/String;", "CHANNEL", "CUSTOM_HEAD", "ID", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @Nullable
        public final AppConfig a(@NotNull String jsonString) {
            Object objM4889constructorimpl;
            Intrinsics.checkParameterIsNotNull(jsonString, "jsonString");
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObject = new JSONObject(jsonString);
                long jOptLong = jSONObject.optLong("_id");
                long jOptLong2 = jSONObject.optLong("appId");
                String strOptString = jSONObject.optString(AppConfig.CHANNEL);
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObj.optString(AppConfig::channel.name)");
                String strOptString2 = jSONObject.optString("customHead");
                Intrinsics.checkExpressionValueIsNotNull(strOptString2, "jsonObj.optString(AppConfig::customHead.name)");
                objM4889constructorimpl = Result.m4889constructorimpl(new AppConfig(jOptLong, jOptLong2, strOptString, strOptString2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            return (AppConfig) objM4889constructorimpl;
        }

        @NotNull
        public final JSONObject b(@NotNull AppConfig config) throws JSONException {
            Intrinsics.checkParameterIsNotNull(config, "config");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_id", config.get_id());
            jSONObject.put("appId", config.getAppId());
            jSONObject.put(AppConfig.CHANNEL, config.getChannel());
            jSONObject.put("customHead", config.getCustomHead());
            return jSONObject;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AppConfig() {
        this(0L, 0L, null, null, 15, null);
    }

    public static /* synthetic */ AppConfig copy$default(AppConfig appConfig, long j, long j2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = appConfig._id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = appConfig.appId;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = appConfig.channel;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = appConfig.customHead;
        }
        return appConfig.copy(j3, j4, str3, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAppId() {
        return this.appId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCustomHead() {
        return this.customHead;
    }

    @NotNull
    public final AppConfig copy(long _id, long appId, @NotNull String channel, @NotNull String customHead) {
        Intrinsics.checkParameterIsNotNull(channel, "channel");
        Intrinsics.checkParameterIsNotNull(customHead, "customHead");
        return new AppConfig(_id, appId, channel, customHead);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppConfig)) {
            return false;
        }
        AppConfig appConfig = (AppConfig) other;
        return this._id == appConfig._id && this.appId == appConfig.appId && Intrinsics.areEqual(this.channel, appConfig.channel) && Intrinsics.areEqual(this.customHead, appConfig.customHead);
    }

    public final long getAppId() {
        return this.appId;
    }

    @NotNull
    public final String getChannel() {
        return this.channel;
    }

    @NotNull
    public final String getCustomHead() {
        return this.customHead;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this._id) * 31) + Long.hashCode(this.appId)) * 31;
        String str = this.channel;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.customHead;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAppId(long j) {
        this.appId = j;
    }

    public final void setChannel(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.channel = str;
    }

    public final void setCustomHead(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.customHead = str;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return "AppConfig(_id=" + this._id + ", appId=" + this.appId + ", channel=" + this.channel + ", customHead=" + this.customHead + ")";
    }

    public AppConfig(long j, long j2, @NotNull String channel, @NotNull String customHead) {
        Intrinsics.checkParameterIsNotNull(channel, "channel");
        Intrinsics.checkParameterIsNotNull(customHead, "customHead");
        this._id = j;
        this.appId = j2;
        this.channel = channel;
        this.customHead = customHead;
    }

    public /* synthetic */ AppConfig(long j, long j2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? -1L : j2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2);
    }
}
