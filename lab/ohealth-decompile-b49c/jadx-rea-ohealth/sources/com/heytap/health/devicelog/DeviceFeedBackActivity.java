package com.heytap.health.devicelog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.DeviceFeedBackActivity;
import com.heytap.health.devicelog.DeviceFeedBackResultActivity;
import com.heytap.health.devicelog.DeviceLogSyncActivity;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.health.protocol.file.LogKitProto$LogKitActionReq;
import com.heytap.health.protocol.file.LogKitProto$LogKitStateRsp;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.w0h;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0015¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/devicelog/DeviceFeedBackActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/devicelog/FeedBackViewModel;", "<init>", "()V", "", "Ba", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/devicelog/DeviceFeedBackFragment;", "Ra", "()Lcom/heytap/health/devicelog/DeviceFeedBackFragment;", "Landroid/app/Dialog;", CmcdData.STREAM_TYPE_LIVE, "Landroid/app/Dialog;", "logStateDialog", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DeviceFeedBackActivity extends BasicStateActivity<FeedBackViewModel> {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Dialog logStateDialog;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/devicelog/DeviceFeedBackActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "suggestion", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "option", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;ZLcom/heytap/health/devicelog/feedback/FeedbackOption;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceFeedBackUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFeedBackUI.kt\ncom/heytap/health/devicelog/DeviceFeedBackActivity$Companion\n+ 2 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n*L\n1#1,145:1\n776#2,2:146\n*S KotlinDebug\n*F\n+ 1 DeviceFeedBackUI.kt\ncom/heytap/health/devicelog/DeviceFeedBackActivity$Companion\n*L\n26#1:146,2\n*E\n"})
    /* renamed from: com.heytap.health.devicelog.DeviceFeedBackActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, Context context, boolean z, FeedbackOption feedbackOption, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                feedbackOption = null;
            }
            companion.a(context, z, feedbackOption);
        }

        public final void a(@NotNull Context context, boolean suggestion, @Nullable FeedbackOption option) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DeviceFeedBackActivity.class);
            intent.putExtra("suggestion", suggestion);
            intent.putExtra("option", option);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit Ka(DeviceFeedBackActivity deviceFeedBackActivity, a aVar) {
        if (aVar instanceof a.Error) {
            deviceFeedBackActivity.closeDialogLoading();
            a.Error error = (a.Error) aVar;
            DeviceFeedBackResultActivity.INSTANCE.a(deviceFeedBackActivity, error.getFbOption(), error.getError().getMessage());
            deviceFeedBackActivity.finish();
        } else if (aVar instanceof a.LogkitOk) {
            deviceFeedBackActivity.closeDialogLoading();
            DeviceFeedBackResultActivity.Companion aVar2 = DeviceFeedBackResultActivity.INSTANCE;
            a.LogkitOk logkitOk = (a.LogkitOk) aVar;
            FeedbackOption fbOption = logkitOk.getFbOption();
            Intrinsics.checkNotNull(fbOption);
            aVar2.a(deviceFeedBackActivity, FeedbackOption.copy$default(fbOption, null, null, null, 0L, null, null, null, null, null, false, null, logkitOk.getFid(), 2047, null), null);
            deviceFeedBackActivity.finish();
        } else if ((aVar instanceof a.C0344a) || (aVar instanceof a.b) || (aVar instanceof a.d)) {
            deviceFeedBackActivity.closeDialogLoading();
            DeviceLogSyncActivity.Companion aVar3 = DeviceLogSyncActivity.INSTANCE;
            FeedbackOption value = deviceFeedBackActivity.ua().s0().getValue();
            Intrinsics.checkNotNull(value);
            aVar3.a(deviceFeedBackActivity, value);
            deviceFeedBackActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit La(final DeviceFeedBackActivity deviceFeedBackActivity, LogKitProto$LogKitStateRsp logKitProto$LogKitStateRsp) {
        deviceFeedBackActivity.closeDialogLoading();
        Dialog dialog = deviceFeedBackActivity.logStateDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        int action = logKitProto$LogKitStateRsp.getAction();
        if (action == 0) {
            List<String> historyList = logKitProto$LogKitStateRsp.getHistoryList();
            if (historyList == null || historyList.isEmpty()) {
                deviceFeedBackActivity.logStateDialog = kki.p(deviceFeedBackActivity, R$string.device_settings_log_state_none, w0h.j(R$string.device_settings_log_state_none_desc), new Function1() { // from class: com.oplus.aiunit.vision.ft5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceFeedBackActivity.Ma((COUIAlertDialogBuilder) obj);
                    }
                }, new Function2() { // from class: com.oplus.aiunit.vision.gt5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceFeedBackActivity.Na(this.i, (DialogInterface) obj, ((Integer) obj2).intValue());
                    }
                });
            } else {
                FeedBackViewModel feedBackViewModelUa = deviceFeedBackActivity.ua();
                List<String> historyList2 = logKitProto$LogKitStateRsp.getHistoryList();
                Intrinsics.checkNotNullExpressionValue(historyList2, "getHistoryList(...)");
                feedBackViewModelUa.D0(CollectionsKt.listOf(CollectionsKt.first((List) historyList2)));
            }
        } else if (action == 1) {
            deviceFeedBackActivity.logStateDialog = kki.u(deviceFeedBackActivity, R$string.device_settings_log_state_ing, w0h.j(R$string.device_settings_log_state_ing_desc), 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.ht5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceFeedBackActivity.Oa(this.i, ((Boolean) obj).booleanValue());
                }
            }, 12, null);
        } else if (action == 2) {
            deviceFeedBackActivity.logStateDialog = kki.l(deviceFeedBackActivity, w0h.j(R$string.device_settings_log_state_saving), w0h.j(R$string.device_settings_log_state_saving_desc), new Function0() { // from class: com.oplus.aiunit.vision.it5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DeviceFeedBackActivity.Pa(this.i);
                }
            });
        } else if (action == 4) {
            deviceFeedBackActivity.logStateDialog = kki.l(deviceFeedBackActivity, w0h.j(R$string.device_settings_log_state_uploading), w0h.j(R$string.device_settings_log_state_upload_desc), new Function0() { // from class: com.oplus.aiunit.vision.jt5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DeviceFeedBackActivity.Qa(this.i);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ma(COUIAlertDialogBuilder showNoDismissDialog) {
        Intrinsics.checkNotNullParameter(showNoDismissDialog, "$this$showNoDismissDialog");
        showNoDismissDialog.setCancelable(false);
        showNoDismissDialog.setNegativeButton(com.heytap.health.base.R$string.lib_base_close, null);
        showNoDismissDialog.setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_confirm, null);
        return Unit.INSTANCE;
    }

    public static final Unit Na(DeviceFeedBackActivity deviceFeedBackActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i == -1) {
            lo4.devicePrimary.messageApi.b(new MessageEvent(28, 1, LogKitProto$LogKitActionReq.newBuilder().setAction(1).build().toByteArray()));
        } else {
            deviceFeedBackActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Oa(DeviceFeedBackActivity deviceFeedBackActivity, boolean z) {
        if (z) {
            lo4.devicePrimary.messageApi.b(new MessageEvent(28, 1, LogKitProto$LogKitActionReq.newBuilder().setAction(2).build().toByteArray()));
        } else {
            deviceFeedBackActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Pa(DeviceFeedBackActivity deviceFeedBackActivity) {
        deviceFeedBackActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Unit Qa(DeviceFeedBackActivity deviceFeedBackActivity) {
        deviceFeedBackActivity.finish();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return ua().getSuggestion() ? R$string.device_settings_title_suggestion : R$string.device_settings_title_feed_back;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Ra, reason: merged with bridge method [inline-methods] */
    public DeviceFeedBackFragment Aa() {
        return new DeviceFeedBackFragment();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Transformations.distinctUntilChanged(ua().q0().d()).observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.dt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackActivity.Ka(this.i, (com.heytap.health.devicelog.feedback.a) obj);
            }
        }));
        ua().q0().h().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.et5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackActivity.La(this.i, (LogKitProto$LogKitStateRsp) obj);
            }
        }));
    }
}
