package com.heytap.nearx.cloudconfig.datasource;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.env.TestEnv;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.bean.UpdateConfigItem;
import com.heytap.nearx.cloudconfig.datasource.task.DatabaseHandleCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.FileHandleCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.LocalSourceCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.LogicDispatcher;
import com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.heytap.nearx.net.ICloudHttpClient;
import com.oplus.aiunit.vision.ConfigData;
import com.oplus.aiunit.vision.ConfigTrace;
import com.oplus.aiunit.vision.MatchConditions;
import com.oplus.aiunit.vision.SourceDownRet;
import com.oplus.aiunit.vision.ab3;
import com.oplus.aiunit.vision.b2b;
import com.oplus.aiunit.vision.ds9;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.ns3;
import com.oplus.aiunit.vision.r53;
import com.oplus.aiunit.vision.ve5;
import com.oplus.aiunit.vision.vs9;
import com.oplus.aiunit.vision.wv9;
import com.oplus.aiunit.vision.ym0;
import com.oplus.aiunit.vision.zo2;
import java.io.ByteArrayInputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00018B3\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\n \u0012*\u0004\u0018\u00010\u00060\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\"*\u00020 2\b\b\u0002\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b'\u0010(JY\u0010-\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172$\u0010,\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0+\u0012\u0004\u0012\u00020\"0*H\u0000¢\u0006\u0004\b-\u0010.J)\u00100\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020&H\u0000¢\u0006\u0004\b0\u00101J\u001d\u00103\u001a\u00020\"2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017H\u0000¢\u0006\u0004\b3\u00104J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109J;\u0010>\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00062\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060<H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020\"2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\"2\u0006\u0010E\u001a\u00020\u0002H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\"2\u0006\u00100\u001a\u00020AH\u0016¢\u0006\u0004\bH\u0010IJ'\u0010L\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020\bH\u0000¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\"H\u0000¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\"H\u0000¢\u0006\u0004\bP\u0010OR\u001a\u0010U\u001a\u00020Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010R\u001a\u0004\bS\u0010TR\u001d\u0010Z\u001a\u0004\u0018\u00010V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010[R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "Lcom/oplus/aiunit/vision/zo2;", "Lcom/oplus/aiunit/vision/hr3;", "Lcom/oplus/aiunit/vision/vs9;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "controller", "", "productId", "", "sampleRatio", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/oplus/aiunit/vision/mab;", "matchConditions", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;ILcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/oplus/aiunit/vision/mab;)V", "configId", "Lcom/oplus/aiunit/vision/lr3;", "kotlin.jvm.PlatformType", "x", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/lr3;", "Landroid/content/Context;", "context", "", "Lcom/oplus/aiunit/vision/ds9;", "localConfigs", "n", "(Landroid/content/Context;Ljava/util/List;)Ljava/util/List;", "y", "()Ljava/util/List;", "w", "()Ljava/lang/String;", "", "tag", "", "u", "(Ljava/lang/Object;Ljava/lang/String;)V", "keyList", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Ljava/util/List;)Z", "defaultConfigs", "Lkotlin/Function2;", "Lkotlin/Function0;", "callback", "z", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "networkEnable", "t", "(Landroid/content/Context;Ljava/lang/String;Z)V", "configList", "r", "(Ljava/util/List;)V", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "configItem", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;)Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "categoryId", "eventId", "", "map", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", NotificationCompat.CATEGORY_MESSAGE, "", "throwable", "b", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "result", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/hr3;)V", "onFailure", "(Ljava/lang/Throwable;)V", "configType", "version", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;II)V", "k", "()V", "o", "Lcom/oplus/aiunit/vision/ab3;", "Lcom/oplus/aiunit/vision/ab3;", "q", "()Lcom/oplus/aiunit/vision/ab3;", "stateListener", "Lcom/oplus/aiunit/vision/ns3;", "Lkotlin/Lazy;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/ns3;", "configsLogic", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "d", "Ljava/lang/String;", "e", "I", "f", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "g", "Lcom/oplus/aiunit/vision/mab;", CmcdData.STREAMING_FORMAT_HLS, "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class DataSourceManager implements zo2<ConfigData>, vs9 {

    /* renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ab3 stateListener;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy configsLogic;

    /* renamed from: c, reason: from kotlin metadata */
    public final CloudConfigCtrl controller;

    /* renamed from: d, reason: from kotlin metadata */
    public final String productId;

    /* renamed from: e, reason: from kotlin metadata */
    public final int sampleRatio;

    /* renamed from: f, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    /* renamed from: g, reason: from kotlin metadata */
    public final MatchConditions matchConditions;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager$a;", "", "<init>", "()V", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "controller", "", "productId", "", "sampleRatio", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/oplus/aiunit/vision/mab;", "matchConditions", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;ILcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/oplus/aiunit/vision/mab;)Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final DataSourceManager a(@NotNull CloudConfigCtrl controller, @NotNull String productId, int sampleRatio, @NotNull DirConfig dirConfig, @NotNull MatchConditions matchConditions) {
            Intrinsics.checkParameterIsNotNull(controller, "controller");
            Intrinsics.checkParameterIsNotNull(productId, "productId");
            Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
            Intrinsics.checkParameterIsNotNull(matchConditions, "matchConditions");
            return new DataSourceManager(controller, productId, sampleRatio, dirConfig, matchConditions, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DataSourceManager(CloudConfigCtrl cloudConfigCtrl, String str, int i, DirConfig dirConfig, MatchConditions matchConditions) {
        this.controller = cloudConfigCtrl;
        this.productId = str;
        this.sampleRatio = i;
        this.dirConfig = dirConfig;
        this.matchConditions = matchConditions;
        this.stateListener = new ab3(this, dirConfig, cloudConfigCtrl.getLogger());
        this.configsLogic = LazyKt.lazy(new Function0<ns3>() { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$configsLogic$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final ns3 invoke() {
                ICloudHttpClient iCloudHttpClientA = (ICloudHttpClient) this.this$0.controller.F(ICloudHttpClient.class);
                if (iCloudHttpClientA == null) {
                    iCloudHttpClientA = ICloudHttpClient.INSTANCE.a();
                }
                ICloudHttpClient iCloudHttpClient = iCloudHttpClientA;
                ym0 ym0Var = (ym0) this.this$0.controller.F(ym0.class);
                wv9 ve5Var = (wv9) this.this$0.controller.F(wv9.class);
                if (ve5Var == null) {
                    ve5Var = new ve5();
                }
                wv9 wv9Var = ve5Var;
                if (ym0Var == null) {
                    return null;
                }
                DirConfig dirConfig2 = this.this$0.dirConfig;
                CloudConfigCtrl cloudConfigCtrl2 = this.this$0.controller;
                ab3 stateListener = this.this$0.getStateListener();
                r53 r53Var = new r53(iCloudHttpClient, this.this$0.controller, this.this$0.productId, this.this$0.matchConditions);
                String strW = this.this$0.w();
                Intrinsics.checkExpressionValueIsNotNull(strW, "signatureKey()");
                return new ns3(dirConfig2, cloudConfigCtrl2, stateListener, iCloudHttpClient, ym0Var, wv9Var, r53Var, strW, this.this$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(@NotNull Object obj, String str) {
        n2b.b(this.controller.getLogger(), str, String.valueOf(obj), null, null, 12, null);
    }

    public static /* synthetic */ void v(DataSourceManager dataSourceManager, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "DataSource";
        }
        dataSourceManager.u(obj, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConfigTrace x(String configId) {
        return this.stateListener.l(configId);
    }

    @Override // com.oplus.aiunit.vision.vs9
    @NotNull
    public TaskStat a(@NotNull UpdateConfigItem configItem) {
        Intrinsics.checkParameterIsNotNull(configItem, "configItem");
        TaskStat.Companion companion = TaskStat.INSTANCE;
        int i = this.sampleRatio;
        String str = this.productId;
        String config_code = configItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        Integer type = configItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int iIntValue = type.intValue();
        Integer version = configItem.getVersion();
        if (version == null) {
            Intrinsics.throwNpe();
        }
        return companion.b(i, str, config_code, iIntValue, version.intValue(), this.matchConditions.getPackage_name(), this.matchConditions.p(), this.controller, this.stateListener, new Function1<String, Unit>() { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$newStat$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                this.this$0.u(it, "TASK");
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o17
    public void b(@NotNull String msg, @NotNull Throwable throwable) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        Intrinsics.checkParameterIsNotNull(throwable, "throwable");
        this.controller.b(msg, throwable);
    }

    @Override // com.oplus.aiunit.vision.m5l
    public void c(@NotNull Context context, @NotNull String categoryId, @NotNull String eventId, @NotNull Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(categoryId, "categoryId");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(map, "map");
        this.controller.c(context, categoryId, eventId, map);
    }

    public final synchronized void k() {
        for (String it : this.stateListener.j()) {
            ab3 ab3Var = this.stateListener;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            ab3Var.i(0, it, -4, new IllegalStateException("request configs failed [timeInterval or network Useless] when checking update.."));
        }
    }

    public final void l(@NotNull String configId, int configType, int version) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        this.controller.a0(configType, configId, version);
    }

    public final boolean m(@NotNull Context context, @NotNull List<String> keyList) {
        ns3 ns3VarP;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(keyList, "keyList");
        List listPlus = CollectionsKt.plus((Collection) keyList, (Iterable) this.stateListener.j());
        List list = listPlus;
        if (list == null || list.isEmpty() || (ns3VarP = p()) == null) {
            return false;
        }
        return ns3VarP.s(context, this.productId, CollectionsKt.distinct(listPlus));
    }

    public final List<ConfigData> n(Context context, List<? extends ds9> localConfigs) {
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (ds9 ds9Var : localConfigs) {
            try {
                DirConfig dirConfig = this.dirConfig;
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(ds9Var.a());
                String strW = w();
                Intrinsics.checkExpressionValueIsNotNull(strW, "signatureKey()");
                SourceDownRet sourceDownRetC = new LocalSourceCloudTask(dirConfig, byteArrayInputStream, strW, new Function1<String, ConfigTrace>() { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$copyAssetsConfigs$$inlined$forEach$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final ConfigTrace invoke(@NotNull String configId) {
                        Intrinsics.checkParameterIsNotNull(configId, "configId");
                        ConfigTrace configTraceX = this.this$0.x(configId);
                        Intrinsics.checkExpressionValueIsNotNull(configTraceX, "trace(configId)");
                        return configTraceX;
                    }
                }).c();
                if (sourceDownRetC.getIsDataValid()) {
                    ConfigData updateConfig = sourceDownRetC.getUpdateConfig();
                    if (updateConfig == null) {
                        Intrinsics.throwNpe();
                    }
                    int configType = updateConfig.getConfigType();
                    if (configType == 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Local unzip ConfigItem[");
                        ConfigData updateConfig2 = sourceDownRetC.getUpdateConfig();
                        sb.append(updateConfig2 != null ? updateConfig2.getConfigId() : null);
                        sb.append("] and copy to database dir: ");
                        sb.append(sourceDownRetC);
                        u(sb.toString(), "Asset");
                        new DatabaseHandleCloudTask(this.dirConfig, sourceDownRetC, null).e();
                    } else if (configType == 2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Local unzip ConfigItem[");
                        ConfigData updateConfig3 = sourceDownRetC.getUpdateConfig();
                        sb2.append(updateConfig3 != null ? updateConfig3.getConfigId() : null);
                        sb2.append("] and copy to file dir: ");
                        sb2.append(sourceDownRetC);
                        u(sb2.toString(), "Asset");
                        new FileHandleCloudTask(this.dirConfig, sourceDownRetC, null).e();
                    } else if (configType == 3) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Local unzip ConfigItem[");
                        ConfigData updateConfig4 = sourceDownRetC.getUpdateConfig();
                        sb3.append(updateConfig4 != null ? updateConfig4.getConfigId() : null);
                        sb3.append("] and copy to ZipFile dir: ");
                        sb3.append(sourceDownRetC);
                        u(sb3.toString(), "Asset");
                        new PluginFileHandlerCloudTask(this.dirConfig, sourceDownRetC, null).f();
                    }
                    ConfigData updateConfig5 = sourceDownRetC.getUpdateConfig();
                    if (updateConfig5 == null) {
                        Intrinsics.throwNpe();
                    }
                    copyOnWriteArrayList.add(updateConfig5);
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Local ConfigItem[");
                    ConfigData updateConfig6 = sourceDownRetC.getUpdateConfig();
                    sb4.append(updateConfig6 != null ? updateConfig6.getConfigId() : null);
                    sb4.append("] ,");
                    sb4.append(sourceDownRetC);
                    sb4.append(" taskName:LocalSourceCloudTask checkFileFailed");
                    u(sb4.toString(), "Asset");
                }
            } catch (Exception e) {
                u("copy default assetConfigs failed: " + e, "Asset");
                CloudConfigCtrl cloudConfigCtrl = this.controller;
                String message = e.getMessage();
                cloudConfigCtrl.b(message != null ? message : "copy default assetConfigs failed: ", e);
            }
        }
        return copyOnWriteArrayList;
    }

    public final void o() {
        ns3 ns3VarP = p();
        if (ns3VarP != null) {
            ns3VarP.m();
        }
    }

    @Override // com.oplus.aiunit.vision.zo2
    public void onFailure(@NotNull Throwable t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        v(this, "on config Data loaded failure: " + t, null, 1, null);
    }

    public final ns3 p() {
        return (ns3) this.configsLogic.getValue();
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final ab3 getStateListener() {
        return this.stateListener;
    }

    public final void r(@NotNull List<String> configList) {
        Intrinsics.checkParameterIsNotNull(configList, "configList");
        this.stateListener.g(configList);
    }

    @Override // com.oplus.aiunit.vision.zo2
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onResult(@NotNull ConfigData result) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        ns3 ns3VarP = p();
        if (ns3VarP != null) {
            ns3VarP.g(result.getConfigId(), result.getConfigType(), result.getConfigVersion());
        }
    }

    public final void t(@NotNull Context context, @NotNull String configId, boolean networkEnable) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        if (DirConfig.m(this.dirConfig, configId, 0, 2, null) > 0 || LogicDispatcher.INSTANCE.b().c(configId)) {
            return;
        }
        if (!networkEnable) {
            this.stateListener.i(0, configId, -4, new IllegalStateException("request configs failed [timeInterval or network Useless] when checking update.."));
        } else if (!this.controller.getIsGatewayUpdate() || this.dirConfig.D() == 0) {
            this.controller.O(false, CollectionsKt.listOf(configId));
        } else {
            b2b.c(b2b.b, "InitCheckUpdate", "本地存在配置并且已有网关，初始化不进行请求更新", null, new Object[0], 4, null);
        }
    }

    public final String w() {
        return this.controller.y() ? TestEnv.cloudConfigSignatureKey() : "3059301306072a8648ce3d020106082a8648ce3d0301070342000458cb8f2f16eb356643b9bc7b7251091dc62d40bebe6daedc0572f93faaeeaa30d0972756dae4e181a450e195e3c41aecdafdcb9bfef9739427edeb5eec8d39da";
    }

    public final List<ConfigData> y() {
        List<ConfigData> copyOnWriteArrayList;
        u("start checkout local configFiles and do merge when duplicated.", "DataSource");
        try {
            copyOnWriteArrayList = this.dirConfig.I();
        } catch (Exception e) {
            u("checkUpdateRequest failed, reason is " + e, "Request");
            CloudConfigCtrl cloudConfigCtrl = this.controller;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            cloudConfigCtrl.b(message, e);
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        u("refresh local configs and newConfigList is " + copyOnWriteArrayList, "DataSource");
        return copyOnWriteArrayList;
    }

    public final void z(@NotNull Context context, @NotNull List<? extends ds9> localConfigs, @NotNull List<String> defaultConfigs, @NotNull final Function2<? super List<ConfigData>, ? super Function0<Unit>, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(localConfigs, "localConfigs");
        Intrinsics.checkParameterIsNotNull(defaultConfigs, "defaultConfigs");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.stateListener.g(defaultConfigs);
        this.stateListener.d(n(context, localConfigs));
        final List<ConfigData> listY = y();
        callback.invoke(listY, new Function0<Unit>() { // from class: com.heytap.nearx.cloudconfig.datasource.DataSourceManager$validateLocalConfigs$$inlined$apply$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.getStateListener().c(listY);
            }
        });
    }

    public /* synthetic */ DataSourceManager(CloudConfigCtrl cloudConfigCtrl, String str, int i, DirConfig dirConfig, MatchConditions matchConditions, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudConfigCtrl, str, i, dirConfig, matchConditions);
    }
}
