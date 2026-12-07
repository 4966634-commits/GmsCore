package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.bean.PluginInfo;
import com.heytap.nearx.cloudconfig.bean.TapManifest;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u00072\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0016\u0010!\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010 R*\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/dy6;", "Lcom/oplus/aiunit/vision/ey6;", "Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "Lcom/oplus/aiunit/vision/lr3;", "configTrace", "<init>", "(Lcom/oplus/aiunit/vision/lr3;)V", "", "c", "()V", "", "configId", "", "version", "moduleName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ILjava/lang/String;)V", "Lkotlin/Function2;", "Ljava/io/File;", "fileListener", "d", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "", "e", "(Lcom/oplus/aiunit/vision/hy6;)Ljava/util/List;", "", "returnData", "b", "(Ljava/util/List;)V", "Ljava/lang/String;", "Ljava/io/File;", "configFile", "Lkotlin/jvm/functions/Function2;", "Lcom/oplus/aiunit/vision/lr3;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class dy6 implements ey6<TapManifest> {

    /* renamed from: b, reason: from kotlin metadata */
    public final String configId;

    /* renamed from: c, reason: from kotlin metadata */
    public File configFile;

    /* renamed from: d, reason: from kotlin metadata */
    public Function2<? super String, ? super File, Unit> fileListener;

    /* renamed from: e, reason: from kotlin metadata */
    public final ConfigTrace configTrace;

    public dy6(@NotNull ConfigTrace configTrace) {
        Intrinsics.checkParameterIsNotNull(configTrace, "configTrace");
        this.configTrace = configTrace;
        this.configId = configTrace.getConfigId();
        this.configFile = new File(configTrace.getConfigPath());
    }

    private final void c() {
        Function2<? super String, ? super File, Unit> function2 = this.fileListener;
        if (function2 != null) {
            function2.invoke(this.configId, this.configFile);
        }
    }

    @Override // com.oplus.aiunit.vision.ey6
    public void a(@NotNull String configId, int version, @NotNull String moduleName) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        Intrinsics.checkParameterIsNotNull(moduleName, "moduleName");
        File file = new File(this.configTrace.getConfigPath());
        if (Intrinsics.areEqual(this.configTrace.getConfigId(), configId) && file.exists()) {
            this.configFile = file;
            c();
        }
    }

    public final void b(List<TapManifest> returnData) {
        int i = this.configTrace.getCurrStep();
        if (i == -8) {
            returnData.add(new TapManifest(this.configId, Integer.valueOf(this.configTrace.getConfigVersion()), CollectionsKt.emptyList(), null, Boolean.FALSE, 1, null, 64, null));
            return;
        }
        if (i == -3) {
            returnData.add(new TapManifest(this.configId, -2, CollectionsKt.emptyList(), null, Boolean.FALSE, 1, null, 64, null));
        } else if (i == -2) {
            returnData.add(new TapManifest(this.configId, -3, CollectionsKt.emptyList(), null, Boolean.FALSE, 2, null, 64, null));
        } else {
            if (i != -1) {
                return;
            }
            returnData.add(new TapManifest(this.configId, Integer.valueOf(this.configTrace.getConfigVersion()), CollectionsKt.emptyList(), null, Boolean.FALSE, 1, null, 64, null));
        }
    }

    public final void d(@NotNull Function2<? super String, ? super File, Unit> fileListener) {
        Intrinsics.checkParameterIsNotNull(fileListener, "fileListener");
        if (Intrinsics.areEqual(this.fileListener, fileListener)) {
            return;
        }
        this.fileListener = fileListener;
        if (mr3.a(this.configTrace.getState()) || mr3.b(this.configTrace.getState())) {
            c();
        }
    }

    @NotNull
    public List<TapManifest> e(@NotNull EntityQueryParams queryParams) {
        Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        b(copyOnWriteArrayList);
        if (!copyOnWriteArrayList.isEmpty()) {
            return copyOnWriteArrayList;
        }
        if (!this.configFile.exists() || !this.configFile.isDirectory()) {
            return CollectionsKt.listOf(new TapManifest(null, null, null, null, null, null, null, 127, null));
        }
        File[] fileArrListFiles = this.configFile.listFiles();
        if (fileArrListFiles != null) {
            for (File it : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (Intrinsics.areEqual(it.getName(), "TapManifest")) {
                    byte[] bytes = FilesKt.readBytes(it);
                    if (it.canRead()) {
                        if (!(bytes.length == 0)) {
                            copyOnWriteArrayList.add(TapManifest.ADAPTER.e(bytes));
                        }
                    }
                } else {
                    String name = it.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
                    String absolutePath = it.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "it.absolutePath");
                    concurrentHashMap.put(name, absolutePath);
                }
            }
        }
        int i = 0;
        for (Object obj : ((TapManifest) copyOnWriteArrayList.get(0)).getPluginList()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PluginInfo pluginInfo = (PluginInfo) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String str = (String) entry.getKey();
                String pluginName = pluginInfo.getPluginName();
                if (pluginName == null) {
                    Intrinsics.throwNpe();
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) pluginName, false, 2, (Object) null)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            copyOnWriteArrayList2.add(PluginInfo.copy$default(pluginInfo, pluginInfo.getPluginName(), pluginInfo.getMd5(), pluginInfo.getSize(), (String) CollectionsKt.first(linkedHashMap.values()), null, 16, null));
            i = i2;
        }
        copyOnWriteArrayList.set(0, TapManifest.copy$default((TapManifest) copyOnWriteArrayList.get(0), ((TapManifest) copyOnWriteArrayList.get(0)).getArtifactId(), ((TapManifest) copyOnWriteArrayList.get(0)).getArtifactVersion(), copyOnWriteArrayList2, ((TapManifest) copyOnWriteArrayList.get(0)).getExtInfo(), Boolean.TRUE, 0, null, 64, null));
        return copyOnWriteArrayList;
    }
}
