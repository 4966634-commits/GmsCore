package com.heytap.health.device.tab.itemview.wearable;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$string;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.PermissionItem;
import com.heytap.health.device_pair.IDevicePairExtService;
import com.heytap.health.device_settings.impl.R$dimen;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.frg;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ow7;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.w07;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000eJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000eJ\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u000eJ\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010'\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010\u001bJ\u0017\u0010(\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010\u001bJ\u0018\u0010)\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010-R\u0017\u00100\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u0010\u0013R\u0017\u00103\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u0010\u0013R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010?\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010:R\u0016\u0010A\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010:R\u001d\u0010G\u001a\u0004\u0018\u00010B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/PermissionItem;", "Lcom/heytap/health/device/tab/itemview/wearable/a;", "", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "Lcom/oplus/aiunit/vision/w07;", "type", "Lcom/oplus/aiunit/vision/frg;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/vision/w07;)Lcom/oplus/aiunit/vision/frg;", "", "X", "()V", "Landroid/graphics/Rect;", "P", "()Landroid/graphics/Rect;", UserInfo.SEX_OTHER, "()I", "r", "Landroid/view/View;", "itemView", "J", "(Landroid/view/View;)V", "data", "J0", "(I)V", "", IDeviceEvent.FLAG_MAC, "model", "v0", "(Ljava/lang/String;Ljava/lang/String;)V", "O0", "Q0", "P0", "j", "cardSettings", "R0", "S0", "T0", "U0", "(Lcom/oplus/aiunit/vision/w07;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "M0", "(I)Z", "I", "getPadding_startend", "padding_startend", CmcdData.STREAMING_FORMAT_SS, "getDp12", "dp12", "Landroid/widget/ImageView;", "t", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "v", "tips", "w", OvulationTestRecord.Result.NEGATIVE, "x", OvulationTestRecord.Result.POSITIVE, "Lcom/heytap/health/device_pair/IDevicePairExtService;", "y", "Lkotlin/Lazy;", "I0", "()Lcom/heytap/health/device_pair/IDevicePairExtService;", "pairExtService", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPermissionItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionItem.kt\ncom/heytap/health/device/tab/itemview/wearable/PermissionItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,434:1\n1#2:435\n37#3:436\n36#3,3:437\n37#3:440\n36#3,3:441\n37#3:449\n36#3,3:450\n38#4,5:444\n*S KotlinDebug\n*F\n+ 1 PermissionItem.kt\ncom/heytap/health/device/tab/itemview/wearable/PermissionItem\n*L\n268#1:436\n268#1:437,3\n289#1:440\n289#1:441,3\n329#1:449\n329#1:450,3\n304#1:444,5\n*E\n"})
/* loaded from: classes10.dex */
public final class PermissionItem extends com.heytap.health.device.tab.itemview.wearable.a<Integer> {

    /* renamed from: r, reason: from kotlin metadata */
    public final int padding_startend;

    /* renamed from: s, reason: from kotlin metadata */
    public final int dp12;

    /* renamed from: t, reason: from kotlin metadata */
    public ImageView imageView;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView title;

    /* renamed from: v, reason: from kotlin metadata */
    public TextView tips;

    /* renamed from: w, reason: from kotlin metadata */
    public TextView negative;

