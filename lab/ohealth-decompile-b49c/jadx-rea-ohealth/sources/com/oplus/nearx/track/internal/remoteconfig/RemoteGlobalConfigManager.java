package com.oplus.nearx.track.internal.remoteconfig;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.bpn;
import com.oplus.aiunit.vision.fvg;
import com.oplus.aiunit.vision.nia;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalConfigEntity;
import com.oplus.nearx.track.internal.remoteconfig.control.GlobalConfigControl;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0004*\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010%\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\"\u0010,\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010 \u001a\u0004\b*\u0010\"\"\u0004\b+\u0010$R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010.R0\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b*\u00101\"\u0004\b2\u0010\u001cR\u0018\u00104\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00103¨\u00065"}, d2 = {"Lcom/oplus/nearx/track/internal/remoteconfig/RemoteGlobalConfigManager;", "", "<init>", "()V", "", "isTest", "", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "c", "", "productId", "", "version", "k", "(Ljava/lang/String;I)V", "Lkotlin/Pair;", "f", "()Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/fvg;", "callback", "n", "(Lcom/oplus/aiunit/vision/fvg;)V", "", "Lcom/oplus/nearx/track/internal/remoteconfig/cloudconfig/entity/GlobalConfigEntity;", "globalConfigList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)V", "j", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "setBizBackupDomain$core_statistics_release", "(Ljava/lang/String;)V", "bizBackupDomain", "b", "g", "setTechBackUpDomain$core_statistics_release", "techBackUpDomain", "e", "setNtpServerAddress$core_statistics_release", "ntpServerAddress", "Lcom/oplus/nearx/track/internal/remoteconfig/control/GlobalConfigControl;", "Lcom/oplus/nearx/track/internal/remoteconfig/control/GlobalConfigControl;", "globalConfigControl", "value", "Ljava/util/List;", "o", "Lcom/oplus/aiunit/vision/fvg;", "remoteConfigCallback", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class RemoteGlobalConfigManager {

    /* renamed from: d, reason: from kotlin metadata */
    public static GlobalConfigControl globalConfigControl;

    /* renamed from: f, reason: from kotlin metadata */
    public static fvg remoteConfigCallback;
    public static final RemoteGlobalConfigManager g = new RemoteGlobalConfigManager();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static String bizBackupDomain = "";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static String techBackUpDomain = "";

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static String ntpServerAddress = "";

    /* renamed from: e, reason: from kotlin metadata */
    public static List<GlobalConfigEntity> globalConfigList = CollectionsKt.emptyList();

    public static /* synthetic */ void i(RemoteGlobalConfigManager remoteGlobalConfigManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pf8.m.d();
        }
        remoteGlobalConfigManager.h(z);
    }

    public final void c() {
        Logger.b(upn.b(), "RemoteGlobalConfigManager", "checkUpdate globalConfig...", null, null, 12, null);
        GlobalConfigControl globalConfigControl2 = globalConfigControl;
        if (globalConfigControl2 != null) {
            globalConfigControl2.b();
        }
    }

    @NotNull
    public final String d() {
        return bizBackupDomain;
    }

    @NotNull
    public final String e() {
        return ntpServerAddress;
    }

    @Nullable
    public final Pair<String, Integer> f() {
        Logger.b(upn.b(), "RemoteGlobalConfigManager", "get globalConfig productInfo...", null, null, 12, null);
        GlobalConfigControl globalConfigControl2 = globalConfigControl;
        if (globalConfigControl2 != null) {
            return globalConfigControl2.g();
        }
        return null;
    }

    @NotNull
    public final String g() {
        return techBackUpDomain;
    }

    public final void h(final boolean isTest) {
        Logger.b(upn.b(), "RemoteGlobalConfigManager", "init globalConfig starting... isTestDevice=[" + isTest + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        GlobalConfigControl globalConfigControl2 = new GlobalConfigControl(-1L, isTest);
        globalConfigControl2.m(new Function1<List<? extends GlobalConfigEntity>, Unit>() { // from class: com.oplus.nearx.track.internal.remoteconfig.RemoteGlobalConfigManager$init$$inlined$also$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends GlobalConfigEntity> list) {
                invoke2((List<GlobalConfigEntity>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<GlobalConfigEntity> result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                RemoteGlobalConfigManager.g.o(result);
                Logger.b(upn.b(), "RemoteGlobalConfigManager", "isTestDevice=[" + isTest + "] query globalConfig success... globalConfig result: " + result, null, null, 12, null);
                fvg fvgVar = RemoteGlobalConfigManager.remoteConfigCallback;
                if (fvgVar != null) {
                    fvgVar.a();
                }
            }
        });
        globalConfigControl = globalConfigControl2;
    }

    public final boolean j(@NotNull String str) {
        return str.length() == 0 || Intrinsics.areEqual(str, "\"\"") || Intrinsics.areEqual(str, AbstractJsonLexerKt.NULL);
    }

    public final void k(@NotNull String productId, int version) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Logger.b(upn.b(), "RemoteGlobalConfigManager", "notifyUpdate globalConfig...", null, null, 12, null);
        GlobalConfigControl globalConfigControl2 = globalConfigControl;
        if (globalConfigControl2 != null) {
            globalConfigControl2.j(productId, version);
        }
    }

    public final void l(List<GlobalConfigEntity> globalConfigList2) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (GlobalConfigEntity globalConfigEntity : globalConfigList2) {
            concurrentHashMap.put(globalConfigEntity.getKey(), globalConfigEntity.getValue());
        }
        GlobalBean globalBeanA = GlobalBean.INSTANCE.a(concurrentHashMap);
        if (!g.j(globalBeanA.getUploadHost())) {
            try {
                String strB = nia.INSTANCE.a(globalBeanA.getUploadHost()).b(bpn.b(null, 1, null).getValue());
                if (strB == null) {
                    strB = "";
                }
                bizBackupDomain = strB;
                Logger.b(upn.b(), "RemoteGlobalConfigManager", "globalConfig parse bizBackupDomain success = [" + bizBackupDomain + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            } catch (JSONException e) {
                Logger.d(upn.b(), "RemoteGlobalConfigManager", "globalConfig parse bizBackupDomain error: " + e, null, null, 12, null);
            }
        }
        if (!g.j(globalBeanA.getUploadHostForTech())) {
            try {
                String strB2 = nia.INSTANCE.a(globalBeanA.getUploadHostForTech()).b(bpn.b(null, 1, null).getValue());
                if (strB2 == null) {
                    strB2 = "";
                }
                techBackUpDomain = strB2;
                Logger.b(upn.b(), "RemoteGlobalConfigManager", "globalConfig parse techBackUpDomain success = [" + techBackUpDomain + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            } catch (JSONException e2) {
                Logger.d(upn.b(), "RemoteGlobalConfigManager", "globalConfig parse techBackUpDomain error: " + e2, null, null, 12, null);
            }
        }
        if (g.j(globalBeanA.getNtpHost())) {
            return;
        }
        try {
            String strB3 = nia.INSTANCE.a(globalBeanA.getNtpHost()).b(bpn.b(null, 1, null).getValue());
            ntpServerAddress = strB3 != null ? strB3 : "";
            Logger.b(upn.b(), "RemoteGlobalConfigManager", "globalConfig parse ntpHost success = [" + ntpServerAddress + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        } catch (JSONException e3) {
            Logger.d(upn.b(), "RemoteGlobalConfigManager", "globalConfig parse ntpHost error: " + e3, null, null, 12, null);
        }
    }

    public final void m() {
        Logger.b(upn.b(), "RemoteGlobalConfigManager", "release globalConfig...", null, null, 12, null);
        GlobalConfigControl globalConfigControl2 = globalConfigControl;
        if (globalConfigControl2 != null) {
            globalConfigControl2.k();
        }
        remoteConfigCallback = null;
    }

    public final void n(@Nullable fvg callback) {
        remoteConfigCallback = callback;
    }

    public final void o(List<GlobalConfigEntity> list) {
        l(list);
    }
}
