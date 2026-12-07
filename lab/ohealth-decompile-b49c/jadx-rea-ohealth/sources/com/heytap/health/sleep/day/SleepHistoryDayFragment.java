package com.heytap.health.sleep.day;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.health_base.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.SleepHistoryViewModel;
import com.heytap.health.sleep.ai.CardTypeDecoration;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.card.SleepDayViewPageCard;
import com.heytap.health.sleep.day.card.SleepSegmentedCard;
import com.heytap.health.sleep.day.card.a;
import com.heytap.health.sleep.day.card.d;
import com.heytap.health.sleep.day.card.e;
import com.heytap.health.sleep.day.card.f;
import com.heytap.health.sleep.day.card.g;
import com.heytap.health.sleep.day.card.i;
import com.heytap.health.sleep.day.card.j;
import com.heytap.health.sleep.day.viewmodel.SleepDayControlModel;
import com.heytap.health.sleep.day.viewmodel.SleepDayViewModel;
import com.heytap.health.sleep.view.CalendarPanelFragment;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.uxi;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import com.platform.account.webview.constant.Constants;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u0097\u00012\u00020\u0001:\u0002\u0098\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0003J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\u0003R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010h\u001a\u0012\u0012\u0004\u0012\u00020d0cj\b\u0012\u0004\u0012\u00020d`e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0019\u0010\u0096\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0082\u0001¨\u0006\u0099\u0001"}, d2 = {"Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "Landroid/view/View;", "cardView", "", "W0", "(Landroid/view/View;)V", "c1", "f1", "", "Lcom/oplus/aiunit/vision/ss8;", "S0", "()Ljava/util/List;", "r1", "", "curTimestamp", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Q0", "(JLcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "timestamp", "n1", "(J)V", "", "aBoolean", "P0", "(Z)V", "", "h0", "()I", "view", "initView", "initData", Constants.JS_ACTION_ON_RESUME, "onDestroy", "M0", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "tvSleepDate", "Landroid/widget/ImageView;", "o", "Landroid/widget/ImageView;", "ivDown", TtmlNode.TAG_P, "ivLast", "q", "ivNext", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "r", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "lineView", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", "rvSleepFragment", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "t", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "controller", "Landroidx/fragment/app/FragmentActivity;", "u", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;", "v", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;", "V0", "()Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;", "q1", "(Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;)V", "sleepDayControlModel", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "w", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "x", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "y", "Lkotlin/Lazy;", "T0", "()J", "locationTime", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;", "z", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;", "sleepDayViewModel", "Lcom/oplus/aiunit/vision/uxi;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/uxi;", "U0", "()Lcom/oplus/aiunit/vision/uxi;", "o1", "(Lcom/oplus/aiunit/vision/uxi;)V", "sleepDataLoadUtils", "Ljava/util/ArrayList;", "Lcom/heytap/health/sleep/day/card/b;", "Lkotlin/collections/ArrayList;", "B", "Ljava/util/ArrayList;", "cardList", "Lcom/heytap/health/sleep/day/card/SleepDayViewPageCard;", "C", "Lcom/heytap/health/sleep/day/card/SleepDayViewPageCard;", "sleepDayViewPageCard", "Lcom/heytap/health/sleep/day/card/f;", "D", "Lcom/heytap/health/sleep/day/card/f;", "sleepOverviewCard", "Lcom/heytap/health/sleep/day/card/SleepSegmentedCard;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/sleep/day/card/SleepSegmentedCard;", "sleepSegmentedCard", "Lcom/heytap/health/sleep/day/card/j;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/sleep/day/card/j;", "snoreRiskCard", "Lcom/heytap/health/sleep/day/card/i;", "G", "Lcom/heytap/health/sleep/day/card/i;", "snoreMonitorCard", "Lcom/heytap/health/sleep/day/card/g;", "H", "Lcom/heytap/health/sleep/day/card/g;", "sleepSignsCard", "Lcom/heytap/health/sleep/day/card/e;", "I", "Lcom/heytap/health/sleep/day/card/e;", "sleepHeartRateWarningCard", "Lcom/heytap/health/sleep/day/card/c;", "L", "Lcom/heytap/health/sleep/day/card/c;", "sleepDayInfluenceCard", "Lcom/heytap/health/sleep/day/card/d;", "M", "Lcom/heytap/health/sleep/day/card/d;", "sleepDayMoreCard", "Lcom/heytap/health/sleep/day/card/a;", "Q", "Lcom/heytap/health/sleep/day/card/a;", "bottomCard", "", "R", "Ljava/lang/String;", IDeviceEvent.FLAG_MAC, ExifInterface.LONGITUDE_WEST, "firstPosition", "X", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepHistoryDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepHistoryDayFragment.kt\ncom/heytap/health/sleep/day/SleepHistoryDayFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,382:1\n1869#2,2:383\n1869#2,2:385\n*S KotlinDebug\n*F\n+ 1 SleepHistoryDayFragment.kt\ncom/heytap/health/sleep/day/SleepHistoryDayFragment\n*L\n308#1:383,2\n373#1:385,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepHistoryDayFragment extends BaseFragment {
    public static final int Y = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public uxi sleepDataLoadUtils;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public SleepDayViewPageCard sleepDayViewPageCard;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public f sleepOverviewCard;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public SleepSegmentedCard sleepSegmentedCard;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public j snoreRiskCard;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public i snoreMonitorCard;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public g sleepSignsCard;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public e sleepHeartRateWarningCard;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public com.heytap.health.sleep.day.card.c sleepDayInfluenceCard;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public d sleepDayMoreCard;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public a bottomCard;

    /* renamed from: W, reason: from kotlin metadata */
    public int firstPosition;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView tvSleepDate;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public ImageView ivDown;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public ImageView ivLast;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public ImageView ivNext;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public CommonScrollTopLineView lineView;

    /* renamed from: s, reason: from kotlin metadata */
    public RecyclerCardLayout rvSleepFragment;

    /* renamed from: t, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: u, reason: from kotlin metadata */
    public FragmentActivity fragmentActivity;

    /* renamed from: v, reason: from kotlin metadata */
    public SleepDayControlModel sleepDayControlModel;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public SleepDayBean curSleepDayBean;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: z, reason: from kotlin metadata */
    public SleepDayViewModel sleepDayViewModel;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy locationTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.x4j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(SleepHistoryDayFragment.k1(this.i));
        }
    });

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<com.heytap.health.sleep.day.card.b> cardList = new ArrayList<>();

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public String mac = ly8.h();

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"com/heytap/health/sleep/day/SleepHistoryDayFragment$b", "Lcom/oplus/aiunit/vision/uxi$b;", "", "", "allDataList", "", "currentItem", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;I)V", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "dataList", "", "needRefreshView", "curData", "d", "(Ljava/util/List;ZLcom/heytap/health/sleep/bean/SleepDayBean;)V", "c", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "timestamp", "b", "(JI)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements uxi.b {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.uxi.b
        public void a(List<Long> allDataList, int currentItem) {
            Intrinsics.checkNotNullParameter(allDataList, "allDataList");
            SleepDayViewPageCard sleepDayViewPageCard = SleepHistoryDayFragment.this.sleepDayViewPageCard;
            if (sleepDayViewPageCard != null) {
                sleepDayViewPageCard.O(allDataList, currentItem);
            }
            j jVar = SleepHistoryDayFragment.this.snoreRiskCard;
            if (jVar != null) {
                jVar.T(SleepHistoryDayFragment.this.U0().getBorderStartTime(), SleepHistoryDayFragment.this.U0().getBorderEndTime());
            }
            com.heytap.health.sleep.day.card.c cVar = SleepHistoryDayFragment.this.sleepDayInfluenceCard;
            if (cVar != null) {
                cVar.Q(SleepHistoryDayFragment.this.U0().getBorderStartTime(), SleepHistoryDayFragment.this.U0().getBorderEndTime());
            }
        }

        @Override // com.oplus.aiunit.vision.uxi.b
        public void b(long timestamp, int currentItem) {
            SleepDayViewPageCard sleepDayViewPageCard = SleepHistoryDayFragment.this.sleepDayViewPageCard;
            if (sleepDayViewPageCard != null) {
                sleepDayViewPageCard.I(timestamp, currentItem);
            }
        }

        @Override // com.oplus.aiunit.vision.uxi.b
        public void c(SleepDayBean curData) {
            Intrinsics.checkNotNullParameter(curData, "curData");
            SleepHistoryDayFragment.this.curSleepDayBean = curData;
            SleepDayViewPageCard sleepDayViewPageCard = SleepHistoryDayFragment.this.sleepDayViewPageCard;
            if (sleepDayViewPageCard != null) {
                sleepDayViewPageCard.w(curData);
            }
            f fVar = SleepHistoryDayFragment.this.sleepOverviewCard;
            if (fVar != null) {
                fVar.w(curData);
            }
            SleepSegmentedCard sleepSegmentedCard = SleepHistoryDayFragment.this.sleepSegmentedCard;
            if (sleepSegmentedCard != null) {
                sleepSegmentedCard.w(curData);
            }
            j jVar = SleepHistoryDayFragment.this.snoreRiskCard;
            if (jVar != null) {
                jVar.w(curData);
            }
            i iVar = SleepHistoryDayFragment.this.snoreMonitorCard;
            if (iVar != null) {
                iVar.w(curData);
            }
            g gVar = SleepHistoryDayFragment.this.sleepSignsCard;
            if (gVar != null) {
                gVar.w(curData);
            }
            e eVar = SleepHistoryDayFragment.this.sleepHeartRateWarningCard;
            if (eVar != null) {
                eVar.w(curData);
            }
            com.heytap.health.sleep.day.card.c cVar = SleepHistoryDayFragment.this.sleepDayInfluenceCard;
            if (cVar != null) {
                cVar.w(curData);
            }
        }

        @Override // com.oplus.aiunit.vision.uxi.b
        public void d(List<SleepDayBean> dataList, boolean needRefreshView, SleepDayBean curData) {
            SleepDayViewPageCard sleepDayViewPageCard;
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            if (!needRefreshView || (sleepDayViewPageCard = SleepHistoryDayFragment.this.sleepDayViewPageCard) == null) {
                return;
            }
            sleepDayViewPageCard.M(dataList);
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

    private final void P0(boolean aBoolean) {
        i iVar = this.snoreMonitorCard;
        if (iVar != null) {
            iVar.S(aBoolean);
        }
        d dVar = this.sleepDayMoreCard;
        if (dVar != null) {
            dVar.J(aBoolean);
        }
    }

    private final COUIPanelFragment Q0(long curTimestamp, final COUIBottomSheetDialogFragment dialogFragment) {
        return new CalendarPanelFragment(null, LocalDateTime.ofInstant(Instant.ofEpochMilli(curTimestamp), ZoneId.systemDefault()).toLocalDate(), Long.valueOf(wv8.a.n(V0().getBorderStartTime())), new Function1() { // from class: com.oplus.aiunit.vision.f5j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepHistoryDayFragment.R0(this.i, dialogFragment, (LocalDate) obj);
            }
        });
    }

    public static final Unit R0(SleepHistoryDayFragment sleepHistoryDayFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        wv8 wv8Var = wv8.a;
        long jP = wv8Var.p(date);
        f2b.o("SleepHistoryDayFragment", "onClickDateCallBack:" + wv8Var.x(jP, "yyyy/MM/dd HH:mm:ss"));
        sleepHistoryDayFragment.U0().c(jP);
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    private final List<ss8> S0() {
        this.sleepDayViewPageCard = new SleepDayViewPageCard(this, null);
        this.sleepOverviewCard = new f(this, null);
        this.snoreRiskCard = new j(this, null);
        this.sleepSegmentedCard = new SleepSegmentedCard(this, null);
        this.snoreMonitorCard = new i(this, null);
        this.sleepSignsCard = new g(this, null);
        this.sleepHeartRateWarningCard = new e(this, null);
        this.sleepDayInfluenceCard = new com.heytap.health.sleep.day.card.c(this, null);
        this.sleepDayMoreCard = new d(this);
        this.bottomCard = new a();
        this.cardList.clear();
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList = this.cardList;
        SleepDayViewPageCard sleepDayViewPageCard = this.sleepDayViewPageCard;
        Intrinsics.checkNotNull(sleepDayViewPageCard);
        arrayList.add(sleepDayViewPageCard);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList2 = this.cardList;
        f fVar = this.sleepOverviewCard;
        Intrinsics.checkNotNull(fVar);
        arrayList2.add(fVar);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList3 = this.cardList;
        SleepSegmentedCard sleepSegmentedCard = this.sleepSegmentedCard;
        Intrinsics.checkNotNull(sleepSegmentedCard);
        arrayList3.add(sleepSegmentedCard);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList4 = this.cardList;
        j jVar = this.snoreRiskCard;
        Intrinsics.checkNotNull(jVar);
        arrayList4.add(jVar);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList5 = this.cardList;
        i iVar = this.snoreMonitorCard;
        Intrinsics.checkNotNull(iVar);
        arrayList5.add(iVar);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList6 = this.cardList;
        g gVar = this.sleepSignsCard;
        Intrinsics.checkNotNull(gVar);
        arrayList6.add(gVar);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList7 = this.cardList;
        e eVar = this.sleepHeartRateWarningCard;
        Intrinsics.checkNotNull(eVar);
        arrayList7.add(eVar);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList8 = this.cardList;
        com.heytap.health.sleep.day.card.c cVar = this.sleepDayInfluenceCard;
        Intrinsics.checkNotNull(cVar);
        arrayList8.add(cVar);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList9 = this.cardList;
        d dVar = this.sleepDayMoreCard;
        Intrinsics.checkNotNull(dVar);
        arrayList9.add(dVar);
        ArrayList<com.heytap.health.sleep.day.card.b> arrayList10 = this.cardList;
        a aVar = this.bottomCard;
        Intrinsics.checkNotNull(aVar);
        arrayList10.add(aVar);
        return this.cardList;
    }

    private final long T0() {
        return ((Number) this.locationTime.getValue()).longValue();
    }

    public static final void X0(SleepHistoryDayFragment sleepHistoryDayFragment, View view) {
        SleepDayViewPageCard sleepDayViewPageCard = sleepHistoryDayFragment.sleepDayViewPageCard;
        if (sleepDayViewPageCard != null) {
            sleepDayViewPageCard.R();
        }
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 1);
        TextView textView = sleepHistoryDayFragment.tvSleepDate;
        aVarA.a("element", String.valueOf(textView != null ? textView.getText() : null)).b();
    }

    public static final void Z0(SleepHistoryDayFragment sleepHistoryDayFragment, View view) {
        SleepDayViewPageCard sleepDayViewPageCard = sleepHistoryDayFragment.sleepDayViewPageCard;
        if (sleepDayViewPageCard != null) {
            sleepDayViewPageCard.J();
        }
        pqc.a aVarA = pqc.a().a("moduleid", 3).a("position1", 2);
        TextView textView = sleepHistoryDayFragment.tvSleepDate;
        aVarA.a("element", String.valueOf(textView != null ? textView.getText() : null)).b();
    }

    public static final void a1(SleepHistoryDayFragment sleepHistoryDayFragment, View view) {
        sleepHistoryDayFragment.r1();
    }

    public static final void b1(SleepHistoryDayFragment sleepHistoryDayFragment, View view) {
        sleepHistoryDayFragment.r1();
    }

    private final void c1() {
        f2b.o("SleepHistoryDayFragment", "initRecyclerView");
        Context contextRequireContext = requireContext();
        RecyclerCardLayout recyclerCardLayout = this.rvSleepFragment;
        RecyclerCardLayout recyclerCardLayout2 = null;
        if (recyclerCardLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSleepFragment");
            recyclerCardLayout = null;
        }
        this.controller = new RecyclerCardController(contextRequireContext, recyclerCardLayout);
        RecyclerCardLayout recyclerCardLayout3 = this.rvSleepFragment;
        if (recyclerCardLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSleepFragment");
            recyclerCardLayout3 = null;
        }
        recyclerCardLayout3.addItemDecoration(new CardTypeDecoration(new Function2() { // from class: com.oplus.aiunit.vision.e5j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepHistoryDayFragment.e1(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }));
        RecyclerCardLayout recyclerCardLayout4 = this.rvSleepFragment;
        if (recyclerCardLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSleepFragment");
            recyclerCardLayout4 = null;
        }
        recyclerCardLayout4.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.sleep.day.SleepHistoryDayFragment$initRecyclerView$2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                if (this.a.firstPosition > 0) {
                    CommonScrollTopLineView commonScrollTopLineView = this.a.lineView;
                    if (commonScrollTopLineView != null) {
                        commonScrollTopLineView.setAlpha(1.0f);
                        return;
                    }
                    return;
                }
                RecyclerCardLayout recyclerCardLayout5 = this.a.rvSleepFragment;
                RecyclerCardLayout recyclerCardLayout6 = null;
                if (recyclerCardLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvSleepFragment");
                    recyclerCardLayout5 = null;
                }
                if (recyclerCardLayout5.getChildCount() <= 0) {
                    CommonScrollTopLineView commonScrollTopLineView2 = this.a.lineView;
                    if (commonScrollTopLineView2 != null) {
                        commonScrollTopLineView2.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                RecyclerCardLayout recyclerCardLayout7 = this.a.rvSleepFragment;
                if (recyclerCardLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvSleepFragment");
                } else {
                    recyclerCardLayout6 = recyclerCardLayout7;
                }
                float fAbs = Math.abs(recyclerCardLayout6.getChildAt(0).getTop()) / 3.0f;
                float f = fAbs <= 1.0f ? fAbs : 1.0f;
                CommonScrollTopLineView commonScrollTopLineView3 = this.a.lineView;
                if (commonScrollTopLineView3 != null) {
                    commonScrollTopLineView3.setAlpha(f);
                }
            }
        });
        RecyclerCardController recyclerCardController = this.controller;
        if (recyclerCardController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            recyclerCardController = null;
        }
        recyclerCardController.j(S0());
        RecyclerCardLayout recyclerCardLayout5 = this.rvSleepFragment;
        if (recyclerCardLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSleepFragment");
        } else {
            recyclerCardLayout2 = recyclerCardLayout5;
        }
        recyclerCardLayout2.scrollToPosition(0);
    }

    public static final Unit e1(SleepHistoryDayFragment sleepHistoryDayFragment, int i, int i2) {
        f2b.o("SleepHistoryDayFragment", "current visible view position: " + i + Consistents.SPLIT_DOS + i2);
        sleepHistoryDayFragment.firstPosition = i;
        return i < 0 ? Unit.INSTANCE : Unit.INSTANCE;
    }

    private final void f1() {
        SleepDayViewModel sleepDayViewModel;
        f2b.o("SleepHistoryDayFragment", "initViewModel");
        V0().p().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.oplus.aiunit.vision.y4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepHistoryDayFragment.i1(this.i, (Long) obj);
            }
        }));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.sleepDayViewModel = (SleepDayViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SleepDayViewModel.class);
        FragmentActivity fragmentActivity = this.fragmentActivity;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentActivity");
            fragmentActivity = null;
        }
        ((SleepHistoryViewModel) new ViewModelProvider(fragmentActivity).get(SleepHistoryViewModel.class)).p().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: com.oplus.aiunit.vision.z4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepHistoryDayFragment.j1(this.i, (Boolean) obj);
            }
        }));
        SleepDayViewModel sleepDayViewModel2 = this.sleepDayViewModel;
        if (sleepDayViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepDayViewModel");
            sleepDayViewModel = null;
        } else {
            sleepDayViewModel = sleepDayViewModel2;
        }
        o1(new uxi(this, sleepDayViewModel, V0(), null, new b()));
        U0().h(T0() > 0 ? Long.valueOf(T0()) : null);
    }

    public static final Unit i1(SleepHistoryDayFragment sleepHistoryDayFragment, Long l) {
        Intrinsics.checkNotNull(l);
        sleepHistoryDayFragment.n1(l.longValue());
        return Unit.INSTANCE;
    }

    public static final Unit j1(SleepHistoryDayFragment sleepHistoryDayFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        sleepHistoryDayFragment.P0(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final long k1(SleepHistoryDayFragment sleepHistoryDayFragment) {
        Bundle arguments = sleepHistoryDayFragment.getArguments();
        return arguments != null ? arguments.getLong("location_Time") : RangesKt.coerceAtMost(0L, System.currentTimeMillis());
    }

    private final void n1(long timestamp) {
        TextView textView = this.tvSleepDate;
        if (textView != null) {
            textView.setText(i55.s(z45.t(timestamp)));
        }
        ImageView imageView = this.ivDown;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.ivLast;
        if (imageView2 != null) {
            imageView2.setVisibility(V0().getIsFirstDay() ? 8 : 0);
        }
        ImageView imageView3 = this.ivNext;
        if (imageView3 != null) {
            imageView3.setVisibility(V0().getIsLastDay() ? 8 : 0);
        }
        Iterator<T> it = this.cardList.iterator();
        while (it.hasNext()) {
            ((com.heytap.health.sleep.day.card.b) it.next()).q(timestamp);
        }
    }

    private final void r1() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        SleepDayBean sleepDayBean = this.curSleepDayBean;
        if (sleepDayBean == null || (activity = getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof SleepHistoryDayFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment2 != null) {
                    cOUIBottomSheetDialogFragment2.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment3;
                cOUIBottomSheetDialogFragment3.setMainPanelFragment(Q0(sleepDayBean.getTimestamp(), this.calendarDialogFragment));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (cOUIBottomSheetDialogFragment = this.calendarDialogFragment) != null) {
                    cOUIBottomSheetDialogFragment.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                }
            }
        }
    }

    public final void M0() {
        SleepDayViewPageCard sleepDayViewPageCard = this.sleepDayViewPageCard;
        if (sleepDayViewPageCard != null) {
            sleepDayViewPageCard.H();
        }
    }

    @NotNull
    public final uxi U0() {
        uxi uxiVar = this.sleepDataLoadUtils;
        if (uxiVar != null) {
            return uxiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sleepDataLoadUtils");
        return null;
    }

    @NotNull
    public final SleepDayControlModel V0() {
        SleepDayControlModel sleepDayControlModel = this.sleepDayControlModel;
        if (sleepDayControlModel != null) {
            return sleepDayControlModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sleepDayControlModel");
        return null;
    }

    public final void W0(View cardView) {
        this.tvSleepDate = (TextView) cardView.findViewById(R$id.tv_date);
        this.ivDown = (ImageView) cardView.findViewById(R$id.iv_down);
        this.ivLast = (ImageView) cardView.findViewById(R$id.iv_last);
        this.ivNext = (ImageView) cardView.findViewById(R$id.iv_next);
        ImageView imageView = this.ivLast;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.ivNext;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = this.ivLast;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepHistoryDayFragment.X0(this.i, view);
                }
            });
        }
        ImageView imageView4 = this.ivNext;
        if (imageView4 != null) {
            imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.b5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepHistoryDayFragment.Z0(this.i, view);
                }
            });
        }
        TextView textView = this.tvSleepDate;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.c5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepHistoryDayFragment.a1(this.i, view);
                }
            });
        }
        ImageView imageView5 = this.ivDown;
        if (imageView5 != null) {
            imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.d5j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SleepHistoryDayFragment.b1(this.i, view);
                }
            });
        }
        ImageView imageView6 = this.ivDown;
        if (imageView6 != null) {
            imageView6.setVisibility(4);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_fragment_history_day;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.o("SleepHistoryDayFragment", "initData");
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
        View viewG0 = g0(com.heytap.health.sleep.R$id.rv_sleep_fragment);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.rvSleepFragment = (RecyclerCardLayout) viewG0;
        this.lineView = (CommonScrollTopLineView) view.findViewById(com.heytap.health.sleep.R$id.top_line_consumption_history);
        W0(view);
        rlo.d(this, g0(com.heytap.health.sleep.R$id.cl_change_date));
        q1((SleepDayControlModel) new ViewModelProvider(this).get(SleepDayControlModel.class));
        c1();
        f1();
    }

    public final void o1(@NotNull uxi uxiVar) {
        Intrinsics.checkNotNullParameter(uxiVar, "<set-?>");
        this.sleepDataLoadUtils = uxiVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        i iVar = this.snoreMonitorCard;
        if (iVar != null) {
            iVar.b0();
        }
        com.heytap.health.sleep.day.card.c cVar = this.sleepDayInfluenceCard;
        if (cVar != null) {
            cVar.O();
        }
        d dVar = this.sleepDayMoreCard;
        if (dVar != null) {
            dVar.X();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        i iVar = this.snoreMonitorCard;
        if (iVar != null) {
            iVar.c0();
        }
        com.heytap.health.sleep.day.card.c cVar = this.sleepDayInfluenceCard;
        if (cVar != null) {
            cVar.P();
        }
        d dVar = this.sleepDayMoreCard;
        if (dVar != null) {
            dVar.Y();
        }
    }

    public final void q1(@NotNull SleepDayControlModel sleepDayControlModel) {
        Intrinsics.checkNotNullParameter(sleepDayControlModel, "<set-?>");
        this.sleepDayControlModel = sleepDayControlModel;
    }
}
