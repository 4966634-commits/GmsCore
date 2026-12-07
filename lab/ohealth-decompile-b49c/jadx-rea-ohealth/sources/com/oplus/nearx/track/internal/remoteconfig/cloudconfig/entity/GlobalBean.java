package com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity;

import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.jpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b*\b\u0001\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\"\u0010\u001d\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\"\u0010 \u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\"\u0010#\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000e\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\u0012R\"\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\b\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\u000bR\"\u0010)\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u000e\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u0012R\"\u0010,\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0015\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010\u0019R\"\u0010/\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\b\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u0010\u000bR\"\u00102\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u000e\u001a\u0004\b3\u0010\u0010\"\u0004\b4\u0010\u0012R\"\u00105\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\b\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\u000bR\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\b\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u0010\u000b¨\u0006="}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/SDKConfig;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "uploadHost", "Ljava/lang/String;", "getUploadHost", "setUploadHost", "(Ljava/lang/String;)V", "", "uploadIntervalTime", "J", "getUploadIntervalTime", "()J", "setUploadIntervalTime", "(J)V", "", "uploadIntervalCount", "I", "getUploadIntervalCount", "()I", "setUploadIntervalCount", "(I)V", "accumulateIntervalTime", "getAccumulateIntervalTime", "setAccumulateIntervalTime", "accumulateIntervalCount", "getAccumulateIntervalCount", "setAccumulateIntervalCount", "clearNotCoreTimeout", "getClearNotCoreTimeout", "setClearNotCoreTimeout", "accountIntervalTime", "getAccountIntervalTime", "setAccountIntervalTime", "troubleMsg", "getTroubleMsg", "setTroubleMsg", "cwrTimeout", "getCwrTimeout", "setCwrTimeout", "expirationDate", "getExpirationDate", "setExpirationDate", "secretKey", "getSecretKey", "setSecretKey", "secretKeyID", "getSecretKeyID", "setSecretKeyID", "ntpHost", "getNtpHost", "setNtpHost", "uploadHostForTech", "getUploadHostForTech", "setUploadHostForTech", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig, reason: from toString */
/* loaded from: classes12.dex */
public final class GlobalBean {
    public static final long ACCOUNT_INTERVAL_TIME = 7200000;
    public static final int ACCUMULATE_INTERVAL_COUNT = 10;
    public static final long ACCUMULATE_INTERVAL_TIME = 300000;
    public static final long CWR_TIME = 10000;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int EXPIRATION_DATE = 30;
    public static final int NOT_CORE_DATA_DEFAULT_OVERDUE_TIME = 7;
    public static final int UPLOAD_INTERVAL_COUNT = 100;
    public static final long UPLOAD_INTERVAL_TIME = 300000;

    @NotNull
    private String uploadHost = "";
    private long uploadIntervalTime = 300000;
    private int uploadIntervalCount = 100;
    private long accumulateIntervalTime = 300000;
    private int accumulateIntervalCount = 10;
    private int clearNotCoreTimeout = 7;
    private long accountIntervalTime = ACCOUNT_INTERVAL_TIME;

    @NotNull
    private String troubleMsg = "";
    private long cwrTimeout = 10000;
    private int expirationDate = 30;

    @NotNull
    private String secretKey = "";
    private long secretKeyID = -1;

    @NotNull
    private String ntpHost = "";

