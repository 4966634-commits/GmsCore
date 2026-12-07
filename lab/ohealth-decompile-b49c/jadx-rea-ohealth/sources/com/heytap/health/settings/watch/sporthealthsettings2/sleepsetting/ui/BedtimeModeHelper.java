package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProto$CommonSwitch;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.qj1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0012\u0010\u0010J \u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeModeHelper;", "Lcom/oplus/aiunit/vision/jp4$a;", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "", "c", "()Z", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "d", "", CmcdConfiguration.KEY_CONTENT_ID, XmlReader.VALUE_ENABLE, "b", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/qj1;", "listener", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/qj1;)V", "g", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "", "j", "Ljava/util/List;", "cidList", "k", "Lcom/oplus/aiunit/vision/qj1;", "changedListener", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBedtimeModeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BedtimeModeHelper.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeModeHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1869#2,2:138\n1869#2,2:140\n*S KotlinDebug\n*F\n+ 1 BedtimeModeHelper.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/BedtimeModeHelper\n*L\n25#1:138,2\n30#1:140,2\n*E\n"})
/* loaded from: classes11.dex */
public final class BedtimeModeHelper implements jp4.a {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "BedtimeModeHelper";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> cidList;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public qj1 changedListener;

    public BedtimeModeHelper() {
        List<Integer> listListOf = CollectionsKt.listOf((Object[]) new Integer[]{212, 213, 214});
        this.cidList = listListOf;
        Iterator<T> it = listListOf.iterator();
        while (it.hasNext()) {
            lo4.devicePrimary.messageApi.e(5, ((Number) it.next()).intValue(), this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        BedtimeModeHelper$changeBedtimeSwitch$1 bedtimeModeHelper$changeBedtimeSwitch$1;
        if (continuation instanceof BedtimeModeHelper$changeBedtimeSwitch$1) {
            bedtimeModeHelper$changeBedtimeSwitch$1 = (BedtimeModeHelper$changeBedtimeSwitch$1) continuation;
            int i2 = bedtimeModeHelper$changeBedtimeSwitch$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bedtimeModeHelper$changeBedtimeSwitch$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bedtimeModeHelper$changeBedtimeSwitch$1 = new BedtimeModeHelper$changeBedtimeSwitch$1(this, continuation);
            }
        }
        BedtimeModeHelper$changeBedtimeSwitch$1 bedtimeModeHelper$changeBedtimeSwitch$12 = bedtimeModeHelper$changeBedtimeSwitch$1;
        Object objF = bedtimeModeHelper$changeBedtimeSwitch$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bedtimeModeHelper$changeBedtimeSwitch$12.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objF);
                f2b.o(this.TAG, "Change bedtime switch, cid=" + i + " value=" + z);
                byte[] byteArray = FitnessProto$CommonSwitch.newBuilder().setType(2).setEnable(z).build().toByteArray();
                nn4 nn4Var = lo4.devicePrimary.callApi;
                MessageEvent messageEvent = new MessageEvent(5, i, byteArray);
                bedtimeModeHelper$changeBedtimeSwitch$12.L$0 = SpillingKt.nullOutSpilledVariable(byteArray);
                bedtimeModeHelper$changeBedtimeSwitch$12.I$0 = i;
                bedtimeModeHelper$changeBedtimeSwitch$12.Z$0 = z;
                bedtimeModeHelper$changeBedtimeSwitch$12.label = 1;
                objF = nn4.f(nn4Var, messageEvent, null, 0L, 0, bedtimeModeHelper$changeBedtimeSwitch$12, 14, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = bedtimeModeHelper$changeBedtimeSwitch$12.I$0;
                ResultKt.throwOnFailure(objF);
            }
            return Boxing.boxBoolean(((MessageEvent) objF) != null);
        } catch (DMCallException e) {
            f2b.g(this.TAG, "Change bedtime switch fail, cid=" + i + " error=" + e.getErrorCode());
            return Boxing.boxBoolean(false);
        }
    }

    public final boolean c() {
        return lo4.managerApi.isCurrentConnected();
    }

    @Nullable
    public final Object d(@NotNull Continuation<? super Boolean> continuation) {
        return g(213, continuation);
    }

    @Nullable
    public final Object e(@NotNull Continuation<? super Boolean> continuation) {
        return g(212, continuation);
    }

    @Nullable
    public final Object f(@NotNull Continuation<? super Boolean> continuation) {
        return g(214, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i, Continuation<? super Boolean> continuation) {
        BedtimeModeHelper$readSettingFromWatch$1 bedtimeModeHelper$readSettingFromWatch$1;
        if (continuation instanceof BedtimeModeHelper$readSettingFromWatch$1) {
            bedtimeModeHelper$readSettingFromWatch$1 = (BedtimeModeHelper$readSettingFromWatch$1) continuation;
            int i2 = bedtimeModeHelper$readSettingFromWatch$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bedtimeModeHelper$readSettingFromWatch$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bedtimeModeHelper$readSettingFromWatch$1 = new BedtimeModeHelper$readSettingFromWatch$1(this, continuation);
            }
        }
        BedtimeModeHelper$readSettingFromWatch$1 bedtimeModeHelper$readSettingFromWatch$12 = bedtimeModeHelper$readSettingFromWatch$1;
        Object objF = bedtimeModeHelper$readSettingFromWatch$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bedtimeModeHelper$readSettingFromWatch$12.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objF);
                byte[] byteArray = FitnessProto$CommonSwitch.newBuilder().setType(1).build().toByteArray();
                nn4 nn4Var = lo4.devicePrimary.callApi;
                MessageEvent messageEvent = new MessageEvent(5, i, byteArray);
                bedtimeModeHelper$readSettingFromWatch$12.L$0 = SpillingKt.nullOutSpilledVariable(byteArray);
                bedtimeModeHelper$readSettingFromWatch$12.I$0 = i;
                bedtimeModeHelper$readSettingFromWatch$12.label = 1;
                objF = nn4.f(nn4Var, messageEvent, null, 0L, 0, bedtimeModeHelper$readSettingFromWatch$12, 14, null);
                if (objF == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = bedtimeModeHelper$readSettingFromWatch$12.I$0;
                ResultKt.throwOnFailure(objF);
            }
            MessageEvent messageEvent2 = (MessageEvent) objF;
            try {
                Result.Companion companion = Result.INSTANCE;
                boolean enable = FitnessProto$CommonSwitch.parseFrom(messageEvent2 != null ? messageEvent2.getData() : null).getEnable();
                f2b.o(this.TAG, "Parse bedtime mode switch success, enable=" + enable + ", cid=" + i);
                return Boxing.boxBoolean(enable);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
                return Boxing.boxBoolean(false);
            }
        } catch (DMCallException e) {
            f2b.g(this.TAG, "Read bedtime mode switch fail, cid=" + i + " error=" + e.getErrorCode());
            return Boxing.boxBoolean(false);
        }
    }

    public final void h() {
        Iterator<T> it = this.cidList.iterator();
        while (it.hasNext()) {
            lo4.devicePrimary.messageApi.r(5, ((Number) it.next()).intValue(), this);
        }
        this.changedListener = null;
    }

    public final void i(@NotNull qj1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.changedListener = listener;
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        BedtimeSettingType bedtimeSettingType;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            boolean enable = FitnessProto$CommonSwitch.parseFrom(event.getData()).getEnable();
            f2b.o(this.TAG, "Parse bedtime mode switch success, enable=" + enable + ", cid=" + event.getCommandId());
            switch (event.getCommandId()) {
                case 212:
                    bedtimeSettingType = BedtimeSettingType.BEDTIME_STATE;
                    break;
                case 213:
                    bedtimeSettingType = BedtimeSettingType.BEDTIME_AUTO_RECOGNIZE;
                    break;
                case 214:
                    bedtimeSettingType = BedtimeSettingType.BEDTIME_REST_SWITCH;
                    break;
                default:
                    return;
            }
            qj1 qj1Var = this.changedListener;
            if (qj1Var != null) {
                qj1Var.e(bedtimeSettingType, enable);
            }
        } catch (Throwable th) {
            f2b.g(this.TAG, "Parse bedtime mode switch fail=" + th + ", cid=" + event.getCommandId());
        }
    }
}
