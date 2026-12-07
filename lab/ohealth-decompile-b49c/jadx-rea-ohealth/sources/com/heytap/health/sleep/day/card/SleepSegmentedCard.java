package com.heytap.health.sleep.day.card;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.adapter.SleepAnalyzeAdapter;
import com.heytap.health.sleep.adapter.SleepFrgAdapter;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.card.SleepSegmentedCard;
import com.heytap.health.sleep.day.viewmodel.SleepCardStyleViewModel;
import com.heytap.health.sleep.view.DoubleProgressView;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.mp9;
import com.oplus.aiunit.vision.nw9;
import com.oplus.aiunit.vision.qui;
import com.oplus.aiunit.vision.r3j;
import com.oplus.aiunit.vision.rlo;
import com.support.panel.R$style;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u001aJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010<R\u0018\u0010B\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010<¨\u0006C"}, d2 = {"Lcom/heytap/health/sleep/day/card/SleepSegmentedCard;", "Lcom/heytap/health/sleep/day/card/h;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "w", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "J", "()V", "Lcom/oplus/aiunit/vision/r3j;", "sleepFrgBean", "H", "(Lcom/oplus/aiunit/vision/r3j;)V", "", "Lcom/oplus/aiunit/vision/qui;", "L", "(Lcom/oplus/aiunit/vision/r3j;)Ljava/util/List;", "I", "K", "B", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroidx/fragment/app/FragmentActivity;", "C", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "D", "Landroid/view/View;", "rootView", "Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/sleep/adapter/SleepAnalyzeAdapter;", "adapter", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "G", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "bottomSheetDialog", "Lcom/heytap/health/sleep/adapter/SleepFrgAdapter;", "Lcom/heytap/health/sleep/adapter/SleepFrgAdapter;", "sleepFrgAdapter", "bottomSheetDialog2", "bottomSheetDialog3", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepSegmentedCard extends h {

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public SleepAnalyzeAdapter adapter;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public SleepFrgAdapter sleepFrgAdapter;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog2;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog3;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/sleep/day/card/SleepSegmentedCard$a", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements mp9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("sleep_progress_bubble_tips", true);
            SleepSegmentedCard.this.I();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepSegmentedCard(@NotNull SleepHistoryDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        super(fragment, SleepCardStyleViewModel.SleepCardStyle.SLEEP_ANALYSIS);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
    }

    public static final void G(SleepSegmentedCard sleepSegmentedCard, r3j sleepFrgBean) {
        Intrinsics.checkNotNullParameter(sleepFrgBean, "sleepFrgBean");
        if (sleepFrgBean.r()) {
            sleepSegmentedCard.K(sleepFrgBean);
        } else {
            sleepSegmentedCard.H(sleepFrgBean);
        }
    }

    public final void H(r3j sleepFrgBean) {
        if (this.bottomSheetDialog == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_frg_dialog, (ViewGroup) null);
            RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.recyclerView);
            final FragmentActivity fragmentActivity = this.fragmentActivity;
            recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity) { // from class: com.heytap.health.sleep.day.card.SleepSegmentedCard$showBottomDialog$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return true;
                }
            });
            SleepFrgAdapter sleepFrgAdapter = new SleepFrgAdapter(this.fragmentActivity, L(sleepFrgBean));
            this.sleepFrgAdapter = sleepFrgAdapter;
            Intrinsics.checkNotNull(sleepFrgAdapter);
            recyclerView.setAdapter(sleepFrgAdapter);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(this.fragmentActivity, R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_stage));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        } else {
            SleepFrgAdapter sleepFrgAdapter2 = this.sleepFrgAdapter;
            Intrinsics.checkNotNull(sleepFrgAdapter2);
            sleepFrgAdapter2.x(L(sleepFrgBean));
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    public final void I() {
        if (this.bottomSheetDialog2 == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_frg_chart_explanation_dialog, (ViewGroup) null);
            DoubleProgressView doubleProgressView = (DoubleProgressView) viewInflate.findViewById(R$id.progress_view_sleep1);
            DoubleProgressView doubleProgressView2 = (DoubleProgressView) viewInflate.findViewById(R$id.progress_view_sleep2);
            DoubleProgressView doubleProgressView3 = (DoubleProgressView) viewInflate.findViewById(R$id.progress_view_sleep3);
            DoubleProgressView doubleProgressView4 = (DoubleProgressView) viewInflate.findViewById(R$id.progress_view_sleep4);
            doubleProgressView.setOneProgressColor(ContextCompat.getColor(this.fragmentActivity, R$color.health_sleep_3c41b0));
            doubleProgressView.setTwoProgressColor(ContextCompat.getColor(this.fragmentActivity, R$color.health_sleep_cc3C41B0));
            doubleProgressView.setOneMinProgress(0.0f);
            doubleProgressView.setOneMaxProgress(30.0f);
            doubleProgressView.setTwoMinProgress(25.0f);
            doubleProgressView.setTwoMaxProgress(50.0f);
            doubleProgressView2.setOneMinProgress(0.0f);
            doubleProgressView2.setOneMaxProgress(25.0f);
            doubleProgressView2.setTwoMinProgress(25.0f);
            doubleProgressView2.setTwoMaxProgress(50.0f);
            doubleProgressView3.setOneMinProgress(0.0f);
            doubleProgressView3.setOneMaxProgress(15.0f);
            doubleProgressView3.setTwoMinProgress(30.0f);
            doubleProgressView3.setTwoMaxProgress(50.0f);
            doubleProgressView4.setOneMinProgress(0.0f);
            doubleProgressView4.setOneMaxProgress(60.0f);
            doubleProgressView4.setTwoMinProgress(30.0f);
            doubleProgressView4.setTwoMaxProgress(50.0f);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(this.fragmentActivity, R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog2 = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_frg_description_title));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog2;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog2;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    public final void J() {
        if (hnh.m("health_sleep_share_preference").g("sleep_progress_bubble_tips")) {
            return;
        }
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setVisibility(0);
    }

    public final void K(r3j sleepFrgBean) {
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.bottomSheetDialog3;
        if (baseCOUIBottomSheetDialog != null) {
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            if (baseCOUIBottomSheetDialog.isShowing()) {
                BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog3;
                Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
                baseCOUIBottomSheetDialog2.dismiss();
            }
        }
        if (this.bottomSheetDialog3 == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_day_analyze_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_time);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_status);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_tip1);
            TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_tip2);
            textView.setText(j55.d(sleepFrgBean.n(), 34.0f, 0, false, 0));
            textView2.setText(R$string.health_sleep_nap_ideal_range);
            textView3.setText(R$string.health_sleep_nap_tip1);
            textView4.setText(R$string.health_sleep_nap_tip2);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = new BaseCOUIBottomSheetDialog(this.fragmentActivity, R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog3 = baseCOUIBottomSheetDialog3;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
            baseCOUIBottomSheetDialog3.setContentView(viewInflate);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog4 = this.bottomSheetDialog3;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog4);
            baseCOUIBottomSheetDialog4.setTitle(this.fragmentActivity.getString(R$string.health_sleep_nap_time_title_v2));
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog5 = this.bottomSheetDialog3;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog5);
        baseCOUIBottomSheetDialog5.show();
    }

    public final List<qui> L(r3j sleepFrgBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new qui(1, sleepFrgBean));
        arrayList.add(new qui(2, sleepFrgBean));
        if (sleepFrgBean.m() > 0) {
            arrayList.add(new qui(3, sleepFrgBean));
        }
        arrayList.add(new qui(4, sleepFrgBean));
        return arrayList;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_day_segment_view;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(getFragment(), cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.bubble_view);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthBubbleView");
        this.bubbleView = (HealthBubbleView) viewA;
        View viewA2 = a(cardView, R$id.rootView);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.view.View");
        this.rootView = viewA2;
        View viewA3 = a(cardView, R$id.rv_analyze);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewA3;
        final FragmentActivity fragmentActivity = this.fragmentActivity;
        recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity) { // from class: com.heytap.health.sleep.day.card.SleepSegmentedCard$initView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        SleepAnalyzeAdapter sleepAnalyzeAdapter = new SleepAnalyzeAdapter(this.fragmentActivity, new ArrayList(), new nw9() { // from class: com.oplus.aiunit.vision.kbj
            @Override // com.oplus.aiunit.vision.nw9
            public final void a(r3j r3jVar) {
                SleepSegmentedCard.G(this.a, r3jVar);
            }
        });
        this.adapter = sleepAnalyzeAdapter;
        recyclerView.setAdapter(sleepAnalyzeAdapter);
        HealthBubbleView healthBubbleView = this.bubbleView;
        if (healthBubbleView != null) {
            healthBubbleView.setOnBubbleClickListener(new a());
        }
    }

    @Override // com.heytap.health.sleep.day.card.b
    public void w(@NotNull SleepDayBean curSleepDayBean) {
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        super.w(curSleepDayBean);
        if (this.bubbleView == null) {
            return;
        }
        List<r3j> sleepFrgBeanList = curSleepDayBean.getSleepFrgBeanList();
        boolean zR = sleepFrgBeanList.size() == 1 ? sleepFrgBeanList.get(0).r() : false;
        if (!curSleepDayBean.hasRealSleepData() || zR) {
            D(false);
        } else {
            D(true);
            SleepAnalyzeAdapter sleepAnalyzeAdapter = this.adapter;
            Intrinsics.checkNotNull(sleepAnalyzeAdapter);
            sleepAnalyzeAdapter.C(curSleepDayBean.getSleepFrgBeanList());
            J();
        }
        A();
    }
}
