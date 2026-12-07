package com.heytap.health.device.tab.itemview.wearable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.DeviceWatchFaceItem;
import com.heytap.health.device.tab.watchface.IBandFaceService;
import com.heytap.health.device.tab.watchface.WatchFaceAdapter;
import com.heytap.health.device.tab.watchface.a;
import com.heytap.health.device.tab.watchface.c;
import com.heytap.health.device_settings.impl.R$dimen;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchface.WatchFaceApi;
import com.oplus.aiunit.vision.ExtraInfo;
import com.oplus.aiunit.vision.ayo;
import com.oplus.aiunit.vision.bgd;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.frg;
import com.oplus.aiunit.vision.ih2;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.zji;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0001d\b\u0007\u0018\u0000 h2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00012\u00020\u0005:\u0001:B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\fJ\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\fJ\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\fJ\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020-H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0014¢\u0006\u0004\b3\u00104J#\u00105\u001a\u00020\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b5\u00106J%\u0010:\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00032\f\u00109\u001a\b\u0012\u0004\u0012\u00020807H\u0016¢\u0006\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010=R\u0014\u0010A\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010P\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR)\u0010X\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR&\u0010[\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00150\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010OR\u001d\u0010c\u001a\u0004\u0018\u00010^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006i"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/DeviceWatchFaceItem;", "Lcom/oplus/aiunit/vision/k61;", "", "", "Lcom/heytap/health/device/tab/watchface/b;", "Lcom/oplus/aiunit/vision/bgd;", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "", "U0", "()V", "S0", "T0", "reason", IDeviceEvent.FLAG_MAC, "newData", "X0", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/device/tab/watchface/b;)V", "data", "", "K0", "(Lcom/heytap/health/device/tab/watchface/b;)Ljava/util/List;", Constants.KEY_WEB_URL, "R0", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/w07;", "type", "", "K", "(Lcom/oplus/aiunit/vision/w07;)Z", "Lcom/oplus/aiunit/vision/frg;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/vision/w07;)Lcom/oplus/aiunit/vision/frg;", "Landroid/graphics/Rect;", "P", "()Landroid/graphics/Rect;", "B0", "model", "v0", "(Ljava/lang/String;Ljava/lang/String;)V", "s0", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "", UserInfo.SEX_OTHER, "()I", "r", "Landroid/view/View;", "itemView", "J", "(Landroid/view/View;)V", "N0", "(Ljava/util/Map;)V", "", "Lcom/oplus/aiunit/vision/zji;", "simpleWatchFaceBeans", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/heytap/health/watchface/WatchFaceApi;", "Lcom/heytap/health/watchface/WatchFaceApi;", "mNavigation", CmcdData.STREAMING_FORMAT_SS, "I", "padding_startend", "t", "dp12", "Landroidx/recyclerview/widget/RecyclerView;", "u", "Landroidx/recyclerview/widget/RecyclerView;", "mRvWatchFace", "Landroid/widget/TextView;", "v", "Landroid/widget/TextView;", "mTvTitle", "w", "mTvEdit", "x", "Z", "isForceUpdateWachFace", "y", "bandFaceRegistered", "Landroidx/lifecycle/MutableLiveData;", "z", "Landroidx/lifecycle/MutableLiveData;", "M0", "()Landroidx/lifecycle/MutableLiveData;", "wfLivedata", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/Map;", "previewContentKeysByMac", "B", "forcePreviewRebind", "Lcom/heytap/health/device/tab/watchface/IBandFaceService;", "C", "Lkotlin/Lazy;", "L0", "()Lcom/heytap/health/device/tab/watchface/IBandFaceService;", "mBandFaceService", "com/heytap/health/device/tab/itemview/wearable/DeviceWatchFaceItem$b", "D", "Lcom/heytap/health/device/tab/itemview/wearable/DeviceWatchFaceItem$b;", "mBandFaceList", ExifInterface.LONGITUDE_EAST, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceWatchFaceItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceWatchFaceItem.kt\ncom/heytap/health/device/tab/itemview/wearable/DeviceWatchFaceItem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,458:1\n1869#2,2:459\n1869#2,2:461\n1869#2,2:463\n1869#2,2:465\n*S KotlinDebug\n*F\n+ 1 DeviceWatchFaceItem.kt\ncom/heytap/health/device/tab/itemview/wearable/DeviceWatchFaceItem\n*L\n119#1:459,2\n210#1:461,2\n442#1:463,2\n443#1:465,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceWatchFaceItem extends k61<Map<String, com.heytap.health.device.tab.watchface.b>> implements bgd {

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Map<String, List<String>> previewContentKeysByMac;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean forcePreviewRebind;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBandFaceService;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final b mBandFaceList;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final WatchFaceApi mNavigation;

    /* renamed from: s, reason: from kotlin metadata */
    public final int padding_startend;

    /* renamed from: t, reason: from kotlin metadata */
    public final int dp12;

    /* renamed from: u, reason: from kotlin metadata */
    public RecyclerView mRvWatchFace;

    /* renamed from: v, reason: from kotlin metadata */
    public TextView mTvTitle;

    /* renamed from: w, reason: from kotlin metadata */
    public TextView mTvEdit;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isForceUpdateWachFace;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean bandFaceRegistered;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Map<String, com.heytap.health.device.tab.watchface.b>> wfLivedata;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/DeviceWatchFaceItem$a;", "", "<init>", "()V", "", "model", "", "f", "(Ljava/lang/String;)F", "Landroid/util/Pair;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Landroid/util/Pair;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device.tab.itemview.wearable.DeviceWatchFaceItem$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final ExtraInfo g(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.g7();
        }

        public static final boolean i(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.F7();
        }

        public static final boolean j(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.j8() || applyMode.I7();
        }

        public static final boolean k(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.M7();
        }

        public static final boolean l(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.i8();
        }

        public final float f(@NotNull String model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ExtraInfo extraInfo = (ExtraInfo) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.u66
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceWatchFaceItem.Companion.g((DeviceModel) obj);
                }
            });
            if (extraInfo != null && extraInfo.getHeightPixel() > 0) {
                return extraInfo.getWidthPixel() / extraInfo.getHeightPixel();
            }
            return 0.0f;
        }

        @NotNull
        public final Pair<Float, Float> h(@NotNull String model) {
            float f;
            float f2;
            Intrinsics.checkNotNullParameter(model, "model");
            if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.q66
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeviceWatchFaceItem.Companion.i((DeviceModel) obj));
                }
            })).booleanValue()) {
                f2 = 72.0f;
                f = 143.0f;
            } else {
                if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.r66
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DeviceWatchFaceItem.Companion.j((DeviceModel) obj));
                    }
                })).booleanValue()) {
                    f = 140.48f;
                } else if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.s66
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DeviceWatchFaceItem.Companion.k((DeviceModel) obj));
                    }
                })).booleanValue()) {
                    f2 = 92.0f;
                    f = 92.0f;
                } else {
                    f = ((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.t66
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(DeviceWatchFaceItem.Companion.l((DeviceModel) obj));
                        }
                    })).booleanValue() ? 96.9305f : 107.333f;
                }
                f2 = 84.0f;
            }
            return new Pair<>(Float.valueOf(f2), Float.valueOf(f));
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/device/tab/itemview/wearable/DeviceWatchFaceItem$b", "Lcom/heytap/health/device/tab/watchface/a;", "", IDeviceEvent.FLAG_MAC, "deviceId", "", "Lcom/heytap/health/device/tab/watchface/a$a;", "simpleWatchFaceBeans", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.heytap.health.device.tab.watchface.a {
        public b() {
            super(0, 0);
        }

        @Override // com.heytap.health.device.tab.watchface.a
        public void a(String mac, String deviceId, List<a.C0341a> simpleWatchFaceBeans) {
            f2b.c(DeviceWatchFaceItem.this.getMTag(), "[onWfChanged] mac:" + mac + " deviceId:" + deviceId + " --> " + simpleWatchFaceBeans);
            if (mac == null || mac.length() == 0 || simpleWatchFaceBeans == null) {
                return;
            }
            com.heytap.health.device.tab.watchface.b bVar = new com.heytap.health.device.tab.watchface.b();
            bVar.c(simpleWatchFaceBeans);
            DeviceWatchFaceItem.this.X0("updateBandFace", mac, bVar);
        }

        @Override // com.heytap.health.device.tab.watchface.a
        public void b(String mac, String deviceId) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceWatchFaceItem(@NotNull DeviceTabAdapterController controller) {
        super("DeviceWatchFaceView", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        Object objNavigation = u1.c().a("/watch_face/getCurrentPreview").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.watchface.WatchFaceApi");
        this.mNavigation = (WatchFaceApi) objNavigation;
        this.padding_startend = jf8.a().getResources().getDimensionPixelOffset(R$dimen.device_settings_start_end_padding);
        this.dp12 = oth.a(o(), 12.0f);
        this.isForceUpdateWachFace = true;
        this.wfLivedata = new MutableLiveData<>();
        this.previewContentKeysByMac = new LinkedHashMap();
        this.mBandFaceService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n66
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceWatchFaceItem.Q0();
            }
        });
        this.mBandFaceList = new b();
        Z(new LinkedHashMap());
    }

    public static final void O0(DeviceWatchFaceItem deviceWatchFaceItem, View view) {
        UserDeviceInfo userDeviceInfoN0 = deviceWatchFaceItem.n0();
        if (userDeviceInfoN0 == null) {
            f2b.g(deviceWatchFaceItem.getMTag(), "mTvEdit onclick device is null");
            return;
        }
        WatchFaceApi watchFaceApi = deviceWatchFaceItem.mNavigation;
        Context contextO = deviceWatchFaceItem.o();
        Intrinsics.checkNotNull(contextO, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        watchFaceApi.C2((AppCompatActivity) contextO, userDeviceInfoN0.getMac(), userDeviceInfoN0.getBleMac(), userDeviceInfoN0.getConnectionState(), 0, "");
    }

    public static final boolean P0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return (!applyInfo.v8() || applyInfo.M() || applyInfo.g9()) ? false : true;
    }

    public static final IBandFaceService Q0() {
        Object objNavigation = u1.c().a("/band/bandface/BandfaceServiceImpl").navigation();
        if (objNavigation instanceof IBandFaceService) {
            return (IBandFaceService) objNavigation;
        }
        return null;
    }

    public static final boolean V0(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7();
    }

    public static final boolean W0(UserDeviceInfo userDeviceInfo, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return (!applyInfo.S5() || applyInfo.a9()) ? userDeviceInfo.isConnect() : userDeviceInfo.isConnectByOppo() && userDeviceInfo.isConnectedByWearosBT();
    }

    public static final void Y0(DeviceWatchFaceItem deviceWatchFaceItem, String str, String str2, com.heytap.health.device.tab.watchface.b bVar) {
        Map<String, com.heytap.health.device.tab.watchface.b> mapQ = deviceWatchFaceItem.q();
        if (mapQ == null) {
            f2b.g(deviceWatchFaceItem.getMTag(), "updateFaceData reason:" + str2 + " data is null");
            return;
        }
        d61<?> d61VarM0 = deviceWatchFaceItem.m0();
        if (!TextUtils.equals(d61VarM0 != null ? d61VarM0.getCurrDeviceMac() : null, str)) {
            f2b.g(deviceWatchFaceItem.getMTag(), "updateFaceData reason:" + str2 + " notCurrDevice");
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(mapQ.get(str), bVar);
        List<String> listK0 = deviceWatchFaceItem.K0(bVar);
        boolean zAreEqual2 = Intrinsics.areEqual(deviceWatchFaceItem.previewContentKeysByMac.get(str), listK0);
        f2b.c(deviceWatchFaceItem.getMTag(), "updateFaceData reason:" + str2 + " mac:" + str + " urlEquals:" + zAreEqual + " contentEquals:" + zAreEqual2 + " newData:" + bVar);
        if (zAreEqual && zAreEqual2) {
            return;
        }
        deviceWatchFaceItem.forcePreviewRebind = zAreEqual;
        mapQ.put(str, bVar);
        deviceWatchFaceItem.previewContentKeysByMac.put(str, listK0);
        deviceWatchFaceItem.wfLivedata.postValue(mapQ);
        deviceWatchFaceItem.Q();
    }

    @Override // com.oplus.aiunit.vision.k61
    public void B0() {
        super.B0();
        final UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null) {
            return;
        }
        if (((Boolean) ur5.b(userDeviceInfoN0).a(new Function1() { // from class: com.oplus.aiunit.vision.p66
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceWatchFaceItem.W0(userDeviceInfoN0, (uv5) obj));
            }
        })).booleanValue()) {
            this.isForceUpdateWachFace = true;
        }
        if (getActivate() && UserDeviceInfo.isConnected(userDeviceInfoN0.getConnectionState())) {
            U0();
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void J(@NotNull View itemView) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R$id.rv_device_face_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mRvWatchFace = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R$id.tv_device_myface_edit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mTvEdit = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R$id.tv_device_myface);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mTvTitle = (TextView) viewFindViewById3;
        TextView textView = this.mTvEdit;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvEdit");
            textView = null;
        }
        ih2.b(textView);
        TextView textView3 = this.mTvEdit;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvEdit");
        } else {
            textView2 = textView3;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l66
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceWatchFaceItem.O0(this.i, view);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ow7
    public boolean K(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        d61<?> d61VarM0 = m0();
        if (d61VarM0 == null || !d61VarM0.e() || h0(d61VarM0.a().c())) {
            return true;
        }
        return !((Boolean) ur5.b(d61VarM0.a().c()).a(new Function1() { // from class: com.oplus.aiunit.vision.o66
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceWatchFaceItem.P0((uv5) obj));
            }
        })).booleanValue();
    }

    public final List<String> K0(com.heytap.health.device.tab.watchface.b data) {
        ArrayList arrayList = new ArrayList();
        List<zji> listB = data.b();
        if (listB != null) {
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(R0(((zji) it.next()).a()));
            }
        }
        List<a.C0341a> listA = data.a();
        if (listA != null) {
            Iterator<T> it2 = listA.iterator();
            while (it2.hasNext()) {
                arrayList.add(R0(((a.C0341a) it2.next()).a()));
            }
        }
        return arrayList;
    }

    public final IBandFaceService L0() {
        return (IBandFaceService) this.mBandFaceService.getValue();
    }

    @NotNull
    public final MutableLiveData<Map<String, com.heytap.health.device.tab.watchface.b>> M0() {
        return this.wfLivedata;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x010e  */
    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: N0, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void I(@NotNull Map<String, com.heytap.health.device.tab.watchface.b> data) {
        float f;
        float fD;
        int iA;
        Intrinsics.checkNotNullParameter(data, "data");
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null) {
            f2b.g(getMTag(), "initData device is null");
            return;
        }
        View viewU = u();
        TextView textView = this.mTvTitle;
        RecyclerView recyclerView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
            textView = null;
        }
        TextView textView2 = this.mTvEdit;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvEdit");
            textView2 = null;
        }
        x0(viewU, textView, textView2);
        String mac = userDeviceInfoN0.getMac();
        String model = userDeviceInfoN0.getModel();
        com.heytap.health.device.tab.watchface.b bVar = data.get(mac);
        LinkedList linkedList = new LinkedList();
        if (bVar != null) {
            List<a.C0341a> listA = bVar.a();
            List<zji> listB = bVar.b();
            if (!bwa.a(listA)) {
                iA = oth.a(BaseApplication.a(), 4.0f);
                for (a.C0341a c0341a : listA) {
                    c cVar = new c();
                    cVar.f(c0341a);
                    cVar.i(iA);
                    linkedList.add(cVar);
                }
                f = 0.0f;
                fD = 0.0f;
            } else if (bwa.a(listB)) {
                f = 0.0f;
                fD = 0.0f;
                iA = 0;
            } else {
                Companion companion = INSTANCE;
                Intrinsics.checkNotNull(model);
                Pair<Float, Float> pairH = companion.h(model);
                iA = 0;
                fD = 0.0f;
                for (zji zjiVar : listB) {
                    c cVar2 = new c();
                    cVar2.k(zjiVar);
                    if (iA == 0) {
                        Context contextO = o();
                        Object first = pairH.first;
                        Intrinsics.checkNotNullExpressionValue(first, "first");
                        iA = WatchFaceAdapter.u(contextO, ((Number) first).floatValue(), zjiVar.d(), zjiVar.b());
                    }
                    int i = iA;
                    try {
                        fD = zjiVar.d() / zjiVar.c();
                    } catch (Exception e) {
                        f2b.g(getMTag(), "watchface onBindViewHolder error!!!" + e.getMessage());
                    }
                    cVar2.i(i);
                    cVar2.j(fD);
                    linkedList.add(cVar2);
                    iA = i;
                }
                f = 0.0f;
            }
        }
        if (iA == 0) {
            iA = oth.a(BaseApplication.a(), 4.0f);
        }
        if (bwa.a(linkedList)) {
            Companion companion2 = INSTANCE;
            Intrinsics.checkNotNull(model);
            float f2 = companion2.f(model);
            if (f2 > f) {
                fD = f2;
            }
            for (int i2 = 0; i2 < 3; i2++) {
                c cVar3 = new c();
                cVar3.i(iA);
                cVar3.j(fD);
                linkedList.add(cVar3);
            }
        }
        c cVar4 = new c();
        cVar4.h("url_more");
        cVar4.i(iA);
        cVar4.j(fD);
        linkedList.add(cVar4);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).g(model);
        }
        f2b.o(getMTag(), "updateWatchFace faceBeans:" + linkedList);
        RecyclerView recyclerView2 = this.mRvWatchFace;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
            recyclerView2 = null;
        }
        if (recyclerView2.getItemAnimator() != null) {
            RecyclerView recyclerView3 = this.mRvWatchFace;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
                recyclerView3 = null;
            }
            recyclerView3.setItemAnimator(null);
        }
        RecyclerView recyclerView4 = this.mRvWatchFace;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
            recyclerView4 = null;
        }
        if (recyclerView4.getLayoutManager() == null) {
            RecyclerView recyclerView5 = this.mRvWatchFace;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
                recyclerView5 = null;
            }
            recyclerView5.setLayoutManager(new LinearLayoutManager(o(), 0, false));
        }
        RecyclerView recyclerView6 = this.mRvWatchFace;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
            recyclerView6 = null;
        }
        if (recyclerView6.getItemDecorationCount() <= 0) {
            RecyclerView recyclerView7 = this.mRvWatchFace;
            if (recyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
                recyclerView7 = null;
            }
            recyclerView7.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.heytap.health.device.tab.itemview.wearable.DeviceWatchFaceItem$initData$1

                /* renamed from: a, reason: from kotlin metadata */
                public final int padding = oth.a(BaseApplication.a(), 6.0f);

                /* renamed from: b, reason: from kotlin metadata */
                public final int padding_startend = oth.a(BaseApplication.a(), 10.0f);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childLayoutPosition = parent.getChildLayoutPosition(view);
                    if (childLayoutPosition == 0) {
                        outRect.left = this.padding_startend;
                        outRect.right = this.padding;
                        return;
                    }
                    if (parent.getAdapter() == null || childLayoutPosition != r4.getJ() - 1) {
                        outRect.right = this.padding;
                    } else {
                        outRect.right = this.padding_startend;
                    }
                    outRect.left = 0;
                }
            });
        }
        RecyclerView recyclerView8 = this.mRvWatchFace;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
            recyclerView8 = null;
        }
        RecyclerView.Adapter adapter = recyclerView8.getAdapter();
        if (adapter == null) {
            WatchFaceAdapter watchFaceAdapter = new WatchFaceAdapter(userDeviceInfoN0, linkedList);
            RecyclerView recyclerView9 = this.mRvWatchFace;
            if (recyclerView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
            } else {
                recyclerView = recyclerView9;
            }
            recyclerView.setAdapter(watchFaceAdapter);
            return;
        }
        if (adapter instanceof WatchFaceAdapter) {
            WatchFaceAdapter watchFaceAdapter2 = (WatchFaceAdapter) adapter;
            watchFaceAdapter2.D(userDeviceInfoN0);
            if (watchFaceAdapter2.A(linkedList)) {
                RecyclerView recyclerView10 = this.mRvWatchFace;
                if (recyclerView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRvWatchFace");
                } else {
                    recyclerView = recyclerView10;
                }
                recyclerView.scrollToPosition(0);
            } else if (this.forcePreviewRebind) {
                watchFaceAdapter2.notifyDataSetChanged();
            }
            this.forcePreviewRebind = false;
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int O() {
        return R$layout.device_settings_viewholder_deviceface;
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public Rect P() {
        int i = this.padding_startend;
        return new Rect(i, 0, i, 0);
    }

    public final String R0(String url) {
        if (url == null || url.length() == 0) {
            return "";
        }
        File file = new File(url);
        if (!file.isFile()) {
            return url;
        }
        return url + "@" + file.lastModified() + ":" + file.length();
    }

    public final void S0() {
        IBandFaceService iBandFaceServiceL0 = L0();
        if (iBandFaceServiceL0 == null) {
            f2b.g(getMTag(), "registerBandFace service is null");
        } else {
            if (this.bandFaceRegistered) {
                return;
            }
            iBandFaceServiceL0.q2(this.mBandFaceList);
            this.bandFaceRegistered = true;
        }
    }

    public final void T0() {
        if (this.bandFaceRegistered) {
            IBandFaceService iBandFaceServiceL0 = L0();
            if (iBandFaceServiceL0 != null) {
                iBandFaceServiceL0.V1(this.mBandFaceList);
            }
            this.bandFaceRegistered = false;
        }
    }

    public final void U0() {
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null) {
            f2b.g(getMTag(), "curr select device not is null");
            return;
        }
        if (((Boolean) ur5.b(userDeviceInfoN0).a(new Function1() { // from class: com.oplus.aiunit.vision.m66
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DeviceWatchFaceItem.V0((uv5) obj));
            }
        })).booleanValue() && UserDeviceInfo.isConnected(userDeviceInfoN0.getConnectionState())) {
            IBandFaceService iBandFaceServiceL0 = L0();
            if (iBandFaceServiceL0 == null) {
                f2b.g(getMTag(), "updateBandFace service is null");
            } else {
                iBandFaceServiceL0.U(n(), userDeviceInfoN0.getMac(), userDeviceInfoN0.getDeviceUniqueId());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public frg V(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<T> it = j0().iterator();
        while (it.hasNext()) {
            ayo.f(((UserDeviceInfo) it.next()).getMac(), this);
        }
        U0();
        ayo.e(this.isForceUpdateWachFace);
        this.isForceUpdateWachFace = false;
        return frg.b.a;
    }

    public final void X0(final String reason, final String mac, final com.heytap.health.device.tab.watchface.b newData) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.k66
            @Override // java.lang.Runnable
            public final void run() {
                DeviceWatchFaceItem.Y0(this.i, mac, reason, newData);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bgd
    public void a(@NotNull String mac, @NotNull List<zji> simpleWatchFaceBeans) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(simpleWatchFaceBeans, "simpleWatchFaceBeans");
        com.heytap.health.device.tab.watchface.b bVar = new com.heytap.health.device.tab.watchface.b();
        bVar.d(simpleWatchFaceBeans);
        X0("updateWatchFace", mac, bVar);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void i() {
        super.i();
        S0();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void j() {
        super.j();
        Iterator<T> it = j0().iterator();
        while (it.hasNext()) {
            ayo.a(((UserDeviceInfo) it.next()).getMac());
        }
        T0();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 7;
    }

    @Override // com.oplus.aiunit.vision.k61
    public void s0() {
        String mac;
        super.s0();
        this.isForceUpdateWachFace = true;
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null || (mac = userDeviceInfoN0.getMac()) == null) {
            mac = "";
        }
        ayo.d(mac);
    }

    @Override // com.oplus.aiunit.vision.k61
    public void v0(@NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        super.v0(mac, model);
        ayo.g(model, mac);
    }
}
