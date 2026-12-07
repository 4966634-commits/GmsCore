package com.heytap.health.watch.watchface.business.flexible.util;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.Postcard;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.flexible.FlexibleManagerActivity;
import com.heytap.health.watch.watchface.business.flexible.service.Task;
import com.heytap.health.watch.watchface.business.flexible.service.a;
import com.heytap.health.watch.watchface.business.flexible.util.FlexibleLaunchGuider;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.iy7;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.u51;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010$J-\u0010'\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J5\u00100\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J5\u00102\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b2\u00103JM\u00106\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b6\u00107JM\u00108\u001a\u00020\u00192\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b:\u0010.J\u001d\u0010;\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/util/FlexibleLaunchGuider;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "Lcom/oplus/aiunit/vision/dc4;", "records", "", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/util/List;)V", "", IDeviceEvent.FLAG_MAC, "H", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/content/Context;", "context", "D", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)V", "B", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/util/List;)V", "Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;", "task", "pagePath", "Lcom/alibaba/android/arouter/facade/Postcard;", "r", "(Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/android/arouter/facade/Postcard;", "q", "(Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/alibaba/android/arouter/facade/Postcard;", "", "createType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/content/Context;ILcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "packageName", "u", "(Ljava/lang/String;)Ljava/lang/String;", "pkgName", "uniqueId", "y", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;Ljava/lang/String;)V", "record", "w", "(Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Lcom/oplus/aiunit/vision/dc4;)V", "pageRouth", "v", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/alibaba/android/arouter/facade/Postcard;", "extraInfo", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/alibaba/android/arouter/facade/Postcard;", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/android/arouter/facade/Postcard;", "resPath", "previewPath", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/alibaba/android/arouter/facade/Postcard;", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/android/arouter/facade/Postcard;", CmcdData.STREAMING_FORMAT_SS, "t", "(Ljava/lang/String;Ljava/lang/String;)Lcom/alibaba/android/arouter/facade/Postcard;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexibleLaunchGuider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexibleLaunchGuider.kt\ncom/heytap/health/watch/watchface/business/flexible/util/FlexibleLaunchGuider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,441:1\n1#2:442\n*E\n"})
/* loaded from: classes2.dex */
public final class FlexibleLaunchGuider {

    @NotNull
    public static final FlexibleLaunchGuider a = new FlexibleLaunchGuider();

