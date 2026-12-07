package com.heytap.health.sunshine.viewmodel;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$string;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y12;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ6\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00042\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001a¨\u0006#"}, d2 = {"Lcom/heytap/health/sunshine/viewmodel/SimpleSunshineDurationViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "minutes", "", "x", "(I)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onSuccess", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "", "traceId", "z", "(ILjava/lang/String;)V", "v", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "SUNSHINE_DURATION_KEY", "k", "I", "DEFAULT_SUNSHINE_DURATION", CmcdData.STREAM_TYPE_LIVE, "EXTRA_TRACE_ID", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SimpleSunshineDurationViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SimpleSunshineDuration";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String SUNSHINE_DURATION_KEY = "NAP_SUNSHINEDURATION";

    /* renamed from: k, reason: from kotlin metadata */
    public final int DEFAULT_SUNSHINE_DURATION = 20;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String EXTRA_TRACE_ID = "sunshine_refresh_trace_id";

    public final Object A(int i, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SimpleSunshineDurationViewModel$updateResultOrNot$2(this, i, function1, null), continuation);
    }

    public final int v() {
        int iC = f46.a(lo4.managerApi.getCurrentConnectId()).C(true);
        return iC == -1 ? R$string.lib_base_device_disconnected_retry_later : iC;
    }

    @Nullable
    public final Object w(@NotNull Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SimpleSunshineDurationViewModel$getSunshineDuration$2(this, null), continuation);
    }

    public final void x(int minutes) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SimpleSunshineDurationViewModel$saveSunshineMinutes$1(this, minutes, "sunshine_refresh_" + System.currentTimeMillis(), null), 3, null);
    }

    public final void y(int minutes) {
        try {
            if (lo4.managerApi.h() == null) {
                f2b.c(this.TAG, "No active device found, skip sending message");
                return;
            }
            MessageEvent messageEventI0 = d5c.i0(minutes);
            jp4 jp4Var = lo4.devicePrimary.messageApi;
            Intrinsics.checkNotNull(messageEventI0);
            jp4Var.b(messageEventI0);
        } catch (Exception e) {
            f2b.d(this.TAG, "Failed to send message to device: " + e.getMessage(), e);
        }
    }

    public final void z(int minutes, String traceId) {
        Context contextA = jf8.a();
        Intent intent = new Intent("com.heytap.health.action_data_refresh");
        intent.setPackage(contextA.getPackageName());
        intent.putExtra("refresh_type", 27);
        intent.putExtra(this.EXTRA_TRACE_ID, traceId);
        f2b.c(this.TAG, "sendSunshineBroadcast action=com.heytap.health.action_data_refresh, refreshType=27, minutes=" + minutes + ", traceId=" + traceId);
        y12.b(contextA, intent);
    }
}
