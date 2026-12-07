package com.heytap.health.sleep.day.card;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.card.SleepDayViewPageCard;
import com.heytap.health.sleep.day.view.SleepDayViewPage2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mp9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.wv8;
import com.support.panel.R$style;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001ZB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010\"J\u001d\u0010'\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0019¢\u0006\u0004\b'\u0010(J\u001b\u0010,\u001a\u00020\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u00102R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010$R\u0016\u0010X\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010$¨\u0006["}, d2 = {"Lcom/heytap/health/sleep/day/card/SleepDayViewPageCard;", "Lcom/heytap/health/sleep/day/card/b;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "", "L", "()Z", "", "curDayTimestamp", "", "N", "(J)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "", "e", "()I", "", "allDataList", "currentItemIndex", UserInfo.SEX_OTHER, "(Ljava/util/List;I)V", "H", "()V", "R", "J", "timestamp", "currentItem", "I", "(JI)V", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "dataList", "M", "(Ljava/util/List;)V", "curSleepDayBean", "w", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "Q", "(Landroid/content/Context;)V", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "K", "()Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "setFragment", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;)V", "x", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "y", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rootConView", "Lcom/heytap/health/sleep/day/view/SleepDayViewPage2;", "z", "Lcom/heytap/health/sleep/day/view/SleepDayViewPage2;", "sleepDayViewPage", "Landroid/widget/TextView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/TextView;", "tvTimeCrossDaysTip", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "B", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "C", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "bottomSheetDialog", "D", "Z", "isScrolling", ExifInterface.LONGITUDE_EAST, "lastDayTime", UserInfo.SEX_FEMALE, "lastRefreshTimestamp", "G", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepDayViewPageCard extends com.heytap.health.sleep.day.card.b {
    public static final int H = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public TextView tvTimeCrossDaysTip;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isScrolling;

    /* renamed from: E, reason: from kotlin metadata */
    public long lastDayTime;

    /* renamed from: F, reason: from kotlin metadata */
    public long lastRefreshTimestamp;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public SleepHistoryDayFragment fragment;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout rootConView;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public SleepDayViewPage2 sleepDayViewPage;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/sleep/day/card/SleepDayViewPageCard$b", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements mp9 {
        public final /* synthetic */ Context b;

        public b(Context context) {
            this.b = context;
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("sleep_data_calibration_bubble_tips", true);
            SleepDayViewPageCard.this.Q(this.b);
        }
    }

    public SleepDayViewPageCard(@NotNull SleepHistoryDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.familyConfigBean = familyMoreDataDetailConfigBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L() {
        return this.familyConfigBean != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(long curDayTimestamp) {
        f2b.o("SleepDayViewPageCard", "refreshCardView:" + curDayTimestamp);
        if (this.lastRefreshTimestamp != curDayTimestamp) {
            this.lastRefreshTimestamp = curDayTimestamp;
            this.fragment.V0().n(curDayTimestamp);
            this.fragment.U0().j(curDayTimestamp, 3);
        } else {
            f2b.o("SleepDayViewPageCard", "Need not refresh:" + curDayTimestamp);
        }
    }

    public static final void P(SleepDayViewPageCard sleepDayViewPageCard) {
        SleepDayViewPage2 sleepDayViewPage2 = sleepDayViewPageCard.sleepDayViewPage;
        PagerAdapter adapter = sleepDayViewPage2 != null ? sleepDayViewPage2.getAdapter() : null;
        SleepDayViewPage2.ChartPageAdapter chartPageAdapter = adapter instanceof SleepDayViewPage2.ChartPageAdapter ? (SleepDayViewPage2.ChartPageAdapter) adapter : null;
        View viewB = chartPageAdapter != null ? chartPageAdapter.getCurrentView() : null;
        f2b.o("SleepDayViewPageCard", "setAllDataList post: currentView is null: " + (viewB == null) + ", visibility: " + (viewB != null ? Integer.valueOf(viewB.getVisibility()) : null));
        if (viewB == null || viewB.getVisibility() == 0) {
            return;
        }
        f2b.v("SleepDayViewPageCard", "setAllDataList: currentView is not visible, force set to VISIBLE");
        viewB.setVisibility(0);
        SleepDayViewPage2 sleepDayViewPage22 = sleepDayViewPageCard.sleepDayViewPage;
        if (sleepDayViewPage22 != null) {
            sleepDayViewPage22.j();
        }
    }

    public final void H() {
        SleepDayViewPage2 sleepDayViewPage2 = this.sleepDayViewPage;
        if (sleepDayViewPage2 != null) {
            sleepDayViewPage2.j();
        }
    }

    public final void I(long timestamp, int currentItem) {
        SleepDayViewPage2 sleepDayViewPage2 = this.sleepDayViewPage;
        if (sleepDayViewPage2 != null) {
            sleepDayViewPage2.setCurrentItem(currentItem, false);
        }
        N(timestamp);
    }

    public final void J() {
        SleepDayViewPage2 sleepDayViewPage2 = this.sleepDayViewPage;
        if (sleepDayViewPage2 != null) {
            Intrinsics.checkNotNull(sleepDayViewPage2);
            sleepDayViewPage2.setCurrentItem(sleepDayViewPage2.getCurrentItem() + 1, true);
        }
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public final SleepHistoryDayFragment getFragment() {
        return this.fragment;
    }

    public final void M(@NotNull List<SleepDayBean> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        f2b.o("SleepDayViewPageCard", "refresh:" + dataList.size());
        SleepDayViewPage2 sleepDayViewPage2 = this.sleepDayViewPage;
        if (sleepDayViewPage2 != null) {
            sleepDayViewPage2.l(dataList);
        }
    }

    public final void O(@NotNull List<Long> allDataList, int currentItemIndex) {
        Intrinsics.checkNotNullParameter(allDataList, "allDataList");
        f2b.o("SleepDayViewPageCard", "setAllDataList: size=" + allDataList.size() + ", currentItem=" + currentItemIndex);
        SleepDayViewPage2 sleepDayViewPage2 = this.sleepDayViewPage;
        if (sleepDayViewPage2 != null) {
            sleepDayViewPage2.setData(allDataList);
        }
        SleepDayViewPage2 sleepDayViewPage22 = this.sleepDayViewPage;
        if (sleepDayViewPage22 != null) {
            sleepDayViewPage22.setCurrentItem(currentItemIndex, false);
        }
        SleepDayViewPage2 sleepDayViewPage23 = this.sleepDayViewPage;
        if (sleepDayViewPage23 != null) {
            sleepDayViewPage23.post(new Runnable() { // from class: com.oplus.aiunit.vision.x2j
                @Override // java.lang.Runnable
                public final void run() {
                    SleepDayViewPageCard.P(this.i);
                }
            });
        }
        N(allDataList.get(currentItemIndex).longValue());
    }

    public final void Q(Context context) {
        if (this.bottomSheetDialog == null) {
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.health_sleep_day_explanation_dialog, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(context, R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setContentView(viewInflate);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setTitle(context.getString(R$string.health_sleep_data_how_calibration));
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    public final void R() {
        SleepDayViewPage2 sleepDayViewPage2 = this.sleepDayViewPage;
        if (sleepDayViewPage2 != null) {
            Intrinsics.checkNotNull(sleepDayViewPage2);
            sleepDayViewPage2.setCurrentItem(sleepDayViewPage2.getCurrentItem() - 1, true);
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_day_view_page_card;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        ConstraintLayout constraintLayout = this.rootConView;
        if (constraintLayout != null) {
            rlo.d(this.fragment, constraintLayout);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.rootConView);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.rootConView = (ConstraintLayout) viewA;
        View viewA2 = a(cardView, R$id.sleep_day_viewpage);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type com.heytap.health.sleep.day.view.SleepDayViewPage2");
        this.sleepDayViewPage = (SleepDayViewPage2) viewA2;
        View viewA3 = a(cardView, R$id.tv_time_cross_days_tip);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTimeCrossDaysTip = (TextView) viewA3;
        SleepDayViewPage2 sleepDayViewPage2 = this.sleepDayViewPage;
        if (sleepDayViewPage2 != null) {
            sleepDayViewPage2.setFamilyConfig(this.familyConfigBean);
        }
        this.fragment.getViewLifecycleOwnerLiveData().observe(this.fragment.requireActivity(), new Observer<LifecycleOwner>() { // from class: com.heytap.health.sleep.day.card.SleepDayViewPageCard$initView$1
            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(final LifecycleOwner value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Lifecycle lifecycle = value.getLifecycle();
                final SleepDayViewPageCard sleepDayViewPageCard = this.i;
                lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.heytap.health.sleep.day.card.SleepDayViewPageCard$initView$1$onChanged$1
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            value.getLifecycle().removeObserver(this);
                            return;
                        }
                        if (sleepDayViewPageCard.getFragment().requireActivity().getLifecycle().getState() != Lifecycle.State.RESUMED) {
                            return;
                        }
                        if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_START) {
                            SleepDayViewPage2 sleepDayViewPage22 = sleepDayViewPageCard.sleepDayViewPage;
                            Intrinsics.checkNotNull(sleepDayViewPage22);
                            sleepDayViewPage22.i();
                        }
                    }
                });
            }
        });
        SleepDayViewPage2 sleepDayViewPage22 = this.sleepDayViewPage;
        if (sleepDayViewPage22 != null) {
            sleepDayViewPage22.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.sleep.day.card.SleepDayViewPageCard$initView$2
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int state) {
                    if (state == 0) {
                        this.i.isScrolling = false;
                    } else {
                        if (state != 1) {
                            return;
                        }
                        this.i.isScrolling = true;
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int position) {
                    f2b.o("SleepDayViewPageCard", "onPageSelected:" + position);
                    SleepDayViewPage2 sleepDayViewPage23 = this.i.sleepDayViewPage;
                    Intrinsics.checkNotNull(sleepDayViewPage23);
                    long jLongValue = sleepDayViewPage23.getData().get(position).longValue();
                    this.i.N(jLongValue);
                    if (this.i.isScrolling && this.i.lastDayTime > 0) {
                        if (this.i.lastDayTime < jLongValue) {
                            if (!this.i.L()) {
                                pqc.a().a("moduleid", 4).a("position1", 2).b();
                            }
                        } else if (this.i.lastDayTime > jLongValue && !this.i.L()) {
                            pqc.a().a("moduleid", 4).a("position1", 1).b();
                        }
                    }
                    this.i.lastDayTime = jLongValue;
                    this.i.isScrolling = false;
                }
            });
        }
        View viewA4 = a(cardView, R$id.bubble_view);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthBubbleView");
        HealthBubbleView healthBubbleView = (HealthBubbleView) viewA4;
        this.bubbleView = healthBubbleView;
        if (healthBubbleView != null) {
            healthBubbleView.setOnBubbleClickListener(new b(context));
        }
    }

    @Override // com.heytap.health.sleep.day.card.b
    public void w(@NotNull SleepDayBean curSleepDayBean) {
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        super.w(curSleepDayBean);
        long startSleepChartTime = !curSleepDayBean.sleepDataIsUnreal() ? curSleepDayBean.getStartSleepChartTime() : 0L;
        boolean z = startSleepChartTime == wv8.a.o(startSleepChartTime);
        TextView textView = this.tvTimeCrossDaysTip;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }
}
