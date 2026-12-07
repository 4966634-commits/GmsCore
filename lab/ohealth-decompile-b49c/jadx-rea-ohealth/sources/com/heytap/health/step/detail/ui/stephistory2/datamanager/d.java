package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.RibbonDialog;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailDayFrag;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gv9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.xye;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\u00020\u0001:\u00011B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/d;", "Lcom/oplus/aiunit/vision/gv9;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;", "fragment", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/a;", "stepCardView", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/a;)V", "", "c", "()V", "R", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;", "getFragment", "()Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailDayFrag;", "j", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/a;", "getStepCardView", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/a;", "Lcom/oplus/aiunit/vision/zdl;", "k", "Lcom/oplus/aiunit/vision/zdl;", "getStepStat", "()Lcom/oplus/aiunit/vision/zdl;", "setStepStat", "(Lcom/oplus/aiunit/vision/zdl;)V", "stepStat", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "getDetailViewModel", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "setDetailViewModel", "(Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;)V", "detailViewModel", "Landroid/content/Context;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "context", "Lcom/heytap/health/step/detail/ui/stephistory2/RibbonDialog;", "n", "Lcom/heytap/health/step/detail/ui/stephistory2/RibbonDialog;", "mRibbonDialog", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepCardCheckInLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepCardCheckInLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepCardCheckInLogic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
/* loaded from: classes11.dex */
public final class d implements gv9 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final StepDetailDayFrag fragment;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final com.heytap.health.step.detail.ui.stephistory2.detailitem.a stepCardView;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public StepStat stepStat;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public StepDetailViewModel detailViewModel;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Context context;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public RibbonDialog mRibbonDialog;

    public d(@NotNull StepDetailDayFrag fragment, @Nullable com.heytap.health.step.detail.ui.stephistory2.detailitem.a aVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.stepCardView = aVar;
        a.Companion companion = a.INSTANCE;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.stepStat = new StepStat(companion.p(localDateNow), 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262142, null);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.detailViewModel = (StepDetailViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(StepDetailViewModel.class);
        this.context = fragment.getContext();
        FragmentActivity activity = fragment.getActivity();
        this.mRibbonDialog = activity != null ? new RibbonDialog(activity) : null;
        if (aVar != null) {
            aVar.setOnClickPunchBtnListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u7l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.health.step.detail.ui.stephistory2.datamanager.d.b(this.i, view);
                }
            });
        }
    }

    public static final void b(d dVar, View view) {
        f2b.o("StepDetailCheckInLogic", "click punch ptn,go checkIn");
        ((gv9) xye.d(gv9.class, dVar)).R();
    }

    @Override // com.oplus.aiunit.vision.gv9
    public void R() {
        c();
    }

    public final void c() {
        f2b.o("StepDetailCheckInLogic", "checkIn");
        pqc.a().c("moduleid", 2);
        if (this.fragment.getContext() instanceof Activity) {
            if (this.stepStat.getStep() < this.stepStat.getStepGoal()) {
                Toast.makeText(this.context, xt7.f(R$string.step_step_card_step_not_reached), 0).show();
            } else if (wrc.e()) {
                f2b.o("StepDetailCheckInLogic", "click stepCard checkIn button,start sync data to cloud!");
            } else {
                Toast.makeText(this.context, xt7.f(com.heytap.health.base.R$string.lib_base_webview_network_not_connected), 0).show();
                f2b.o("StepDetailCheckInLogic", "step card page button click no netWork!!");
            }
        }
    }
}
