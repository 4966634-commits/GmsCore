package com.heytap.health.devicelog;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.sporthealth.blib.basic.ui.BasicStateActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/heytap/health/devicelog/DeviceFeedBackResultActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicStateActivity;", "Lcom/heytap/health/devicelog/FeedBackViewModel;", "<init>", "()V", "", "Ba", "()I", "Lcom/heytap/health/devicelog/DeviceFeedBackResultFragment;", "Da", "()Lcom/heytap/health/devicelog/DeviceFeedBackResultFragment;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DeviceFeedBackResultActivity extends BasicStateActivity<FeedBackViewModel> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = BasicStateActivity.k;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/devicelog/DeviceFeedBackResultActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "option", "", "errorMsg", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/devicelog/feedback/FeedbackOption;Ljava/lang/String;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceFeedBackResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFeedBackResult.kt\ncom/heytap/health/devicelog/DeviceFeedBackResultActivity$Companion\n+ 2 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n*L\n1#1,110:1\n776#2,2:111\n*S KotlinDebug\n*F\n+ 1 DeviceFeedBackResult.kt\ncom/heytap/health/devicelog/DeviceFeedBackResultActivity$Companion\n*L\n24#1:111,2\n*E\n"})
    /* renamed from: com.heytap.health.devicelog.DeviceFeedBackResultActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(Companion companion, Context context, FeedbackOption feedbackOption, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            companion.a(context, feedbackOption, str);
        }

        public final void a(@NotNull Context context, @Nullable FeedbackOption option, @Nullable String errorMsg) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DeviceFeedBackResultActivity.class);
            intent.putExtra("option", option);
            intent.putExtra("errorMsg", errorMsg);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    public int Ba() {
        return 0;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity
    @NotNull
    /* renamed from: Da, reason: merged with bridge method [inline-methods] */
    public DeviceFeedBackResultFragment Aa() {
        return new DeviceFeedBackResultFragment();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicStateActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }
}
