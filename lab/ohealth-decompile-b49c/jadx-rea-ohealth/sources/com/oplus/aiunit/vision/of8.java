package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigFlexibleEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventBlackEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010'\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R6\u0010.\u001a\b\u0012\u0004\u0012\u00020(0\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\tR<\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00050/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R<\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u00102\u001a\u0004\b)\u00103¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/of8;", "", "<init>", "()V", "", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", "eventRuleList", "", "k", "(Ljava/util/List;)V", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventBlackEntity;", "blackEventList", "j", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;", "appConfig", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;)Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;", "value", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;", "b", "()Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigEntity;)V", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigFlexibleEntity;", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigFlexibleEntity;", "c", "()Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigFlexibleEntity;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/AppConfigFlexibleEntity;)V", "appConfigFlexibleEntity", "", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "setBizGlobalDomain", "(Ljava/lang/String;)V", "bizGlobalDomain", "g", "setTechGlobalDomain", "techGlobalDomain", "Lcom/heytap/nearx/cloudconfig/AreaHostEntity;", "e", "Ljava/util/List;", "getGlobalDomainList", "()Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "globalDomainList", "", "<set-?>", "f", "Ljava/util/Map;", "()Ljava/util/Map;", "eventRuleMap", "blackEventRuleMap", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class of8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public AppConfigEntity appConfig = new AppConfigEntity(0, 0, false, 0, false, 0, null, 0, 0, 0, 0, false, false, 8191, null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public AppConfigFlexibleEntity appConfigFlexibleEntity = new AppConfigFlexibleEntity(false, 1, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String bizGlobalDomain = "";

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String techGlobalDomain = "";

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<AreaHostEntity> globalDomainList = CollectionsKt.emptyList();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Map<String, EventRuleEntity> eventRuleMap = MapsKt.emptyMap();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Map<String, EventBlackEntity> blackEventRuleMap = MapsKt.emptyMap();

    public final AppConfigEntity a(AppConfigEntity appConfig) {
        int uploadIntervalCount = appConfig.getUploadIntervalCount();
        jz3 jz3Var = jz3.A;
        if (uploadIntervalCount > jz3Var.u()) {
            appConfig.setUploadIntervalCount(jz3Var.u());
        }
        if (appConfig.getUploadIntervalCount() < jz3Var.v()) {
            appConfig.setUploadIntervalCount(jz3Var.v());
        }
        if (appConfig.getUploadIntervalTime() > jz3Var.x()) {
            appConfig.setUploadIntervalTime(jz3Var.x());
        }
        if (appConfig.getUploadIntervalTime() < jz3Var.y()) {
            appConfig.setUploadIntervalTime(jz3Var.y());
        }
        if (appConfig.getHashTimeFrom() > jz3Var.q()) {
            appConfig.setHashTimeFrom(jz3Var.q());
        }
        if (appConfig.getHashTimeFrom() < jz3Var.r()) {
            appConfig.setHashTimeFrom(jz3Var.r());
        }
        if (appConfig.getHashTimeUntil() > jz3Var.q()) {
            appConfig.setHashTimeUntil(jz3Var.q());
        }
        if (appConfig.getHashTimeUntil() < jz3Var.r()) {
            appConfig.setHashTimeUntil(jz3Var.r());
        }
        if (appConfig.getHashUploadIntervalCount() > jz3Var.n()) {
            appConfig.setHashUploadIntervalCount(jz3Var.n());
        }
        if (appConfig.getHashUploadIntervalCount() < jz3Var.o()) {
            appConfig.setHashUploadIntervalCount(jz3Var.o());
        }
        if (appConfig.getBalanceIntervalTime() > jz3Var.f()) {
            appConfig.setBalanceIntervalTime(jz3Var.f());
        }
        if (appConfig.getBalanceIntervalTime() < jz3Var.g()) {
            appConfig.setBalanceIntervalTime(jz3Var.g());
        }
        if (appConfig.getBalanceFlushIntervalTime() > jz3Var.b()) {
            appConfig.setBalanceFlushIntervalTime(jz3Var.b());
        }
        if (appConfig.getBalanceFlushIntervalTime() < jz3Var.c()) {
            appConfig.setBalanceFlushIntervalTime(jz3Var.c());
        }
        return appConfig;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AppConfigEntity getAppConfig() {
        return this.appConfig;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AppConfigFlexibleEntity getAppConfigFlexibleEntity() {
        return this.appConfigFlexibleEntity;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getBizGlobalDomain() {
        return this.bizGlobalDomain;
    }

    @NotNull
    public final Map<String, EventBlackEntity> e() {
        return this.blackEventRuleMap;
    }

    @NotNull
    public final Map<String, EventRuleEntity> f() {
        return this.eventRuleMap;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTechGlobalDomain() {
        return this.techGlobalDomain;
    }

    public final void h(@NotNull AppConfigEntity value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        a(value);
        this.appConfig = value;
    }

    public final void i(@NotNull AppConfigFlexibleEntity appConfigFlexibleEntity) {
        Intrinsics.checkParameterIsNotNull(appConfigFlexibleEntity, "<set-?>");
        this.appConfigFlexibleEntity = appConfigFlexibleEntity;
    }

    public final void j(@NotNull List<EventBlackEntity> blackEventList) {
        Intrinsics.checkParameterIsNotNull(blackEventList, "blackEventList");
        if (blackEventList.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (EventBlackEntity eventBlackEntity : blackEventList) {
            concurrentHashMap.put(eventBlackEntity.getEventType() + '_' + eventBlackEntity.getEventId(), eventBlackEntity);
        }
        this.blackEventRuleMap = concurrentHashMap;
    }

    public final void k(@NotNull List<EventRuleEntity> eventRuleList) {
        Intrinsics.checkParameterIsNotNull(eventRuleList, "eventRuleList");
        if (eventRuleList.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (EventRuleEntity eventRuleEntity : eventRuleList) {
            concurrentHashMap.put(eventRuleEntity.getEventType() + '_' + eventRuleEntity.getEventId(), eventRuleEntity);
        }
        this.eventRuleMap = concurrentHashMap;
    }

    public final void l(@NotNull List<AreaHostEntity> value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        for (AreaHostEntity areaHostEntity : value) {
            String tag = areaHostEntity.getTag();
            int iHashCode = tag.hashCode();
            if (iHashCode != 65779) {
                if (iHashCode == 2570902 && tag.equals("TECH")) {
                    this.techGlobalDomain = areaHostEntity.getHost();
                } else {
                    Logger.d(upn.b(), "AppGlobalCloudConfig", "globalDomain tag not in [BIZ,TECH]", null, null, 12, null);
                }
            } else if (tag.equals("BIZ")) {
                this.bizGlobalDomain = areaHostEntity.getHost();
            } else {
                Logger.d(upn.b(), "AppGlobalCloudConfig", "globalDomain tag not in [BIZ,TECH]", null, null, 12, null);
            }
        }
        this.globalDomainList = value;
    }
}
