package com.heytap.health.watch.watchface.datamanager.base;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.download.resource.DownloadConfig;
import com.heytap.health.base.download.resource.ResourceBean;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.WidgetConfigItem;
import com.oplus.aiunit.vision.WidgetSupportConfig;
import com.oplus.aiunit.vision.ak6;
import com.oplus.aiunit.vision.bk6;
import com.oplus.aiunit.vision.gk6;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.rop;
import com.oplus.aiunit.vision.sz3;
import com.oplus.aiunit.vision.tbd;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.wqa;
import com.oplus.aiunit.vision.xgd;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R0\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060'j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010)¨\u0006+"}, d2 = {"Lcom/heytap/health/watch/watchface/datamanager/base/WfEditResHelper;", "", "<init>", "()V", "", "deviceUnique", "Lcom/oplus/aiunit/vision/xgd;", "listener", "", "e", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/xgd;)V", "f", "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "Lcom/oplus/aiunit/vision/ufl;", "storeHelper", "b", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/oplus/aiunit/vision/ufl;)V", "Lcom/heytap/health/watch/watchface/proto/Proto$WfEditConfig;", DBTableConstants.BreathRateTable.CONFIG, "editFilePath", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "summaryBean", "Landroid/graphics/Bitmap;", "d", "(Lcom/heytap/health/watch/watchface/proto/Proto$WfEditConfig;Lcom/oplus/aiunit/vision/ufl;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Ljava/util/List;)Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/u51;", "dataManager", "g", "(Lcom/oplus/aiunit/vision/u51;Lcom/heytap/health/watch/watchface/proto/Proto$WfEditConfig;Ljava/util/List;)V", "", "isSuccess", "c", "(Ljava/lang/String;Z)V", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "ioScope", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "listeners", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWfEditResHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WfEditResHelper.kt\ncom/heytap/health/watch/watchface/datamanager/base/WfEditResHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1869#2:214\n1870#2:216\n1869#2:217\n1869#2,2:218\n1870#2:220\n1#3:215\n*S KotlinDebug\n*F\n+ 1 WfEditResHelper.kt\ncom/heytap/health/watch/watchface/datamanager/base/WfEditResHelper\n*L\n158#1:214\n158#1:216\n197#1:217\n201#1:218,2\n197#1:220\n*E\n"})
/* loaded from: classes2.dex */
public final class WfEditResHelper {

