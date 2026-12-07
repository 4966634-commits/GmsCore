package com.heytap.health.hrv.hrv.card;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager.widget.ViewPager;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.hrv.HrvDayFragment;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.heytap.health.hrv.hrv.view.HrvDayViewPager;
import com.oplus.aiunit.vision.SleepHeartRateDayBean;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001HB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u0011¢\u0006\u0004\b \u0010\u001eJ\r\u0010!\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\u001eJ\u001d\u0010$\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\u001b\u0010)\u001a\u00020\u00112\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010E¨\u0006I"}, d2 = {"Lcom/heytap/health/hrv/hrv/card/HrvDayPageCard;", "Lcom/heytap/health/hrv/hrv/card/a;", "Lcom/heytap/health/hrv/hrv/HrvDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "<init>", "(Lcom/heytap/health/hrv/hrv/HrvDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "", "D", "()Z", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "", "", "allDataList", "currentItemIndex", "H", "(Ljava/util/List;I)V", "z", "()V", "y", "I", "B", "timestamp", "currentItem", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JI)V", "", "Lcom/oplus/aiunit/vision/gj9;", "dataList", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;)V", "curHrvDayBean", "G", "(Lcom/oplus/aiunit/vision/gj9;)V", "curDayTimestamp", UserInfo.SEX_FEMALE, "(J)V", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/hrv/hrv/HrvDayFragment;", "C", "()Lcom/heytap/health/hrv/hrv/HrvDayFragment;", "t", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "u", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "getHrvDataType", "()Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager;", "v", "Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager;", "hrvDayViewPage", "w", "Z", "isScrolling", "x", "J", "lastDayTime", "lastRefreshTimestamp", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvDayPageCard extends a {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final HrvDayFragment fragment;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public final FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final HrvDataType hrvDataType;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public HrvDayViewPager hrvDayViewPage;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean isScrolling;

    /* renamed from: x, reason: from kotlin metadata */
    public long lastDayTime;

    /* renamed from: y, reason: from kotlin metadata */
    public long lastRefreshTimestamp;
    public static final int A = 8;

    public HrvDayPageCard(@NotNull HrvDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        this.fragment = fragment;
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        this.hrvDataType = hrvDataType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D() {
        return this.familyConfigBean != null;
    }

    public final void A(long timestamp, int currentItem) throws Resources.NotFoundException {
        HrvDayViewPager hrvDayViewPager = this.hrvDayViewPage;
        if (hrvDayViewPager != null) {
            hrvDayViewPager.setCurrentItem(currentItem, false);
        }
        F(timestamp);
    }

    public final void B() throws Resources.NotFoundException {
        HrvDayViewPager hrvDayViewPager = this.hrvDayViewPage;
        if (hrvDayViewPager != null) {
            Intrinsics.checkNotNull(hrvDayViewPager);
            hrvDayViewPager.setCurrentItem(hrvDayViewPager.getCurrentItem() + 1, true);
        }
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final HrvDayFragment getFragment() {
        return this.fragment;
    }

    public final void E(@NotNull List<SleepHeartRateDayBean> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        f2b.o("HrvDayPageCard", "refresh:" + dataList.size());
        HrvDayViewPager hrvDayViewPager = this.hrvDayViewPage;
        if (hrvDayViewPager != null) {
            hrvDayViewPager.j(dataList);
        }
    }

    public final void F(long curDayTimestamp) {
        f2b.o("HrvDayPageCard", "refreshCardView:" + curDayTimestamp);
        if (this.lastRefreshTimestamp != curDayTimestamp) {
            this.lastRefreshTimestamp = curDayTimestamp;
            this.fragment.D0().n(curDayTimestamp);
            this.fragment.B0().i(curDayTimestamp, 3);
        } else {
            f2b.o("HrvDayPageCard", "Need not refresh:" + curDayTimestamp);
        }
    }

    public final void G(@NotNull SleepHeartRateDayBean curHrvDayBean) {
        Intrinsics.checkNotNullParameter(curHrvDayBean, "curHrvDayBean");
    }

    public final void H(@NotNull List<Long> allDataList, int currentItemIndex) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(allDataList, "allDataList");
        HrvDayViewPager hrvDayViewPager = this.hrvDayViewPage;
        if (hrvDayViewPager != null) {
            hrvDayViewPager.setData(allDataList);
        }
        HrvDayViewPager hrvDayViewPager2 = this.hrvDayViewPage;
        if (hrvDayViewPager2 != null) {
            hrvDayViewPager2.setCurrentItem(currentItemIndex, false);
        }
        F(allDataList.get(currentItemIndex).longValue());
    }

    public final void I() throws Resources.NotFoundException {
        HrvDayViewPager hrvDayViewPager = this.hrvDayViewPage;
        if (hrvDayViewPager != null) {
            Intrinsics.checkNotNull(hrvDayViewPager);
            hrvDayViewPager.setCurrentItem(hrvDayViewPager.getCurrentItem() - 1, true);
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_hrv_day_view_page_card;
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, R$id.hrv_day_viewpage);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type com.heytap.health.hrv.hrv.view.HrvDayViewPager");
        HrvDayViewPager hrvDayViewPager = (HrvDayViewPager) viewA;
        this.hrvDayViewPage = hrvDayViewPager;
        if (hrvDayViewPager != null) {
            hrvDayViewPager.setHrvDataType(this.hrvDataType);
        }
        HrvDayViewPager hrvDayViewPager2 = this.hrvDayViewPage;
        if (hrvDayViewPager2 != null) {
            hrvDayViewPager2.setFamilyConfig(this.familyConfigBean);
        }
        this.fragment.getViewLifecycleOwnerLiveData().observe(this.fragment.requireActivity(), new Observer<LifecycleOwner>() { // from class: com.heytap.health.hrv.hrv.card.HrvDayPageCard$initView$1
            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(final LifecycleOwner value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Lifecycle lifecycle = value.getLifecycle();
                final HrvDayPageCard hrvDayPageCard = this.i;
                lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.heytap.health.hrv.hrv.card.HrvDayPageCard$initView$1$onChanged$1
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            value.getLifecycle().removeObserver(this);
                            return;
                        }
                        if (hrvDayPageCard.getFragment().requireActivity().getLifecycle().getState() != Lifecycle.State.RESUMED) {
                            return;
                        }
                        if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_START) {
                            HrvDayViewPager hrvDayViewPager3 = hrvDayPageCard.hrvDayViewPage;
                            Intrinsics.checkNotNull(hrvDayViewPager3);
                            hrvDayViewPager3.g();
                        }
                    }
                });
            }
        });
        HrvDayViewPager hrvDayViewPager3 = this.hrvDayViewPage;
        if (hrvDayViewPager3 != null) {
            hrvDayViewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.hrv.hrv.card.HrvDayPageCard$initView$2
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
                    f2b.o("HrvDayPageCard", "onPageSelected:" + position);
                    HrvDayViewPager hrvDayViewPager4 = this.i.hrvDayViewPage;
                    Intrinsics.checkNotNull(hrvDayViewPager4);
                    long jLongValue = hrvDayViewPager4.getData().get(position).longValue();
                    this.i.F(jLongValue);
                    if (this.i.isScrolling && this.i.lastDayTime > 0 && (this.i.lastDayTime < jLongValue || this.i.lastDayTime > jLongValue)) {
                        this.i.D();
                    }
                    this.i.lastDayTime = jLongValue;
                    this.i.isScrolling = false;
                }
            });
        }
    }

    public final void y() {
        HrvDayViewPager hrvDayViewPager = this.hrvDayViewPage;
        if (hrvDayViewPager != null) {
            hrvDayViewPager.g();
        }
    }

    public final void z() {
        HrvDayViewPager hrvDayViewPager = this.hrvDayViewPage;
        if (hrvDayViewPager != null) {
            hrvDayViewPager.h();
        }
    }
}
