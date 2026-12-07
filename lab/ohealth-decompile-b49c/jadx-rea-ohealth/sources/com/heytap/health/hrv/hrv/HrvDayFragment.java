package com.heytap.health.hrv.hrv;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.hrv.HrvDayFragment;
import com.heytap.health.hrv.hrv.card.HrvDayPageCard;
import com.heytap.health.hrv.hrv.card.a;
import com.heytap.health.hrv.hrv.model.HrvDayControlModel;
import com.heytap.health.hrv.hrv.model.HrvDayViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.heytap.health.hrv.hrv.view.CalendarPanelFragment;
import com.oplus.aiunit.vision.SleepHeartRateDayBean;
import com.oplus.aiunit.vision.dj9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zh9;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 n2\u00020\u0001:\u0001oB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020\u00070Bj\b\u0012\u0004\u0012\u00020\u0007`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006p"}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "F0", "", "Lcom/oplus/aiunit/vision/ss8;", "A0", "()Ljava/util/List;", "T0", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "w0", "u0", "", "defaultTime", "M0", "(Ljava/lang/Long;)V", "curTimestamp", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "x0", "(JLcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "timestamp", "Q0", "(J)V", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "n", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "familyConfigBean", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "tvSleepDate", "Landroid/widget/ImageView;", TtmlNode.TAG_P, "Landroid/widget/ImageView;", "ivDown", "q", "ivLast", "r", "ivNext", "Landroidx/core/widget/NestedScrollView;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/core/widget/NestedScrollView;", "scrollView", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", "t", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", "cardLayout", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "u", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "controller", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "v", "Ljava/util/ArrayList;", "cardList", "w", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "Lcom/oplus/aiunit/vision/gj9;", "x", "Lcom/oplus/aiunit/vision/gj9;", "curDayBean", "Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;", "y", "Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;", "D0", "()Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;", "S0", "(Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;)V", "hrvDayControlModel", "Lcom/heytap/health/hrv/hrv/model/HrvDayViewModel;", "z", "Lcom/heytap/health/hrv/hrv/model/HrvDayViewModel;", "hrvDayViewModel", "Lcom/oplus/aiunit/vision/dj9;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/dj9;", "B0", "()Lcom/oplus/aiunit/vision/dj9;", "R0", "(Lcom/oplus/aiunit/vision/dj9;)V", "hrvDataLoadUtils", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "B", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/heytap/health/hrv/hrv/card/HrvDayPageCard;", "C", "Lcom/heytap/health/hrv/hrv/card/HrvDayPageCard;", "hrvDayPageCard", "Lcom/oplus/aiunit/vision/zh9;", "D", "Lcom/oplus/aiunit/vision/zh9;", "hrvAnalyzeCard", ExifInterface.LONGITUDE_EAST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvDayFragment.kt\ncom/heytap/health/hrv/hrv/HrvDayFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,253:1\n1869#2,2:254\n1869#2,2:256\n*S KotlinDebug\n*F\n+ 1 HrvDayFragment.kt\ncom/heytap/health/hrv/hrv/HrvDayFragment\n*L\n193#1:254,2\n246#1:256,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HrvDayFragment extends BaseFragment {
    public static final int F = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public dj9 hrvDataLoadUtils;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public HrvDayPageCard hrvDayPageCard;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public zh9 hrvAnalyzeCard;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView tvSleepDate;

    /* renamed from: p, reason: from kotlin metadata */
    public ImageView ivDown;

    /* renamed from: q, reason: from kotlin metadata */
    public ImageView ivLast;

    /* renamed from: r, reason: from kotlin metadata */
    public ImageView ivNext;

    /* renamed from: s, reason: from kotlin metadata */
    public NestedScrollView scrollView;

    /* renamed from: t, reason: from kotlin metadata */
    public RecyclerCardLayout cardLayout;

    /* renamed from: u, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public SleepHeartRateDayBean curDayBean;

    /* renamed from: y, reason: from kotlin metadata */
    public HrvDayControlModel hrvDayControlModel;

    /* renamed from: z, reason: from kotlin metadata */
    public HrvDayViewModel hrvDayViewModel;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<ss8> cardList = new ArrayList<>();

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public HrvDataType hrvDataType = HrvDataType.ALL_DAY;

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"com/heytap/health/hrv/hrv/HrvDayFragment$b", "Lcom/oplus/aiunit/vision/dj9$b;", "", "", "allDataList", "", "currentItem", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;I)V", "", "Lcom/oplus/aiunit/vision/gj9;", "dataList", "", "needRefreshView", "curData", "c", "(Ljava/util/List;ZLcom/oplus/aiunit/vision/gj9;)V", "d", "(Lcom/oplus/aiunit/vision/gj9;)V", "timestamp", "b", "(JI)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements dj9.b {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.dj9.b
        public void a(List<Long> allDataList, int currentItem) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(allDataList, "allDataList");
            HrvDayPageCard hrvDayPageCard = HrvDayFragment.this.hrvDayPageCard;
            if (hrvDayPageCard != null) {
                hrvDayPageCard.H(allDataList, currentItem);
            }
        }

        @Override // com.oplus.aiunit.vision.dj9.b
        public void b(long timestamp, int currentItem) throws Resources.NotFoundException {
            HrvDayPageCard hrvDayPageCard = HrvDayFragment.this.hrvDayPageCard;
            if (hrvDayPageCard != null) {
                hrvDayPageCard.A(timestamp, currentItem);
            }
        }

        @Override // com.oplus.aiunit.vision.dj9.b
        public void c(List<SleepHeartRateDayBean> dataList, boolean needRefreshView, SleepHeartRateDayBean curData) {
            HrvDayPageCard hrvDayPageCard;
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            if (!needRefreshView || (hrvDayPageCard = HrvDayFragment.this.hrvDayPageCard) == null) {
                return;
            }
            hrvDayPageCard.E(dataList);
        }

        @Override // com.oplus.aiunit.vision.dj9.b
        public void d(SleepHeartRateDayBean curData) {
            Intrinsics.checkNotNullParameter(curData, "curData");
            HrvDayFragment.this.curDayBean = curData;
            HrvDayPageCard hrvDayPageCard = HrvDayFragment.this.hrvDayPageCard;
            if (hrvDayPageCard != null) {
                hrvDayPageCard.G(curData);
            }
            zh9 zh9Var = HrvDayFragment.this.hrvAnalyzeCard;
            if (zh9Var != null) {
                zh9Var.r(curData);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    private final List<ss8> A0() {
        this.hrvAnalyzeCard = new zh9(HealthFrgType.DAY, this.hrvDataType);
        this.cardList.clear();
        ArrayList<ss8> arrayList = this.cardList;
        HrvDayPageCard hrvDayPageCard = this.hrvDayPageCard;
        Intrinsics.checkNotNull(hrvDayPageCard);
        arrayList.add(hrvDayPageCard);
        ArrayList<ss8> arrayList2 = this.cardList;
        zh9 zh9Var = this.hrvAnalyzeCard;
        Intrinsics.checkNotNull(zh9Var);
        arrayList2.add(zh9Var);
        return this.cardList;
    }

    private final void F0() {
        CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) g0(R$id.top_line_consumption_history);
        Context context = getContext();
        NestedScrollView nestedScrollView = this.scrollView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            nestedScrollView = null;
        }
        commonScrollTopLineView.m(context, nestedScrollView);
    }

    public static final void G0(HrvDayFragment hrvDayFragment, View view) throws Resources.NotFoundException {
        HrvDayPageCard hrvDayPageCard = hrvDayFragment.hrvDayPageCard;
        if (hrvDayPageCard != null) {
            hrvDayPageCard.I();
        }
    }

    public static final void H0(HrvDayFragment hrvDayFragment, View view) throws Resources.NotFoundException {
        HrvDayPageCard hrvDayPageCard = hrvDayFragment.hrvDayPageCard;
        if (hrvDayPageCard != null) {
            hrvDayPageCard.B();
        }
    }

    public static final void I0(HrvDayFragment hrvDayFragment, View view) {
        hrvDayFragment.T0();
    }

    public static final void L0(HrvDayFragment hrvDayFragment, View view) {
        hrvDayFragment.T0();
    }

    public static final Unit P0(HrvDayFragment hrvDayFragment, Long l) {
        Intrinsics.checkNotNull(l);
        hrvDayFragment.Q0(l.longValue());
        return Unit.INSTANCE;
    }

    private final void T0() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        SleepHeartRateDayBean sleepHeartRateDayBean = this.curDayBean;
        if (sleepHeartRateDayBean == null || (activity = getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof HrvDayFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment2 != null) {
                    cOUIBottomSheetDialogFragment2.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment3;
                cOUIBottomSheetDialogFragment3.setMainPanelFragment(x0(sleepHeartRateDayBean.getCurDayMinTimestamp(), this.calendarDialogFragment));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (cOUIBottomSheetDialogFragment = this.calendarDialogFragment) != null) {
                    cOUIBottomSheetDialogFragment.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                }
            }
        }
    }

    public static final Unit y0(HrvDayFragment hrvDayFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date, boolean z) {
        Intrinsics.checkNotNullParameter(date, "date");
        wv8 wv8Var = wv8.a;
        long jP = wv8Var.p(date);
        f2b.o("HrvDayFragment", "onClickDateCallBack:" + wv8Var.x(jP, "yyyy/MM/dd HH:mm:ss"));
        hrvDayFragment.B0().c(jP);
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final dj9 B0() {
        dj9 dj9Var = this.hrvDataLoadUtils;
        if (dj9Var != null) {
            return dj9Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hrvDataLoadUtils");
        return null;
    }

    @NotNull
    public final HrvDayControlModel D0() {
        HrvDayControlModel hrvDayControlModel = this.hrvDayControlModel;
        if (hrvDayControlModel != null) {
            return hrvDayControlModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hrvDayControlModel");
        return null;
    }

    public final void M0(Long defaultTime) {
        S0((HrvDayControlModel) new ViewModelProvider(this).get(HrvDayControlModel.class));
        D0().p().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.oplus.aiunit.vision.mj9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvDayFragment.P0(this.i, (Long) obj);
            }
        }));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.hrvDayViewModel = (HrvDayViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HrvDayViewModel.class);
        HrvDayViewModel hrvDayViewModel = this.hrvDayViewModel;
        if (hrvDayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hrvDayViewModel");
            hrvDayViewModel = null;
        }
        R0(new dj9(this, hrvDayViewModel, D0(), new b(), this.hrvDataType));
        B0().g(defaultTime, this.hrvDataType);
    }

    public final void Q0(long timestamp) {
        TextView textView = this.tvSleepDate;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSleepDate");
            textView = null;
        }
        textView.setText(i55.s(z45.t(timestamp)));
        ImageView imageView2 = this.ivDown;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDown");
            imageView2 = null;
        }
        imageView2.setVisibility(0);
        ImageView imageView3 = this.ivLast;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLast");
            imageView3 = null;
        }
        imageView3.setVisibility(D0().getIsFirstDay() ? 8 : 0);
        ImageView imageView4 = this.ivNext;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
        } else {
            imageView = imageView4;
        }
        imageView.setVisibility(D0().getIsLastDay() ? 8 : 0);
        for (ss8 ss8Var : this.cardList) {
            if (ss8Var instanceof a) {
                ((a) ss8Var).q(timestamp);
            }
        }
    }

    public final void R0(@NotNull dj9 dj9Var) {
        Intrinsics.checkNotNullParameter(dj9Var, "<set-?>");
        this.hrvDataLoadUtils = dj9Var;
    }

    public final void S0(@NotNull HrvDayControlModel hrvDayControlModel) {
        Intrinsics.checkNotNullParameter(hrvDayControlModel, "<set-?>");
        this.hrvDayControlModel = hrvDayControlModel;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_hrv_day_frg;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        long longExtra = requireActivity().getIntent().getLongExtra("currentDayTime", 0L);
        f2b.o("HrvDayFragment", wv8.a.q(longExtra, "yyy-MM-dd HH:mm"));
        Intent intent = requireActivity().getIntent();
        this.familyConfigBean = (FamilyMoreDataDetailConfigBean) (intent != null ? intent.getSerializableExtra("ARGUMENT_MORE_DATA_DETAIL") : null);
        this.hrvDayPageCard = new HrvDayPageCard(this, this.familyConfigBean, this.hrvDataType);
        Context contextRequireContext = requireContext();
        RecyclerCardLayout recyclerCardLayout = this.cardLayout;
        if (recyclerCardLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardLayout");
            recyclerCardLayout = null;
        }
        RecyclerCardController recyclerCardController = new RecyclerCardController(contextRequireContext, recyclerCardLayout);
        this.controller = recyclerCardController;
        recyclerCardController.j(A0());
        M0(longExtra > 0 ? Long.valueOf(longExtra) : null);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        this.hrvDataType = requireActivity().getIntent().getBooleanExtra("allDay", true) ? HrvDataType.ALL_DAY : HrvDataType.SLEEP;
        View viewG0 = g0(com.heytap.health.health_base.R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.tvSleepDate = (TextView) viewG0;
        View viewG02 = g0(com.heytap.health.health_base.R$id.iv_down);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        this.ivDown = (ImageView) viewG02;
        View viewG03 = g0(com.heytap.health.health_base.R$id.iv_last);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        this.ivLast = (ImageView) viewG03;
        View viewG04 = g0(com.heytap.health.health_base.R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.ivNext = (ImageView) viewG04;
        ImageView imageView = this.ivLast;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLast");
            imageView = null;
        }
        imageView.setVisibility(8);
        ImageView imageView3 = this.ivNext;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
            imageView3 = null;
        }
        imageView3.setVisibility(8);
        View viewG05 = g0(R$id.scrollView);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        this.scrollView = (NestedScrollView) viewG05;
        View viewG06 = g0(R$id.cardLayout);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        this.cardLayout = (RecyclerCardLayout) viewG06;
        rlo.d(this, g0(R$id.cl_change_date));
        rlo.d(this, g0(R$id.top_line_consumption_history));
        F0();
        ImageView imageView4 = this.ivLast;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLast");
            imageView4 = null;
        }
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ij9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                HrvDayFragment.G0(this.i, view2);
            }
        });
        ImageView imageView5 = this.ivNext;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
            imageView5 = null;
        }
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jj9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                HrvDayFragment.H0(this.i, view2);
            }
        });
        TextView textView = this.tvSleepDate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSleepDate");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kj9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HrvDayFragment.I0(this.i, view2);
            }
        });
        ImageView imageView6 = this.ivDown;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDown");
            imageView6 = null;
        }
        imageView6.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lj9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HrvDayFragment.L0(this.i, view2);
            }
        });
        ImageView imageView7 = this.ivDown;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDown");
        } else {
            imageView2 = imageView7;
        }
        imageView2.setVisibility(4);
    }

    public final void u0() {
        HrvDayPageCard hrvDayPageCard = this.hrvDayPageCard;
        if (hrvDayPageCard != null) {
            hrvDayPageCard.y();
        }
    }

    public final void w0() {
        HrvDayPageCard hrvDayPageCard = this.hrvDayPageCard;
        if (hrvDayPageCard != null) {
            hrvDayPageCard.z();
        }
    }

    public final COUIPanelFragment x0(long curTimestamp, final COUIBottomSheetDialogFragment dialogFragment) {
        return new CalendarPanelFragment(LocalDateTime.ofInstant(Instant.ofEpochMilli(curTimestamp), ZoneId.systemDefault()).toLocalDate(), Long.valueOf(D0().getBorderStartTime()), this.hrvDataType, new Function2() { // from class: com.oplus.aiunit.vision.nj9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HrvDayFragment.y0(this.i, dialogFragment, (LocalDate) obj, ((Boolean) obj2).booleanValue());
            }
        });
    }
}