    @NotNull
    private String uploadHostForTech = "";

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/SDKConfig$a;", "", "<init>", "()V", "", "", "configMap", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/SDKConfig;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;)Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/SDKConfig;", "", "ACCOUNT_INTERVAL_TIME", "J", "", "ACCUMULATE_INTERVAL_COUNT", "I", "ACCUMULATE_INTERVAL_TIME", "CWR_TIME", "EXPIRATION_DATE", "NOT_CORE_DATA_DEFAULT_OVERDUE_TIME", "UPLOAD_INTERVAL_COUNT", "UPLOAD_INTERVAL_TIME", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final GlobalBean a(@NotNull Map<String, String> configMap) {
            Intrinsics.checkParameterIsNotNull(configMap, "configMap");
            GlobalBean globalBean = new GlobalBean();
            String str = configMap.get("uploadHost");
            if (str == null) {
                str = "";
            }
            globalBean.setUploadHost(str);
            globalBean.setUploadIntervalTime(jpl.i(configMap.get("uploadIntervalTime"), 300000L));
            globalBean.setUploadIntervalCount(jpl.h(configMap.get("uploadIntervalCount"), 100));
            globalBean.setAccumulateIntervalTime(jpl.i(configMap.get("accumulateIntervalTime"), 300000L));
            globalBean.setAccumulateIntervalCount(jpl.h(configMap.get("accumulateIntervalCount"), 10));
            globalBean.setClearNotCoreTimeout(jpl.h(configMap.get("clearNotCoreTimeout"), 7));
            globalBean.setAccountIntervalTime(jpl.i(configMap.get("accountIntervalTime"), GlobalBean.ACCOUNT_INTERVAL_TIME));
            String str2 = configMap.get("troubleMsg");
            if (str2 == null) {
                str2 = "";
            }
            globalBean.setTroubleMsg(str2);
            globalBean.setCwrTimeout(jpl.i(configMap.get("cwrTimeout"), 10000L));
            globalBean.setExpirationDate(jpl.h(configMap.get("expirationDate"), 30));
            String str3 = configMap.get("secretKey");
            if (str3 == null) {
                str3 = "";
            }
            globalBean.setSecretKey(str3);
            globalBean.setSecretKeyID(jpl.i(configMap.get("secretKeyID"), -1L));
            String str4 = configMap.get("ntpHost");
            if (str4 == null) {
                str4 = "";
            }
            globalBean.setNtpHost(str4);
            String str5 = configMap.get("uploadHostForTech");
            globalBean.setUploadHostForTech(str5 != null ? str5 : "");
            return globalBean;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final long getAccountIntervalTime() {
        return this.accountIntervalTime;
    }

    public final int getAccumulateIntervalCount() {
        return this.accumulateIntervalCount;
    }

    public final long getAccumulateIntervalTime() {
        return this.accumulateIntervalTime;
    }

    public final int getClearNotCoreTimeout() {
        return this.clearNotCoreTimeout;
    }

    public final long getCwrTimeout() {
        return this.cwrTimeout;
    }

    public final int getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    public final String getNtpHost() {
        return this.ntpHost;
    }

    @NotNull
    public final String getSecretKey() {
        return this.secretKey;
    }

    public final long getSecretKeyID() {
        return this.secretKeyID;
    }

    @NotNull
    public final String getTroubleMsg() {
        return this.troubleMsg;
    }

    @NotNull
    public final String getUploadHost() {
        return this.uploadHost;
    }

    @NotNull
    public final String getUploadHostForTech() {
        return this.uploadHostForTech;
    }

    public final int getUploadIntervalCount() {
        return this.uploadIntervalCount;
    }

    public final long getUploadIntervalTime() {
        return this.uploadIntervalTime;
    }

    public final void setAccountIntervalTime(long j) {
        this.accountIntervalTime = j;
    }

    public final void setAccumulateIntervalCount(int i) {
        this.accumulateIntervalCount = i;
    }

    public final void setAccumulateIntervalTime(long j) {
        this.accumulateIntervalTime = j;
    }

    public final void setClearNotCoreTimeout(int i) {
        this.clearNotCoreTimeout = i;
    }

    public final void setCwrTimeout(long j) {
        this.cwrTimeout = j;
    }

    public final void setExpirationDate(int i) {
        this.expirationDate = i;
    }

    public final void setNtpHost(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.ntpHost = str;
    }

    public final void setSecretKey(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.secretKey = str;
    }

    public final void setSecretKeyID(long j) {
        this.secretKeyID = j;
    }

    public final void setTroubleMsg(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.troubleMsg = str;
    }

    public final void setUploadHost(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.uploadHost = str;
    }

    public final void setUploadHostForTech(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.uploadHostForTech = str;
    }

    public final void setUploadIntervalCount(int i) {
        this.uploadIntervalCount = i;
    }

    public final void setUploadIntervalTime(long j) {
        this.uploadIntervalTime = j;
    }

    @NotNull
    public String toString() {
        return "GlobalBean(uploadHost='" + this.uploadHost + "', uploadIntervalTime=" + this.uploadIntervalTime + ", uploadIntervalCount=" + this.uploadIntervalCount + ", accumulateIntervalTime=" + this.accumulateIntervalTime + ", accumulateIntervalCount=" + this.accumulateIntervalCount + ", clearNotCoreTimeout=" + this.clearNotCoreTimeout + ", accountIntervalTime=" + this.accountIntervalTime + ", troubleMsg='" + this.troubleMsg + "', cwrTimeout=" + this.cwrTimeout + ", expirationDate=" + this.expirationDate + ", secretKey='" + this.secretKey + "', secretKeyID=" + this.secretKeyID + ", ntpHost=" + this.ntpHost + ", uploadHostForTech=" + this.uploadHostForTech + ')';
    }
}
