package com.oplus.aiunit.vision;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailDayFrag;
import com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0001\u0012B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0003\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/ael;", "", "", "isFromFamily", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "detailViewModel", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;", "fragment", "Lkotlin/Function0;", "", "explainViewHasRemoved", "<init>", "(ZLandroidx/recyclerview/widget/RecyclerView;Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View$OnClickListener;", "onClickListener", "setOnCLickStepCardListener", "(Landroid/view/View$OnClickListener;)V", "Z", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "getDetailViewModel", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper;", "d", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper;", "stepRecycleAttrHelper", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/d;", "e", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/d;", "stepCardCheckInLogic", "f", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ael {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isFromFamily;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView recyclerView;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final StepDetailViewModel detailViewModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final StepRecycleAttrHelper stepRecycleAttrHelper;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public com.heytap.health.step.detail.ui.stephistory2.datamanager.d stepCardCheckInLogic;

    public ael(boolean z, @NotNull RecyclerView recyclerView, @NotNull StepDetailViewModel detailViewModel, @NotNull StepDetailDayFrag fragment, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(detailViewModel, "detailViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.isFromFamily = z;
        this.recyclerView = recyclerView;
        this.detailViewModel = detailViewModel;
        StepRecycleAttrHelper stepRecycleAttrHelper = new StepRecycleAttrHelper(recyclerView.getContext(), BaseItemView.CARD_MODE.DAY, z);
        this.stepRecycleAttrHelper = stepRecycleAttrHelper;
        stepRecycleAttrHelper.q(recyclerView, function0);
        this.stepCardCheckInLogic = new com.heytap.health.step.detail.ui.stephistory2.datamanager.d(fragment, stepRecycleAttrHelper.g());
        stepRecycleAttrHelper.o(detailViewModel);
    }

    public final void a() {
        this.stepRecycleAttrHelper.c();
    }

    public final void b() {
        this.stepRecycleAttrHelper.y();
    }

    public final void c() {
        f2b.o("StepDetailStatAllViewHelper", "onActivityDestroyed");
        this.stepRecycleAttrHelper.d();
    }

    public final void setOnCLickStepCardListener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        com.heytap.health.step.detail.ui.stephistory2.detailitem.a aVarG = this.stepRecycleAttrHelper.g();
        if (aVarG != null) {
            aVarG.setOnClickListener(onClickListener);
        }
    }

    public /* synthetic */ ael(boolean z, RecyclerView recyclerView, StepDetailViewModel stepDetailViewModel, StepDetailDayFrag stepDetailDayFrag, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, recyclerView, stepDetailViewModel, stepDetailDayFrag, (i & 16) != 0 ? null : function0);
    }
}
