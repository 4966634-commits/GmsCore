package com.heytap.health.insight.feedback;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.insight.feedback.FeedbackView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/insight/feedback/FeedbackView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Landroid/view/View;", "", "doSomethingOnClickPos", "setOnClickPos", "(Lkotlin/jvm/functions/Function1;)V", "doSomethingOnClickNeg", "setOnClickNeg", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/View;", "rootView", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "posBtn", "k", "negBtn", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FeedbackView extends ConstraintLayout {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final View rootView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TextView posBtn;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TextView negBtn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.health_insight_feedback, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R$id.pos_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.posBtn = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.neg_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.negBtn = (TextView) viewFindViewById2;
    }

    public static final void d(FeedbackView feedbackView, Function1 function1, View view) {
        Toast.makeText(feedbackView.getContext(), w0h.j(R$string.health_insight_feedback_thankful_advice), 0).show();
        function1.invoke(feedbackView.negBtn);
    }

    public static final void e(Function1 function1, FeedbackView feedbackView, View view) {
        function1.invoke(feedbackView.posBtn);
    }

    public final void setOnClickNeg(@NotNull final Function1<? super View, Unit> doSomethingOnClickNeg) {
        Intrinsics.checkNotNullParameter(doSomethingOnClickNeg, "doSomethingOnClickNeg");
        this.negBtn.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lk7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackView.d(this.i, doSomethingOnClickNeg, view);
            }
        });
    }

    public final void setOnClickPos(@NotNull final Function1<? super View, Unit> doSomethingOnClickPos) {
        Intrinsics.checkNotNullParameter(doSomethingOnClickPos, "doSomethingOnClickPos");
        f2b.o("InsightFeedbackView", "setOnClickPos");
        this.posBtn.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mk7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackView.e(doSomethingOnClickPos, this, view);
            }
        });
    }
}
