package com.heytap.health.watchpair.keepalivesettings;

import android.annotation.SuppressLint;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.keepalivesettings.KeepAliveSettingUtil;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0007H\u0087@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010!\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u001fH\u0002¢\u0006\u0004\b!\u0010\"J0\u0010(\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00072\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00040$¢\u0006\u0002\b&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0007¢\u0006\u0004\b+\u0010\u0013J\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0007¢\u0006\u0004\b-\u0010.J'\u00100\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\u0006\u0010*\u001a\u00020\nH\u0007¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\nH\u0007¢\u0006\u0004\b3\u0010\u0013J'\u00107\u001a\u00020\n2\u0006\u00104\u001a\u00020\n2\u0006\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u00101J/\u00109\u001a\u00020\n2\u0006\u00104\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010>\u001a\u00020\n2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;H\u0007¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0007¢\u0006\u0004\bB\u0010AJ\u0017\u0010C\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0007H\u0007¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0007¢\u0006\u0004\bE\u0010AJ\u0017\u0010F\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0007¢\u0006\u0004\bF\u0010AR(\u0010M\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010\u0018\u0012\u0004\bL\u0010\u0003\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR(\u0010S\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bN\u0010+\u0012\u0004\bR\u0010\u0003\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010\u000eRC\u0010[\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040U0Tj\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040U`V8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZRo\u0010`\u001aV\u0012\u0004\u0012\u00020\n\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040]\u0012\u0006\u0012\u0004\u0018\u00010\u00010\\0Tj*\u0012\u0004\u0012\u00020\n\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040]\u0012\u0006\u0012\u0004\u0018\u00010\u00010\\`V8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010X\u001a\u0004\b_\u0010Z¨\u0006a"}, d2 = {"Lcom/heytap/health/watchpair/keepalivesettings/KeepAliveSettingUtil;", "", "<init>", "()V", "", "v", "()Z", "", "B", "()Ljava/lang/String;", "", "cardType", "", "R", "(I)V", "", "G", "(I)J", UserInfo.SEX_FEMALE, "(I)I", "x", "(I)Z", "w", IDeviceEvent.FLAG_MAC, "J", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "model", "u", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tag", "featureId", "", "permissions", "M", "(Ljava/lang/String;I[Ljava/lang/String;)Z", "logStr", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/uv5;", "Lkotlin/ExtensionFunctionType;", "block", "U", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Z", "cardSettings", "I", "cardFlag", "H", "(II)I", "cardState", "S", "(III)I", "permissinCardSettings", "z", "value", TypedValues.CycleType.S_WAVE_OFFSET, "mask", "y", "setBit", ExifInterface.GPS_DIRECTION_TRUE, "(IIII)I", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfos", "C", "(Ljava/util/List;)I", "P", "(Ljava/lang/String;)V", "N", "K", "(Ljava/lang/String;)Z", "Q", UserInfo.SEX_OTHER, "b", "getCHECK_TIME", "()J", "setCHECK_TIME", "(J)V", "getCHECK_TIME$annotations", "CHECK_TIME", "c", "getCHECK_COUNT", "()I", "setCHECK_COUNT", "getCHECK_COUNT$annotations", "CHECK_COUNT", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "d", "Lkotlin/Lazy;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Ljava/util/LinkedHashMap;", "cardMap", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "e", ExifInterface.LONGITUDE_EAST, "menuMoreRedPointMap", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"InlinedApi", "ObsoleteSdkInt"})
@SourceDebugExtension({"SMAP\nKeepAliveSettingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepAliveSettingUtil.kt\ncom/heytap/health/watchpair/keepalivesettings/KeepAliveSettingUtil\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n351#2,11:467\n216#3,2:478\n37#4:480\n36#4,3:481\n1#5:484\n*S KotlinDebug\n*F\n+ 1 KeepAliveSettingUtil.kt\ncom/heytap/health/watchpair/keepalivesettings/KeepAliveSettingUtil\n*L\n209#1:467,11\n309#1:478,2\n151#1:480\n151#1:481,3\n*E\n"})
/* loaded from: classes2.dex */
public final class KeepAliveSettingUtil {

    @NotNull
    public static final KeepAliveSettingUtil a = new KeepAliveSettingUtil();

    /* renamed from: b, reason: from kotlin metadata */
    public static long CHECK_TIME = 86400000;

