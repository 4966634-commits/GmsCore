package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.es5;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\nJ\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/tbd;", "Lcom/oplus/aiunit/vision/n91;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/heytap/health/watch/watchface/proto/Proto$WatchFaceMessage;", "message", "", "y", "(Lcom/heytap/health/watch/watchface/proto/Proto$WatchFaceMessage;)V", "Lcom/oplus/aiunit/vision/f6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/f6;", "Lcom/oplus/aiunit/vision/sq9;", "c", "()Lcom/oplus/aiunit/vision/sq9;", "", TtmlNode.TAG_P, "()Z", "Lcom/oplus/aiunit/vision/u51;", "dataManager", "Lcom/oplus/aiunit/vision/m91;", "I", "(Lcom/oplus/aiunit/vision/u51;)Lcom/oplus/aiunit/vision/m91;", "u", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, UserInfo.SEX_OTHER, "()V", "", "Lcom/oplus/aiunit/vision/vpp;", "n", "Ljava/util/List;", "M", "()Ljava/util/List;", "widgetSupportConfigs", "o", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOb3DataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ob3DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/ob3/Ob3DataManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1869#2,2:130\n*S KotlinDebug\n*F\n+ 1 Ob3DataManager.kt\ncom/heytap/health/watch/watchface/datamanager/ob3/Ob3DataManager\n*L\n92#1:130,2\n*E\n"})
/* loaded from: classes2.dex */
public final class tbd extends n91 {
    public static final int p = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<WidgetSupportConfig> widgetSupportConfigs;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(y0p y0pVar) {
            tbd.this.F(y0pVar);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public static final c<T> i = new c<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.g("Ob3DataManager", "[onError] onError " + throwable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tbd(@NotNull Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.widgetSupportConfigs = new ArrayList();
    }

    public static final boolean L(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.D8(es5.BaseDevice.a.c.c);
    }

    public static final void N(tbd tbdVar, List list, WidgetSupportConfig widgetSupportConfig) {
        Intrinsics.checkNotNullParameter(widgetSupportConfig, "widgetSupportConfig");
        ArrayList arrayList = new ArrayList();
        WidgetSupportConfig vppVar = new WidgetSupportConfig(widgetSupportConfig.getTitle(), arrayList);
        for (WidgetConfigItem widgetConfigItem : widgetSupportConfig.a()) {
            if (list.contains(Integer.valueOf(widgetConfigItem.getProviderId()))) {
                arrayList.add(widgetConfigItem);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        tbdVar.widgetSupportConfigs.add(vppVar);
    }

    @Override // com.oplus.aiunit.vision.u51
    public void A(@NotNull Proto.WatchFaceMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Proto.MessageHeader header = message.getHeader();
        Integer numValueOf = header != null ? Integer.valueOf(header.getCommandId()) : null;
        Proto.MessageEnhanceBody enhanceBody = message.getEnhanceBody();
        Proto.WatchPullEditRequest watchPullEditRequest = enhanceBody != null ? enhanceBody.getWatchPullEditRequest() : null;
        String wfUnique = watchPullEditRequest != null ? watchPullEditRequest.getWfUnique() : null;
        if (wfUnique == null) {
            wfUnique = "";
        }
        hnp.d("WfPullEdit", "onWatchPullEditRequest cid=" + numValueOf + " wfUnique=" + wfUnique + " hasRequest=" + (watchPullEditRequest != null) + " (notify handled by transport)");
    }

    @Override // com.oplus.aiunit.vision.u51
    public void B(@NotNull Proto.WatchFaceMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Proto.WidgetListSupportResponse widgetListResponse = message.getEnhanceBody().getWidgetListResponse();
        Intrinsics.checkNotNullExpressionValue(widgetListResponse, "getWidgetListResponse(...)");
        final List<Integer> widgetListList = widgetListResponse.getWidgetListList();
        Intrinsics.checkNotNullExpressionValue(widgetListList, "getWidgetListList(...)");
        hnp.a("Ob3DataManager", "onWidgetSupportListMsg from watch " + widgetListList);
        try {
            sz3 sz3Var = sz3.a;
            ufl mStoreHelper = this.d;
            Intrinsics.checkNotNullExpressionValue(mStoreHelper, "mStoreHelper");
            List<WidgetSupportConfig> listN = sz3Var.n(mStoreHelper);
            hnp.a("Ob3DataManager", "widgetSupportConfigs from config" + listN);
            this.widgetSupportConfigs.clear();
            listN.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.rbd
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    tbd.N(this.i, widgetListList, (WidgetSupportConfig) obj);
                }
            });
            hnp.a("Ob3DataManager", "widgetSupportConfigs final list " + this.widgetSupportConfigs);
        } catch (Exception e) {
            hnp.b("Ob3DataManager", "onWidgetSupportListMsg IOException " + e);
        }
    }

    @Override // com.oplus.aiunit.vision.g91
    @NotNull
    public m91 I(@Nullable u51 dataManager) {
        return !((Boolean) ur5.d(i()).a(new Function1() { // from class: com.oplus.aiunit.vision.sbd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(tbd.L((uv5) obj));
            }
        })).booleanValue() ? new ubd(dataManager) : new av7(dataManager);
    }

    @NotNull
    public final List<WidgetSupportConfig> M() {
        return this.widgetSupportConfigs;
    }

    public final void O() {
        Proto.DeviceInfo deviceInfo = this.c;
        if (deviceInfo != null) {
            Intrinsics.checkNotNullExpressionValue(g().g(deviceInfo.getModel(), deviceInfo.getSku()).b(new b(), c.i), "subscribe(...)");
        }
    }

    @Override // com.oplus.aiunit.vision.u51
    @NotNull
    public f6 a() {
        return new qbd();
    }

    @Override // com.oplus.aiunit.vision.u51
    @NotNull
    public sq9 c() {
        return new w4p(new x0p(this));
    }

    @Override // com.oplus.aiunit.vision.u51
    public boolean p() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.u51
    public void u(@Nullable Proto.WatchFaceMessage message) {
        this.l.x(message);
    }

    @Override // com.oplus.aiunit.vision.n91, com.oplus.aiunit.vision.g91, com.oplus.aiunit.vision.u51
    public void y(@Nullable Proto.WatchFaceMessage message) {
        super.y(message);
        hnp.a("Ob3DataManager", "[onGetSyncMsg] message " + message);
        O();
    }
}