    @NotNull
    public static final WfEditResHelper a = new WfEditResHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope ioScope = CoroutineScopeKt.CoroutineScope(new CoroutineName("WfEditResHelper").plus(Dispatchers.getIO()));

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<String, xgd> listeners = new HashMap<>();
    public static final int d = 8;

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/heytap/health/watch/watchface/datamanager/base/WfEditResHelper$a", "Lcom/oplus/aiunit/vision/bk6;", "", "ignore", "", "k4", "(F)V", "", "Lcom/heytap/health/base/download/resource/ResourceBean;", "resourceBeanList", "", "isActionValid", "f5", "(Ljava/util/List;Z)V", "", "errorMessage", "onFail", "(Ljava/lang/String;)V", "Lcom/heytap/health/base/download/resource/DownloadConfig;", "K7", "()Lcom/heytap/health/base/download/resource/DownloadConfig;", "resourceBean", "T4", "(Lcom/heytap/health/base/download/resource/ResourceBean;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWfEditResHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WfEditResHelper.kt\ncom/heytap/health/watch/watchface/datamanager/base/WfEditResHelper$checkWidgetResDownload$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n1869#2,2:214\n*S KotlinDebug\n*F\n+ 1 WfEditResHelper.kt\ncom/heytap/health/watch/watchface/datamanager/base/WfEditResHelper$checkWidgetResDownload$1\n*L\n96#1:214,2\n*E\n"})
    public static final class a implements bk6 {
        public final /* synthetic */ Proto.DeviceInfo i;

        public a(Proto.DeviceInfo deviceInfo) {
            this.i = deviceInfo;
        }

        @Override // com.oplus.aiunit.vision.bk6
        public DownloadConfig K7() {
            return new DownloadConfig(false, "creation_v2_style_template", "");
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(ResourceBean resourceBean) {
            hnp.a("WfEditResHelper", "storeResMd5 " + hnh.m("flexible_resource_download").t("creation_v2_style_template") + ",resPackageMd5 " + (resourceBean != null ? resourceBean.getResPackageMd5() : null));
            return !TextUtils.equals(resourceBean != null ? resourceBean.getResPackageMd5() : null, r4);
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(List<ResourceBean> resourceBeanList, boolean isActionValid) {
            hnp.d("WfEditResHelper", "[downloadWfWidgetsRes]--> download widgets res success");
            if (resourceBeanList != null) {
                Iterator<T> it = resourceBeanList.iterator();
                while (it.hasNext()) {
                    hnh.m("flexible_resource_download").B("creation_v2_style_template", ((ResourceBean) it.next()).getResPackageMd5());
                }
            }
            WfEditResHelper wfEditResHelper = WfEditResHelper.a;
            String deviceMac = this.i.getDeviceMac();
            Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
            wfEditResHelper.c(deviceMac, true);
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float ignore) {
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            hnp.b("WfEditResHelper", "[downloadWfWidgetsRes]--> download widgets res error: " + errorMessage);
            WfEditResHelper wfEditResHelper = WfEditResHelper.a;
            String deviceMac = this.i.getDeviceMac();
            Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
            wfEditResHelper.c(deviceMac, false);
        }
    }

    @JvmStatic
    public static final void b(@NotNull Proto.DeviceInfo deviceInfo, @NotNull ufl storeHelper) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        HashMap map = new HashMap();
        map.put("os", 1);
        map.put("deviceType", rop.a(deviceInfo));
        map.put("skuCode", deviceInfo.getSku());
        map.put("firmwareId", ut7.a(deviceInfo.getFirmwareVersion()));
        map.put("firmwareVersion", deviceInfo.getFirmwareVersion());
        map.put("model", deviceInfo.getModel());
        map.put("materialType", "creation_v2_style_template");
        gk6.g().f(new a(deviceInfo), new ak6(storeHelper.q(), "widgets.zip", map));
    }

    @JvmStatic
    @NotNull
    public static final Bitmap d(@NotNull Proto.WfEditConfig config, @NotNull ufl storeHelper, @NotNull Proto.DeviceInfo deviceInfo, @NotNull String editFilePath, @NotNull List<ComplicationSummaryBean> summaryBean) {
        Object next;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(editFilePath, "editFilePath");
        Intrinsics.checkNotNullParameter(summaryBean, "summaryBean");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(deviceInfo.getScreenWidth(), deviceInfo.getScreenHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(editFilePath);
        if (bitmapDecodeFile == null) {
            hnp.g("WfEditResHelper", "parseWfConfig error ,path " + editFilePath);
            return bitmapCreateBitmap;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapDecodeFile, 0.0f, 0.0f, (Paint) null);
        List<Proto.WfWidget> widgetListList = config.getWidgetListList();
        Intrinsics.checkNotNullExpressionValue(widgetListList, "getWidgetListList(...)");
        for (Proto.WfWidget wfWidget : widgetListList) {
            if (wfWidget.getProviderId() != 0) {
                Iterator<T> it = summaryBean.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (wfWidget.getId() == ((ComplicationSummaryBean) next).getSlotId()) {
                        break;
                    }
                }
                ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) next;
                if (complicationSummaryBean != null) {
                    Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(sz3.a.o(storeHelper, wfWidget.getProviderId(), complicationSummaryBean.getProviderMode()));
                    if (bitmapDecodeFile2 == null) {
                        hnp.d("WfEditResHelper", "[parseWfConfig]--> widget[" + wfWidget.getProviderId() + "_" + complicationSummaryBean.getProviderMode() + "] is null!!!");
                    } else {
                        canvas.drawBitmap(in1.U(bitmapDecodeFile2, 230, 230), wfWidget.getId() % 2 == 0 ? 0.0f : deviceInfo.getScreenWidth() / 2.0f, wfWidget.getId() < 102 ? 0.0f : deviceInfo.getScreenHeight() / 2.0f, (Paint) null);
                    }
                }
            }
        }
        return bitmapCreateBitmap;
    }

    @JvmStatic
    public static final void e(@NotNull String deviceUnique, @NotNull xgd listener) {
        Intrinsics.checkNotNullParameter(deviceUnique, "deviceUnique");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listeners.put(deviceUnique, listener);
    }

    @JvmStatic
    public static final void f(@NotNull String deviceUnique) {
        Intrinsics.checkNotNullParameter(deviceUnique, "deviceUnique");
        listeners.remove(deviceUnique);
    }

    @JvmStatic
    public static final void g(@NotNull u51 dataManager, @NotNull Proto.WfEditConfig config, @NotNull List<ComplicationSummaryBean> summaryBean) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(summaryBean, "summaryBean");
        if (!(dataManager instanceof tbd)) {
            hnp.g("WfEditResHelper", "[updateConfig]--> not Ob3DataManager!");
            return;
        }
        List<WidgetSupportConfig> listM = ((tbd) dataManager).M();
        List<Proto.WfWidget> widgetListList = config.getWidgetListList();
        Intrinsics.checkNotNullExpressionValue(widgetListList, "getWidgetListList(...)");
        for (Proto.WfWidget wfWidget : widgetListList) {
            Iterator<T> it = summaryBean.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (wfWidget.getId() == ((ComplicationSummaryBean) next).getSlotId()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) next;
            if (complicationSummaryBean != null) {
                complicationSummaryBean.setProviderId(wfWidget.getProviderId());
                Iterator<T> it2 = listM.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Iterator<T> it3 = ((WidgetSupportConfig) it2.next()).a().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next2 = it3.next();
                                if (((WidgetConfigItem) next2).getProviderId() == wfWidget.getProviderId()) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        WidgetConfigItem widgetConfigItem = (WidgetConfigItem) next2;
                        if (widgetConfigItem != null) {
                            complicationSummaryBean.setComplicationName(wqa.a.a(widgetConfigItem.getName()));
                            break;
                        }
                    }
                }
            }
        }
    }

    public final void c(String deviceUnique, boolean isSuccess) {
        xgd xgdVar = listeners.get(deviceUnique);
        if (xgdVar != null) {
            BuildersKt__Builders_commonKt.launch$default(ioScope, null, null, new WfEditResHelper$notifyWidgetsResult$1$1(xgdVar, isSuccess, null), 3, null);
            f(deviceUnique);
        }
    }
}