    /* renamed from: x, reason: from kotlin metadata */
    public TextView positive;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy pairExtService;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/device/tab/itemview/wearable/PermissionItem$a", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            PermissionItem.this.Q();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            PermissionItem.this.Q();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/device/tab/itemview/wearable/PermissionItem$b", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements zde.f {
        public final /* synthetic */ List<String> b;

        public b(List<String> list) {
            this.b = list;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            PermissionItem.this.Q();
            Object objNavigation = u1.c().a("/watchmain/WatchService").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.devicemanager.api.WatchMainService");
            WatchMainService watchMainService = (WatchMainService) objNavigation;
            List<String> list = this.b;
            watchMainService.v3(jf8.a(), list);
            watchMainService.Q0(jf8.a(), list);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            PermissionItem.this.Q();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/device/tab/itemview/wearable/PermissionItem$c", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements zde.f {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            PermissionItem.this.Q();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            PermissionItem.this.Q();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionItem(@NotNull DeviceTabAdapterController controller) {
        super("PermissionView", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.padding_startend = jf8.a().getResources().getDimensionPixelOffset(R$dimen.device_settings_start_end_padding);
        this.dp12 = oth.a(o(), 12.0f);
        this.pairExtService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rde
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PermissionItem.N0();
            }
        });
        Z(0);
    }

    public static final void K0(PermissionItem permissionItem, int i, View view) throws SecurityException {
        permissionItem.S0(i);
    }

    public static final void L0(PermissionItem permissionItem, int i, View view) {
        permissionItem.R0(i);
    }

    public static final IDevicePairExtService N0() {
        Object objNavigation = u1.c().a("/device_pair/DevicePairExtServiceImpl").navigation();
        if (objNavigation instanceof IDevicePairExtService) {
            return (IDevicePairExtService) objNavigation;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ow7
    public /* bridge */ /* synthetic */ void I(Object obj) {
        J0(((Number) obj).intValue());
    }

    public final IDevicePairExtService I0() {
        return (IDevicePairExtService) this.pairExtService.getValue();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void J(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R$id.location_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R$id.title_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.title = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R$id.description_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tips = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R$id.negative_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.negative = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R$id.positive_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.positive = (TextView) viewFindViewById5;
    }

    public void J0(final int data) {
        String string;
        String string2;
        int i;
        IDevicePairExtService iDevicePairExtServiceI0 = I0();
        int i2 = 0;
        int iT3 = iDevicePairExtServiceI0 != null ? iDevicePairExtServiceI0.T3(data) : 0;
        String mTag = getMTag();
        String string3 = Integer.toString(data, CharsKt.checkRadix(2));
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        f2b.c(mTag, "initData cardType:" + iT3 + " data(" + data + "):" + string3);
        int i3 = R$string.lib_base_go_ignore;
        Context contextO = o();
        if (iT3 == 2) {
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_open_notifi_permission_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = R$drawable.device_settings_permission_notifications;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_read_notifi_permission_des);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = R$string.lib_base_open;
        } else if (iT3 == 4) {
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_open_notifi_permission_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = R$drawable.device_settings_permission_notifications;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.settings_open_notifi_permission_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = com.heytap.health.device_settings.impl.R$string.device_settings_oobe_go_open;
        } else if (iT3 == 8) {
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_call_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = R$drawable.device_settings_permission_call;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_call);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = R$string.lib_base_open;
        } else if (iT3 == 10) {
            i2 = R$drawable.device_settings_permission_location;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_location_new);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.location_helper_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i = R$string.lib_base_open;
        } else if (iT3 == 12) {
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_calendar_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = R$drawable.device_settings_permission_calendar;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_calendar);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = R$string.lib_base_open;
        } else if (iT3 == 14) {
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permission_contact_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = R$drawable.device_settings_permission_contact;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.settings_open_contact_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = com.heytap.health.device_settings.impl.R$string.settings_view;
            i3 = com.heytap.health.device_settings.impl.R$string.settings_state_off;
        } else if (iT3 == 16) {
            i2 = R$drawable.device_settings_permission_notifications;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.settings_cdm_permission_des);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_pair_cdm_dialog_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i = R$string.lib_base_go_setting;
        } else if (iT3 == 18) {
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_top_permissiont_p2p_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = R$drawable.device_settings_permission_p2p;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_top_permissiont_p2p);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = R$string.lib_base_open;
        } else if (iT3 != 20) {
            i = 0;
            string = "";
            string2 = string;
        } else {
            string = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_find_device_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i2 = R$drawable.device_settings_permission_finddevice;
            string2 = contextO.getString(com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_find_device_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = com.heytap.health.device_settings.impl.R$string.device_settings_permissioncard_find_device_go;
        }
        if (i2 != 0) {
            ImageView imageView = this.imageView;
            TextView textView = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageView");
                imageView = null;
            }
            imageView.setBackgroundResource(i2);
            TextView textView2 = this.tips;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tips");
                textView2 = null;
            }
            textView2.setText(string2);
            TextView textView3 = this.title;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(DBHealthReviewPlan.TITLE);
                textView3 = null;
            }
            textView3.setText(string);
            TextView textView4 = this.title;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(DBHealthReviewPlan.TITLE);
                textView4 = null;
            }
            textView4.setSelected(true);
            if (i != 0) {
                TextView textView5 = this.positive;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OvulationTestRecord.Result.POSITIVE);
                    textView5 = null;
                }
                textView5.setText(i);
                TextView textView6 = this.positive;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OvulationTestRecord.Result.POSITIVE);
                    textView6 = null;
                }
                textView6.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sde
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws SecurityException {
                        PermissionItem.K0(this.i, data, view);
                    }
                });
            } else {
                TextView textView7 = this.positive;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OvulationTestRecord.Result.POSITIVE);
                    textView7 = null;
                }
                textView7.setText("");
            }
            if (i3 == 0) {
                TextView textView8 = this.negative;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OvulationTestRecord.Result.NEGATIVE);
                } else {
                    textView = textView8;
                }
                textView.setText("");
                return;
            }
            TextView textView9 = this.negative;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OvulationTestRecord.Result.NEGATIVE);
                textView9 = null;
            }
            textView9.setText(i3);
            TextView textView10 = this.negative;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OvulationTestRecord.Result.NEGATIVE);
            } else {
                textView = textView10;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tde
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PermissionItem.L0(this.i, data, view);
                }
            });
        }
    }

    public final boolean M0(int cardSettings) {
        IDevicePairExtService iDevicePairExtServiceI0 = I0();
        return (iDevicePairExtServiceI0 != null ? iDevicePairExtServiceI0.T3(cardSettings) : 0) != 0;
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int O() {
        return R$layout.device_settings_tab_permission_item_layout;
    }

    public final void O0() {
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null) {
            return;
        }
        FragmentActivity fragmentActivityN = n();
        Intrinsics.checkNotNull(fragmentActivityN, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        new zde.d((AppCompatActivity) fragmentActivityN, 11).o((String[]) gjd.c(userDeviceInfoN0.getModel()).o2().toArray(new String[0])).n(new a()).t();
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public Rect P() {
        int i = this.padding_startend;
        return new Rect(i, 0, i, this.dp12);
    }

    public final void P0() {
        Watch watchQ;
        UserDeviceInfo userDeviceInfoN0 = n0();
        if (userDeviceInfoN0 == null) {
            return;
        }
        Object objA = gjd.a(userDeviceInfoN0);
        if (!(objA instanceof uv5)) {
            throw new RuntimeException(objA + " not is " + uv5.class.getCanonicalName());
        }
        if (((uv5) objA).S5() && (watchQ = WearOsHelper.a.q(userDeviceInfoN0.getMac())) != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(n()), null, null, new PermissionItem$requestCall$2(CompanionSdk.INSTANCE.getApiProvider().getCompanionDeviceManagerApi(), watchQ, this, userDeviceInfoN0, null), 3, null);
            return;
        }
        List<String> listR3 = gjd.c(userDeviceInfoN0.getModel()).R3();
        FragmentActivity fragmentActivityN = n();
        Intrinsics.checkNotNull(fragmentActivityN, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        new zde.d((AppCompatActivity) fragmentActivityN, 9).o((String[]) listR3.toArray(new String[0])).n(new b(listR3)).t();
    }

    public final void Q0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        FragmentActivity fragmentActivityN = n();
        Intrinsics.checkNotNull(fragmentActivityN, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        new zde.d((AppCompatActivity) fragmentActivityN, 13).o((String[]) arrayList.toArray(new String[0])).n(new c()).t();
    }

    public final void R0(int cardSettings) {
        UserDeviceInfo userDeviceInfoN0;
        String mac;
        IDevicePairExtService iDevicePairExtServiceI0;
        IDevicePairExtService iDevicePairExtServiceI02 = I0();
        int iT3 = iDevicePairExtServiceI02 != null ? iDevicePairExtServiceI02.T3(cardSettings) : 0;
        IDevicePairExtService iDevicePairExtServiceI03 = I0();
        if (iDevicePairExtServiceI03 != null) {
            iDevicePairExtServiceI03.G(iT3);
        }
        IDevicePairExtService iDevicePairExtServiceI04 = I0();
        if (iDevicePairExtServiceI04 != null) {
            cardSettings = iDevicePairExtServiceI04.z3(iT3, 2, cardSettings);
        }
        f2b.c(getMTag(), "setPermissionCardClose:" + cardSettings + ", cardType:" + iT3);
        T0(cardSettings);
        if (iT3 != 20 || (userDeviceInfoN0 = n0()) == null || (mac = userDeviceInfoN0.getMac()) == null || (iDevicePairExtServiceI0 = I0()) == null) {
            return;
        }
        iDevicePairExtServiceI0.X(mac);
    }

    public final void S0(int cardSettings) throws SecurityException {
        IDevicePairExtService iDevicePairExtServiceI0 = I0();
        int iT3 = iDevicePairExtServiceI0 != null ? iDevicePairExtServiceI0.T3(cardSettings) : 0;
        if (iT3 == 2) {
            NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
            Context contextO = o();
            Intrinsics.checkNotNull(contextO, "null cannot be cast to non-null type android.app.Activity");
            companion.l((Activity) contextO, null);
            return;
        }
        if (iT3 == 4) {
            twc.d(o());
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(n()), fw8.a.e(), null, new PermissionItem$setPermissionCardGoSettings$1(this, null), 2, null);
        } else if (iT3 == 8) {
            P0();
        } else if (iT3 == 10) {
            Q0();
        } else {
            if (iT3 != 12) {
                return;
            }
            O0();
        }
    }

    public final void T0(int cardSettings) {
        int iT3;
        Integer numQ = q();
        if (numQ != null && numQ.intValue() == cardSettings) {
            f2b.c(getMTag(), "updatePermissionCardType none");
            Integer numQ2 = q();
            if (numQ2 != null && numQ2.intValue() == 0) {
                k();
                Z(0);
                return;
            }
            return;
        }
        if (!M0(cardSettings)) {
            k();
            Z(0);
            return;
        }
        Integer numQ3 = q();
        boolean z = numQ3 != null && numQ3.intValue() == 0;
        Z(Integer.valueOf(cardSettings));
        f2b.c(getMTag(), "updatePermissionCardSettings old:" + q() + " new:" + cardSettings + " scrollToTop:" + z);
        IDevicePairExtService iDevicePairExtServiceI0 = I0();
        if (iDevicePairExtServiceI0 != null) {
            Integer numQ4 = q();
            iT3 = iDevicePairExtServiceI0.T3(numQ4 != null ? numQ4.intValue() : 0);
        } else {
            iT3 = 0;
        }
        f2b.c(getMTag(), "updatePermissionCardSettings cardType:" + iT3);
        if (iT3 == 0) {
            k();
            Z(0);
        } else {
            Q();
            if (z) {
                Y(0);
            }
        }
    }

    public final Object U0(w07 w07Var, Continuation<? super Unit> continuation) {
        List<UserDeviceInfo> listJ0 = j0();
        if (!listJ0.isEmpty()) {
            IDevicePairExtService iDevicePairExtServiceI0 = I0();
            if ((iDevicePairExtServiceI0 != null ? iDevicePairExtServiceI0.o3(listJ0) : 0) != listJ0.size()) {
                Ref.IntRef intRef = new Ref.IntRef();
                Integer numQ = q();
                intRef.element = numQ != null ? numQ.intValue() : 0;
                IDevicePairExtService iDevicePairExtServiceI02 = I0();
                intRef.element = iDevicePairExtServiceI02 != null ? iDevicePairExtServiceI02.O0(intRef.element) : intRef.element;
                f2b.c(getMTag(), "settings:" + intRef.element + " preData:" + q());
                Object objWithContext = BuildersKt.withContext(fw8.a.f(), new PermissionItem$updateTopPermissionView$3(this, intRef, null), continuation);
                return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
            }
        }
        f2b.v(getMTag(), "updateTopPermissionView isAllFamilyDevice:true");
        Object objWithContext2 = BuildersKt.withContext(fw8.a.f(), new PermissionItem$updateTopPermissionView$2(this, null), continuation);
        return objWithContext2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext2 : Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public frg V(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(n()), fw8.a.e(), null, new PermissionItem$onEvent$1(this, type, null), 2, null);
        return frg.a.a;
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void X() {
        super.X();
        ow7.m(this, null, 1, null);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void j() {
        super.j();
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.k61
    public void v0(@NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        super.v0(mac, model);
        IDevicePairExtService iDevicePairExtServiceI0 = I0();
        if (iDevicePairExtServiceI0 != null) {
            iDevicePairExtServiceI0.o0(mac);
        }
    }
}