    public static final Unit C(Proto.DeviceInfo deviceInfo, List list, List tasks) {
        Object next;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Iterator it = tasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Task) next).getFlexibleRecordParams().getType() == 9) {
                break;
            }
        }
        Task task = (Task) next;
        if (task != null) {
            a.q(task, "/watch_face/main/FlexibleHomeActivity", deviceInfo).navigation();
        } else {
            a.k(((dc4) list.get(0)).k, ((dc4) list.get(0)).i, "/watch_face/main/FlexibleHomeActivity", deviceInfo).navigation();
        }
        return Unit.INSTANCE;
    }

    public static final Unit E(String str, List list, List tasks) {
        Object next;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Iterator it = tasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Task) next).getFlexibleRecordParams().getType() == 9) {
                break;
            }
        }
        Task task = (Task) next;
        if (task != null) {
            a.r(task, "/watch_face/main/FlexibleHomeActivity", str).navigation();
        } else {
            a.n(((dc4) list.get(0)).k, ((dc4) list.get(0)).i, "/watch_face/main/FlexibleHomeActivity", str).navigation();
        }
        return Unit.INSTANCE;
    }

    public static final Unit G(Proto.DeviceInfo deviceInfo, List list, List tasks) {
        Object next;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Iterator it = tasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Task) next).getFlexibleRecordParams().getType() == 10) {
                break;
            }
        }
        Task task = (Task) next;
        if (task != null) {
            a.q(task, "/watch_face/main/LivePhotoHomeActivity", deviceInfo).navigation();
        } else if (list.size() == 0) {
            a.s("/watch_face/main/LivePhotoStartHomeActivity", deviceInfo).navigation();
        } else {
            a.k(((dc4) list.get(0)).k, ((dc4) list.get(0)).i, "/watch_face/main/LivePhotoHomeActivity", deviceInfo).navigation();
        }
        return Unit.INSTANCE;
    }

    public static final Unit I(String str, List list, List tasks) {
        Object next;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Iterator it = tasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Task) next).getFlexibleRecordParams().getType() == 10) {
                break;
            }
        }
        Task task = (Task) next;
        if (task != null) {
            a.r(task, "/watch_face/main/LivePhotoHomeActivity", str).navigation();
        } else if (list.size() == 0) {
            a.t("/watch_face/main/LivePhotoStartHomeActivity", str).navigation();
        } else {
            a.n(((dc4) list.get(0)).k, ((dc4) list.get(0)).i, "/watch_face/main/LivePhotoHomeActivity", str).navigation();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Postcard m(FlexibleLaunchGuider flexibleLaunchGuider, String str, String str2, String str3, Proto.DeviceInfo deviceInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return flexibleLaunchGuider.k(str, str2, str3, deviceInfo);
    }

    public static /* synthetic */ Postcard p(FlexibleLaunchGuider flexibleLaunchGuider, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return flexibleLaunchGuider.n(str, str2, str3, str4);
    }

    public static final Unit x(Proto.DeviceInfo deviceInfo, dc4 dc4Var, Task task) {
        if (task != null) {
            a.q(task, "/watch_face/main/FlexibleHomeActivity", deviceInfo).navigation();
        } else {
            a.k(dc4Var.k, dc4Var.i, "/watch_face/main/FlexibleHomeActivity", deviceInfo).navigation();
        }
        return Unit.INSTANCE;
    }

    public static final Unit z(String str, Proto.DeviceInfo deviceInfo, String str2, Task task) {
        if (task != null) {
            a.q(task, str, deviceInfo).navigation();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new FlexibleLaunchGuider$skipPageForEdit$1$1$1(deviceInfo, str2, str, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public final void A(@NotNull Context context, int createType, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new FlexibleLaunchGuider$skipPageForEnter$1(createType, deviceInfo, context, null), 3, null);
    }

    public final void B(Context context, final Proto.DeviceInfo deviceInfo, final List<dc4> records) {
        boolean zA = iy7.a(deviceInfo.getDeviceMac());
        if (records.size() == 0) {
            iy7.d(deviceInfo.getDeviceMac(), true);
            m(this, null, null, "/watch_face/main/FlexibleHomeActivity", deviceInfo, 3, null).navigation();
        } else if (records.size() == 1 && !zA) {
            iy7.d(deviceInfo.getDeviceMac(), true);
            a.a.q(new Function1() { // from class: com.oplus.aiunit.vision.ix7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlexibleLaunchGuider.C(deviceInfo, records, (List) obj);
                }
            });
        } else {
            Intent intentJa = FlexibleManagerActivity.Ja(context, 9, context.getString(R$string.watch_face_flexible_watch_face), 5);
            intentJa.putExtra("bundle_device_info", deviceInfo.toByteArray());
            context.startActivity(intentJa);
        }
    }

    public final void D(Context context, final String mac, final List<dc4> records) {
        boolean zA = iy7.a(mac);
        if (records.size() == 0) {
            iy7.d(mac, true);
            p(this, null, null, "/watch_face/main/FlexibleHomeActivity", mac, 3, null).navigation();
        } else if (records.size() == 1 && !zA) {
            iy7.d(mac, true);
            a.a.q(new Function1() { // from class: com.oplus.aiunit.vision.lx7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlexibleLaunchGuider.E(mac, records, (List) obj);
                }
            });
        } else {
            Intent intentJa = FlexibleManagerActivity.Ja(context, 9, context.getString(R$string.watch_face_flexible_watch_face), 5);
            intentJa.putExtra("currentMac", mac);
            context.startActivity(intentJa);
        }
    }

    public final void F(final Proto.DeviceInfo deviceInfo, final List<dc4> records) {
        a.a.q(new Function1() { // from class: com.oplus.aiunit.vision.kx7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlexibleLaunchGuider.G(deviceInfo, records, (List) obj);
            }
        });
    }

    public final void H(final String mac, final List<dc4> records) {
        a.a.q(new Function1() { // from class: com.oplus.aiunit.vision.jx7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlexibleLaunchGuider.I(mac, records, (List) obj);
            }
        });
    }

    @NotNull
    public final Postcard k(@Nullable String packageName, @Nullable String extraInfo, @NotNull String pageRouth, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(pageRouth, "pageRouth");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return l(packageName, null, null, extraInfo, pageRouth, deviceInfo);
    }

    @NotNull
    public final Postcard l(@Nullable String packageName, @Nullable String resPath, @Nullable String previewPath, @Nullable String extraInfo, @NotNull String pageRouth, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(pageRouth, "pageRouth");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Postcard postcardWithString = s(pageRouth, deviceInfo).withString("key_flexible_package_name", packageName).withString("key_flexible_extra", extraInfo).withString("key_flexible_preview_path", previewPath).withString("key_flexible_res_path", resPath);
        Intrinsics.checkNotNullExpressionValue(postcardWithString, "withString(...)");
        return postcardWithString;
    }

    @NotNull
    public final Postcard n(@Nullable String packageName, @Nullable String extraInfo, @NotNull String pageRouth, @NotNull String mac) {
        Intrinsics.checkNotNullParameter(pageRouth, "pageRouth");
        Intrinsics.checkNotNullParameter(mac, "mac");
        return o(packageName, null, null, extraInfo, pageRouth, mac);
    }

    @NotNull
    public final Postcard o(@Nullable String packageName, @Nullable String resPath, @Nullable String previewPath, @Nullable String extraInfo, @NotNull String pageRouth, @NotNull String mac) {
        Intrinsics.checkNotNullParameter(pageRouth, "pageRouth");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Postcard postcardWithString = t(pageRouth, mac).withString("key_flexible_package_name", packageName).withString("key_flexible_extra", extraInfo).withString("key_flexible_preview_path", previewPath).withString("key_flexible_res_path", resPath);
        Intrinsics.checkNotNullExpressionValue(postcardWithString, "withString(...)");
        return postcardWithString;
    }

    public final Postcard q(Task task, String pagePath, Proto.DeviceInfo deviceInfo) {
        return l(task.getFlexibleRecordParams().getPackageName(), task.getFlexibleRecordParams().getResPath(), task.getFlexibleRecordParams().getPreviewPath(), task.getFlexibleRecordParams().getConfigData(), pagePath, deviceInfo);
    }

    public final Postcard r(Task task, String pagePath, String mac) {
        return o(task.getFlexibleRecordParams().getPackageName(), task.getFlexibleRecordParams().getResPath(), task.getFlexibleRecordParams().getPreviewPath(), task.getFlexibleRecordParams().getConfigData(), pagePath, mac);
    }

    @NotNull
    public final Postcard s(@NotNull String pageRouth, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(pageRouth, "pageRouth");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Postcard postcardWithByteArray = u1.c().a(pageRouth).withString("currentMac", deviceInfo.getDeviceMac()).withByteArray("bundle_device_info", deviceInfo.toByteArray());
        Intrinsics.checkNotNullExpressionValue(postcardWithByteArray, "withByteArray(...)");
        return postcardWithByteArray;
    }

    @NotNull
    public final Postcard t(@NotNull String pageRouth, @NotNull String mac) {
        Intrinsics.checkNotNullParameter(pageRouth, "pageRouth");
        Intrinsics.checkNotNullParameter(mac, "mac");
        u51 u51VarK = onp.l().k(mac);
        if (u51VarK != null) {
            Postcard postcardWithByteArray = u1.c().a(pageRouth).withString("currentMac", mac).withByteArray("bundle_device_info", u51VarK.h().toByteArray());
            Intrinsics.checkNotNull(postcardWithByteArray);
            return postcardWithByteArray;
        }
        Postcard postcardWithString = u1.c().a(pageRouth).withString("currentMac", mac);
        Intrinsics.checkNotNull(postcardWithString);
        return postcardWithString;
    }

    @Nullable
    public final String u(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (StringsKt.startsWith$default(packageName, "com.heytap.wearable.enginewf.creation.album", false, 2, (Object) null)) {
            return "/watch_face/main/FlexibleHomeActivity";
        }
        if (StringsKt.startsWith$default(packageName, "com.heytap.wearable.enginewf.creation.livephoto", false, 2, (Object) null)) {
            return "/watch_face/main/LivePhotoHomeActivity";
        }
        return null;
    }

    @NotNull
    public final Postcard v(@NotNull String pageRouth, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(pageRouth, "pageRouth");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        return l(null, null, null, null, pageRouth, deviceInfo);
    }

    public final void w(@NotNull final Proto.DeviceInfo deviceInfo, @NotNull final dc4 record) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(record, "record");
        a aVar = a.a;
        String uniqueFlag = record.b;
        Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
        aVar.s(uniqueFlag, new Function1() { // from class: com.oplus.aiunit.vision.nx7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlexibleLaunchGuider.x(deviceInfo, record, (Task) obj);
            }
        });
    }

    public final void y(@NotNull Context context, @NotNull final Proto.DeviceInfo deviceInfo, @NotNull final String pkgName, @NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        final String strU = u(pkgName);
        if (strU != null) {
            a.a.s(uniqueId, new Function1() { // from class: com.oplus.aiunit.vision.mx7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlexibleLaunchGuider.z(strU, deviceInfo, pkgName, (Task) obj);
                }
            });
        }
    }
}
