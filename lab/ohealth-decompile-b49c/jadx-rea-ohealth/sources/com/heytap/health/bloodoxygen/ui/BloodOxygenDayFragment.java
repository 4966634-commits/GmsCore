package com.heytap.health.bloodoxygen.ui;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.ui.BloodOxygenDayFragment;
import com.heytap.health.bloodoxygen.view.BloodOxygenDayChart;
import com.heytap.health.bloodoxygen.view.Spo2DetailView;
import com.heytap.health.bloodoxygen.view.Spo2MeasureRecordView;
import com.heytap.health.bloodoxygen.view.Spo2WarningView;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenStoreViewModel;
import com.heytap.health.bloodoxygen.viewmodel.BloodOxygenViewModel;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.dp1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.nq1;
import com.oplus.aiunit.vision.ny0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oy0;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w45;
import com.support.panel.R$style;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008d\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\u0003J\u0015\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u000e¢\u0006\u0004\b+\u0010\u0011J\u0017\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010\u0003R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010MR\u0018\u0010V\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010QR\u0018\u0010X\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010MR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010j\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010fR\u0016\u0010n\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010iR \u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001f0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR$\u0010w\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120t\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u001d\u0010\u0081\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0088\u0001\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u0090\u0001²\u0006\u000e\u0010\u008f\u0001\u001a\u00030\u008e\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/bloodoxygen/ui/BloodOxygenDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "q1", "A1", "s1", "", "index", "B2", "(I)V", "u1", "t1", "", "isNext", "i1", "(Z)V", "Lcom/oplus/aiunit/vision/dp1;", "curDayBean", "L2", "(Lcom/oplus/aiunit/vision/dp1;)V", "minSpo2", "M2", "E2", "J2", "value", "", "time", "H2", "(ILjava/lang/String;)V", "Lkotlin/Function0;", "block", "j1", "(Lkotlin/jvm/functions/Function0;)V", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "isSelect", "t2", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "k1", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "onDestroy", "Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart;", "n", "Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart;", "bloodViewPage", "Lcom/heytap/health/bloodoxygen/view/Spo2WarningView;", "o", "Lcom/heytap/health/bloodoxygen/view/Spo2WarningView;", "spo2WarningView", "Lcom/heytap/health/bloodoxygen/view/Spo2MeasureRecordView;", TtmlNode.TAG_P, "Lcom/heytap/health/bloodoxygen/view/Spo2MeasureRecordView;", "spo2RecordView", "Lcom/heytap/health/bloodoxygen/view/Spo2DetailView;", "q", "Lcom/heytap/health/bloodoxygen/view/Spo2DetailView;", "spo2detailView", "Landroid/widget/ImageView;", "r", "Landroid/widget/ImageView;", "lastDayBtn", CmcdData.STREAMING_FORMAT_SS, "nextDayBtn", "Landroid/widget/TextView;", "t", "Landroid/widget/TextView;", "dateText", "u", "Landroid/view/View;", "dateDownText", "Landroidx/constraintlayout/widget/ConstraintLayout;", "v", "Landroidx/constraintlayout/widget/ConstraintLayout;", "spo2AboutPop", "w", "spo2AboutPopCloseBtn", "x", "spo2WarningPop", "y", "spo2WarningCloseBtn", "Landroidx/core/widget/NestedScrollView;", "z", "Landroidx/core/widget/NestedScrollView;", "scrollView", "Landroid/view/ViewGroup;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/ViewGroup;", "topDateView", "B", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "C", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "warningPopDialog", "D", "Z", "hasClickWarningPop", ExifInterface.LONGITUDE_EAST, "spo2DetailDialog", UserInfo.SEX_FEMALE, "isViewPagerInScroll", "Ljava/util/LinkedList;", "G", "Ljava/util/LinkedList;", "delayBlockList", "Landroidx/lifecycle/Observer;", "", "H", "Landroidx/lifecycle/Observer;", "dataObserver", "Lcom/oplus/aiunit/vision/nq1;", "I", "Lcom/oplus/aiunit/vision/nq1;", "dayPagerHelper", "Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenViewModel;", "L", "Lkotlin/Lazy;", "o1", "()Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenViewModel;", "viewModel", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "M", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "s2", "()Z", "isFromFamily", "getSsoid", "()Ljava/lang/String;", "ssoid", "Q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/bloodoxygen/viewmodel/BloodOxygenStoreViewModel;", "storeViewModel", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenDayFragment.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenDayFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n172#2,9:542\n1869#3,2:551\n1#4:553\n*S KotlinDebug\n*F\n+ 1 BloodOxygenDayFragment.kt\ncom/heytap/health/bloodoxygen/ui/BloodOxygenDayFragment\n*L\n310#1:542,9\n436#1:551,2\n*E\n"})
/* loaded from: classes8.dex */
public final class BloodOxygenDayFragment extends BaseFragment {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public ViewGroup topDateView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialog warningPopDialog;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean hasClickWarningPop;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialog spo2DetailDialog;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isViewPagerInScroll;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public Observer<List<dp1>> dataObserver;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public BloodOxygenDayChart bloodViewPage;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Spo2WarningView spo2WarningView;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Spo2MeasureRecordView spo2RecordView;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Spo2DetailView spo2detailView;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public ImageView lastDayBtn;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public ImageView nextDayBtn;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView dateText;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public View dateDownText;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout spo2AboutPop;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public View spo2AboutPopCloseBtn;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout spo2WarningPop;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public View spo2WarningCloseBtn;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public NestedScrollView scrollView;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<Function0<Unit>> delayBlockList = new LinkedList<>();

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.np1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BloodOxygenDayFragment.N2(this.i);
        }
    });

    /* renamed from: I, reason: from kotlin metadata */
    public nq1 dayPagerHelper = new nq1(new Function2() { // from class: com.oplus.aiunit.vision.op1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return BloodOxygenDayFragment.U0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
        }
    }, new Function2() { // from class: com.oplus.aiunit.vision.pp1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return BloodOxygenDayFragment.V0(this.i, (List) obj, ((Integer) obj2).intValue());
        }
    });

    public static final void B1(BloodOxygenDayFragment bloodOxygenDayFragment, View view) {
        bloodOxygenDayFragment.E2();
    }

    public static final void C1(BloodOxygenDayFragment bloodOxygenDayFragment, View view) throws Resources.NotFoundException {
        bloodOxygenDayFragment.i1(false);
    }

    private final void E2() {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        for (Fragment fragment : fragments) {
            if (fragment instanceof BloodOxygenDayFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment != null) {
                    cOUIBottomSheetDialogFragment.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment2;
                cOUIBottomSheetDialogFragment2.setMainPanelFragment(((BloodOxygenDayFragment) fragment).k1(cOUIBottomSheetDialogFragment2));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    j1(new Function0() { // from class: com.oplus.aiunit.vision.wp1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BloodOxygenDayFragment.G2();
                        }
                    });
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.calendarDialogFragment;
                    if (cOUIBottomSheetDialogFragment3 != null) {
                        cOUIBottomSheetDialogFragment3.show(activity2.getSupportFragmentManager(), "calendarPanelfragment");
                    }
                }
            }
        }
    }

    public static final Unit G2() {
        qy0.INSTANCE.a().l();
        return Unit.INSTANCE;
    }

    public static Unit H0(BloodOxygenDayFragment bloodOxygenDayFragment, List list, int i) throws Resources.NotFoundException {
        BloodOxygenDayChart bloodOxygenDayChart = bloodOxygenDayFragment.bloodViewPage;
        if (bloodOxygenDayChart != null) {
            bloodOxygenDayChart.setData(list);
        }
        BloodOxygenDayChart bloodOxygenDayChart2 = bloodOxygenDayFragment.bloodViewPage;
        if (bloodOxygenDayChart2 != null) {
            bloodOxygenDayChart2.setCurrentItem(i, false);
        }
        BloodOxygenDayChart bloodOxygenDayChart3 = bloodOxygenDayFragment.bloodViewPage;
        if (bloodOxygenDayChart3 == null) {
            return null;
        }
        bloodOxygenDayChart3.h(i);
        return Unit.INSTANCE;
    }

    public static final void K2(BloodOxygenDayFragment bloodOxygenDayFragment, DialogInterface dialogInterface) {
        View view = bloodOxygenDayFragment.spo2WarningCloseBtn;
        if (view != null) {
            view.callOnClick();
        }
        f2b.o("BloodOxygenDayFragment", "showWarningPop() onDismiss fg");
    }

    public static void L0(BloodOxygenDayFragment bloodOxygenDayFragment, List dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        nq1 nq1Var = bloodOxygenDayFragment.dayPagerHelper;
        if (nq1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPagerHelper");
            nq1Var = null;
        }
        nq1Var.f(dataList);
    }

    public static final void L1(BloodOxygenDayFragment bloodOxygenDayFragment, View view) throws Resources.NotFoundException {
        bloodOxygenDayFragment.i1(true);
    }

    public static final void N1(final BloodOxygenDayFragment bloodOxygenDayFragment, View view) {
        bloodOxygenDayFragment.j1(new Function0() { // from class: com.oplus.aiunit.vision.yp1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.R1();
            }
        });
        u1.c().a("/bloodoxygen/BloodOxygenDescriptionActivity").navigation(bloodOxygenDayFragment.requireActivity());
        ConstraintLayout constraintLayout = bloodOxygenDayFragment.spo2AboutPop;
        if (constraintLayout != null) {
            constraintLayout.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.zp1
                @Override // java.lang.Runnable
                public final void run() {
                    BloodOxygenDayFragment.S1(this.i);
                }
            }, 200L);
        }
    }

    public static final BloodOxygenViewModel N2(BloodOxygenDayFragment bloodOxygenDayFragment) {
        return (BloodOxygenViewModel) new ViewModelProvider(bloodOxygenDayFragment).get(BloodOxygenViewModel.class);
    }

    public static final Unit R1() {
        qy0.INSTANCE.a().g(3);
        return Unit.INSTANCE;
    }

    public static final void S1(BloodOxygenDayFragment bloodOxygenDayFragment) {
        ConstraintLayout constraintLayout = bloodOxygenDayFragment.spo2AboutPop;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    public static final Unit U0(final BloodOxygenDayFragment bloodOxygenDayFragment, long j, long j2) {
        oy0.c("BloodOxygenDayFragment", "requestData start; isFamily = " + bloodOxygenDayFragment.s2() + "; timeRange : " + j + " - " + j2);
        LiveData<List<dp1>> liveDataY = bloodOxygenDayFragment.o1().y(j, j2);
        FragmentActivity fragmentActivityRequireActivity = bloodOxygenDayFragment.requireActivity();
        Observer<List<dp1>> observer = bloodOxygenDayFragment.dataObserver;
        if (observer == null) {
            observer = new Observer() { // from class: com.oplus.aiunit.vision.bq1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BloodOxygenDayFragment.L0(this.i, (List) obj);
                }
            };
            bloodOxygenDayFragment.dataObserver = observer;
            Unit unit = Unit.INSTANCE;
        }
        liveDataY.observe(fragmentActivityRequireActivity, observer);
        return Unit.INSTANCE;
    }

    public static final void U1(BloodOxygenDayFragment bloodOxygenDayFragment, View view) {
        bloodOxygenDayFragment.j1(new Function0() { // from class: com.oplus.aiunit.vision.sp1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.X1();
            }
        });
        ConstraintLayout constraintLayout = bloodOxygenDayFragment.spo2AboutPop;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        it1.a.b("SP_KEY_CLOSE_BLOOD_OXYGEN_ABOUT_POP", true);
    }

    public static final Unit V0(final BloodOxygenDayFragment bloodOxygenDayFragment, final List dataList, final int i) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        boolean z = bloodOxygenDayFragment.isViewPagerInScroll;
        BloodOxygenDayChart bloodOxygenDayChart = bloodOxygenDayFragment.bloodViewPage;
        Integer numValueOf = bloodOxygenDayChart != null ? Integer.valueOf(bloodOxygenDayChart.getCurrentItem()) : null;
        BloodOxygenDayChart bloodOxygenDayChart2 = bloodOxygenDayFragment.bloodViewPage;
        oy0.c("BloodOxygenDayFragment", "onDataChangeCallBack() index=" + i + "; isViewPagerInScroll=" + z + " curItem=" + numValueOf + "; adapter.position=" + (bloodOxygenDayChart2 != null ? bloodOxygenDayChart2.getCurrentPosition() : null));
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.qp1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.H0(this.i, dataList, i);
            }
        };
        if (bloodOxygenDayFragment.isViewPagerInScroll) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bloodOxygenDayFragment), null, null, new BloodOxygenDayFragment$2$1(function0, null), 3, null);
        } else {
            function0.invoke();
        }
        dp1 dp1Var = (dp1) CollectionsKt.getOrNull(dataList, i);
        if (dp1Var != null) {
            bloodOxygenDayFragment.L2(dp1Var);
        }
        return Unit.INSTANCE;
    }

    public static final Unit X1() {
        qy0.INSTANCE.a().g(1);
        return Unit.INSTANCE;
    }

    public static final void Y1(BloodOxygenDayFragment bloodOxygenDayFragment, View view) {
        bloodOxygenDayFragment.J2();
    }

    public static final void Z1(BloodOxygenDayFragment bloodOxygenDayFragment, View view) {
        ConstraintLayout constraintLayout = bloodOxygenDayFragment.spo2WarningPop;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        it1.a.b("SP_KEY_CLOSE_BLOOD_OXYGEN_WARNING_POP", true);
        bloodOxygenDayFragment.hasClickWarningPop = true;
    }

    private final String getSsoid() {
        String ssoid;
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        if (familyMoreDataDetailConfigBean != null && (ssoid = familyMoreDataDetailConfigBean.getSsoid()) != null) {
            return ssoid;
        }
        String ssoid2 = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
        return ssoid2;
    }

    public static final Unit h2(BloodOxygenDayFragment bloodOxygenDayFragment, View view, int i, String time) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(time, "time");
        bloodOxygenDayFragment.j1(new Function0() { // from class: com.oplus.aiunit.vision.aq1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.m2();
            }
        });
        bloodOxygenDayFragment.H2(i, time);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j1(Function0<Unit> block) {
        if (s2()) {
            return;
        }
        block.invoke();
    }

    public static final Unit m2() {
        qy0.INSTANCE.a().k();
        return Unit.INSTANCE;
    }

    public static final Unit n1(BloodOxygenDayFragment bloodOxygenDayFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        BloodOxygenDayChart bloodOxygenDayChart = bloodOxygenDayFragment.bloodViewPage;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(bloodOxygenDayFragment), Dispatchers.getMain(), null, new BloodOxygenDayFragment$getCalendarFragment$1$1(bloodOxygenDayChart != null ? bloodOxygenDayChart.e(date) : null, bloodOxygenDayFragment, date, cOUIBottomSheetDialogFragment, null), 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit n2(BloodOxygenDayFragment bloodOxygenDayFragment, View.OnScrollChangeListener onScrollChangeListener) {
        qy0 qy0VarA = qy0.INSTANCE.a();
        NestedScrollView nestedScrollView = bloodOxygenDayFragment.scrollView;
        Intrinsics.checkNotNull(nestedScrollView);
        qy0VarA.d(nestedScrollView, onScrollChangeListener);
        return Unit.INSTANCE;
    }

    private final BloodOxygenViewModel o1() {
        return (BloodOxygenViewModel) this.viewModel.getValue();
    }

    public static final void p2(BloodOxygenDayFragment bloodOxygenDayFragment, View view) {
        bloodOxygenDayFragment.E2();
    }

    public static final Unit r1() {
        return Unit.INSTANCE;
    }

    private final void s1() {
        s2();
    }

    private final boolean s2() {
        return this.familyDetailConfig != null;
    }

    public static final BloodOxygenStoreViewModel v1(Lazy<BloodOxygenStoreViewModel> lazy) {
        return lazy.getValue();
    }

    public static final Unit w2() {
        qy0.b dayCardElementShow = qy0.INSTANCE.a().getDayCardElementShow();
        if (dayCardElementShow != null) {
            dayCardElementShow.c();
        }
        return Unit.INSTANCE;
    }

    public static final Unit x2() {
        qy0.b dayCardElementShow = qy0.INSTANCE.a().getDayCardElementShow();
        if (dayCardElementShow != null) {
            dayCardElementShow.e();
        }
        return Unit.INSTANCE;
    }

    public static final void z1(BloodOxygenDayFragment bloodOxygenDayFragment, Long l) {
        Intrinsics.checkNotNull(l);
        oy0.c("BloodOxygenDayFragment", "prepareFetchData:" + op9.d(l.longValue(), "yyyMMMdd HH:mm"));
        nq1 nq1Var = null;
        if (l.longValue() == Long.MIN_VALUE) {
            nq1 nq1Var2 = bloodOxygenDayFragment.dayPagerHelper;
            if (nq1Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dayPagerHelper");
            } else {
                nq1Var = nq1Var2;
            }
            nq1Var.e(ny0.INSTANCE.b());
            return;
        }
        nq1 nq1Var3 = bloodOxygenDayFragment.dayPagerHelper;
        if (nq1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPagerHelper");
        } else {
            nq1Var = nq1Var3;
        }
        nq1Var.e(l.longValue());
    }

    public static final Unit z2() {
        qy0.INSTANCE.a().e();
        return Unit.INSTANCE;
    }

    public final void A1() {
        BloodOxygenDayChart bloodOxygenDayChart = this.bloodViewPage;
        if (bloodOxygenDayChart != null) {
            bloodOxygenDayChart.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenDayFragment$initMonitor$1
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int state) {
                    this.i.isViewPagerInScroll = state != 0;
                    if (this.i.isViewPagerInScroll || this.i.delayBlockList.isEmpty()) {
                        return;
                    }
                    oy0.c("BloodOxygenDayFragment", "block delay prepare()");
                    Function0 function0 = (Function0) this.i.delayBlockList.poll();
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int position) {
                    this.i.B2(position);
                }
            });
        }
        final View.OnScrollChangeListener onScrollChangeListenerK = ((CommonScrollTopLineView) g0(R$id.vp_line)).k();
        j1(new Function0() { // from class: com.oplus.aiunit.vision.kp1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.n2(this.i, onScrollChangeListenerK);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new BloodOxygenDayFragment$initMonitor$3(this, null), 3, null);
        TextView textView = this.dateText;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vp1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BloodOxygenDayFragment.p2(this.i, view);
                }
            });
        }
        View view = this.dateDownText;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BloodOxygenDayFragment.B1(this.i, view2);
                }
            });
        }
        ImageView imageView = this.lastDayBtn;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws Resources.NotFoundException {
                    BloodOxygenDayFragment.C1(this.i, view2);
                }
            });
        }
        ImageView imageView2 = this.nextDayBtn;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws Resources.NotFoundException {
                    BloodOxygenDayFragment.L1(this.i, view2);
                }
            });
        }
        boolean zA = it1.a.a("SP_KEY_CLOSE_BLOOD_OXYGEN_ABOUT_POP");
        ConstraintLayout constraintLayout = this.spo2AboutPop;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(!zA ? 0 : 8);
        }
        if (!zA) {
            ConstraintLayout constraintLayout2 = this.spo2AboutPop;
            if (constraintLayout2 != null) {
                constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gq1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BloodOxygenDayFragment.N1(this.i, view2);
                    }
                });
            }
            View view2 = this.spo2AboutPopCloseBtn;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hq1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        BloodOxygenDayFragment.U1(this.i, view3);
                    }
                });
            }
        }
        ConstraintLayout constraintLayout3 = this.spo2WarningPop;
        if (constraintLayout3 != null) {
            constraintLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.iq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    BloodOxygenDayFragment.Y1(this.i, view3);
                }
            });
        }
        View view3 = this.spo2WarningCloseBtn;
        if (view3 != null) {
            view3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jq1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    BloodOxygenDayFragment.Z1(this.i, view4);
                }
            });
        }
        Spo2DetailView spo2DetailView = this.spo2detailView;
        if (spo2DetailView != null) {
            spo2DetailView.setClickCallBack(new Function3() { // from class: com.oplus.aiunit.vision.kq1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BloodOxygenDayFragment.h2(this.i, (View) obj, ((Integer) obj2).intValue(), (String) obj3);
                }
            });
        }
    }

    public final void B2(int index) {
        BloodOxygenDayChart bloodOxygenDayChart;
        BloodOxygenDayChart bloodOxygenDayChart2 = this.bloodViewPage;
        Intrinsics.checkNotNull(bloodOxygenDayChart2);
        List<dp1> data = bloodOxygenDayChart2.getData();
        BloodOxygenDayChart bloodOxygenDayChart3 = this.bloodViewPage;
        Intrinsics.checkNotNull(bloodOxygenDayChart3);
        dp1 dp1Var = data.get(bloodOxygenDayChart3.getCurrentItem());
        oy0.c("BloodOxygenDayFragment", "onPageSelected(); isViewPagerInScroll=" + this.isViewPagerInScroll + " position=" + index + "; dayData=" + dp1Var);
        nq1 nq1Var = this.dayPagerHelper;
        if (nq1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dayPagerHelper");
            nq1Var = null;
        }
        nq1Var.c(index);
        L2(dp1Var);
        BloodOxygenDayChart bloodOxygenDayChart4 = this.bloodViewPage;
        Intrinsics.checkNotNull(bloodOxygenDayChart4);
        int size = bloodOxygenDayChart4.getData().size();
        boolean z = dp1Var.d() <= ny0.INSTANCE.d() || dp1Var.c() >= System.currentTimeMillis();
        if (((1 > index || index >= size - 1) && !z) || (bloodOxygenDayChart = this.bloodViewPage) == null) {
            return;
        }
        bloodOxygenDayChart.h(index);
    }

    public final void H2(int value, String time) {
        View viewInflate = View.inflate(requireActivity(), R$layout.health_blood_oxygen_bottom_title_content, null);
        if (this.spo2DetailDialog == null) {
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(requireActivity(), R$style.DefaultBottomSheetDialog);
            baseNearBottomSheetDialog.setContentView(viewInflate);
            baseNearBottomSheetDialog.setCanceledOnTouchOutside(true);
            baseNearBottomSheetDialog.getBehavior().setDraggable(false);
            this.spo2DetailDialog = baseNearBottomSheetDialog;
        }
        if (this.spo2DetailDialog != null) {
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_spo2_value);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_spo2_time);
            textView.setText(String.valueOf(value));
            textView2.setText(time);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.spo2DetailDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.show();
        }
    }

    public final void J2() {
        BottomSheetBehavior<FrameLayout> behavior;
        View viewInflate = View.inflate(requireActivity(), R$layout.health_blood_oxygen_fragment_warning_pop, null);
        if (this.warningPopDialog == null) {
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(requireActivity(), R$style.DefaultBottomSheetDialog);
            baseNearBottomSheetDialog.setContentView(viewInflate);
            baseNearBottomSheetDialog.setCanceledOnTouchOutside(true);
            baseNearBottomSheetDialog.getBehavior().setDraggable(false);
            baseNearBottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.rp1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    BloodOxygenDayFragment.K2(this.i, dialogInterface);
                }
            });
            this.warningPopDialog = baseNearBottomSheetDialog;
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.warningPopDialog;
        if (cOUIBottomSheetDialog != null && (behavior = cOUIBottomSheetDialog.getBehavior()) != null) {
            behavior.setDraggable(false);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.warningPopDialog;
        if (cOUIBottomSheetDialog2 != null) {
            cOUIBottomSheetDialog2.show();
        }
    }

    public final void L2(dp1 curDayBean) {
        boolean zIsEmptyData = curDayBean.isEmptyData();
        String[] strArr = {getString(R$string.lib_base_date_monday), getString(R$string.lib_base_date_tuesday), getString(R$string.lib_base_date_wednesday), getString(R$string.lib_base_date_thursday), getString(R$string.lib_base_date_friday), getString(R$string.lib_base_date_saturday), getString(R$string.lib_base_date_sunday)};
        ny0.Companion companion = ny0.INSTANCE;
        LocalDate localDateE = companion.e(curDayBean.getChartEndTime() - 1000);
        String str = op9.d(w45.i(localDateE), localDateE.getYear() != LocalDate.now().getYear() ? "yyyyMMMdd" : "MMMd") + Consistents.CONTACT_DOS + strArr[localDateE.getDayOfWeek().getValue() - 1];
        TextView textView = this.dateText;
        if (textView != null) {
            textView.setText(str);
        }
        oy0.a("BloodOxygenDayFragment", "updateDateAndBottomView(),noHistoryData=" + zIsEmptyData + "; dayStartTime=" + op9.d(curDayBean.d(), "yyyMMMdd HH:mm") + "; dayEndTime" + op9.d(curDayBean.c(), "yyyMMMdd HH:mm") + "}");
        ImageView imageView = this.nextDayBtn;
        if (imageView != null) {
            imageView.setVisibility(companion.e(curDayBean.d()).isBefore(companion.a()) ? 0 : 4);
        }
        Spo2WarningView spo2WarningView = this.spo2WarningView;
        Intrinsics.checkNotNull(spo2WarningView);
        List<Spo2Warning> listI = curDayBean.i();
        Intrinsics.checkNotNullExpressionValue(listI, "getSpo2WarningList(...)");
        spo2WarningView.c(listI, 0);
        Spo2MeasureRecordView spo2MeasureRecordView = this.spo2RecordView;
        Intrinsics.checkNotNull(spo2MeasureRecordView);
        List<TimeStampedData> listH = curDayBean.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getSpo2MeasureList(...)");
        spo2MeasureRecordView.g(listH, curDayBean.d());
        Spo2DetailView spo2DetailView = this.spo2detailView;
        Intrinsics.checkNotNull(spo2DetailView);
        spo2DetailView.setDeatilData(curDayBean.e());
        M2(curDayBean.g());
    }

    public final void M2(int minSpo2) {
        boolean z = 1 <= minSpo2 && minSpo2 < 90;
        ConstraintLayout constraintLayout = this.spo2WarningPop;
        if (constraintLayout != null) {
            constraintLayout.setVisibility((this.hasClickWarningPop || !z) ? 8 : 0);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_blood_oxygen_fragment_history_day;
    }

    public final void i1(boolean isNext) throws Resources.NotFoundException {
        BloodOxygenDayChart bloodOxygenDayChart = this.bloodViewPage;
        if (bloodOxygenDayChart != null) {
            int currentItem = bloodOxygenDayChart.getCurrentItem() + (isNext ? 1 : -1);
            PagerAdapter adapter = bloodOxygenDayChart.getAdapter();
            f2b.o("BloodOxygenDayFragment", "click lastDayBtn,setPagerItem:" + currentItem + ", now pageSize:" + (adapter != null ? adapter.getCount() : -1));
            if (this.isViewPagerInScroll || currentItem < 0 || currentItem >= bloodOxygenDayChart.getData().size() || currentItem < 0) {
                return;
            }
            PagerAdapter adapter2 = bloodOxygenDayChart.getAdapter();
            if (currentItem < (adapter2 != null ? adapter2.getCount() : -1)) {
                bloodOxygenDayChart.setCurrentItem(currentItem);
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new BloodOxygenDayFragment$changePager$1$1(this, isNext, null), 3, null);
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.hasClickWarningPop = it1.a.a("SP_KEY_CLOSE_BLOOD_OXYGEN_WARNING_POP");
        j1(new Function0() { // from class: com.oplus.aiunit.vision.lp1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.r1();
            }
        });
        if (s2()) {
            t1();
        } else {
            u1();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        q1();
        this.bloodViewPage = (BloodOxygenDayChart) view.findViewById(R$id.view_blood_vp);
        this.dateText = (TextView) view.findViewById(R$id.tv_title_date);
        this.dateDownText = view.findViewById(R$id.iv_down);
        this.lastDayBtn = (ImageView) view.findViewById(R$id.iv_last);
        this.nextDayBtn = (ImageView) view.findViewById(R$id.iv_next);
        this.spo2WarningView = (Spo2WarningView) g0(R$id.spo2_warning_view);
        this.spo2RecordView = (Spo2MeasureRecordView) g0(R$id.spo2_record_view);
        this.spo2detailView = (Spo2DetailView) g0(R$id.spo2_detail_view);
        this.spo2AboutPop = (ConstraintLayout) g0(R$id.spo2_pop_about);
        this.spo2AboutPopCloseBtn = g0(R$id.iv_close_about_pop);
        this.spo2WarningPop = (ConstraintLayout) g0(R$id.spo2_warning_hint_pop);
        this.spo2WarningCloseBtn = g0(R$id.iv_close_warning_pop);
        this.scrollView = (NestedScrollView) g0(R$id.vp_view);
        ViewGroup viewGroup = (ViewGroup) g0(R$id.top_view);
        this.topDateView = viewGroup;
        rlo.d(this, viewGroup);
        rlo.d(this, this.bloodViewPage);
        rlo.d(this, g0(R$id.ll_blood_oxygen_day_content));
        A1();
        s1();
    }

    @NotNull
    public final COUIPanelFragment k1(@Nullable final COUIBottomSheetDialogFragment dialogFragment) {
        dp1 currentItemData;
        String ssoid = getSsoid();
        ny0.Companion companion = ny0.INSTANCE;
        BloodOxygenDayChart bloodOxygenDayChart = this.bloodViewPage;
        return new CalendarPanelFragment(ssoid, companion.e((bloodOxygenDayChart == null || (currentItemData = bloodOxygenDayChart.getCurrentItemData()) == null) ? 0L : currentItemData.d()), null, new Function1() { // from class: com.oplus.aiunit.vision.cq1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BloodOxygenDayFragment.n1(this.i, dialogFragment, (LocalDate) obj);
            }
        }, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        j1(new Function0() { // from class: com.oplus.aiunit.vision.mp1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.z2();
            }
        });
    }

    public final void q1() {
        Bundle arguments = getArguments();
        this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) (arguments != null ? arguments.getSerializable("ARGUMENT_MORE_DATA_DETAIL") : null);
        o1().B(getSsoid());
    }

    public final void t1() {
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        if (familyMoreDataDetailConfigBean != null) {
            long dayTime = familyMoreDataDetailConfigBean.getDayTime();
            nq1 nq1Var = this.dayPagerHelper;
            if (nq1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dayPagerHelper");
                nq1Var = null;
            }
            nq1Var.d(ny0.INSTANCE.e(dayTime));
        }
    }

    public final void t2(boolean isSelect) {
        if (isSelect) {
            j1(new Function0() { // from class: com.oplus.aiunit.vision.tp1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BloodOxygenDayFragment.w2();
                }
            });
            BloodOxygenDayChart bloodOxygenDayChart = this.bloodViewPage;
            if (bloodOxygenDayChart != null) {
                bloodOxygenDayChart.k();
                return;
            }
            return;
        }
        j1(new Function0() { // from class: com.oplus.aiunit.vision.up1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment.x2();
            }
        });
        BloodOxygenDayChart bloodOxygenDayChart2 = this.bloodViewPage;
        if (bloodOxygenDayChart2 != null) {
            bloodOxygenDayChart2.j();
        }
        BloodOxygenDayChart bloodOxygenDayChart3 = this.bloodViewPage;
        if (bloodOxygenDayChart3 != null) {
            bloodOxygenDayChart3.f();
        }
    }

    public final void u1() {
        final Function0 function0 = null;
        Lazy lazyCreateViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(BloodOxygenStoreViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenDayFragment$initLastDataTime$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStore store = this.requireActivity().getStore();
                Intrinsics.checkNotNullExpressionValue(store, "requireActivity().viewModelStore");
                return store;
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenDayFragment$initLastDataTime$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                if (function02 != null && (creationExtras = (CreationExtras) function02.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.bloodoxygen.ui.BloodOxygenDayFragment$initLastDataTime$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        v1(lazyCreateViewModelLazy).r(DataModel.LAST);
        v1(lazyCreateViewModelLazy).p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.xp1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BloodOxygenDayFragment.z1(this.i, (Long) obj);
            }
        });
    }
}
