package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import android.content.Context;
import androidx.health.connect.client.records.metadata.DeviceTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.step.detail.ui.stephistory2.net.MobileMsgBean;
import com.heytap.health.step.detail.ui.stephistory2.view.StepResItemView;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ydl;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0002 $B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)V", "", "deviceUniqueId", "j", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/health/step/detail/ui/stephistory2/net/MobileMsgBean;", "mobileList", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepResItemView;", "f", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mobileMsgBean", "g", "(Lcom/heytap/health/step/detail/ui/stephistory2/net/MobileMsgBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "ssoid", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/lang/Long;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/lang/Boolean;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "b", "DeviceType", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepResLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n46#2,4:308\n774#3:312\n865#3,2:313\n774#3:315\n865#3,2:316\n774#3:318\n865#3,2:319\n1761#3,3:321\n1563#3:324\n1634#3,3:325\n1761#3,3:328\n1563#3:331\n1634#3,3:332\n1761#3,3:335\n*S KotlinDebug\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic\n*L\n54#1:308,4\n97#1:312\n97#1:313,2\n104#1:315\n104#1:316,2\n105#1:318\n105#1:319,2\n106#1:321,3\n110#1:324\n110#1:325,3\n112#1:328,3\n115#1:331\n115#1:332,3\n295#1:335,3\n*E\n"})
/* loaded from: classes11.dex */
public final class StepResLogic {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$DeviceType;", "", "deviceType", "", "<init>", "(Ljava/lang/String;II)V", "getDeviceType", "()I", "MOBILE", DeviceTypes.WATCH, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DeviceType[] $VALUES;
        public static final DeviceType MOBILE = new DeviceType("MOBILE", 0, 0);
        public static final DeviceType WATCH = new DeviceType(DeviceTypes.WATCH, 1, 1);
        private final int deviceType;

        private static final /* synthetic */ DeviceType[] $values() {
            return new DeviceType[]{MOBILE, WATCH};
        }

        static {
            DeviceType[] deviceTypeArr$values = $values();
            $VALUES = deviceTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(deviceTypeArr$values);
        }

        private DeviceType(String str, int i, int i2) {
            this.deviceType = i2;
        }

        @NotNull
        public static EnumEntries<DeviceType> getEntries() {
            return $ENTRIES;
        }

        public static DeviceType valueOf(String str) {
            return (DeviceType) Enum.valueOf(DeviceType.class, str);
        }

        public static DeviceType[] values() {
            return (DeviceType[]) $VALUES.clone();
        }

        public final int getDeviceType() {
            return this.deviceType;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic\n*L\n1#1,48:1\n55#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("StepDetailResLogic", "StepResLogic error:" + exception.getMessage());
        }
    }

    public final void e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o("StepDetailResLogic", "checkIfNeedShowMultiResDialog");
    }

    public final Object f(Context context, List<MobileMsgBean> list, Continuation<? super List<? extends StepResItemView>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new StepResLogic$decorateDeviceItemView$2(list, context, this, null), continuation);
    }

    public final Object g(MobileMsgBean mobileMsgBean, Continuation<? super String> continuation) {
        if (mobileMsgBean.getDeviceType() != DeviceType.MOBILE.getDeviceType()) {
            return j(mobileMsgBean.getMobileUniqueId(), continuation);
        }
        String displayName = mobileMsgBean.getDisplayName();
        return displayName == null ? "" : displayName;
    }

    public final Long h(String ssoid) {
        String strD = ydl.d();
        if (strD == null || strD.length() == 0) {
            f2b.o("StepDetailResLogic", "getDialogLastShowTime has no record");
            return null;
        }
        String str = (String) GsonUtil.d(strD, String.class, String.class).get(ssoid);
        if (str != null) {
            return Long.valueOf(Long.parseLong(str));
        }
        return null;
    }

    public final Boolean i(String ssoid) {
        String strA = ydl.a();
        if (strA != null && strA.length() != 0) {
            return (Boolean) GsonUtil.d(strA, String.class, Boolean.TYPE).get(ssoid);
        }
        f2b.o("StepDetailResLogic", "hasUserClickNoRemind has no record");
        return null;
    }

    public final Object j(String str, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new StepResLogic$queryDeviceName$2(str, null), continuation);
    }

    public final void k() {
        f2b.o("StepDetailResLogic", "saveDialogShowTime");
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNull(ssoid);
        if (h(ssoid) == null) {
            HashMap map = new HashMap();
            map.put(ssoid, Long.valueOf(System.currentTimeMillis()));
            ydl.i(GsonUtil.e(map));
        } else {
            HashMap mapD = GsonUtil.d(ydl.d(), String.class, String.class);
            Intrinsics.checkNotNull(mapD);
            mapD.put(ssoid, String.valueOf(System.currentTimeMillis()));
            ydl.i(GsonUtil.e(mapD));
        }
    }

    public final void l() {
        f2b.o("StepDetailResLogic", "saveUserClickNoRemind");
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNull(ssoid);
        if (i(ssoid) == null) {
            HashMap map = new HashMap();
            map.put(ssoid, Boolean.TRUE);
            ydl.g(GsonUtil.e(map));
        } else {
            HashMap mapD = GsonUtil.d(ydl.a(), String.class, Boolean.TYPE);
            Intrinsics.checkNotNull(mapD);
            mapD.put(ssoid, Boolean.TRUE);
            ydl.i(GsonUtil.e(mapD));
        }
    }
}
