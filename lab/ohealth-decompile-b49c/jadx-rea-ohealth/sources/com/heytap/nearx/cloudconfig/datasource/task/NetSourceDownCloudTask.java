package com.heytap.nearx.cloudconfig.datasource.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.nearx.cloudconfig.bean.UpdateConfigItem;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.datasource.task.NetSourceDownCloudTask$logic$2;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.heytap.nearx.net.ICloudHttpClient;
import com.oplus.aiunit.vision.ConfigData;
import com.oplus.aiunit.vision.SourceDownRet;
import com.oplus.aiunit.vision.bfd;
import com.oplus.aiunit.vision.bvh;
import com.oplus.aiunit.vision.imf;
import com.oplus.aiunit.vision.qv9;
import com.oplus.aiunit.vision.sv9;
import com.oplus.aiunit.vision.ur9;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.y22;
import com.oplus.aiunit.vision.zp9;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u000e*\u0001\u001c\u0018\u0000 (2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB?\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J'\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask;", "Lcom/oplus/aiunit/vision/zp9;", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "Lcom/oplus/aiunit/vision/cuj;", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/net/ICloudHttpClient;", "client", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "stat", "configItem", "", "publicKey", "", "retryTimeOut", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/heytap/nearx/net/ICloudHttpClient;Lcom/heytap/nearx/cloudconfig/stat/TaskStat;Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;Ljava/lang/String;I)V", "c", "()Ljava/lang/String;", "e", "()Lcom/oplus/aiunit/vision/cuj;", "g", "d", "filePath", "Lkotlin/Pair;", "", "b", "(Ljava/lang/String;)Lkotlin/Pair;", "com/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask$logic$2$a", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "f", "()Lcom/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask$logic$2$a;", "logic", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/heytap/nearx/net/ICloudHttpClient;", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "Ljava/lang/String;", "I", CmcdData.STREAMING_FORMAT_HLS, "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class NetSourceDownCloudTask implements zp9<UpdateConfigItem, SourceDownRet> {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy logic;

    /* renamed from: b, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    /* renamed from: c, reason: from kotlin metadata */
    public final ICloudHttpClient client;

    /* renamed from: d, reason: from kotlin metadata */
    public final TaskStat stat;

    /* renamed from: e, reason: from kotlin metadata */
    public final UpdateConfigItem configItem;

    /* renamed from: f, reason: from kotlin metadata */
    public final String publicKey;

    /* renamed from: g, reason: from kotlin metadata */
    public final int retryTimeOut;

    public NetSourceDownCloudTask(@NotNull DirConfig dirConfig, @NotNull ICloudHttpClient client, @Nullable TaskStat taskStat, @NotNull UpdateConfigItem configItem, @NotNull String publicKey, int i) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(client, "client");
        Intrinsics.checkParameterIsNotNull(configItem, "configItem");
        Intrinsics.checkParameterIsNotNull(publicKey, "publicKey");
        this.dirConfig = dirConfig;
        this.client = client;
        this.stat = taskStat;
        this.configItem = configItem;
        this.publicKey = publicKey;
        this.retryTimeOut = i;
        this.logic = LazyKt.lazy(new Function0<NetSourceDownCloudTask$logic$2.a>() { // from class: com.heytap.nearx.cloudconfig.datasource.task.NetSourceDownCloudTask$logic$2

            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"com/heytap/nearx/cloudconfig/datasource/task/NetSourceDownCloudTask$logic$2$a", "Lcom/oplus/aiunit/vision/imf;", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "Lcom/oplus/aiunit/vision/cuj;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
            public static final class a extends imf<UpdateConfigItem, SourceDownRet> {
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

    public final Pair<Boolean, String> b(String filePath) {
        if (filePath != null) {
            try {
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    TaskStat.g(taskStat, 1, null, 2, null);
                }
                y22 y22VarD = bfd.d(bfd.i(new File(filePath)));
                y22VarD.readShort();
                y22VarD.readShort();
                int i = y22VarD.readInt();
                y22VarD.V(y22VarD.readShort());
                int i2 = y22VarD.readInt();
                y22VarD.readByte();
                byte[] bArrV = y22VarD.V(((i - 2) - r4) - 5);
                byte[] bArrS = y22VarD.s();
                y22VarD.close();
                if (bvh.a.b.a(bArrS, bArrV, this.publicKey)) {
                    String strA = ur9.a.a(this.dirConfig, c(), i2, 0, "temp_config", 4, null);
                    x22 x22VarC = bfd.c(bfd.g(new File(strA)));
                    x22VarC.write(bArrS);
                    x22VarC.flush();
                    x22VarC.close();
                    new File(filePath).delete();
                    return new Pair<>(Boolean.TRUE, strA);
                }
                TaskStat taskStat2 = this.stat;
                if (taskStat2 != null) {
                    TaskStat.g(taskStat2, ErrorInfo.ENV_ERROR_NO_HOST, null, 2, null);
                }
                TaskStat taskStat3 = this.stat;
                if (taskStat3 != null) {
                    taskStat3.e(new IllegalArgumentException("配置项文件头部签名校验失败....请检查下载配置项文件是否正常"));
                }
                return new Pair<>(Boolean.FALSE, null);
            } catch (Exception e) {
                TaskStat taskStat4 = this.stat;
                if (taskStat4 != null) {
                    taskStat4.e(e);
                }
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    @NotNull
    public String c() {
        return String.valueOf(this.configItem.getConfig_code());
    }

    public final String d() {
        try {
            String url = this.configItem.getUrl();
            if (url != null) {
                TaskStat taskStat = this.stat;
                if (taskStat != null) {
                    TaskStat.g(taskStat, 0, null, 2, null);
                }
                qv9.a aVarE = new qv9.a().e(url);
                int i = this.retryTimeOut;
                if (i > 30000) {
                    i = 30000;
                }
                sv9 sv9VarA = this.client.a(aVarE.d(10000, i, -1).b());
                if (sv9VarA.f()) {
                    DirConfig dirConfig = this.dirConfig;
                    String config_code = this.configItem.getConfig_code();
                    if (config_code == null) {
                        Intrinsics.throwNpe();
                    }
                    Integer version = this.configItem.getVersion();
                    if (version == null) {
                        Intrinsics.throwNpe();
                    }
                    String strA = ur9.a.a(dirConfig, config_code, version.intValue(), 0, "temp_file", 4, null);
                    x22 x22VarC = bfd.c(bfd.g(new File(strA)));
                    byte[] bArrA = sv9VarA.a();
                    if (bArrA != null) {
                        x22VarC.write(bArrA);
                    }
                    x22VarC.flush();
                    x22VarC.close();
                    return strA;
                }
            }
        } catch (Exception e) {
            TaskStat taskStat2 = this.stat;
            if (taskStat2 != null) {
                taskStat2.e(e);
            }
        }
        return null;
    }

    @NotNull
    public final SourceDownRet e() {
        return f().c();
    }

    public final NetSourceDownCloudTask$logic$2.a f() {
        return (NetSourceDownCloudTask$logic$2.a) this.logic.getValue();
    }

    @Override // com.oplus.aiunit.vision.zp9
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public SourceDownRet a() {
        Pair<Boolean, String> pairB = b(d());
        boolean zBooleanValue = pairB.component1().booleanValue();
        String strComponent2 = pairB.component2();
        String config_code = this.configItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        Integer type = this.configItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int iIntValue = type.intValue();
        Integer version = this.configItem.getVersion();
        if (version == null) {
            Intrinsics.throwNpe();
        }
        return new SourceDownRet(zBooleanValue, strComponent2, new ConfigData(config_code, iIntValue, version.intValue()));
    }
}
