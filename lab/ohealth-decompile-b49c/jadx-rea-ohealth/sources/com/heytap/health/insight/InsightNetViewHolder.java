package com.heytap.health.insight;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.insight.InsightNetViewHolder;
import com.heytap.health.insight.feedback.FeedbackController;
import com.heytap.health.insight.feedback.FeedbackView;
import com.heytap.health.insight.view.AdaptiveLegendView;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000 72\u00020\u0001:\u00018B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010 R\u001b\u0010)\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0019\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0019\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/heytap/health/insight/InsightNetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Landroidx/lifecycle/MutableLiveData;", "updateLiveData", "<init>", "(Landroid/view/View;Landroidx/lifecycle/MutableLiveData;)V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "", "P", "(Lcom/heytap/health/health/insight/DevSignsData;)V", "g0", "", "code", "b0", "(Ljava/lang/String;)V", "", "e0", "(Lcom/heytap/health/health/insight/DevSignsData;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "Landroid/widget/ImageView;", "j", "Lkotlin/Lazy;", "X", "()Landroid/widget/ImageView;", "icon", "Landroid/widget/TextView;", "k", "Z", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, CmcdData.STREAM_TYPE_LIVE, "U", DataCollection.CONTENT, "Lcom/heytap/health/insight/view/AdaptiveLegendView;", CmcdData.OBJECT_TYPE_MANIFEST, "Y", "()Lcom/heytap/health/insight/view/AdaptiveLegendView;", "legendView", "Landroid/widget/FrameLayout;", "n", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Landroid/widget/FrameLayout;", "feedbackContainer", "Lcom/heytap/health/insight/feedback/FeedbackController;", "o", ExifInterface.LONGITUDE_WEST, "()Lcom/heytap/health/insight/feedback/FeedbackController;", "feedbackControl", TtmlNode.TAG_P, "Lcom/heytap/health/health/insight/DevSignsData;", "beforeBindData", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class InsightNetViewHolder extends RecyclerView.ViewHolder {
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<InsightNetViewHolder> updateLiveData;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy icon;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy title;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy content;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy legendView;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy feedbackContainer;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy feedbackControl;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public DevSignsData beforeBindData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightNetViewHolder(@NotNull final View itemView, @NotNull MutableLiveData<InsightNetViewHolder> updateLiveData) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(updateLiveData, "updateLiveData");
        this.updateLiveData = updateLiveData;
        this.icon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yaa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightNetViewHolder.a0(itemView);
            }
        });
        this.title = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zaa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightNetViewHolder.h0(itemView);
            }
        });
        this.content = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightNetViewHolder.R(itemView);
            }
        });
        this.legendView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightNetViewHolder.f0(itemView);
            }
        });
        this.feedbackContainer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightNetViewHolder.S(itemView);
            }
        });
        this.feedbackControl = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dba
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InsightNetViewHolder.T();
            }
        });
    }

    public static final void Q(DevSignsData devSignsData, View view) {
        f2b.o("InsightNetViewHolder", "click to " + devSignsData.getLink());
    }

    public static final TextView R(View view) {
        return (TextView) view.findViewById(R$id.insight_content);
    }

    public static final FrameLayout S(View view) {
        return (FrameLayout) view.findViewById(R$id.feedback_container);
    }

    public static final FeedbackController T() {
        return new FeedbackController();
    }

    public static final ImageView a0(View view) {
        return (ImageView) view.findViewById(R$id.insight_icon);
    }

    public static final Unit c0(InsightNetViewHolder insightNetViewHolder, String str, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        insightNetViewHolder.W().c(str, true);
        insightNetViewHolder.updateLiveData.postValue(insightNetViewHolder);
        return Unit.INSTANCE;
    }

    public static final Unit d0(InsightNetViewHolder insightNetViewHolder, String str, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        insightNetViewHolder.W().c(str, false);
        insightNetViewHolder.updateLiveData.postValue(insightNetViewHolder);
        return Unit.INSTANCE;
    }

    public static final AdaptiveLegendView f0(View view) {
        return (AdaptiveLegendView) view.findViewById(R$id.legend_view);
    }

    public static final TextView h0(View view) {
        return (TextView) view.findViewById(R$id.insight_title);
    }

    public final void P(@NotNull final DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        if (devSignsData.getLink().length() > 0) {
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eba
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InsightNetViewHolder.Q(devSignsData, view);
                }
            });
        }
        if (!e0(devSignsData)) {
            g0(devSignsData);
        }
        this.beforeBindData = devSignsData;
    }

    @NotNull
    public final TextView U() {
        Object value = this.content.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final FrameLayout V() {
        Object value = this.feedbackContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FeedbackController W() {
        return (FeedbackController) this.feedbackControl.getValue();
    }

    @NotNull
    public final ImageView X() {
        Object value = this.icon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @NotNull
    public final AdaptiveLegendView Y() {
        Object value = this.legendView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AdaptiveLegendView) value;
    }

    @NotNull
    public final TextView Z() {
        Object value = this.title.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void b0(@NotNull final String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (!W().b(code)) {
            V().setVisibility(8);
            return;
        }
        V().setVisibility(0);
        V().removeAllViews();
        FrameLayout frameLayoutV = V();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FeedbackView feedbackView = new FeedbackView(context);
        feedbackView.setOnClickPos(new Function1() { // from class: com.oplus.aiunit.vision.waa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InsightNetViewHolder.c0(this.i, code, (View) obj);
            }
        });
        feedbackView.setOnClickNeg(new Function1() { // from class: com.oplus.aiunit.vision.xaa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InsightNetViewHolder.d0(this.i, code, (View) obj);
            }
        });
        frameLayoutV.addView(feedbackView);
    }

    public final boolean e0(DevSignsData devSignsData) {
        boolean zAreEqual = Intrinsics.areEqual(devSignsData, this.beforeBindData);
        f2b.o("InsightNetViewHolder", "isDataSame this:" + this + Consistents.CONTACT_DOS + this.beforeBindData);
        f2b.o("InsightNetViewHolder", "isDataSame " + devSignsData.getCode() + ", result:" + zAreEqual);
        return zAreEqual;
    }

    public abstract void g0(@NotNull DevSignsData devSignsData);
}
