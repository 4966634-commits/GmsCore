package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse;
import com.heytap.nearx.cloudconfig.bean.UpdateConfigItem;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.datasource.task.DatabaseHandleCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.FileHandleCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.NetSourceDownCloudTask;
import com.heytap.nearx.cloudconfig.datasource.task.PluginFileHandlerCloudTask;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.heytap.nearx.net.ICloudHttpClient;
import com.oplus.aiunit.vision.ur9;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001f*\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010(J-\u0010+\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00192\u0006\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010,J-\u0010/\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00101\u001a\u00020-H\u0002¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\"2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0019H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\"2\u0006\u00108\u001a\u00020-H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020\"2\u0006\u00108\u001a\u00020-2\u0006\u0010;\u001a\u00020\u001fH\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\"*\u00020\u00012\b\b\u0002\u0010>\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010@J%\u0010D\u001a\u00020\u001b2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020)0\u00192\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00100F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001f0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010HR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010[R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\\R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010]R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010^R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010_R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010`R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010a¨\u0006b"}, d2 = {"Lcom/oplus/aiunit/vision/ns3;", "", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "controller", "Lcom/oplus/aiunit/vision/eq9;", "stateListener", "Lcom/heytap/nearx/net/ICloudHttpClient;", "httpClient", "Lcom/oplus/aiunit/vision/ym0;", "areaHost", "Lcom/oplus/aiunit/vision/wv9;", "iRetryPolicy", "Lcom/oplus/aiunit/vision/r53;", "checkUpdateRequest", "", "signatureKey", "Lcom/oplus/aiunit/vision/vs9;", "iLogic", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Lcom/oplus/aiunit/vision/eq9;Lcom/heytap/nearx/net/ICloudHttpClient;Lcom/oplus/aiunit/vision/ym0;Lcom/oplus/aiunit/vision/wv9;Lcom/oplus/aiunit/vision/r53;Ljava/lang/String;Lcom/oplus/aiunit/vision/vs9;)V", "Landroid/content/Context;", "context", "productId", "", "keyList", "", CmcdData.STREAMING_FORMAT_SS, "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Z", "configId", "", "configType", "version", "", "g", "(Ljava/lang/String;II)V", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "n", "(Ljava/lang/String;)I", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "checkUpdateList", "o", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;)V", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "updateList", "q", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;)Z", DBTableConstants.BreathRateTable.CONFIG, TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;)Z", "k", "(Ljava/lang/String;Ljava/lang/Integer;)V", "j", "(Ljava/util/List;)V", "updateConfigItem", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;)V", "configCacheVersion", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;I)V", "tag", "r", "(Ljava/lang/Object;Ljava/lang/String;)V", "willCheckList", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "response", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;)Z", "Ljava/util/concurrent/CopyOnWriteArrayList;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/CopyOnWriteArrayList;", "loadingList", "", "b", "[B", "lock", "Ljava/util/concurrent/CopyOnWriteArraySet;", "c", "Ljava/util/concurrent/CopyOnWriteArraySet;", "isCheckingModuleList", "d", "networkChangeCodes", "Lcom/oplus/aiunit/vision/n2b;", "e", "Lcom/oplus/aiunit/vision/n2b;", "logger", "f", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Lcom/oplus/aiunit/vision/eq9;", "Lcom/heytap/nearx/net/ICloudHttpClient;", "Lcom/oplus/aiunit/vision/ym0;", "Lcom/oplus/aiunit/vision/wv9;", "Lcom/oplus/aiunit/vision/r53;", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/vs9;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ns3 {

    /* renamed from: a, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<String> loadingList;

    /* renamed from: b, reason: from kotlin metadata */
    public final byte[] lock;

    /* renamed from: c, reason: from kotlin metadata */
    public final CopyOnWriteArraySet<String> isCheckingModuleList;

    /* renamed from: d, reason: from kotlin metadata */
    public final CopyOnWriteArrayList<Integer> networkChangeCodes;

    /* renamed from: e, reason: from kotlin metadata */
    public final n2b logger;

    /* renamed from: f, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    /* renamed from: g, reason: from kotlin metadata */
    public final CloudConfigCtrl controller;

    /* renamed from: h, reason: from kotlin metadata */
    public final eq9 stateListener;

    /* renamed from: i, reason: from kotlin metadata */
    public final ICloudHttpClient httpClient;

    /* renamed from: j, reason: from kotlin metadata */
    public final ym0 areaHost;

    /* renamed from: k, reason: from kotlin metadata */
    public final wv9 iRetryPolicy;

    /* renamed from: l, reason: from kotlin metadata */
    public final r53 checkUpdateRequest;

    /* renamed from: m, reason: from kotlin metadata */
    public final String signatureKey;

    /* renamed from: n, reason: from kotlin metadata */
    public final vs9 iLogic;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class a implements Runnable {
        public final /* synthetic */ List j;
        public final /* synthetic */ Context k;
        public final /* synthetic */ String l;

        public a(List list, Context context, String str) {
            this.j = list;
            this.k = context;
            this.l = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List list = this.j;
            ArrayList<String> arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                if (!(str == null || str.length() == 0)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (String str2 : arrayList) {
                arrayList2.add(new CheckUpdateConfigItem(str2, Integer.valueOf(ns3.this.n(str2)), null, 4, null));
            }
            String configUrl = ns3.this.areaHost.getConfigUrl();
            if (configUrl == null || configUrl.length() == 0) {
                ns3.this.stateListener.e(DeviceInfo.INSTANCE.b(this.k));
                ns3.this.j(arrayList2);
            } else {
                ns3.this.o(this.k, arrayList2, this.l);
            }
            ns3.this.controller.k0(new AtomicBoolean(false));
        }
    }

    public ns3(@NotNull DirConfig dirConfig, @NotNull CloudConfigCtrl controller, @NotNull eq9 stateListener, @NotNull ICloudHttpClient httpClient, @NotNull ym0 areaHost, @NotNull wv9 iRetryPolicy, @NotNull r53 checkUpdateRequest, @NotNull String signatureKey, @NotNull vs9 iLogic) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(controller, "controller");
        Intrinsics.checkParameterIsNotNull(stateListener, "stateListener");
        Intrinsics.checkParameterIsNotNull(httpClient, "httpClient");
        Intrinsics.checkParameterIsNotNull(areaHost, "areaHost");
        Intrinsics.checkParameterIsNotNull(iRetryPolicy, "iRetryPolicy");
        Intrinsics.checkParameterIsNotNull(checkUpdateRequest, "checkUpdateRequest");
        Intrinsics.checkParameterIsNotNull(signatureKey, "signatureKey");
        Intrinsics.checkParameterIsNotNull(iLogic, "iLogic");
        this.dirConfig = dirConfig;
        this.controller = controller;
        this.stateListener = stateListener;
        this.httpClient = httpClient;
        this.areaHost = areaHost;
        this.iRetryPolicy = iRetryPolicy;
        this.checkUpdateRequest = checkUpdateRequest;
        this.signatureKey = signatureKey;
        this.iLogic = iLogic;
        this.loadingList = new CopyOnWriteArrayList<>();
        this.lock = new byte[0];
        this.isCheckingModuleList = new CopyOnWriteArraySet<>();
        this.networkChangeCodes = new CopyOnWriteArrayList<>();
        this.logger = controller.getLogger();
    }

    public final void g(@NotNull String configId, int configType, int version) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        synchronized (this.lock) {
            if (this.loadingList.contains(configId)) {
                this.loadingList.remove(configId);
            }
        }
    }

    public final void h(UpdateConfigItem updateConfigItem, int configCacheVersion) {
        StringBuilder sb = new StringBuilder();
        sb.append("后台已删除停用配置或者下发条件发生变更，配置项code [");
        String config_code = updateConfigItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        sb.append(config_code);
        sb.append("]，配置项Version [");
        sb.append(configCacheVersion);
        sb.append("]，请检查对应配置项是否正确！！");
        String string = sb.toString();
        eq9 eq9Var = this.stateListener;
        Integer type = updateConfigItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int iIntValue = type.intValue();
        String config_code2 = updateConfigItem.getConfig_code();
        if (config_code2 == null) {
            Intrinsics.throwNpe();
        }
        eq9Var.i(iIntValue, config_code2, -8, new IllegalArgumentException(string));
    }

    public final void i(UpdateConfigItem updateConfigItem) {
        eq9 eq9Var = this.stateListener;
        Integer type = updateConfigItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int iIntValue = type.intValue();
        String config_code = updateConfigItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        eq9Var.i(iIntValue, config_code, -5, new IllegalArgumentException("配置项已存在。"));
    }

    public final void j(List<CheckUpdateConfigItem> checkUpdateList) {
        this.iRetryPolicy.b(String.valueOf(System.currentTimeMillis()));
        for (CheckUpdateConfigItem checkUpdateConfigItem : checkUpdateList) {
            eq9 eq9Var = this.stateListener;
            String config_code = checkUpdateConfigItem.getConfig_code();
            if (config_code == null) {
                Intrinsics.throwNpe();
            }
            eq9Var.i(0, config_code, ErrorInfo.ENV_ERROR_NO_HOST, new IllegalStateException("配置项 ：" + checkUpdateConfigItem.getConfig_code() + " 请求检查更新出错....."));
        }
    }

    public final void k(String configId, Integer configType) {
        String str = "非法的产品id 或 配置项code [" + configId + "]，请检查配置后台对应配置项是否正确！！";
        n2b.n(this.logger, "DataSource", str, null, null, 12, null);
        eq9 eq9Var = this.stateListener;
        int iIntValue = configType != null ? configType.intValue() : 0;
        if (configId == null) {
            Intrinsics.throwNpe();
        }
        eq9Var.i(iIntValue, configId, -2, new IllegalArgumentException(str));
    }

    public final boolean l(List<CheckUpdateConfigItem> willCheckList, CheckUpdateConfigResponse response) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        List<UpdateConfigItem> item_list = response.getItem_list();
        if (item_list == null || item_list.isEmpty()) {
            return true;
        }
        Iterator<T> it = response.getItem_list().iterator();
        while (it.hasNext()) {
            String config_code = ((UpdateConfigItem) it.next()).getConfig_code();
            if (config_code == null) {
                Intrinsics.throwNpe();
            }
            copyOnWriteArrayList.add(config_code);
        }
        for (CheckUpdateConfigItem checkUpdateConfigItem : willCheckList) {
            if (!copyOnWriteArrayList.contains(checkUpdateConfigItem.getConfig_code())) {
                eq9 eq9Var = this.stateListener;
                String config_code2 = checkUpdateConfigItem.getConfig_code();
                if (config_code2 == null) {
                    Intrinsics.throwNpe();
                }
                eq9Var.i(0, config_code2, -11, new IllegalStateException("response config_code:" + copyOnWriteArrayList + " no match request config_code:" + checkUpdateConfigItem.getConfig_code() + AbstractJsonLexerKt.COMMA + " response data:" + response.getItem_list()));
                return false;
            }
        }
        return true;
    }

    public final void m() {
        this.loadingList.clear();
        this.isCheckingModuleList.clear();
    }

    public final int n(@NotNull String str) {
        return DirConfig.m(this.dirConfig, str, 0, 2, null);
    }

    public final void o(Context context, List<CheckUpdateConfigItem> checkUpdateList, String productId) {
        int iIntValue;
        try {
            synchronized (this.isCheckingModuleList) {
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : checkUpdateList) {
                        if (!this.isCheckingModuleList.contains(((CheckUpdateConfigItem) obj).getConfig_code())) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    CopyOnWriteArraySet<String> copyOnWriteArraySet = this.isCheckingModuleList;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String config_code = ((CheckUpdateConfigItem) it.next()).getConfig_code();
                        this.stateListener.f(String.valueOf(config_code));
                        arrayList2.add(config_code);
                    }
                    copyOnWriteArraySet.addAll(arrayList2);
                    r("will checking " + arrayList, "Request");
                    String configUrl = this.areaHost.getConfigUrl();
                    if (!StringsKt.contains$default((CharSequence) configUrl, (CharSequence) "/v2/checkUpdate", false, 2, (Object) null)) {
                        configUrl = configUrl + "/v2/" + productId + "/checkUpdate";
                    }
                    CheckUpdateConfigResponse checkUpdateConfigResponseE = this.checkUpdateRequest.e(configUrl, arrayList, this.dirConfig.q());
                    synchronized (this.isCheckingModuleList) {
                        try {
                            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = this.isCheckingModuleList;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((CheckUpdateConfigItem) it2.next()).getConfig_code());
                            }
                            copyOnWriteArraySet2.removeAll(arrayList3);
                        } finally {
                        }
                    }
                    if (l(arrayList, checkUpdateConfigResponseE)) {
                        Integer error_code = checkUpdateConfigResponseE.getError_code();
                        if (error_code != null && error_code.intValue() == 200) {
                            List<UpdateConfigItem> item_list = checkUpdateConfigResponseE.getItem_list();
                            if (item_list != null && !item_list.isEmpty()) {
                                if (checkUpdateConfigResponseE.getProduct_max_version() != null) {
                                    Integer product_max_version = checkUpdateConfigResponseE.getProduct_max_version();
                                    if (product_max_version == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    if (product_max_version.intValue() > 0) {
                                        if (q(context, checkUpdateConfigResponseE.getItem_list(), productId)) {
                                            DirConfig dirConfig = this.dirConfig;
                                            Integer product_max_version2 = checkUpdateConfigResponseE.getProduct_max_version();
                                            if (product_max_version2 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            dirConfig.G(product_max_version2.intValue());
                                            this.dirConfig.E(-1);
                                            this.iRetryPolicy.d();
                                        } else {
                                            if (this.networkChangeCodes.contains(1)) {
                                                this.dirConfig.E(1);
                                            } else {
                                                this.dirConfig.E(0);
                                            }
                                            if (this.dirConfig.getNetworkChangeState() != 1 || !this.dirConfig.getNetworkChangeUpdateSwitch()) {
                                                this.iRetryPolicy.b(String.valueOf(System.currentTimeMillis()));
                                            }
                                        }
                                        this.dirConfig.j();
                                        return;
                                    }
                                }
                                r("unavailable checkUpdate Request, maxVersion is 0", "Request");
                                List<UpdateConfigItem> item_list2 = checkUpdateConfigResponseE.getItem_list();
                                ArrayList<UpdateConfigItem> arrayList4 = new ArrayList();
                                for (Object obj2 : item_list2) {
                                    Integer version = ((UpdateConfigItem) obj2).getVersion();
                                    if (version == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    if (version.intValue() <= 0) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                for (UpdateConfigItem updateConfigItem : arrayList4) {
                                    String config_code2 = updateConfigItem.getConfig_code();
                                    if (config_code2 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    k(config_code2, updateConfigItem.getType());
                                }
                                return;
                            }
                            r("config update list is empty, need not to pull new configs", "Request");
                            j(arrayList);
                            Integer product_max_version3 = checkUpdateConfigResponseE.getProduct_max_version();
                            if (product_max_version3 == null || (iIntValue = product_max_version3.intValue()) <= 0) {
                                return;
                            }
                            this.dirConfig.G(iIntValue);
                            return;
                        }
                        r("request failed, errorCode is " + checkUpdateConfigResponseE.getError_code() + ". please check network , request params or server response", "Request");
                        j(arrayList);
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            r("checkUpdateRequest failed, reason is " + e, "Request");
            vs9 vs9Var = this.iLogic;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            vs9Var.b(message, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v8, types: [com.heytap.nearx.cloudconfig.datasource.task.NetSourceDownCloudTask] */
    /* JADX WARN: Type inference failed for: r18v9 */
    public final boolean p(Context context, UpdateConfigItem config) {
        String str;
        Object obj;
        String str2;
        String str3;
        Integer download_under_wifi;
        Integer num;
        String str4;
        boolean z;
        Integer download_under_wifi2;
        Integer download_under_wifi3;
        DeviceInfo.Companion companion = DeviceInfo.INSTANCE;
        String strB = companion.b(context);
        TaskStat taskStatA = this.iLogic.a(config);
        String str5 = "Down[" + config.getConfig_code() + AbstractJsonLexerKt.END_LIST;
        StringBuilder sb = new StringBuilder();
        sb.append("检查网络状态: 当前为「");
        Integer download_under_wifi4 = config.getDownload_under_wifi();
        sb.append((download_under_wifi4 != null && download_under_wifi4.intValue() == 1) ? "仅Wifi下载" : "有网络均可下载");
        sb.append((char) 12301);
        r(sb.toString(), str5);
        Integer download_under_wifi5 = config.getDownload_under_wifi();
        if (download_under_wifi5 != null && download_under_wifi5.intValue() == 1 && ((download_under_wifi3 = config.getDownload_under_wifi()) == null || download_under_wifi3.intValue() != 1 || !Intrinsics.areEqual(strB, "WIFI"))) {
            this.networkChangeCodes.add(1);
            taskStatA.h(-12);
            eq9 eq9Var = this.stateListener;
            Integer type = config.getType();
            if (type == null) {
                Intrinsics.throwNpe();
            }
            int iIntValue = type.intValue();
            String config_code = config.getConfig_code();
            if (config_code == null) {
                Intrinsics.throwNpe();
            }
            eq9Var.i(iIntValue, config_code, taskStatA.getTaskStep(), new IllegalStateException("当前设备网络类型 [" + strB + "] 与下载配置项：" + config.getConfig_code() + " 设置网络类型 [WIFI] 不匹配 ,请检查当前设置网络..."));
            return false;
        }
        try {
            obj = "WIFI";
            try {
                try {
                    obj = obj;
                    ?? netSourceDownCloudTask = new NetSourceDownCloudTask(this.dirConfig, this.httpClient, taskStatA, config, this.signatureKey, (int) this.iRetryPolicy.a());
                    SourceDownRet sourceDownRetE = netSourceDownCloudTask.e();
                    try {
                        if (sourceDownRetE.getIsDataValid()) {
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("配置项 [");
                                ConfigData updateConfig = sourceDownRetE.getUpdateConfig();
                                sb2.append(updateConfig != null ? updateConfig.getConfigId() : null);
                                sb2.append("]下载校验成功，文件目录为: ");
                                sb2.append(sourceDownRetE.getTempConfigFile());
                                r(sb2.toString(), str5);
                                Integer type2 = config.getType();
                                if (type2 == null) {
                                    str4 = "10010";
                                    num = type2;
                                } else {
                                    num = type2;
                                    str4 = "10010";
                                    if (num.intValue() == 2) {
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("解压配置项[");
                                        ConfigData updateConfig2 = sourceDownRetE.getUpdateConfig();
                                        sb3.append(updateConfig2 != null ? updateConfig2.getConfigId() : null);
                                        sb3.append("] 并存放至文件目录");
                                        r(sb3.toString(), str5);
                                        new FileHandleCloudTask(this.dirConfig, sourceDownRetE, taskStatA).e();
                                    }
                                }
                                if (num != null && num.intValue() == 1) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("解压配置项[");
                                    ConfigData updateConfig3 = sourceDownRetE.getUpdateConfig();
                                    sb4.append(updateConfig3 != null ? updateConfig3.getConfigId() : null);
                                    sb4.append("] 并存放至 数据库");
                                    r(sb4.toString(), str5);
                                    new DatabaseHandleCloudTask(this.dirConfig, sourceDownRetE, taskStatA).e();
                                } else if (num != null && num.intValue() == 3) {
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("解压配置项[");
                                    ConfigData updateConfig4 = sourceDownRetE.getUpdateConfig();
                                    sb5.append(updateConfig4 != null ? updateConfig4.getConfigId() : null);
                                    sb5.append("] 存放至插件包目录");
                                    r(sb5.toString(), str5);
                                    new PluginFileHandlerCloudTask(this.dirConfig, sourceDownRetE, taskStatA).f();
                                } else {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append("未知的配置项");
                                    ConfigData updateConfig5 = sourceDownRetE.getUpdateConfig();
                                    sb6.append(updateConfig5 != null ? updateConfig5.getConfigId() : null);
                                    sb6.append("]，解压失败");
                                    r(sb6.toString(), str5);
                                }
                            } catch (Throwable th) {
                                th = th;
                                netSourceDownCloudTask = "10010";
                                str = netSourceDownCloudTask;
                                try {
                                    taskStatA.e(th);
                                    if (taskStatA.d()) {
                                        str2 = "10011";
                                        str3 = str;
                                    } else {
                                        eq9 eq9Var2 = this.stateListener;
                                        Integer type3 = config.getType();
                                        if (type3 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        int iIntValue2 = type3.intValue();
                                        String config_code2 = config.getConfig_code();
                                        if (config_code2 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        str2 = "10011";
                                        str3 = str;
                                        eq9Var2.i(iIntValue2, config_code2, taskStatA.getTaskStep(), new IllegalStateException("下载失败异常配置项：" + config.getConfig_code() + ", 错误信息 ：message-> " + taskStatA.b()));
                                        String strB2 = DeviceInfo.INSTANCE.b(context);
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append("cloudConfig:[");
                                        String config_code3 = config.getConfig_code();
                                        if (config_code3 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        sb7.append(config_code3);
                                        sb7.append("].... 下载失败了,当前网络状态：");
                                        sb7.append(strB2);
                                        r(sb7.toString(), str5);
                                        if (Intrinsics.areEqual(strB2, "UNKNOWN")) {
                                            this.networkChangeCodes.add(0);
                                        }
                                        if (Intrinsics.areEqual(strB2, obj) && (download_under_wifi = config.getDownload_under_wifi()) != null && download_under_wifi.intValue() == 1) {
                                            this.networkChangeCodes.add(1);
                                        }
                                        taskStatA = taskStatA;
                                    }
                                    Map<String, String> mapI = taskStatA.i(context);
                                    if (mapI != null) {
                                        this.iLogic.c(context, str3, str2, mapI);
                                    }
                                    return false;
                                } finally {
                                }
                            }
                        } else {
                            str4 = "10010";
                            StringBuilder sb8 = new StringBuilder();
                            sb8.append("配置项 [");
                            ConfigData updateConfig6 = sourceDownRetE.getUpdateConfig();
                            sb8.append(updateConfig6 != null ? updateConfig6.getConfigId() : null);
                            sb8.append("] 下载失败...");
                            r(sb8.toString(), str5);
                        }
                        if (taskStatA.d()) {
                            z = true;
                        } else {
                            eq9 eq9Var3 = this.stateListener;
                            Integer type4 = config.getType();
                            if (type4 == null) {
                                Intrinsics.throwNpe();
                            }
                            int iIntValue3 = type4.intValue();
                            String config_code4 = config.getConfig_code();
                            if (config_code4 == null) {
                                Intrinsics.throwNpe();
                            }
                            eq9Var3.i(iIntValue3, config_code4, taskStatA.getTaskStep(), new IllegalStateException("下载失败异常配置项：" + config.getConfig_code() + ", 错误信息 ：message-> " + taskStatA.b()));
                            String strB3 = companion.b(context);
                            StringBuilder sb9 = new StringBuilder();
                            sb9.append("cloudConfig:[");
                            String config_code5 = config.getConfig_code();
                            if (config_code5 == null) {
                                Intrinsics.throwNpe();
                            }
                            sb9.append(config_code5);
                            sb9.append("].... 下载失败了,当前网络状态：");
                            sb9.append(strB3);
                            r(sb9.toString(), str5);
                            if (Intrinsics.areEqual(strB3, "UNKNOWN")) {
                                this.networkChangeCodes.add(0);
                            }
                            if (Intrinsics.areEqual(strB3, obj) && (download_under_wifi2 = config.getDownload_under_wifi()) != null && download_under_wifi2.intValue() == 1) {
                                this.networkChangeCodes.add(1);
                            }
                            taskStatA = taskStatA;
                            z = false;
                        }
                        Map<String, String> mapI2 = taskStatA.i(context);
                        if (mapI2 != null) {
                            this.iLogic.c(context, str4, "10011", mapI2);
                        }
                        return z;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = "10010";
                    obj = obj;
                }
            } catch (Throwable th4) {
                th = th4;
                str = "10010";
            }
        } catch (Throwable th5) {
            th = th5;
            str = "10010";
            obj = "WIFI";
        }
    }

    public final boolean q(Context context, List<UpdateConfigItem> updateList, String productId) {
        boolean zP = true;
        for (UpdateConfigItem updateConfigItem : updateList) {
            Integer version = updateConfigItem.getVersion();
            int iIntValue = version != null ? version.intValue() : 0;
            String config_code = updateConfigItem.getConfig_code();
            if (config_code == null) {
                Intrinsics.throwNpe();
            }
            int iN = n(config_code);
            if (iIntValue > 0) {
                if (iN == iIntValue) {
                    i(updateConfigItem);
                } else if (iN > iIntValue) {
                    Integer type = updateConfigItem.getType();
                    if (type != null && type.intValue() == 3) {
                        h(updateConfigItem, iN);
                    } else {
                        i(updateConfigItem);
                    }
                } else {
                    r("start download ConfigItem: " + updateConfigItem, "Down[" + updateConfigItem.getConfig_code() + AbstractJsonLexerKt.END_LIST);
                    eq9 eq9Var = this.stateListener;
                    Integer type2 = updateConfigItem.getType();
                    if (type2 == null) {
                        Intrinsics.throwNpe();
                    }
                    int iIntValue2 = type2.intValue();
                    String config_code2 = updateConfigItem.getConfig_code();
                    if (config_code2 == null) {
                        Intrinsics.throwNpe();
                    }
                    eq9Var.b(iIntValue2, config_code2, iIntValue);
                    synchronized (this.lock) {
                        try {
                            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.loadingList;
                            String config_code3 = updateConfigItem.getConfig_code();
                            if (config_code3 == null) {
                                Intrinsics.throwNpe();
                            }
                            copyOnWriteArrayList.add(config_code3);
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    zP &= p(context, updateConfigItem);
                }
            } else if (iIntValue == -1) {
                Integer type3 = updateConfigItem.getType();
                if (type3 != null && type3.intValue() == 3) {
                    h(updateConfigItem, iN);
                } else {
                    String config_code4 = updateConfigItem.getConfig_code();
                    if (config_code4 == null) {
                        Intrinsics.throwNpe();
                    }
                    DirConfig dirConfig = this.dirConfig;
                    int iN2 = n(config_code4);
                    Integer type4 = updateConfigItem.getType();
                    if (type4 == null) {
                        Intrinsics.throwNpe();
                    }
                    File file = new File(ur9.a.a(dirConfig, config_code4, iN2, type4.intValue(), null, 8, null));
                    if (file.exists()) {
                        DirConfig dirConfig2 = this.dirConfig;
                        Integer type5 = updateConfigItem.getType();
                        if (type5 == null) {
                            Intrinsics.throwNpe();
                        }
                        dirConfig2.i(config_code4, type5.intValue(), file);
                        r("start delete local ConfigItem: " + file, "Clean");
                        eq9 eq9Var2 = this.stateListener;
                        Integer type6 = updateConfigItem.getType();
                        if (type6 == null) {
                            Intrinsics.throwNpe();
                        }
                        int iIntValue3 = type6.intValue();
                        String config_code5 = updateConfigItem.getConfig_code();
                        if (config_code5 == null) {
                            Intrinsics.throwNpe();
                        }
                        String path = file.getPath();
                        Intrinsics.checkExpressionValueIsNotNull(path, "path");
                        eq9Var2.h(iIntValue3, config_code5, iIntValue, path);
                    } else {
                        r("unavailable module was found " + config_code4, "Clean");
                        h(updateConfigItem, iIntValue);
                    }
                }
            } else if (iIntValue == -2) {
                String config_code6 = updateConfigItem.getConfig_code();
                if (config_code6 == null) {
                    Intrinsics.throwNpe();
                }
                k(config_code6, updateConfigItem.getType());
            } else if (iIntValue == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("后台已停用配置，配置项code [");
                String config_code7 = updateConfigItem.getConfig_code();
                if (config_code7 == null) {
                    Intrinsics.throwNpe();
                }
                sb.append(config_code7);
                sb.append("]，请检查对应配置项是否正确！！");
                String string = sb.toString();
                n2b.n(this.logger, "DataSource", string, null, null, 12, null);
                eq9 eq9Var3 = this.stateListener;
                Integer type7 = updateConfigItem.getType();
                int iIntValue4 = type7 != null ? type7.intValue() : 0;
                String config_code8 = updateConfigItem.getConfig_code();
                if (config_code8 == null) {
                    Intrinsics.throwNpe();
                }
                eq9Var3.i(iIntValue4, config_code8, -3, new IllegalArgumentException(string));
            }
        }
        if (zP) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.controller.getDiscreteTimeManager().i(productId + "-lastCheckUpdateTime", jCurrentTimeMillis);
        }
        return zP;
    }

    public final void r(@NotNull Object obj, String str) {
        n2b.b(this.logger, str, String.valueOf(obj), null, null, 12, null);
    }

    public final boolean s(@NotNull Context context, @NotNull String productId, @NotNull List<String> keyList) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Intrinsics.checkParameterIsNotNull(keyList, "keyList");
        Scheduler.INSTANCE.a(new a(keyList, context, productId));
        return true;
    }
}
