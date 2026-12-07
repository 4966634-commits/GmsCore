package com.heytap.health.sleep.week.card;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.week.adapter.SleepQualityAdapter;
import com.heytap.health.sleep.week.card.SleepQualityCard;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.ofj;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.vxi;
import com.support.panel.R$style;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010$\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010%J7\u0010&\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J7\u0010(\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010'J7\u0010)\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010'J7\u0010*\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0002¢\u0006\u0004\b*\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010<R\u0016\u0010@\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010?R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010AR\u0016\u0010C\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010E¨\u0006G"}, d2 = {"Lcom/heytap/health/sleep/week/card/SleepQualityCard;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "healthFrgType", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Lcom/heytap/health/healthbase/util/HealthFrgType;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "", "e", "()I", "visibility", "x", "(I)V", "Lcom/oplus/aiunit/vision/ofj;", "sleepTimeAverageBean", "u", "(Lcom/oplus/aiunit/vision/ofj;)V", "position", "y", "(Lcom/oplus/aiunit/vision/ofj;I)V", "Landroid/widget/TextView;", "tvTime", "tvStatus", "tvTip1", "tvTip2", "w", "(Lcom/oplus/aiunit/vision/ofj;ILandroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V", "r", "(Lcom/oplus/aiunit/vision/ofj;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V", "t", "v", "z", TtmlNode.TAG_P, "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "q", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "getHealthFrgType", "()Lcom/heytap/health/healthbase/util/HealthFrgType;", "Lcom/heytap/health/sleep/week/adapter/SleepQualityAdapter;", "Lcom/heytap/health/sleep/week/adapter/SleepQualityAdapter;", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Landroid/widget/TextView;", "tvNoData", "Landroid/view/View;", "vPaddingTop", "Landroidx/fragment/app/FragmentActivity;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "Lcom/oplus/aiunit/vision/ofj;", "I", "paddingTopVisibility", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "COUIBottomSheetDialog", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepQualityCard extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final HealthFrgType healthFrgType;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public SleepQualityAdapter adapter;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recycler;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView tvNoData;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public View vPaddingTop;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public ofj sleepTimeAverageBean;

    /* renamed from: x, reason: from kotlin metadata */
    public int paddingTopVisibility;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog COUIBottomSheetDialog;

    public SleepQualityCard(@NotNull BaseFragment fragment, @NotNull HealthFrgType healthFrgType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(healthFrgType, "healthFrgType");
        this.fragment = fragment;
        this.healthFrgType = healthFrgType;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
        this.paddingTopVisibility = 8;
    }

    public static final void s(SleepQualityCard sleepQualityCard, int i) {
        f2b.o("SleepQualityCard", "OnItemClick:" + i);
        SleepQualityAdapter sleepQualityAdapter = sleepQualityCard.adapter;
        ofj item = sleepQualityAdapter != null ? sleepQualityAdapter.getItem(i) : null;
        if (item != null) {
            sleepQualityCard.y(item, i);
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_history_view_quality_card;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        HealthFrgType healthFrgType = this.healthFrgType;
        if (healthFrgType == HealthFrgType.MONTH || healthFrgType == HealthFrgType.YEAR || cardView == null) {
            return;
        }
        rlo.d(this.fragment, cardView);
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull final Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.tvCardTitle);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewA).setText(R$string.health_sleep_quality);
        View viewA2 = a(cardView, R$id.tvNoData);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvNoData = (TextView) viewA2;
        View viewA3 = a(cardView, R$id.v_padding_top);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.view.View");
        this.vPaddingTop = viewA3;
        View viewA4 = a(cardView, R$id.rvCardList);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewA4;
        this.recycler = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.sleep.week.card.SleepQualityCard$initView$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            });
        }
        SleepQualityAdapter sleepQualityAdapter = new SleepQualityAdapter(context, new ArrayList());
        this.adapter = sleepQualityAdapter;
        sleepQualityAdapter.setOnItemClickListener(new BaseRecyclerAdapter.b() { // from class: com.oplus.aiunit.vision.k8j
            @Override // com.heytap.health.base.base.BaseRecyclerAdapter.b
            public final void a(int i) {
                SleepQualityCard.s(this.a, i);
            }
        });
        RecyclerView recyclerView2 = this.recycler;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        View view = this.vPaddingTop;
        if (view != null) {
            view.setVisibility(this.paddingTopVisibility);
        }
        u(this.sleepTimeAverageBean);
    }

    public final void r(ofj sleepTimeAverageBean, TextView tvTime, TextView tvStatus, TextView tvTip1, TextView tvTip2) {
        tvTime.setText(j55.d(sleepTimeAverageBean.getTotalDeepSleepAverageTime(), 34.0f, 0, false, 0));
        int iA = vxi.a(sleepTimeAverageBean.getDeepSleepScale());
        String string = this.fragmentActivity.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iA == -2) {
            string = this.fragmentActivity.getString(R$string.health_sleep_over_less);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iA == -1) {
            string = this.fragmentActivity.getString(R$string.health_sleep_rahter_less);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.fragmentActivity.getString(R$string.health_sleep_analyze_tip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{c3d.h(sleepTimeAverageBean.getDeepSleepScale()), string}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvStatus.setText(str);
        tvTip1.setText(R$string.health_sleep_deep_desc_1);
        tvTip2.setText(R$string.health_sleep_deep_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_daily_deep));
        }
    }

    public final void t(ofj sleepTimeAverageBean, TextView tvTime, TextView tvStatus, TextView tvTip1, TextView tvTip2) {
        tvTime.setText(j55.d(sleepTimeAverageBean.getTotalLightSleepAverageTime(), 34.0f, 0, false, 0));
        int iB = vxi.b(sleepTimeAverageBean.getTotalRemSleepAverageTime(), sleepTimeAverageBean.getLightSleepScale());
        String string = this.fragmentActivity.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iB == 1) {
            string = this.fragmentActivity.getString(R$string.health_sleep_rather_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iB == 2) {
            string = this.fragmentActivity.getString(R$string.health_sleep_over_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.fragmentActivity.getString(R$string.health_sleep_analyze_tip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{c3d.h(sleepTimeAverageBean.getLightSleepScale()), string}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvStatus.setText(str);
        if (sleepTimeAverageBean.getTotalRemSleepAverageTime() > 0) {
            tvTip1.setText(R$string.health_sleep_light_desc_has_rem);
        } else {
            tvTip1.setText(R$string.health_sleep_light_desc_no_rem);
        }
        tvTip2.setText(R$string.health_sleep_lightly_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_daily_light));
        }
    }

    public final void u(@Nullable ofj sleepTimeAverageBean) {
        this.sleepTimeAverageBean = sleepTimeAverageBean;
        if (this.tvNoData == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (sleepTimeAverageBean != null) {
            int i = sleepTimeAverageBean.getTotalRemSleepAverageTime() <= 0 ? 2 : 3;
            if (i >= 0) {
                int i2 = 0;
                while (true) {
                    arrayList.add(sleepTimeAverageBean);
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            TextView textView = this.tvNoData;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RecyclerView recyclerView = this.recycler;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.tvNoData;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.recycler;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        SleepQualityAdapter sleepQualityAdapter = this.adapter;
        if (sleepQualityAdapter != null) {
            sleepQualityAdapter.x(arrayList);
        }
    }

    public final void v(ofj sleepTimeAverageBean, TextView tvTime, TextView tvStatus, TextView tvTip1, TextView tvTip2) {
        tvTime.setText(j55.d(sleepTimeAverageBean.getTotalRemSleepAverageTime(), 34.0f, 0, false, 0));
        int iC = vxi.c(sleepTimeAverageBean.getRemSleepScale());
        String string = this.fragmentActivity.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iC == -1) {
            string = this.fragmentActivity.getString(R$string.health_sleep_rahter_less);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iC == 1) {
            string = this.fragmentActivity.getString(R$string.health_sleep_rather_more);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.fragmentActivity.getString(R$string.health_sleep_analyze_tip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{c3d.h(sleepTimeAverageBean.getRemSleepScale()), string}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvStatus.setText(str);
        tvTip1.setText(R$string.health_sleep_rem_tip1);
        tvTip2.setText(R$string.health_sleep_rem_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_daily_wake));
        }
    }

    public final void w(ofj sleepTimeAverageBean, int position, TextView tvTime, TextView tvStatus, TextView tvTip1, TextView tvTip2) {
        tvStatus.setVisibility(0);
        if (position == 0) {
            r(sleepTimeAverageBean, tvTime, tvStatus, tvTip1, tvTip2);
            return;
        }
        if (position == 1) {
            t(sleepTimeAverageBean, tvTime, tvStatus, tvTip1, tvTip2);
            return;
        }
        if (position != 2) {
            if (position != 3) {
                return;
            }
            z(sleepTimeAverageBean, tvTime, tvStatus, tvTip1, tvTip2);
        } else if (sleepTimeAverageBean.getTotalRemSleepAverageTime() > 0) {
            v(sleepTimeAverageBean, tvTime, tvStatus, tvTip1, tvTip2);
        } else {
            z(sleepTimeAverageBean, tvTime, tvStatus, tvTip1, tvTip2);
        }
    }

    public final void x(int visibility) {
        this.paddingTopVisibility = visibility;
        View view = this.vPaddingTop;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public final void y(ofj sleepTimeAverageBean, int position) {
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            if (baseCOUIBottomSheetDialog.isShowing()) {
                BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.COUIBottomSheetDialog;
                Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
                baseCOUIBottomSheetDialog2.dismiss();
            }
        }
        View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_day_analyze_dialog, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_time);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_status);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_tip1);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = new BaseCOUIBottomSheetDialog(this.fragmentActivity, R$style.DefaultBottomSheetDialog);
        this.COUIBottomSheetDialog = baseCOUIBottomSheetDialog3;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.setContentView(viewInflate);
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNull(textView3);
        Intrinsics.checkNotNull(textView4);
        w(sleepTimeAverageBean, position, textView, textView2, textView3, textView4);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog4 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog4);
        baseCOUIBottomSheetDialog4.show();
    }

    public final void z(ofj sleepTimeAverageBean, TextView tvTime, TextView tvStatus, TextView tvTip1, TextView tvTip2) {
        tvTime.setText(j55.d(sleepTimeAverageBean.getTotalWakeSleepAverageTime(), 34.0f, 0, false, 0));
        int iD = vxi.d(sleepTimeAverageBean.getTotalWakeSleepAverageTime());
        String string = this.fragmentActivity.getString(R$string.health_sleep_normal);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (iD == 1) {
            string = this.fragmentActivity.getString(R$string.health_sleep_rather_long);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (iD == 2) {
            string = this.fragmentActivity.getString(R$string.health_sleep_over_long);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = this.fragmentActivity.getString(R$string.health_sleep_analyze_tip2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        tvStatus.setText(str);
        tvTip1.setText(R$string.health_sleep_wake_tip1);
        tvTip2.setText(R$string.health_sleep_wake_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_daily_awake));
        }
    }
}
