package com.heytap.health.settings.watch.display;

import android.content.res.Resources;
import android.text.format.DateFormat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.protocol.dm.DMProto$AodSetting;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.protocol.dm.DMProto$ResultCode;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.b36;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", IDeviceEvent.FLAG_MAC, "Lcom/heytap/health/protocol/dm/DMProto$AodSetting;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setting", "", "e", "(Ljava/lang/String;Lcom/heytap/health/protocol/dm/DMProto$AodSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Ljava/lang/String;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "()I", "minutes", "", "isNextDay", "b", "(IZ)Ljava/lang/String;", "settings_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DisplaySettingRepositoryKt {
    public static final int a(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return b36.a(mac).i() ? 151 : 123;
    }

    @NotNull
    public static final String b(int i, boolean z) throws Resources.NotFoundException {
        boolean zIs24HourFormat = DateFormat.is24HourFormat(jf8.a());
        int i2 = i / 60;
        int i3 = i % 60;
        boolean z2 = i2 >= 12;
        if (!zIs24HourFormat && i2 > 12) {
            i2 -= 12;
        }
        String strValueOf = String.valueOf(i2);
        String strValueOf2 = String.valueOf(i3);
        if (strValueOf.length() < 2) {
            strValueOf = "0" + strValueOf;
        }
        if (strValueOf2.length() < 2) {
            strValueOf2 = "0" + strValueOf2;
        }
        Resources resources = jf8.a().getResources();
        String str = strValueOf + ":" + strValueOf2;
        if (!z) {
            if (zIs24HourFormat) {
                return str;
            }
            if (z2) {
                String string = resources.getString(R$string.settings_pm_time, str);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = resources.getString(R$string.settings_am_time, str);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (zIs24HourFormat) {
            String string3 = resources.getString(R$string.settings_next_day_time, str);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (z2) {
            String string4 = resources.getString(R$string.settings_next_day_pm_time, str);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        String string5 = resources.getString(R$string.settings_next_day_am_time, str);
        Intrinsics.checkNotNull(string5);
        return string5;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@NotNull String str, @NotNull Continuation<? super DMProto$AodSetting> continuation) {
        DisplaySettingRepositoryKt$readAodSettingFromDevice$1 displaySettingRepositoryKt$readAodSettingFromDevice$1;
        Object objM4889constructorimpl;
        MessageEvent messageEvent;
        if (continuation instanceof DisplaySettingRepositoryKt$readAodSettingFromDevice$1) {
            displaySettingRepositoryKt$readAodSettingFromDevice$1 = (DisplaySettingRepositoryKt$readAodSettingFromDevice$1) continuation;
            int i = displaySettingRepositoryKt$readAodSettingFromDevice$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                displaySettingRepositoryKt$readAodSettingFromDevice$1.label = i - Integer.MIN_VALUE;
            } else {
                displaySettingRepositoryKt$readAodSettingFromDevice$1 = new DisplaySettingRepositoryKt$readAodSettingFromDevice$1(continuation);
            }
        }
        DisplaySettingRepositoryKt$readAodSettingFromDevice$1 displaySettingRepositoryKt$readAodSettingFromDevice$12 = displaySettingRepositoryKt$readAodSettingFromDevice$1;
        Object objB = displaySettingRepositoryKt$readAodSettingFromDevice$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = displaySettingRepositoryKt$readAodSettingFromDevice$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                MessageEvent messageEvent2 = new MessageEvent(1, a(str), null);
                Result.Companion companion = Result.INSTANCE;
                nn4 nn4Var = lo4.devicePrimary.callApi;
                displaySettingRepositoryKt$readAodSettingFromDevice$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                displaySettingRepositoryKt$readAodSettingFromDevice$12.L$1 = SpillingKt.nullOutSpilledVariable(messageEvent2);
                displaySettingRepositoryKt$readAodSettingFromDevice$12.I$0 = 0;
                displaySettingRepositoryKt$readAodSettingFromDevice$12.label = 1;
                objB = nn4.b(nn4Var, str, messageEvent2, null, 0L, 0, displaySettingRepositoryKt$readAodSettingFromDevice$12, 28, null);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            messageEvent = (MessageEvent) objB;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (messageEvent != null && messageEvent.getData() != null) {
            return DMProto$AodSetting.parseFrom(messageEvent.getData());
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.o("AodSetting", "Read aod setting error, " + thM4892exceptionOrNullimpl);
        }
        return null;
    }

    public static final int d() {
        if (b36.a(lo4.managerApi.getCurrActiveMac()).i()) {
            return DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE;
        }
        return 124;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(@NotNull String str, @NotNull DMProto$AodSetting dMProto$AodSetting, @NotNull Continuation<? super Integer> continuation) {
        DisplaySettingRepositoryKt$sendAodSettingToDevice$1 displaySettingRepositoryKt$sendAodSettingToDevice$1;
        Object objM4889constructorimpl;
        MessageEvent messageEvent;
        if (continuation instanceof DisplaySettingRepositoryKt$sendAodSettingToDevice$1) {
            displaySettingRepositoryKt$sendAodSettingToDevice$1 = (DisplaySettingRepositoryKt$sendAodSettingToDevice$1) continuation;
            int i = displaySettingRepositoryKt$sendAodSettingToDevice$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                displaySettingRepositoryKt$sendAodSettingToDevice$1.label = i - Integer.MIN_VALUE;
            } else {
                displaySettingRepositoryKt$sendAodSettingToDevice$1 = new DisplaySettingRepositoryKt$sendAodSettingToDevice$1(continuation);
            }
        }
        DisplaySettingRepositoryKt$sendAodSettingToDevice$1 displaySettingRepositoryKt$sendAodSettingToDevice$12 = displaySettingRepositoryKt$sendAodSettingToDevice$1;
        Object objB = displaySettingRepositoryKt$sendAodSettingToDevice$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = displaySettingRepositoryKt$sendAodSettingToDevice$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                MessageEvent messageEvent2 = new MessageEvent(1, f(str), dMProto$AodSetting.toByteArray());
                Result.Companion companion = Result.INSTANCE;
                nn4 nn4Var = lo4.devicePrimary.callApi;
                displaySettingRepositoryKt$sendAodSettingToDevice$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                displaySettingRepositoryKt$sendAodSettingToDevice$12.L$1 = SpillingKt.nullOutSpilledVariable(dMProto$AodSetting);
                displaySettingRepositoryKt$sendAodSettingToDevice$12.L$2 = SpillingKt.nullOutSpilledVariable(messageEvent2);
                displaySettingRepositoryKt$sendAodSettingToDevice$12.I$0 = 0;
                displaySettingRepositoryKt$sendAodSettingToDevice$12.label = 1;
                objB = nn4.b(nn4Var, str, messageEvent2, null, 0L, 0, displaySettingRepositoryKt$sendAodSettingToDevice$12, 28, null);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            messageEvent = (MessageEvent) objB;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (messageEvent != null && messageEvent.getData() != null) {
            DMProto$ResultCode from = DMProto$ResultCode.parseFrom(messageEvent.getData());
            f2b.o("AodSetting", "Send aod setting to device, resultCode=" + from.getCode());
            return Boxing.boxInt(from.getCode());
        }
        f2b.o("AodSetting", "Send aod setting error, resp is null");
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.o("AodSetting", "Send aod setting error, " + thM4892exceptionOrNullimpl);
        }
        return Boxing.boxInt(0);
    }

    public static final int f(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return b36.a(mac).i() ? 153 : 125;
    }
}
