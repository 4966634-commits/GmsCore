package com.heytap.nearx.cloudconfig.datasource.task;

import android.database.sqlite.SQLiteDatabase;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.datasource.task.DatabaseHandleCloudTask$logic$2;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.oplus.aiunit.vision.ConfigData;
import com.oplus.aiunit.vision.SourceDownRet;
import com.oplus.aiunit.vision.bfd;
import com.oplus.aiunit.vision.bl8;
import com.oplus.aiunit.vision.imf;
import com.oplus.aiunit.vision.ur9;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.zp9;
import java.io.File;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\b*\u0001#\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001B#\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010&\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010)¨\u0006*"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/DatabaseHandleCloudTask;", "Lcom/oplus/aiunit/vision/zp9;", "Lcom/oplus/aiunit/vision/cuj;", "Lkotlin/Pair;", "", "", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "data", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "stat", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/oplus/aiunit/vision/cuj;Lcom/heytap/nearx/cloudconfig/stat/TaskStat;)V", "e", "()Lkotlin/Pair;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "()Ljava/lang/String;", "inData", "Ljava/io/File;", "d", "(Lcom/oplus/aiunit/vision/cuj;)Ljava/io/File;", "databaseFile", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/File;)Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitializing", "Lcom/oplus/aiunit/vision/hr3;", "b", "Lkotlin/Lazy;", "f", "()Lcom/oplus/aiunit/vision/hr3;", "configItem", "com/heytap/nearx/cloudconfig/datasource/task/DatabaseHandleCloudTask$logic$2$a", "g", "()Lcom/heytap/nearx/cloudconfig/datasource/task/DatabaseHandleCloudTask$logic$2$a;", "logic", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/oplus/aiunit/vision/cuj;", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class DatabaseHandleCloudTask implements zp9<SourceDownRet, Pair<? extends Boolean, ? extends String>> {

    /* renamed from: a, reason: from kotlin metadata */
    public AtomicBoolean isInitializing;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy configItem;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy logic;

    /* renamed from: d, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    /* renamed from: e, reason: from kotlin metadata */
    public final SourceDownRet data;

    /* renamed from: f, reason: from kotlin metadata */
    public final TaskStat stat;

    public DatabaseHandleCloudTask(@NotNull DirConfig dirConfig, @NotNull SourceDownRet data, @Nullable TaskStat taskStat) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.dirConfig = dirConfig;
        this.data = data;
        this.stat = taskStat;
        this.isInitializing = new AtomicBoolean(false);
        this.configItem = LazyKt.lazy(new Function0<ConfigData>() { // from class: com.heytap.nearx.cloudconfig.datasource.task.DatabaseHandleCloudTask$configItem$2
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
        this.logic = LazyKt.lazy(new Function0<DatabaseHandleCloudTask$logic$2.a>() { // from class: com.heytap.nearx.cloudconfig.datasource.task.DatabaseHandleCloudTask$logic$2

            @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001¨\u0006\u0006"}, d2 = {"com/heytap/nearx/cloudconfig/datasource/task/DatabaseHandleCloudTask$logic$2$a", "Lcom/oplus/aiunit/vision/imf;", "Lcom/oplus/aiunit/vision/cuj;", "Lkotlin/Pair;", "", "", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
            public static final class a extends imf<SourceDownRet, Pair<? extends Boolean, ? extends String>> {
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

    public final String c() {
        return ur9.a.a(this.dirConfig, f().getConfigId(), f().getConfigVersion(), f().getConfigType(), null, 8, null);
    }

    public final File d(SourceDownRet inData) {
        if (inData.getIsDataValid()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.g(taskStat, 2, null, 2, null);
            }
            boolean zCompareAndSet = this.isInitializing.compareAndSet(false, true);
            File file = new File(c());
            if (!zCompareAndSet && file.exists()) {
                File file2 = new File(inData.getTempConfigFile());
                if (file2.exists()) {
                    file2.delete();
                }
                return file;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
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
                return file;
            } catch (Exception e) {
                TaskStat taskStat2 = this.stat;
                if (taskStat2 != null) {
                    taskStat2.e(e);
                }
            }
        }
        return null;
    }

    @NotNull
    public final Pair<Boolean, String> e() {
        return (Pair) g().c();
    }

    public final ConfigData f() {
        return (ConfigData) this.configItem.getValue();
    }

    public final DatabaseHandleCloudTask$logic$2.a g() {
        return (DatabaseHandleCloudTask$logic$2.a) this.logic.getValue();
    }

    public final boolean h(File databaseFile) {
        if (databaseFile.exists()) {
            TaskStat taskStat = this.stat;
            if (taskStat != null) {
                TaskStat.g(taskStat, 3, null, 2, null);
            }
            try {
                databaseFile.setWritable(true);
                SQLiteDatabase database = SQLiteDatabase.openDatabase(databaseFile.getAbsolutePath(), null, 1);
                this.isInitializing.set(false);
                Intrinsics.checkExpressionValueIsNotNull(database, "database");
                if (database.isOpen()) {
                    database.close();
                    TaskStat taskStat2 = this.stat;
                    if (taskStat2 != null) {
                        taskStat2.f(4, c());
                    }
                    return true;
                }
            } catch (SQLException e) {
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.e(e);
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.zp9
    @NotNull
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Pair<Boolean, String> a() {
        File fileD = d(this.data);
        return new Pair<>(Boolean.valueOf(fileD != null ? h(fileD) : false), c());
    }
}