    /* renamed from: c, reason: from kotlin metadata */
    public static int CHECK_COUNT = 3;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy cardMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tja
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KeepAliveSettingUtil.m();
        }
    });

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy menuMoreRedPointMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vja
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KeepAliveSettingUtil.L();
        }
    });

    @JvmStatic
    public static final int C(@NotNull List<? extends UserDeviceInfo> deviceInfos) {
        Intrinsics.checkNotNullParameter(deviceInfos, "deviceInfos");
        if (deviceInfos.isEmpty()) {
            return -1;
        }
        int i = 0;
        for (final UserDeviceInfo userDeviceInfo : deviceInfos) {
            if (((Boolean) ur5.d(userDeviceInfo.getMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.aka
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(KeepAliveSettingUtil.D(userDeviceInfo, (uv5) obj));
                }
            })).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final boolean D(UserDeviceInfo userDeviceInfo, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        if (userDeviceInfo != null) {
            return applyInfo.e9();
        }
        return false;
    }

    @JvmStatic
    public static final int H(int cardType, int cardFlag) {
        KeepAliveSettingUtil keepAliveSettingUtil = a;
        if (keepAliveSettingUtil.A().keySet().contains(Integer.valueOf(cardType))) {
            return keepAliveSettingUtil.y(cardFlag, cardType, 3);
        }
        return 0;
    }

    @JvmStatic
    public static final int I(int cardSettings) {
        for (Integer num : a.A().keySet()) {
            Intrinsics.checkNotNullExpressionValue(num, "next(...)");
            int iIntValue = num.intValue();
            if (H(iIntValue, cardSettings) == 1) {
                return iIntValue;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0089 -> B:28:0x008c). Please report as a decompilation issue!!! */
    @JvmStatic
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object J(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        KeepAliveSettingUtil$hasMenuMoreRedPoint$1 keepAliveSettingUtil$hasMenuMoreRedPoint$1;
        String str2;
        Iterator<Map.Entry<Integer, Function2<String, Continuation<? super Boolean>, Object>>> it;
        if (continuation instanceof KeepAliveSettingUtil$hasMenuMoreRedPoint$1) {
            keepAliveSettingUtil$hasMenuMoreRedPoint$1 = (KeepAliveSettingUtil$hasMenuMoreRedPoint$1) continuation;
            int i = keepAliveSettingUtil$hasMenuMoreRedPoint$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                keepAliveSettingUtil$hasMenuMoreRedPoint$1.label = i - Integer.MIN_VALUE;
            } else {
                keepAliveSettingUtil$hasMenuMoreRedPoint$1 = new KeepAliveSettingUtil$hasMenuMoreRedPoint$1(continuation);
            }
        }
        Object obj = keepAliveSettingUtil$hasMenuMoreRedPoint$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = keepAliveSettingUtil$hasMenuMoreRedPoint$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (str.length() == 0 || K(str)) {
                return Boxing.boxBoolean(false);
            }
            str2 = str;
            it = a.E().entrySet().iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) keepAliveSettingUtil$hasMenuMoreRedPoint$1.L$1;
            String str3 = (String) keepAliveSettingUtil$hasMenuMoreRedPoint$1.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                return Boxing.boxBoolean(true);
            }
            str2 = str3;
            if (it.hasNext()) {
                return Boxing.boxBoolean(false);
            }
            Map.Entry<Integer, Function2<String, Continuation<? super Boolean>, Object>> next = it.next();
            Function2<String, Continuation<? super Boolean>, Object> value = next.getValue();
            keepAliveSettingUtil$hasMenuMoreRedPoint$1.L$0 = str2;
            keepAliveSettingUtil$hasMenuMoreRedPoint$1.L$1 = it;
            keepAliveSettingUtil$hasMenuMoreRedPoint$1.L$2 = SpillingKt.nullOutSpilledVariable(next);
            keepAliveSettingUtil$hasMenuMoreRedPoint$1.label = 1;
            Object objInvoke = value.invoke(str2, keepAliveSettingUtil$hasMenuMoreRedPoint$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str2;
            obj = objInvoke;
            if (!((Boolean) obj).booleanValue()) {
            }
        }
    }

    @JvmStatic
    public static final boolean K(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return hnh.m("SpKeyKeepAliveSettings").h("SpKeyMenuMoreRedPointDismissed" + mac, false);
    }

    public static final LinkedHashMap L() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(1, new KeepAliveSettingUtil$menuMoreRedPointMap$2$1$1(null));
        linkedHashMap.put(2, new KeepAliveSettingUtil$menuMoreRedPointMap$2$1$2(null));
        return linkedHashMap;
    }

    @JvmStatic
    public static final void N(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnh.m("SpKeyKeepAliveSettings").H("SpKeyFindDeviceTipDismissed" + mac);
    }

    @JvmStatic
    public static final void O(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnh.m("SpKeyKeepAliveSettings").H("SpKeyMenuMoreRedPointDismissed" + mac);
    }

    @JvmStatic
    public static final void P(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnh.m("SpKeyKeepAliveSettings").D("SpKeyFindDeviceTipDismissed" + mac, true);
    }

    @JvmStatic
    public static final void Q(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        hnh.m("SpKeyKeepAliveSettings").D("SpKeyMenuMoreRedPointDismissed" + mac, true);
    }

    @JvmStatic
    public static final void R(int cardType) {
        hnh.m("SpKeyKeepAliveSettings").A("SpKeyOperateTimePoint" + cardType, System.currentTimeMillis());
        hnh.m("SpKeyKeepAliveSettings").z("SpKeyOperateCount" + cardType, a.F(cardType) + 1);
    }

    @JvmStatic
    public static final int S(int cardType, int cardState, int cardSettings) {
        KeepAliveSettingUtil keepAliveSettingUtil = a;
        return keepAliveSettingUtil.A().keySet().contains(Integer.valueOf(cardType)) ? keepAliveSettingUtil.T(cardSettings, cardState, cardType, 3) : cardSettings;
    }

    public static final boolean V(String str, String str2, Function1 function1, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        if (applyInfo.getDeviceInfo() == null) {
            gp4.b("KeepAliveSettingUtil", str + " not find " + d7b.a(str2));
            return false;
        }
        if (applyInfo.v8() && !applyInfo.M()) {
            return ((Boolean) function1.invoke(applyInfo)).booleanValue();
        }
        gp4.d("KeepAliveSettingUtil", str + " curr " + d7b.a(str2) + " not wearable device or iwatch");
        return false;
    }

    public static final LinkedHashMap m() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(2, new Function0() { // from class: com.oplus.aiunit.vision.wja
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(KeepAliveSettingUtil.n());
            }
        });
        linkedHashMap.put(8, new Function0() { // from class: com.oplus.aiunit.vision.xja
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(KeepAliveSettingUtil.o());
            }
        });
        linkedHashMap.put(12, new Function0() { // from class: com.oplus.aiunit.vision.yja
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(KeepAliveSettingUtil.q());
            }
        });
        linkedHashMap.put(10, new Function0() { // from class: com.oplus.aiunit.vision.zja
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(KeepAliveSettingUtil.s());
            }
        });
        return linkedHashMap;
    }

    public static final boolean n() {
        return !NotificationListenerUtil.INSTANCE.e().getAllAgree();
    }

    public static final boolean o() {
        return a.U("CALL", new Function1() { // from class: com.oplus.aiunit.vision.dka
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(KeepAliveSettingUtil.p((uv5) obj));
            }
        });
    }

    public static final boolean p(uv5 wearableDeviceCheckAndSetBlock) {
        Intrinsics.checkNotNullParameter(wearableDeviceCheckAndSetBlock, "$this$wearableDeviceCheckAndSetBlock");
        OobeAbility.b bVarC = gjd.c(wearableDeviceCheckAndSetBlock.getModel());
        Watch watchQ = WearOsHelper.a.q(wearableDeviceCheckAndSetBlock.Y8());
        if (DeviceUtilsKt.i(bVarC).S5() && watchQ != null) {
            CompanionDeviceManagerApi companionDeviceManagerApi = CompanionSdk.INSTANCE.getApiProvider().getCompanionDeviceManagerApi();
            if (companionDeviceManagerApi.isAvailable()) {
                boolean zIsAssociated = companionDeviceManagerApi.isAssociated(watchQ);
                gp4.d("KeepAliveSettingUtil", d7b.a(wearableDeviceCheckAndSetBlock.Y8()) + " companionDeviceManagerApi associated:" + zIsAssociated);
                return !zIsAssociated;
            }
            gp4.b("KeepAliveSettingUtil", "companionDeviceManagerApi not available");
        }
        List<String> listR3 = bVarC.R3();
        gp4.a("KeepAliveSettingUtil", "check call permissions:" + listR3);
        Iterator<String> it = listR3.iterator();
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            z |= !zde.j(9, next);
            if (z) {
                gp4.a("KeepAliveSettingUtil", "not permission " + next);
                break;
            }
        }
        return z;
    }

    public static final boolean q() {
        return a.U("CALENDAR", new Function1() { // from class: com.oplus.aiunit.vision.bka
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(KeepAliveSettingUtil.r((uv5) obj));
            }
        });
    }

    public static final boolean r(uv5 wearableDeviceCheckAndSetBlock) {
        Intrinsics.checkNotNullParameter(wearableDeviceCheckAndSetBlock, "$this$wearableDeviceCheckAndSetBlock");
        OobeAbility.b bVarC = gjd.c(wearableDeviceCheckAndSetBlock.getModel());
        return bVarC.E3() && !a.M("calendar", 11, (String[]) bVarC.o2().toArray(new String[0]));
    }

    public static final boolean s() {
        return a.U("LOCATION", new Function1() { // from class: com.oplus.aiunit.vision.cka
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(KeepAliveSettingUtil.t((uv5) obj));
            }
        });
    }

    public static final boolean t(uv5 wearableDeviceCheckAndSetBlock) {
        Intrinsics.checkNotNullParameter(wearableDeviceCheckAndSetBlock, "$this$wearableDeviceCheckAndSetBlock");
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        gp4.a("KeepAliveSettingUtil", "location call permissions:" + arrayList);
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            z |= !zde.j(13, str);
            if (z) {
                gp4.a("KeepAliveSettingUtil", "not permission " + str);
                break;
            }
        }
        return z;
    }

    @JvmStatic
    public static final int z(int permissinCardSettings) {
        for (Map.Entry<Integer, Function0<Boolean>> entry : a.A().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Function0<Boolean> value = entry.getValue();
            KeepAliveSettingUtil keepAliveSettingUtil = a;
            permissinCardSettings = S(iIntValue, (keepAliveSettingUtil.x(iIntValue) && keepAliveSettingUtil.w(iIntValue) && value.invoke().booleanValue()) ? 1 : 0, permissinCardSettings);
        }
        return permissinCardSettings;
    }

    @NotNull
    public final LinkedHashMap<Integer, Function0<Boolean>> A() {
        return (LinkedHashMap) cardMap.getValue();
    }

    public final String B() {
        return lo4.managerApi.getCurrActiveMac();
    }

    @NotNull
    public final LinkedHashMap<Integer, Function2<String, Continuation<? super Boolean>, Object>> E() {
        return (LinkedHashMap) menuMoreRedPointMap.getValue();
    }

    public final int F(int cardType) {
        return hnh.m("SpKeyKeepAliveSettings").p("SpKeyOperateCount" + cardType, 0);
    }

    public final long G(int cardType) {
        return hnh.m("SpKeyKeepAliveSettings").r("SpKeyOperateTimePoint" + cardType, 0L);
    }

    public final boolean M(String tag, int featureId, String[] permissions) {
        String string = Arrays.toString(permissions);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        gp4.a("KeepAliveSettingUtil", tag + " check permissions:" + string);
        boolean zJ = true;
        for (String str : permissions) {
            zJ &= zde.j(featureId, str);
            if (!zJ) {
                gp4.a("KeepAliveSettingUtil", tag + " not permission " + str);
                return zJ;
            }
        }
        return zJ;
    }

    public final int T(int value, int setBit, int offset, int mask) {
        return ((~(mask << offset)) & value) | ((setBit & mask) << offset);
    }

    public final boolean U(final String logStr, final Function1<? super uv5, Boolean> block) {
        final String strB = B();
        return ((Boolean) ur5.d(strB).a(new Function1() { // from class: com.oplus.aiunit.vision.uja
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(KeepAliveSettingUtil.V(logStr, strB, block, (uv5) obj));
            }
        })).booleanValue();
    }

    public final Object u(String str, String str2, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final boolean v() {
        boolean z = (zde.j(13, "android.permission.ACCESS_FINE_LOCATION") || zde.j(13, "android.permission.ACCESS_COARSE_LOCATION")) ? false : true;
        return !z ? !zde.j(13, "android.permission.ACCESS_BACKGROUND_LOCATION") : z;
    }

    public final boolean w(int cardType) {
        return F(cardType) < CHECK_COUNT;
    }

    public final boolean x(int cardType) {
        return System.currentTimeMillis() - G(cardType) > CHECK_TIME;
    }

    public final int y(int value, int offset, int mask) {
        return (value >> offset) & mask;
    }
}
