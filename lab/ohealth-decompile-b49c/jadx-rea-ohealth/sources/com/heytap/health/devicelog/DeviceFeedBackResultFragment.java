package com.heytap.health.devicelog;

import android.content.Intent;
import android.os.Environment;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.completeview.COUICompleteStateView;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.DeviceFeedBackResultFragment;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.ui.R$id;
import com.heytap.sporthealth.blib.basic.SimpleStateViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicViewToolbarFragment;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zci;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/devicelog/DeviceFeedBackResultFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicViewToolbarFragment;", "Lcom/heytap/sporthealth/blib/basic/SimpleStateViewModel;", "<init>", "()V", "Landroid/widget/LinearLayout;", "", "k0", "(Landroid/widget/LinearLayout;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DeviceFeedBackResultFragment extends BasicViewToolbarFragment<SimpleStateViewModel> {
    public static final int k = BasicViewToolbarFragment.j;

    public static final void A0(DeviceFeedBackResultFragment deviceFeedBackResultFragment, FeedbackOption feedbackOption, View view) {
        Map<String, String> fileKeys;
        FragmentActivity fragmentActivityRequireActivity = deviceFeedBackResultFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (TextUtils.isEmpty(feedbackOption.getFid())) {
            List<String> uploadFailFiles = feedbackOption.getUploadFailFiles();
            if ((uploadFailFiles == null || uploadFailFiles.isEmpty()) && ((fileKeys = feedbackOption.getFileKeys()) == null || fileKeys.isEmpty())) {
                DeviceFeedBackActivity.INSTANCE.a(fragmentActivityRequireActivity, !feedbackOption.getCollectLog(), feedbackOption);
            } else {
                DeviceLogSyncActivity.INSTANCE.a(fragmentActivityRequireActivity, feedbackOption);
            }
            fragmentActivityRequireActivity.finish();
            return;
        }
        String fid = feedbackOption.getFid();
        if (StringsKt.startsWith$default(fid, "Download", false, 2, (Object) null)) {
            zci.d().l(fragmentActivityRequireActivity, Environment.getExternalStorageDirectory().getPath() + "/" + fid, fid);
            return;
        }
        zci.d().i(fragmentActivityRequireActivity, fid + "\n" + feedbackOption.toUserDetail(), fid);
    }

    public static final Unit B0(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 80;
        frameLayoutParam.bottomMargin = w0h.b(24.0f);
        frameLayoutParam.leftMargin = w0h.b(32.0f);
        frameLayoutParam.rightMargin = w0h.b(32.0f);
        return Unit.INSTANCE;
    }

    public static final Unit t0(FeedbackOption feedbackOption, String str, DeviceFeedBackResultFragment deviceFeedBackResultFragment, COUICompleteStateView resultStateView) {
        Intrinsics.checkNotNullParameter(resultStateView, "$this$resultStateView");
        TextView textView = (TextView) resultStateView.findViewById(R$id.complete_subtitle);
        if (TextUtils.isEmpty(feedbackOption.getFid())) {
            resultStateView.setTitleText(R$string.device_settings_feedback_result_fail);
            textView.setText(str);
            resultStateView.setCompleteType(2);
        } else {
            resultStateView.setTitleText(R$string.device_settings_feedback_result_succeed);
            String fid = feedbackOption.getFid();
            if (StringsKt.startsWith$default(fid, "Download", false, 2, (Object) null)) {
                textView.setText(fid);
            } else {
                textView.setText(textView.getContext().getString(R$string.device_settings_feedback_result_id, fid));
            }
            textView.setTextIsSelectable(true);
            resultStateView.setCompleteType(1);
        }
        ViewDsl.I1(deviceFeedBackResultFragment, resultStateView, -1, 0, new Function1() { // from class: com.oplus.aiunit.vision.hv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackResultFragment.u0((LinearLayout.LayoutParams) obj);
            }
        }, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit u0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(50.0f);
        return Unit.INSTANCE;
    }

    public static final Unit w0(final DeviceFeedBackResultFragment deviceFeedBackResultFragment, final FeedbackOption feedbackOption, FrameLayout box) {
        Intrinsics.checkNotNullParameter(box, "$this$box");
        deviceFeedBackResultFragment.linearParam(box, -1, -1, new Function1() { // from class: com.oplus.aiunit.vision.fv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackResultFragment.x0((LinearLayout.LayoutParams) obj);
            }
        });
        deviceFeedBackResultFragment.button(box, new Function1() { // from class: com.oplus.aiunit.vision.gv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackResultFragment.y0(feedbackOption, deviceFeedBackResultFragment, (COUIButton) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit x0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Unit y0(final FeedbackOption feedbackOption, final DeviceFeedBackResultFragment deviceFeedBackResultFragment, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        if (TextUtils.isEmpty(feedbackOption.getFid())) {
            button.setText(button.getContext().getString(R$string.device_settings_feedback_continue));
        } else {
            button.setText(button.getContext().getString(com.heytap.health.base.R$string.lib_base_share));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.iv5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceFeedBackResultFragment.A0(this.i, feedbackOption, view);
            }
        });
        ViewDsl.w5(deviceFeedBackResultFragment, button, 0, w0h.b(44.0f), new Function1() { // from class: com.oplus.aiunit.vision.jv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackResultFragment.B0((FrameLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicViewToolbarFragment
    public void k0(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        linearLayout.setGravity(1);
        Intent intent = requireActivity().getIntent();
        final String stringExtra = intent.getStringExtra("errorMsg");
        Parcelable parcelableExtra = intent.getParcelableExtra("option");
        Intrinsics.checkNotNull(parcelableExtra);
        final FeedbackOption feedbackOption = (FeedbackOption) parcelableExtra;
        resultStateView(linearLayout, new Function1() { // from class: com.oplus.aiunit.vision.dv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackResultFragment.t0(feedbackOption, stringExtra, this, (COUICompleteStateView) obj);
            }
        });
        ViewDsl.M9(this, linearLayout, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.ev5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackResultFragment.w0(this.i, feedbackOption, (FrameLayout) obj);
            }
        }, 3, null);
    }
}
