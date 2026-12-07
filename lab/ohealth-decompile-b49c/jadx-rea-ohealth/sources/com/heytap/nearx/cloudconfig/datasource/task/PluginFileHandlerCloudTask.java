package com.heytap.nearx.cloudconfig.datasource.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.bean.PluginInfo;
import com.heytap.nearx.cloudconfig.bean.TapManifest;
import com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask$logic$2;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.oplus.aiunit.vision.ConfigData;
import com.oplus.aiunit.vision.SourceDownRet;
import com.oplus.aiunit.vision.bfd;
import com.oplus.aiunit.vision.bl8;
import com.oplus.aiunit.vision.iao;
import com.oplus.aiunit.vision.imf;
import com.oplus.aiunit.vision.ur9;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.zp9;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\b*\u0001'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010*\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-¨\u0006."}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask;", "Lcom/oplus/aiunit/vision/zp9;", "Lcom/oplus/aiunit/vision/cuj;", "Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "Lcom/oplus/aiunit/vision/ur9;", "dirConfig", "data", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "stat", "<init>", "(Lcom/oplus/aiunit/vision/ur9;Lcom/oplus/aiunit/vision/cuj;Lcom/heytap/nearx/cloudconfig/stat/TaskStat;)V", "", "c", "()Ljava/lang/String;", "inData", "Ljava/io/File;", "e", "(Lcom/oplus/aiunit/vision/cuj;)Ljava/io/File;", "configFile", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/io/File;)V", "f", "()Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "j", "k", "file", "d", "(Ljava/io/File;)Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "Ljava/util/concurrent/atomic/AtomicBoolean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitializing", "Lcom/oplus/aiunit/vision/hr3;", "b", "Lkotlin/Lazy;", "g", "()Lcom/oplus/aiunit/vision/hr3;", "configItem", "com/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$a", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$a;", "logic", "Lcom/oplus/aiunit/vision/ur9;", "Lcom/oplus/aiunit/vision/cuj;", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class PluginFileHandlerCloudTask implements zp9<SourceDownRet, TapManifest> {

    /* renamed from: a, reason: from kotlin metadata */
    public AtomicBoolean isInitializing;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy configItem;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy logic;

    /* renamed from: d, reason: from kotlin metadata */
    public final ur9 dirConfig;

    /* renamed from: e, reason: from kotlin metadata */
    public final SourceDownRet data;

    /* renamed from: f, reason: from kotlin metadata */
    public final TaskStat stat;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    public static final class a implements FileFilter {
        public static final a a = new a();

        @Override // java.io.FileFilter
        public final boolean accept(File it) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            return Intrinsics.areEqual(it.getName(), "TapManifest");
        }
    }

    public PluginFileHandlerCloudTask(@NotNull ur9 dirConfig, @NotNull SourceDownRet data, @Nullable TaskStat taskStat) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.dirConfig = dirConfig;
        this.data = data;
        this.stat = taskStat;
        this.isInitializing = new AtomicBoolean(false);
        this.configItem = LazyKt.lazy(new Function0<ConfigData>() { // from class: com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask$configItem$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConfigData invoke() {
                ConfigData updateConfig = this.this$0.data.getUpdateConfig();
                if (updateConfig == null) {
                    Intrinsics.throwNpe();
                }
                return updateConfig;
            }
        });
        this.logic = LazyKt.lazy(new Function0<PluginFileHandlerCloudTask$logic$2.a>() { // from class: com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask$logic$2

            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"com/heytap/nearx/cloudconfig/datasource/task/PluginFileHandlerCloudTask$logic$2$a", "Lcom/oplus/aiunit/vision/imf;", "Lcom/oplus/aiunit/vision/cuj;", "Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
            public static final class a extends imf<SourceDownRet, TapManifest> {
                public a(zp9 zp9Var) {
                    super(zp9Var);
                }
            }

            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final a invoke() {
                return new a(this.this$0);
            }
        });
    }

    private final String c() {
        return ur9.a.a(this.dirConfig, g().getConfigId() + "_plugin_temp", g().getConfigVersion(), 2, null, 8, null);
    }

    private final File e(SourceDownRet inData) {
        File file = new File(c());
        File file2 = new File(k());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (inData.getIsDataValid()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.g(taskStat, 2, null, 2, null);
            }
            if (!this.isInitializing.compareAndSet(false, true) && file.exists()) {
                File file3 = new File(inData.getTempConfigFile());
                if (file3.exists()) {
                    file3.delete();
                }
                return file;
            }
            try {
                x22 x22VarC = bfd.c(bfd.g(file));
                String tempConfigFile = inData.getTempConfigFile();
                if (tempConfigFile == null) {
                    Intrinsics.throwNpe();
                }
                bl8 bl8VarF = bfd.f(bfd.i(new File(tempConfigFile)));
                x22VarC.R(bl8VarF);
                x22VarC.flush();
                x22VarC.close();
                bl8VarF.close();
                new File(inData.getTempConfigFile()).delete();
                if (iao.m(file, file2, this.stat)) {
                    file.delete();
                    return file2;
                }
            } catch (Exception e) {
                TaskStat taskStat2 = this.stat;
                if (taskStat2 != null) {
                    taskStat2.e(e);
                }
            }
        }
        return file2;
    }

    private final ConfigData g() {
        return (ConfigData) this.configItem.getValue();
    }

    private final void i(File configFile) {
        TaskStat taskStat;
        if (configFile.exists()) {
            TaskStat taskStat2 = this.stat;
            if (taskStat2 != null) {
                TaskStat.g(taskStat2, 3, null, 2, null);
            }
            try {
                configFile.setWritable(true);
                this.isInitializing.set(false);
                if (!configFile.canRead() || (taskStat = this.stat) == null) {
                    return;
                }
                taskStat.f(4, configFile.getAbsolutePath());
            } catch (SQLException e) {
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.e(e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TapManifest d(File file) throws IOException {
        TapManifest tapManifestE;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (!file.exists() || !file.isDirectory()) {
            return new TapManifest(null, null, null, null, null, null, null, 127, null);
        }
        File[] fileArrListFiles = file.listFiles(a.a);
        File file2 = fileArrListFiles != null ? (File) ArraysKt.first(fileArrListFiles) : null;
        int i = 0;
        if (file2 != null) {
            if (file2.canRead()) {
                byte[] bytes = FilesKt.readBytes(file2);
                tapManifestE = !(bytes.length == 0) ? TapManifest.ADAPTER.e(bytes) : null;
            }
        }
        if (tapManifestE == null) {
            tapManifestE = new TapManifest(null, null, null, null, null, null, null, 127, null);
        }
        List<PluginInfo> pluginList = tapManifestE.getPluginList();
        if (pluginList == null || pluginList.isEmpty()) {
            return new TapManifest(null, null, null, null, null, null, null, 127, null);
        }
        for (PluginInfo pluginInfo : tapManifestE.getPluginList()) {
            String md5 = pluginInfo.getMd5();
            if (md5 == null || md5.length() == 0) {
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    taskStat.e(new RuntimeException("TapManifest中" + pluginInfo.getPluginName() + "插件文件MD5值为空...请检查TapManifest文件!"));
                }
                return new TapManifest(null, null, null, null, null, null, null, 127, null);
            }
            String md52 = pluginInfo.getMd5();
            if (md52 == null) {
                Intrinsics.throwNpe();
            }
            copyOnWriteArrayList.add(md52);
        }
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 != null) {
            ArrayList arrayList = new ArrayList();
            for (File it : fileArrListFiles2) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (!Intrinsics.areEqual(it.getName(), "TapManifest")) {
                    arrayList.add(it);
                }
            }
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                File pluginFile = (File) obj;
                Intrinsics.checkExpressionValueIsNotNull(pluginFile, "pluginFile");
                String strH = iao.h(pluginFile);
                if (!copyOnWriteArrayList.contains(strH)) {
                    TaskStat taskStat2 = this.stat;
                    if (taskStat2 != null) {
                        TaskStat.g(taskStat2, -6, null, 2, null);
                    }
                    TaskStat taskStat3 = this.stat;
                    if (taskStat3 != null) {
                        taskStat3.e(new RuntimeException(pluginFile.getName() + "文件MD5值校验失败，" + pluginFile.getName() + " MD5：" + strH + " PluginInfo MD5：" + copyOnWriteArrayList + " ...请检查插件文件！"));
                    }
                    return new TapManifest(null, null, null, null, null, null, null, 127, null);
                }
                i = i2;
            }
        }
        return tapManifestE;
    }

    @NotNull
    public final TapManifest f() {
        return h().c();
    }

    public final PluginFileHandlerCloudTask$logic$2.a h() {
        return (PluginFileHandlerCloudTask$logic$2.a) this.logic.getValue();
    }

    @Override // com.oplus.aiunit.vision.zp9
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public TapManifest a() throws IOException {
        File fileE = e(this.data);
        TapManifest tapManifestD = d(fileE);
        if (!tapManifestD.getPluginList().isEmpty()) {
            i(fileE);
        }
        return tapManifestD;
    }

    public final String k() {
        return ur9.a.a(this.dirConfig, g().getConfigId(), g().getConfigVersion(), 3, null, 8, null);
    }
}
