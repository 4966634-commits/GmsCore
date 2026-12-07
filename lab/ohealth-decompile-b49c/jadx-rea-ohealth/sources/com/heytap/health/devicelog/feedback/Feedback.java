package com.heytap.health.devicelog.feedback;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.R$string;
import com.heytap.health.device.log.DeviceFileRepo;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.health.protocol.file.LogKitProto$LogKitStateRsp;
import com.oplus.aiunit.vision.LogGetParam;
import com.oplus.aiunit.vision.LogGetResult;
import com.oplus.aiunit.vision.bnh;
import com.oplus.aiunit.vision.co2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gw9;
import com.oplus.aiunit.vision.j3o;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tr9;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u0000 12\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\bH¦@¢\u0006\u0004\b\u0011\u0010\fJ\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\bH¦@¢\u0006\u0004\b\u0012\u0010\fJ6\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u001c\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001a\u0010\fR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u001f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R \u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u001f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R \u00100\u001a\b\u0012\u0004\u0012\u00020*0$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u0010(R \u00102\u001a\b\u0012\u0004\u0012\u00020*0\u001f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b1\u0010\"R \u00104\u001a\b\u0012\u0004\u0012\u00020*0$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b3\u0010(R \u00108\u001a\b\u0012\u0004\u0012\u0002050\u001f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b6\u0010 \u001a\u0004\b7\u0010\"R \u0010:\u001a\b\u0012\u0004\u0012\u0002050$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b9\u0010(R+\u0010?\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010<\u001a\u0004\b6\u0010\u0007\"\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/heytap/health/devicelog/feedback/Feedback;", "Lcom/oplus/aiunit/vision/tr9;", "Lcom/oplus/aiunit/vision/gw9;", "<init>", "()V", "", "j", "()Ljava/lang/String;", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "fbOption", "", "b", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;)V", "feedbackOption", "Lcom/heytap/health/devicelog/feedback/a;", "n", "o", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", Constants.EXTRA_INTENT_ACTION, "w", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/devicelog/feedback/a$e;", "v", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "_submitting", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "r", "()Landroidx/lifecycle/MutableLiveData;", "_feedbackStage", "Landroidx/lifecycle/LiveData;", "k", "Landroidx/lifecycle/LiveData;", "d", "()Landroidx/lifecycle/LiveData;", "feedbackStage", "", CmcdData.STREAM_TYPE_LIVE, "q", "_deviceLogGetProgress", CmcdData.OBJECT_TYPE_MANIFEST, "e", "logSyncProgress", CmcdData.STREAMING_FORMAT_SS, "_fileUploadProgress", "c", "fileUploadProgress", "Lcom/heytap/health/protocol/file/LogKitProto$LogKitStateRsp;", TtmlNode.TAG_P, "get_logStateChange", "_logStateChange", CmcdData.STREAMING_FORMAT_HLS, "logStateChange", "<set-?>", "Lcom/oplus/aiunit/vision/bnh;", "t", "(Ljava/lang/String;)V", "feedBackHistory", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class Feedback implements tr9, gw9 {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean _submitting;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<a> _feedbackStage;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final LiveData<a> feedbackStage;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Float> _deviceLogGetProgress;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Float> logSyncProgress;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Float> _fileUploadProgress;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Float> fileUploadProgress;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<LogKitProto$LogKitStateRsp> _logStateChange;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final LiveData<LogKitProto$LogKitStateRsp> logStateChange;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final bnh feedBackHistory;
    public static final /* synthetic */ KProperty<Object>[] t = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Feedback.class, "feedBackHistory", "getFeedBackHistory()Ljava/lang/String;", 0))};

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int u = 8;

    @NotNull
    public static final String v = "DLF.DeviceFeedBack";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/devicelog/feedback/Feedback$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.devicelog.feedback.Feedback$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return Feedback.v;
        }

        public Companion() {
        }
    }

    public Feedback() {
        MutableLiveData<a> mutableLiveData = new MutableLiveData<>(a.f.a);
        this._feedbackStage = mutableLiveData;
        this.feedbackStage = mutableLiveData;
        Float fValueOf = Float.valueOf(0.0f);
        MutableLiveData<Float> mutableLiveData2 = new MutableLiveData<>(fValueOf);
        this._deviceLogGetProgress = mutableLiveData2;
        this.logSyncProgress = mutableLiveData2;
        MutableLiveData<Float> mutableLiveData3 = new MutableLiveData<>(fValueOf);
        this._fileUploadProgress = mutableLiveData3;
        this.fileUploadProgress = mutableLiveData3;
        MutableLiveData<LogKitProto$LogKitStateRsp> mutableLiveData4 = new MutableLiveData<>();
        this._logStateChange = mutableLiveData4;
        this.logStateChange = mutableLiveData4;
        this.feedBackHistory = new bnh();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object u(Feedback feedback, FeedbackOption feedbackOption, Continuation<? super Unit> continuation) {
        Feedback$submit$1 feedback$submit$1;
        if (continuation instanceof Feedback$submit$1) {
            feedback$submit$1 = (Feedback$submit$1) continuation;
            int i = feedback$submit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                feedback$submit$1.label = i - Integer.MIN_VALUE;
            } else {
                feedback$submit$1 = new Feedback$submit$1(feedback, continuation);
            }
        }
        Object obj = feedback$submit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = feedback$submit$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (feedbackOption.getCollectLog() && lo4.managerApi.getCurrentConnectId() == null) {
                xt7.l(R$string.lib_base_device_disconnected_retry_later);
                f2b.g(v, "submit -> error: device disconnect");
                return Unit.INSTANCE;
            }
            if (!wrc.e()) {
                xt7.l(R$string.lib_base_share_network_not_connected);
                f2b.g(v, "submit -> error: no network");
                return Unit.INSTANCE;
            }
            if (feedback._submitting) {
                return Unit.INSTANCE;
            }
            feedback._submitting = true;
            Feedback$submit$2 feedback$submit$2 = new Feedback$submit$2(feedbackOption, feedback, null);
            feedback$submit$1.L$0 = feedback;
            feedback$submit$1.L$1 = SpillingKt.nullOutSpilledVariable(feedbackOption);
            feedback$submit$1.label = 1;
            if (feedback.w(feedbackOption, feedback$submit$2, feedback$submit$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feedback = (Feedback) feedback$submit$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        feedback._submitting = false;
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.tr9
    @Nullable
    public Object b(@NotNull FeedbackOption feedbackOption, @NotNull Continuation<? super Unit> continuation) {
        return u(this, feedbackOption, continuation);
    }

    @Override // com.oplus.aiunit.vision.tr9
    @NotNull
    public LiveData<Float> c() {
        return this.fileUploadProgress;
    }

    @Override // com.oplus.aiunit.vision.tr9
    @NotNull
    public LiveData<a> d() {
        return this.feedbackStage;
    }

    @Override // com.oplus.aiunit.vision.tr9
    @NotNull
    public LiveData<Float> e() {
        return this.logSyncProgress;
    }

    @Override // com.oplus.aiunit.vision.tr9
    public void g(@NotNull FeedbackOption fbOption) {
        Intrinsics.checkNotNullParameter(fbOption, "fbOption");
        BuildersKt__Builders_commonKt.launch$default(DeviceFileRepo.i, null, null, new Feedback$sync$1(this, fbOption, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.tr9
    @NotNull
    public LiveData<LogKitProto$LogKitStateRsp> h() {
        return this.logStateChange;
    }

    @Override // com.oplus.aiunit.vision.gw9
    @NotNull
    public String j() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        return (currentConnectId != null ? currentConnectId.hashCode() : 0) + "_Feedback";
    }

    @Nullable
    public abstract Object n(@NotNull FeedbackOption feedbackOption, @NotNull Continuation<? super a> continuation);

    @Nullable
    public abstract Object o(@NotNull FeedbackOption feedbackOption, @NotNull Continuation<? super String> continuation);

    @Override // com.oplus.aiunit.vision.tr9
    public void onClear() {
        super.onClear();
    }

    @NotNull
    public final String p() {
        return this.feedBackHistory.getValue(this, t[0]);
    }

    @NotNull
    public final MutableLiveData<Float> q() {
        return this._deviceLogGetProgress;
    }

    @NotNull
    public final MutableLiveData<a> r() {
        return this._feedbackStage;
    }

    @NotNull
    public final MutableLiveData<Float> s() {
        return this._fileUploadProgress;
    }

    public final void t(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.feedBackHistory.setValue(this, t[0], str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(FeedbackOption feedbackOption, Continuation<? super a.LogkitOk> continuation) {
        Feedback$submitNoLog$1 feedback$submitNoLog$1;
        FeedbackOption feedbackOption2;
        if (continuation instanceof Feedback$submitNoLog$1) {
            feedback$submitNoLog$1 = (Feedback$submitNoLog$1) continuation;
            int i = feedback$submitNoLog$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                feedback$submitNoLog$1.label = i - Integer.MIN_VALUE;
            } else {
                feedback$submitNoLog$1 = new Feedback$submitNoLog$1(this, continuation);
            }
        }
        Object objA = feedback$submitNoLog$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = feedback$submitNoLog$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            co2 co2Var = new co2(new UploadFileOcloud(), new j3o());
            LogGetParam f1bVar = new LogGetParam(feedbackOption, null, null, null, null, null, null, 126, null);
            feedback$submitNoLog$1.L$0 = SpillingKt.nullOutSpilledVariable(feedbackOption);
            feedback$submitNoLog$1.L$1 = feedbackOption;
            feedback$submitNoLog$1.label = 1;
            objA = co2Var.a(f1bVar, feedback$submitNoLog$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            feedbackOption2 = feedbackOption;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feedbackOption2 = (FeedbackOption) feedback$submitNoLog$1.L$1;
            ResultKt.throwOnFailure(objA);
        }
        return new a.LogkitOk(feedbackOption2, ((LogGetResult) objA).getFid());
    }

    public final Object w(FeedbackOption feedbackOption, Function1<? super Continuation<? super a>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(fw8.a.b("feedback"), new Feedback$submitWithResult$2(feedbackOption, this, function1, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
