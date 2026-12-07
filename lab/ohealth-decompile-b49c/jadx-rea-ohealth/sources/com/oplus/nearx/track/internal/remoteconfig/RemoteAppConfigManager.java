package com.oplus.nearx.track.internal.remoteconfig;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.oplus.aiunit.vision.mm8;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.of8;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.vvg;
import com.oplus.aiunit.vision.wl1;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.AppConfigFlexibleEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventBlackEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.nearx.track.internal.remoteconfig.control.AppConfigControl;
import com.oplus.nearx.track.internal.remoteconfig.control.GlobalDomainControl;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0007J\u001b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001d0\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010 J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0'0&H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0014J\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\u0014J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0014J\u001f\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\n2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010AR\u0016\u0010D\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010CR\u0018\u0010F\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010ER\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010C\u001a\u0004\bG\u0010\u0007¨\u0006H"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/RemoteAppConfigManager;", "Lcom/oplus/aiunit/vision/nv9;", "", "appId", "<init>", "(J)V", "C", "()J", "", "isTest", "", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "f", "", "q", "()I", "c", CmcdData.STREAMING_FORMAT_SS, TtmlNode.TAG_P, "()Z", "b", CmcdData.STREAM_TYPE_LIVE, "g", "", "", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventBlackEntity;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/Map;", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/EventRuleEntity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "j", "()Ljava/lang/String;", "d", "productId", "version", "u", "(Ljava/lang/String;I)V", "", "Lkotlin/Pair;", "k", "()Ljava/util/List;", "t", "()Lkotlin/Pair;", CmcdData.OBJECT_TYPE_MANIFEST, "n", "r", "eventGroup", "eventId", "Lcom/oplus/aiunit/vision/wl1;", "o", "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/wl1;", "Lcom/oplus/aiunit/vision/vvg;", "callback", "e", "(Lcom/oplus/aiunit/vision/vvg;)V", "release", "()V", "Lcom/oplus/aiunit/vision/of8;", "Lcom/oplus/aiunit/vision/of8;", "appGlobalConfig", "Lcom/oplus/nearx/track/internal/remoteconfig/control/GlobalDomainControl;", "Lcom/oplus/nearx/track/internal/remoteconfig/control/GlobalDomainControl;", "globalDomainControl", "Lcom/oplus/nearx/track/internal/remoteconfig/control/AppConfigControl;", "Lcom/oplus/nearx/track/internal/remoteconfig/control/AppConfigControl;", "appConfigControl", "J", "hashUploadTime", "Lcom/oplus/aiunit/vision/vvg;", "remoteEventRuleCallback", "B", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class RemoteAppConfigManager implements nv9 {

    /* renamed from: b, reason: from kotlin metadata */
    public GlobalDomainControl globalDomainControl;

    /* renamed from: c, reason: from kotlin metadata */
    public AppConfigControl appConfigControl;

    /* renamed from: e, reason: from kotlin metadata */
    public vvg remoteEventRuleCallback;

    /* renamed from: f, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: a, reason: from kotlin metadata */
    public final of8 appGlobalConfig = new of8();

    /* renamed from: d, reason: from kotlin metadata */
    public long hashUploadTime = C();

    public RemoteAppConfigManager(long j) {
        this.appId = j;
    }

    /* renamed from: B, reason: from getter */
    public final long getAppId() {
        return this.appId;
    }

    public final long C() {
        long hashTimeFrom = this.appGlobalConfig.getAppConfig().getHashTimeFrom();
        long hashTimeUntil = this.appGlobalConfig.getAppConfig().getHashTimeUntil();
        return hashTimeFrom <= hashTimeUntil ? Random.INSTANCE.nextLong(hashTimeFrom, hashTimeUntil + 1) : Random.INSTANCE.nextLong(hashTimeUntil, hashTimeFrom);
    }

    @Override // com.oplus.aiunit.vision.nv9
    @NotNull
    public Map<String, EventRuleEntity> a() {
        return this.appGlobalConfig.f();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public boolean b() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getBalanceSwitch: " + this.appGlobalConfig.getAppConfig().getBalanceSwitch(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getBalanceSwitch();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public long c() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getHashUploadIntervalTime: " + this.hashUploadTime, null, null, 12, null);
        return this.hashUploadTime;
    }

    @Override // com.oplus.aiunit.vision.nv9
    @NotNull
    public String d() {
        return this.appGlobalConfig.getTechGlobalDomain();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public void e(@NotNull vvg callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.remoteEventRuleCallback = callback;
    }

    @Override // com.oplus.aiunit.vision.nv9
    public long f() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getUploadIntervalTime: " + this.appGlobalConfig.getAppConfig().getUploadIntervalTime(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getUploadIntervalTime();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public long g() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getBalanceHeaderSwitch: " + this.appGlobalConfig.getAppConfig().getBalanceHeadSwitch(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getBalanceHeadSwitch();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public void h(final boolean isTest) {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] init appConfig starting... isTestDevice=[" + isTest + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        GlobalDomainControl globalDomainControl = new GlobalDomainControl(this.appId, isTest);
        globalDomainControl.m(new Function1<List<? extends AreaHostEntity>, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.RemoteAppConfigManager$init$$inlined$also$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends AreaHostEntity> list) {
                invoke2((List<AreaHostEntity>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<AreaHostEntity> areaHost) {
                Intrinsics.checkParameterIsNotNull(areaHost, "areaHost");
                Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] query appConfig success... globalDomain result: " + areaHost, null, null, 12, null);
                this.this$0.appGlobalConfig.l(areaHost);
            }
        });
        this.globalDomainControl = globalDomainControl;
        AppConfigControl appConfigControl = new AppConfigControl(this.appId, isTest);
        appConfigControl.o(new Function1<AppConfigEntity, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.RemoteAppConfigManager$init$$inlined$also$lambda$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppConfigEntity appConfigEntity) {
                invoke2(appConfigEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull AppConfigEntity appConfig) {
                Intrinsics.checkParameterIsNotNull(appConfig, "appConfig");
                Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] query appConfig success... appConfig result: " + appConfig, null, null, 12, null);
                this.this$0.appGlobalConfig.h(appConfig);
                RemoteAppConfigManager remoteAppConfigManager = this.this$0;
                remoteAppConfigManager.hashUploadTime = remoteAppConfigManager.C();
                Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] query appConfig success update hashUploadTime:" + this.this$0.hashUploadTime, null, null, 12, null);
                if (!isTest) {
                    Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] environment is release, check current device is in the testDeviceList...", null, null, 12, null);
                    a.b(a.b, this.this$0.getAppId(), appConfig.getTestDeviceList(), null, null, null, 28, null);
                }
                mm8 mm8VarB = mm8.b();
                Intrinsics.checkExpressionValueIsNotNull(mm8VarB, "HLogManager.getInstance()");
                if (mm8VarB.d() && appConfig.getEnableHLog()) {
                    mm8.b().c(pf8.m.c());
                    mm8.b().f(appConfig.getEnableHLog());
                }
                Logger.b(upn.b(), "HLog", "appId=[" + this.this$0.getAppId() + "], HLog function is " + appConfig.getEnableHLog(), null, null, 12, null);
            }
        });
        appConfigControl.p(new Function1<AppConfigFlexibleEntity, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.RemoteAppConfigManager$init$$inlined$also$lambda$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AppConfigFlexibleEntity appConfigFlexibleEntity) {
                invoke2(appConfigFlexibleEntity);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull AppConfigFlexibleEntity appConfigFlexibleEntity) {
                AppConfigControl appConfigControl2;
                Intrinsics.checkParameterIsNotNull(appConfigFlexibleEntity, "appConfigFlexibleEntity");
                Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] query appConfigFlexibleEntity success... appConfigFlexibleEntity result: " + appConfigFlexibleEntity, null, null, 12, null);
                this.this$0.appGlobalConfig.i(appConfigFlexibleEntity);
                if (appConfigFlexibleEntity.getEnableUploadTrack() || (appConfigControl2 = this.this$0.appConfigControl) == null) {
                    return;
                }
                appConfigControl2.b();
            }
        });
        appConfigControl.r(new Function1<List<? extends EventRuleEntity>, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.RemoteAppConfigManager$init$$inlined$also$lambda$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends EventRuleEntity> list) {
                invoke2((List<EventRuleEntity>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<EventRuleEntity> result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                this.this$0.appGlobalConfig.k(result);
                AppConfigControl appConfigControl2 = this.this$0.appConfigControl;
                Pair<String, Integer> pairG = appConfigControl2 != null ? appConfigControl2.g() : null;
                TrackApi.Companion companion = TrackApi.INSTANCE;
                if (companion.h(this.this$0.getAppId()).getIsFirstRequestEventRule() && (pairG == null || pairG.getSecond().intValue() != 0)) {
                    companion.h(this.this$0.getAppId()).E(false);
                    SharePreferenceHelper.i(this.this$0.getAppId()).a("is_first_request_event_rule", false);
                }
                vvg vvgVar = this.this$0.remoteEventRuleCallback;
                if (vvgVar != null) {
                    vvgVar.b(this.this$0.getAppId());
                }
                Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] query appConfig success... eventRule result: " + result, null, null, 12, null);
            }
        }, new Function1<Throwable, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.RemoteAppConfigManager$init$$inlined$also$lambda$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable error) {
                Intrinsics.checkParameterIsNotNull(error, "error");
                vvg vvgVar = this.this$0.remoteEventRuleCallback;
                if (vvgVar != null) {
                    vvgVar.a(this.this$0.getAppId());
                }
                Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] eventRule subscribe error: " + error.getMessage(), null, null, 12, null);
            }
        });
        appConfigControl.q(new Function1<List<? extends EventBlackEntity>, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.RemoteAppConfigManager$init$$inlined$also$lambda$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends EventBlackEntity> list) {
                invoke2((List<EventBlackEntity>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<EventBlackEntity> result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                this.this$0.appGlobalConfig.j(result);
                Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.this$0.getAppId() + "] isTestDevice=[" + isTest + "] query appConfig success... blackEventRule result: " + result, null, null, 12, null);
            }
        });
        this.appConfigControl = appConfigControl;
        Pair<String, Integer> pairG = appConfigControl.g();
        if (pairG != null && pairG.getSecond().intValue() == 0) {
            SharePreferenceHelper.i(this.appId).a("is_first_request_event_rule", true);
        }
        TrackApi.INSTANCE.h(this.appId).E(SharePreferenceHelper.i(this.appId).getBoolean("is_first_request_event_rule", true));
    }

    @Override // com.oplus.aiunit.vision.nv9
    @NotNull
    public Map<String, EventBlackEntity> i() {
        return this.appGlobalConfig.e();
    }

    @Override // com.oplus.aiunit.vision.nv9
    @NotNull
    public String j() {
        return this.appGlobalConfig.getBizGlobalDomain();
    }

    @Override // com.oplus.aiunit.vision.nv9
    @NotNull
    public List<Pair<String, Integer>> k() {
        Pair<String, Integer> pairG;
        Pair<String, Integer> pairG2;
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] ===getProductVersion===", null, null, 12, null);
        ArrayList arrayList = new ArrayList();
        Pair<String, Integer> pairF = RemoteGlobalConfigManager.g.f();
        if (pairF != null) {
            arrayList.add(pairF);
        }
        GlobalDomainControl globalDomainControl = this.globalDomainControl;
        if (globalDomainControl != null && (pairG2 = globalDomainControl.g()) != null) {
            arrayList.add(pairG2);
        }
        AppConfigControl appConfigControl = this.appConfigControl;
        if (appConfigControl != null && (pairG = appConfigControl.g()) != null) {
            arrayList.add(pairG);
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.nv9
    public long l() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getBalanceFlushIntervalTime: " + this.appGlobalConfig.getAppConfig().getBalanceFlushIntervalTime(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getBalanceFlushIntervalTime();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public boolean m() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getDisableNetConnectedFlush: " + this.appGlobalConfig.getAppConfig().getDisableNetConnectedFlush(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getDisableNetConnectedFlush();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public boolean n() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] isEnableHLog: " + this.appGlobalConfig.getAppConfig().getEnableHLog(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getEnableHLog();
    }

    @Override // com.oplus.aiunit.vision.nv9
    @NotNull
    public wl1 o(@NotNull String eventGroup, @NotNull String eventId) {
        Intrinsics.checkParameterIsNotNull(eventGroup, "eventGroup");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        EventRuleEntity eventRuleEntity = TrackApi.INSTANCE.h(this.appId).getRemoteConfigManager().a().get(eventGroup + '_' + eventId);
        if (eventRuleEntity != null) {
            return new wl1((eventRuleEntity.getBitMapConfig() & 1) != 0, (1 & (eventRuleEntity.getBitMapConfig() >> 1)) != 0);
        }
        return new wl1();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public boolean p() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getEnableFlush: " + this.appGlobalConfig.getAppConfig().getEnableFlush(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getEnableFlush();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public int q() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getUploadIntervalCount: " + this.appGlobalConfig.getAppConfig().getUploadIntervalCount(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getUploadIntervalCount();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public boolean r() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] enableUploadTrack: " + this.appGlobalConfig.getAppConfigFlexibleEntity().getEnableUploadTrack(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfigFlexibleEntity().getEnableUploadTrack();
    }

    @Override // com.oplus.aiunit.vision.nv9
    public void release() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] ===release===", null, null, 12, null);
        RemoteGlobalConfigManager.g.m();
        AppConfigControl appConfigControl = this.appConfigControl;
        if (appConfigControl != null) {
            appConfigControl.k();
        }
    }

    @Override // com.oplus.aiunit.vision.nv9
    public int s() {
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] getHashUploadIntervalCount: " + this.appGlobalConfig.getAppConfig().getHashUploadIntervalCount(), null, null, 12, null);
        return this.appGlobalConfig.getAppConfig().getHashUploadIntervalCount();
    }

    @Override // com.oplus.aiunit.vision.nv9
    @Nullable
    public Pair<String, Integer> t() {
        AppConfigControl appConfigControl = this.appConfigControl;
        if (appConfigControl != null) {
            return appConfigControl.g();
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.nv9
    public void u(@NotNull String productId, int version) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Logger.b(upn.b(), "RemoteConfigManager", "appId=[" + this.appId + "] ===notifyUpdate===", null, null, 12, null);
        RemoteGlobalConfigManager.g.k(productId, version);
        GlobalDomainControl globalDomainControl = this.globalDomainControl;
        if (globalDomainControl != null) {
            globalDomainControl.j(productId, version);
        }
        AppConfigControl appConfigControl = this.appConfigControl;
        if (appConfigControl != null) {
            appConfigControl.j(productId, version);
        }
    }
}
