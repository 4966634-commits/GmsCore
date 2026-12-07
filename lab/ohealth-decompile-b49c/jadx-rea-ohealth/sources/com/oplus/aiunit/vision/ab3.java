package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.datasource.DataSourceManager;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ur9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\n0\n0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010!J/\u0010%\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J1\u0010*\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u001cJ\u0013\u0010-\u001a\u00020\u0014*\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u001cJ\u0013\u0010.\u001a\u00020\u0014*\u00020\nH\u0002¢\u0006\u0004\b.\u0010\u001cR\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\n0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00100R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00108¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/ab3;", "Lcom/oplus/aiunit/vision/eq9;", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "callback", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/oplus/aiunit/vision/n2b;)V", "", "configId", "Lcom/oplus/aiunit/vision/lr3;", "kotlin.jvm.PlatformType", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/lr3;", "", "j", "()Ljava/util/List;", "configIdList", "", "g", "(Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/hr3;", "configList", "d", "c", "f", "(Ljava/lang/String;)V", "", "configType", "version", "b", "(ILjava/lang/String;I)V", "step", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "path", CmcdData.STREAMING_FORMAT_HLS, "(ILjava/lang/String;ILjava/lang/String;)V", "currentStep", "", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILjava/lang/String;ILjava/lang/Throwable;)V", "networkType", "k", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "buildConfigList", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "configMap", "stateListeners", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/oplus/aiunit/vision/n2b;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ab3 implements eq9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<String> buildConfigList;

    /* renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, ConfigTrace> configMap;

    /* renamed from: c, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<eq9> stateListeners;

    /* renamed from: d, reason: from kotlin metadata */
    public final DataSourceManager callback;

    /* renamed from: e, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    /* renamed from: f, reason: from kotlin metadata */
    public final n2b logger;

    public ab3(@NotNull DataSourceManager callback, @NotNull DirConfig dirConfig, @NotNull n2b logger) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.callback = callback;
        this.dirConfig = dirConfig;
        this.logger = logger;
        this.buildConfigList = new CopyOnWriteArrayList<>();
        this.configMap = new ConcurrentHashMap<>();
        this.stateListeners = new CopyOnWriteArrayList<>();
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void a(int configType, @NotNull String configId, int step) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        if (this.configMap.get(configId) == null) {
            this.configMap.put(configId, new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 508, null));
            k("new Trace[" + configId + "] is create when onConfigLoading....");
        }
        ConfigTrace configTrace = this.configMap.get(configId);
        if (configTrace != null) {
            configTrace.r(step);
            configTrace.b(40);
        }
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).a(configType, configId, step);
        }
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void b(int configType, @NotNull String configId, int version) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        if (this.configMap.get(configId) == null) {
            this.configMap.put(configId, new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 508, null));
            k("new Trace[" + configId + "] is create when onConfigNewVersion....");
        }
        ConfigTrace configTrace = this.configMap.get(configId);
        if (configTrace != null) {
            configTrace.p(configType);
            configTrace.b(20);
        }
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).b(configType, configId, version);
        }
        this.callback.l(configId, configType, version);
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void c(@NotNull List<ConfigData> configList) {
        Intrinsics.checkParameterIsNotNull(configList, "configList");
        k("onConfig cached .. " + configList);
        for (ConfigData configData : configList) {
            this.dirConfig.F(configData.getConfigId(), configData.getConfigVersion());
            if (this.configMap.get(configData.getConfigId()) == null) {
                this.configMap.put(configData.getConfigId(), new ConfigTrace(this.dirConfig, configData.getConfigId(), configData.getConfigType(), configData.getConfigVersion(), false, this.buildConfigList.contains(configData.getConfigId()), 0, 0, null, 464, null));
                k("new Trace[" + configData.getConfigId() + "] is create when onCacheConfigLoaded....");
            } else {
                ConfigTrace configTrace = this.configMap.get(configData.getConfigId());
                if (configTrace == null) {
                    Intrinsics.throwNpe();
                }
                ConfigTrace configTrace2 = configTrace;
                configTrace2.p(configData.getConfigType());
                configTrace2.q(configData.getConfigVersion());
                configTrace2.t(this.buildConfigList.contains(configData.getConfigId()));
                Intrinsics.checkExpressionValueIsNotNull(configTrace, "configMap[it.configId]!!…nfigId)\n                }");
            }
            ConfigTrace configTrace3 = this.configMap.get(configData.getConfigId());
            if (configTrace3 != null) {
                configTrace3.o(ur9.a.a(configTrace3.getDirConfig(), configData.getConfigId(), configData.getConfigVersion(), configData.getConfigType(), null, 8, null));
                configTrace3.b(1);
            }
        }
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).c(configList);
        }
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void d(@NotNull List<ConfigData> configList) {
        Intrinsics.checkParameterIsNotNull(configList, "configList");
        k("on hardcoded Configs copied and preload.. " + configList);
        for (ConfigData configData : configList) {
            if (this.configMap.get(configData.getConfigId()) == null) {
                this.configMap.put(configData.getConfigId(), new ConfigTrace(this.dirConfig, configData.getConfigId(), configData.getConfigType(), configData.getConfigVersion(), true, this.buildConfigList.contains(configData.getConfigId()), 0, 0, null, 448, null));
                k("new Trace[" + configData.getConfigId() + "] is create when onHardCodeLoaded....");
            } else {
                ConfigTrace configTrace = this.configMap.get(configData.getConfigId());
                if (configTrace == null) {
                    Intrinsics.throwNpe();
                }
                ConfigTrace configTrace2 = configTrace;
                configTrace2.p(configData.getConfigType());
                configTrace2.q(configData.getConfigVersion());
                configTrace2.s(true);
                configTrace2.t(this.buildConfigList.contains(configData.getConfigId()));
                Intrinsics.checkExpressionValueIsNotNull(configTrace, "configMap[it.configId]!!…nfigId)\n                }");
            }
        }
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).d(configList);
        }
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void e(@NotNull String networkType) {
        Intrinsics.checkParameterIsNotNull(networkType, "networkType");
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).e(networkType);
        }
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void f(@NotNull String configId) {
        String str;
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        if (this.configMap.get(configId) == null) {
            str = configId;
            this.configMap.put(str, new ConfigTrace(this.dirConfig, str, 0, 0, false, this.buildConfigList.contains(configId), 0, 0, null, 476, null));
            k("new Trace[" + str + "] is create when onConfigVersionChecking....");
        } else {
            str = configId;
        }
        ConfigTrace configTrace = this.configMap.get(str);
        if (configTrace != null) {
            configTrace.b(10);
        }
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).f(str);
        }
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void g(@NotNull List<String> configIdList) {
        Intrinsics.checkParameterIsNotNull(configIdList, "configIdList");
        k("onConfigBuild and preload.. " + configIdList);
        if (configIdList.isEmpty()) {
            return;
        }
        synchronized (this.buildConfigList) {
            try {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.buildConfigList;
                ArrayList arrayList = new ArrayList();
                for (Object obj : configIdList) {
                    if (!this.buildConfigList.contains((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ConfigTrace configTrace = this.configMap.get((String) it.next());
                    if (configTrace != null) {
                        configTrace.t(true);
                    }
                }
                CollectionsKt.addAll(copyOnWriteArrayList, arrayList);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = CollectionsKt.toList(this.stateListeners).iterator();
        while (it2.hasNext()) {
            ((eq9) it2.next()).g(configIdList);
        }
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void h(int configType, @NotNull String configId, int version, @NotNull String path) {
        int i;
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        Intrinsics.checkParameterIsNotNull(path, "path");
        k("onConfigUpdated .. [" + configId + Consistents.SPLIT_DOS + configType + Consistents.SPLIT_DOS + version + "] -> " + path);
        if (path.length() > 0) {
            this.dirConfig.F(configId, version);
        }
        if (this.configMap.get(configId) == null) {
            this.configMap.put(configId, new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 508, null));
            k("new Trace[" + configId + "] is create when onConfigUpdated....");
        }
        ConfigTrace configTrace = this.configMap.get(configId);
        if (configTrace != null) {
            configTrace.p(configType);
            configTrace.o(path);
            i = version;
            configTrace.q(i);
            configTrace.b(i > 0 ? 101 : -8);
        } else {
            i = version;
        }
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).h(configType, configId, i, path);
        }
        this.callback.onResult(new ConfigData(configId, configType, i));
    }

    @Override // com.oplus.aiunit.vision.eq9
    public void i(int configType, @NotNull String configId, int currentStep, @Nullable Throwable e) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        m("onConfig loading failed.. [" + configId + Consistents.SPLIT_DOS + configType + "] -> " + currentStep + "(message:" + e + ')');
        ConfigTrace configTrace = this.configMap.get(configId);
        if (configTrace != null) {
            configTrace.r(currentStep);
            configTrace.b(200);
        }
        Iterator it = CollectionsKt.toList(this.stateListeners).iterator();
        while (it.hasNext()) {
            ((eq9) it.next()).i(configType, configId, currentStep, e);
        }
        DataSourceManager dataSourceManager = this.callback;
        if (e == null) {
            e = new IllegalStateException("download failed, current step is " + currentStep);
        }
        dataSourceManager.onFailure(e);
    }

    @NotNull
    public final List<String> j() {
        ConcurrentHashMap<String, ConfigTrace> concurrentHashMap = this.configMap;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return this.buildConfigList;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.buildConfigList;
        Set<String> setKeySet = this.configMap.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "configMap.keys");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!this.buildConfigList.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.plus((Collection) copyOnWriteArrayList, (Iterable) arrayList);
    }

    public final void k(@NotNull String str) {
        n2b.b(this.logger, "ConfigState", str, null, null, 12, null);
    }

    public final ConfigTrace l(@NotNull String configId) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        ConcurrentHashMap<String, ConfigTrace> concurrentHashMap = this.configMap;
        ConfigTrace configTracePutIfAbsent = concurrentHashMap.get(configId);
        if (configTracePutIfAbsent == null) {
            ConfigTrace configTrace = new ConfigTrace(this.dirConfig, configId, 0, 0, false, false, 0, 0, null, 508, null);
            k("new Trace[" + configId + "] is created.");
            configTracePutIfAbsent = concurrentHashMap.putIfAbsent(configId, configTrace);
            if (configTracePutIfAbsent == null) {
                configTracePutIfAbsent = configTrace;
            }
        }
        return configTracePutIfAbsent;
    }

    public final void m(@NotNull String str) {
        n2b.n(this.logger, "ConfigState", str, null, null, 12, null);
    }
}
