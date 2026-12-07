package com.heytap.health.stress.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.asm.Opcodes;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.base.R$array;
import com.heytap.health.base.R$string;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.stress.R$color;
import com.heytap.health.stress.R$id;
import com.heytap.health.stress.R$layout;
import com.heytap.health.stress.ui.StressCalendarFragment;
import com.heytap.health.stress.viewmodel.StressHistoryViewModel;
import com.heytap.health.stress.viewmodel.StressStoreViewModel;
import com.oplus.aiunit.vision.bpl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.kil;
import com.oplus.aiunit.vision.km2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rnl;
import com.oplus.aiunit.vision.uv7;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoZonedDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0003EFGBF\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J#\u0010 \u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u001e2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b \u0010%R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R4\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u001e\u00102\u001a\n 1*\u0004\u0018\u00010\u00050\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010)R\u001e\u00103\u001a\n 1*\u0004\u0018\u00010\u00050\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010)R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006H"}, d2 = {"Lcom/heytap/health/stress/ui/StressCalendarFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "Lcom/oplus/aiunit/vision/fra;", "", "ssoid", "Ljava/time/LocalDate;", "selectDate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "stressDataStats", "processData", "(Ljava/util/List;)V", "Landroid/view/View;", "parent", "initInflateView", "(Landroid/view/View;)V", "panelView", "initView", "", "hidden", "onHiddenChanged", "(Z)V", "", "lastDataTime", "callBack", "(Ljava/lang/Long;)V", "firstDataTime", "", "object", "(Ljava/lang/Long;Ljava/lang/Object;)V", "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "Ljava/time/LocalDate;", "getSelectDate", "()Ljava/time/LocalDate;", "setSelectDate", "(Ljava/time/LocalDate;)V", "Lkotlin/jvm/functions/Function1;", "getOnClickDateCallBack", "()Lkotlin/jvm/functions/Function1;", "kotlin.jvm.PlatformType", "minDate", "maxDate", "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "stressViewModel", "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "Lcom/heytap/health/stress/viewmodel/StressStoreViewModel;", "stressStoreViewModel", "Lcom/heytap/health/stress/viewmodel/StressStoreViewModel;", "getStressStoreViewModel", "()Lcom/heytap/health/stress/viewmodel/StressStoreViewModel;", "setStressStoreViewModel", "(Lcom/heytap/health/stress/viewmodel/StressStoreViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/lifecycle/Observer;", "mStressDayStatObserver", "Landroidx/lifecycle/Observer;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SimpleAdapter", "SimpleHolder", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressCalendarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressCalendarFragment.kt\ncom/heytap/health/stress/ui/StressCalendarFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n1#2:329\n*E\n"})
/* loaded from: classes11.dex */
public final class StressCalendarFragment extends COUIPanelFragment implements fra {

    @NotNull
    public static final String TAG = "StressCalendarFragment";
    private RecyclerView mRecyclerView;

    @NotNull
    private final Observer<List<StressDataStat>> mStressDayStatObserver;
    private LocalDate maxDate;
    private LocalDate minDate;

    @Nullable
    private final Function1<LocalDate, Unit> onClickDateCallBack;

    @Nullable
    private LocalDate selectDate;

    @Nullable
    private final String ssoid;
    public StressStoreViewModel stressStoreViewModel;

    @Nullable
    private StressHistoryViewModel stressViewModel;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001BN\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012#\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020\r2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 ¢\u0006\u0004\b$\u0010%R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010'\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R4\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/heytap/health/stress/ui/StressCalendarFragment$SimpleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/stress/ui/StressCalendarFragment$SimpleHolder;", "Ljava/time/LocalDate;", "minDate", "maxDate", "firstDataDate", "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "stressViewModel", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "date", "", "onClickDateCallBack", "<init>", "(Lcom/heytap/health/stress/ui/StressCalendarFragment;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/km2;", "u", "()Lcom/oplus/aiunit/vision/km2;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/stress/ui/StressCalendarFragment$SimpleHolder;", "holder", "position", "w", "(Lcom/heytap/health/stress/ui/StressCalendarFragment$SimpleHolder;I)V", "getItemCount", "()I", "", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "data", "y", "(Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "getMinDate", "()Ljava/time/LocalDate;", "setMinDate", "(Ljava/time/LocalDate;)V", "j", "getMaxDate", "setMaxDate", "k", "t", "z", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "getStressViewModel", "()Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/jvm/functions/Function1;", "v", "()Lkotlin/jvm/functions/Function1;", "Lcom/oplus/aiunit/vision/uv7;", "n", "Lcom/oplus/aiunit/vision/uv7;", "monthViewBuilder", "o", "Ljava/util/Map;", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SimpleAdapter extends RecyclerView.Adapter<SimpleHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public LocalDate minDate;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public LocalDate maxDate;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public LocalDate firstDataDate;

        /* renamed from: l, reason: from kotlin metadata */
        @Nullable
        public StressHistoryViewModel stressViewModel;

        /* renamed from: m, reason: from kotlin metadata */
        @Nullable
        public final Function1<LocalDate, Unit> onClickDateCallBack;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final uv7 monthViewBuilder;

        /* renamed from: o, reason: from kotlin metadata */
        @Nullable
        public Map<LocalDate, ? extends List<? extends StressDataStat>> data;
        public final /* synthetic */ StressCalendarFragment p;

        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/heytap/health/stress/ui/StressCalendarFragment$SimpleAdapter$a", "Lcom/oplus/aiunit/vision/km2;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "dayParentView", "Lcom/heytap/health/base/view/calendar/a;", "c", "(Landroid/view/View;)Lcom/heytap/health/base/view/calendar/a;", "dayView", "Ljava/time/LocalDate;", "actualDay", "", "d", "(Lcom/heytap/health/base/view/calendar/a;Ljava/time/LocalDate;)V", "monthParentView", "firstDayOfMonth", "e", "(Landroid/view/View;Ljava/time/LocalDate;)V", "b", "()Ljava/lang/Integer;", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements km2 {
            public final /* synthetic */ StressCalendarFragment b;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/stress/ui/StressCalendarFragment$SimpleAdapter$a$a", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.stress.ui.StressCalendarFragment$SimpleAdapter$a$a, reason: collision with other inner class name */
            public static final class C0395a implements a.c {
                public final /* synthetic */ SimpleAdapter a;

                public C0395a(SimpleAdapter simpleAdapter) {
                    this.a = simpleAdapter;
                }

                @Override // com.heytap.health.base.view.calendar.a.c
                public void a(LocalDate date) {
                    Function1<LocalDate, Unit> function1V;
                    Intrinsics.checkNotNullParameter(date, "date");
                    rnl.c(StressCalendarFragment.TAG, "date: " + date);
                    if (date.isAfter(LocalDate.now()) || date.isBefore(this.a.getFirstDataDate()) || (function1V = this.a.v()) == null) {
                        return;
                    }
                    function1V.invoke(date);
                }
            }

            public a(StressCalendarFragment stressCalendarFragment) {
                this.b = stressCalendarFragment;
            }

            @Override // com.oplus.aiunit.vision.km2
            public int a() {
                return R$layout.health_stress_view_month;
            }

            @Override // com.oplus.aiunit.vision.km2
            public Integer b() {
                return null;
            }

            @Override // com.oplus.aiunit.vision.km2
            public com.heytap.health.base.view.calendar.a c(View dayParentView) {
                Intrinsics.checkNotNullParameter(dayParentView, "dayParentView");
                float fA = oth.a(dayParentView.getContext(), 5.0f);
                Context context = dayParentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                kil kilVar = new kil(context, new RectF(fA, fA, fA, fA));
                kilVar.setOnClickDayListener(new C0395a(SimpleAdapter.this));
                return kilVar;
            }

            @Override // com.oplus.aiunit.vision.km2
            public void d(com.heytap.health.base.view.calendar.a dayView, LocalDate actualDay) {
                Boolean boolValueOf;
                StressDataStat stressDataStat;
                Intrinsics.checkNotNullParameter(dayView, "dayView");
                Intrinsics.checkNotNullParameter(actualDay, "actualDay");
                Map map = SimpleAdapter.this.data;
                if (map != null) {
                    List list = (List) map.get(actualDay);
                    boolValueOf = Boolean.valueOf((list == null || (stressDataStat = (StressDataStat) list.get(0)) == null) ? false : !bpl.e(stressDataStat));
                } else {
                    boolValueOf = null;
                }
                if (dayView instanceof kil) {
                    kil kilVar = (kil) dayView;
                    Boolean bool = Boolean.TRUE;
                    kilVar.A(actualDay, !Intrinsics.areEqual(boolValueOf, bool), this.b.getSelectDate() != null ? actualDay.isEqual(this.b.getSelectDate()) : false);
                    if (actualDay.isBefore(SimpleAdapter.this.getFirstDataDate()) || actualDay.isAfter(LocalDate.now())) {
                        kilVar.z(jf8.a().getColor(R$color.health_stress_calendar_default), jf8.a().getColor(R$color.health_stress_after_date));
                    } else if (actualDay.isEqual(LocalDate.now())) {
                        int i = !Intrinsics.areEqual(boolValueOf, bool) ? com.heytap.health.health_base.R$color.health_base_black_55alpha : com.heytap.health.base.R$color.lib_base_colorWhite;
                        String string = jf8.a().getString(R$string.lib_base_today_short_text);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        kilVar.B(string, jf8.a().getColor(i));
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.km2
            public void e(View monthParentView, LocalDate firstDayOfMonth) {
                Intrinsics.checkNotNullParameter(monthParentView, "monthParentView");
                Intrinsics.checkNotNullParameter(firstDayOfMonth, "firstDayOfMonth");
                ((TextView) monthParentView.findViewById(R$id.month_value)).setText(op9.d(firstDayOfMonth.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), "MMM"));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SimpleAdapter(@NotNull StressCalendarFragment stressCalendarFragment, @NotNull LocalDate minDate, @NotNull LocalDate maxDate, @Nullable LocalDate firstDataDate, @Nullable StressHistoryViewModel stressHistoryViewModel, Function1<? super LocalDate, Unit> function1) {
            Intrinsics.checkNotNullParameter(minDate, "minDate");
            Intrinsics.checkNotNullParameter(maxDate, "maxDate");
            Intrinsics.checkNotNullParameter(firstDataDate, "firstDataDate");
            this.p = stressCalendarFragment;
            this.minDate = minDate;
            this.maxDate = maxDate;
            this.firstDataDate = firstDataDate;
            this.stressViewModel = stressHistoryViewModel;
            this.onClickDateCallBack = function1;
            this.monthViewBuilder = new uv7(u(), false, 2, null);
        }

        private final km2 u() {
            return new a(this.p);
        }

        public final void A(@Nullable StressHistoryViewModel stressHistoryViewModel) {
            this.stressViewModel = stressHistoryViewModel;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ((((this.maxDate.getYear() - this.minDate.getYear()) * 12) + this.maxDate.getMonthValue()) - this.minDate.getMonthValue()) + 1;
        }

        @NotNull
        /* renamed from: t, reason: from getter */
        public final LocalDate getFirstDataDate() {
            return this.firstDataDate;
        }

        @Nullable
        public final Function1<LocalDate, Unit> v() {
            return this.onClickDateCallBack;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull SimpleHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(this.monthViewBuilder, this.minDate.plusMonths(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public SimpleHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return new SimpleHolder(uv7.c(this.monthViewBuilder, parent, 0.0f, 0.0f, 6, null));
        }

        public final void y(@NotNull Map<LocalDate, ? extends List<? extends StressDataStat>> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            notifyItemRangeChanged(0, data.size());
        }

        public final void z(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.firstDataDate = localDate;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/stress/ui/StressCalendarFragment$SimpleHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/uv7;", "monthBuilder", "Ljava/time/LocalDate;", "date", "", "H", "(Lcom/oplus/aiunit/vision/uv7;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "G", "()Ljava/time/LocalDate;", "setDate", "(Ljava/time/LocalDate;)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SimpleHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @Nullable
        public LocalDate date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SimpleHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        @Nullable
        /* renamed from: G, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        public final void H(@NotNull uv7 monthBuilder, @Nullable LocalDate date) {
            Intrinsics.checkNotNullParameter(monthBuilder, "monthBuilder");
            this.date = date;
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            Intrinsics.checkNotNull(date);
            monthBuilder.e((ViewGroup) view, date);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.stress.ui.StressCalendarFragment$processData$1", f = "StressCalendarFragment.kt", i = {0, 0, 0}, l = {Opcodes.IF_ICMPEQ}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241", "mapByData", "$i$a$-apply-StressCalendarFragment$processData$1$1"}, s = {"L$1", "L$2", "I$0"})
    @SourceDebugExtension({"SMAP\nStressCalendarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressCalendarFragment.kt\ncom/heytap/health/stress/ui/StressCalendarFragment$processData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,328:1\n1491#2:329\n1516#2,3:330\n1519#2,3:340\n382#3,7:333\n*S KotlinDebug\n*F\n+ 1 StressCalendarFragment.kt\ncom/heytap/health/stress/ui/StressCalendarFragment$processData$1\n*L\n156#1:329\n156#1:330,3\n156#1:340,3\n156#1:333,7\n*E\n"})
    /* renamed from: com.heytap.health.stress.ui.StressCalendarFragment$processData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<StressDataStat> $stressDataStats;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ StressCalendarFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends StressDataStat> list, StressCalendarFragment stressCalendarFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stressDataStats = list;
            this.this$0 = stressCalendarFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$stressDataStats, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<StressDataStat> list = this.$stressDataStats;
                if (list != null) {
                    StressCalendarFragment stressCalendarFragment = this.this$0;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj2 : list) {
                        LocalDate localDateJ = wv8.a.j(h55.a(((StressDataStat) obj2).getDate()));
                        Object arrayList = linkedHashMap.get(localDateJ);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(localDateJ, arrayList);
                        }
                        ((List) arrayList).add(obj2);
                    }
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    StressCalendarFragment$processData$1$1$1 stressCalendarFragment$processData$1$1$1 = new StressCalendarFragment$processData$1$1$1(stressCalendarFragment, list, linkedHashMap, null);
                    this.L$0 = list;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
                    this.I$0 = 0;
                    this.label = 1;
                    if (BuildersKt.withContext(main, stressCalendarFragment$processData$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StressCalendarFragment() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callBack$lambda$8(StressCalendarFragment stressCalendarFragment, SimpleAdapter simpleAdapter) {
        RecyclerView recyclerView = null;
        if (stressCalendarFragment.selectDate == null) {
            RecyclerView recyclerView2 = stressCalendarFragment.mRecyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.scrollToPosition(simpleAdapter.getItemCount() - 1);
            return;
        }
        RecyclerView recyclerView3 = stressCalendarFragment.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        LocalDate localDate = stressCalendarFragment.selectDate;
        Intrinsics.checkNotNull(localDate);
        int year = (localDate.getYear() - stressCalendarFragment.minDate.getYear()) * 12;
        LocalDate localDate2 = stressCalendarFragment.selectDate;
        Intrinsics.checkNotNull(localDate2);
        recyclerView.scrollToPosition((year + localDate2.getMonthValue()) - stressCalendarFragment.minDate.getMonthValue());
    }

    private final void initInflateView(View parent) throws Resources.NotFoundException {
        LocalDateTime localDateTimeAtStartOfDay;
        ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone;
        Instant instant;
        TextView textView = (TextView) parent.findViewById(R$id.calendar_year_value);
        TextView textView2 = (TextView) parent.findViewById(R$id.back_to_today);
        if (textView != null) {
            LocalDate localDate = this.selectDate;
            textView.setText((localDate == null || (localDateTimeAtStartOfDay = localDate.atStartOfDay()) == null || (chronoZonedDateTimeAtZone = localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault())) == null || (instant = chronoZonedDateTimeAtZone.toInstant()) == null) ? null : op9.d(RangesKt.coerceAtLeast(instant.toEpochMilli(), 0L), "yyyy"));
        }
        if (textView2 != null) {
            textView2.setText(parent.getContext().getString(com.heytap.health.stress.R$string.health_stress_to_today));
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zhl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StressCalendarFragment.initInflateView$lambda$6(this.i, view);
            }
        });
        ConstraintLayout constraintLayout = (ConstraintLayout) parent.findViewById(R$id.week_day_text);
        String[] stringArray = parent.getContext().getResources().getStringArray(R$array.lib_base_week_sun_to_sat);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (constraintLayout.getChildAt(i) instanceof TextView) {
                View childAt = constraintLayout.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) childAt).setText(stringArray[RangesKt.coerceAtMost(i, stringArray.length - 1)]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initInflateView$lambda$6(StressCalendarFragment stressCalendarFragment, View view) {
        RecyclerView recyclerView = stressCalendarFragment.mRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        rnl.c(TAG, "click backToday:" + ((adapter != null ? adapter.getItemCount() : 1) - 1));
        Function1<LocalDate, Unit> function1 = stressCalendarFragment.onClickDateCallBack;
        if (function1 != null) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            function1.invoke(localDateNow);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processData(List<? extends StressDataStat> stressDataStats) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new AnonymousClass1(stressDataStats, this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.fra
    public void callBack(@Nullable Long lastDataTime) {
    }

    @Nullable
    public final Function1<LocalDate, Unit> getOnClickDateCallBack() {
        return this.onClickDateCallBack;
    }

    @Nullable
    public final LocalDate getSelectDate() {
        return this.selectDate;
    }

    @Nullable
    public final String getSsoid() {
        return this.ssoid;
    }

    @NotNull
    public final StressStoreViewModel getStressStoreViewModel() {
        StressStoreViewModel stressStoreViewModel = this.stressStoreViewModel;
        if (stressStoreViewModel != null) {
            return stressStoreViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stressStoreViewModel");
        return null;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) throws Resources.NotFoundException {
        OLiveData<List<StressDataStat>> oLiveDataF;
        super.initView(panelView);
        if (this.onClickDateCallBack == null && getActivity() != null) {
            f2b.o(TAG, "onClickDateCallBack is null, activity is not null");
            if (getParentFragment() instanceof COUIBottomSheetDialogFragment) {
                Fragment parentFragment = getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.coui.appcompat.panel.COUIBottomSheetDialogFragment");
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
                cOUIBottomSheetDialogFragment.dismiss();
                cOUIBottomSheetDialogFragment.onDestroyView();
                cOUIBottomSheetDialogFragment.onDestroy();
                return;
            }
            return;
        }
        List<StressDataStat> value = null;
        final View viewInflate = LayoutInflater.from(requireContext()).inflate(R$layout.health_stress_view_calendar, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate);
        initInflateView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R$id.recycler_view);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.mRecyclerView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.stress.ui.StressCalendarFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                rnl.c(StressCalendarFragment.TAG, "recyclerView onScrollStateChanged");
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView2.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition);
                Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressCalendarFragment.SimpleHolder");
                RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition2 = recyclerView2.findViewHolderForLayoutPosition(iFindLastVisibleItemPosition);
                Intrinsics.checkNotNull(viewHolderFindViewHolderForLayoutPosition2, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressCalendarFragment.SimpleHolder");
                StressCalendarFragment.SimpleHolder simpleHolder = (StressCalendarFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition2;
                TextView textView = (TextView) viewInflate.findViewById(R$id.calendar_year_value);
                LocalDate date = ((StressCalendarFragment.SimpleHolder) viewHolderFindViewHolderForLayoutPosition).getDate();
                if (date != null) {
                    rnl.c(StressCalendarFragment.TAG, "recyclerView date:" + date);
                    if (textView != null) {
                        textView.setText(op9.d(date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), "yyyy"));
                    }
                }
                if (simpleHolder.getDate() != null) {
                    View view = viewInflate;
                    StressCalendarFragment stressCalendarFragment = this;
                    TextView textView2 = (TextView) view.findViewById(R$id.back_to_today);
                    Context context = stressCalendarFragment.getContext();
                    Intrinsics.checkNotNull(context);
                    textView2.setTextColor(context.getColor(com.heytap.health.health_base.R$color.health_base_black_85alpha));
                }
            }
        });
        LocalDate minDate = this.minDate;
        Intrinsics.checkNotNullExpressionValue(minDate, "minDate");
        LocalDate maxDate = this.maxDate;
        Intrinsics.checkNotNullExpressionValue(maxDate, "maxDate");
        LocalDate minDate2 = this.minDate;
        Intrinsics.checkNotNullExpressionValue(minDate2, "minDate");
        SimpleAdapter simpleAdapter = new SimpleAdapter(this, minDate, maxDate, minDate2, this.stressViewModel, this.onClickDateCallBack);
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(simpleAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(linearLayoutManager);
        int year = (((LocalDate.now().getYear() - this.minDate.getYear()) * 12) + LocalDate.now().getMonthValue()) - this.minDate.getMonthValue();
        RecyclerView recyclerView4 = this.mRecyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.scrollToPosition(year);
        View contentView = getContentView();
        ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
        if (viewGroup != null) {
            viewGroup.addView(viewInflate);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            StressHistoryViewModel stressHistoryViewModel = (StressHistoryViewModel) new ViewModelProvider(activity).get(StressHistoryViewModel.class);
            this.stressViewModel = stressHistoryViewModel;
            String str = this.ssoid;
            if (str != null && stressHistoryViewModel != null) {
                stressHistoryViewModel.G(str);
            }
            simpleAdapter.A(this.stressViewModel);
            StressHistoryViewModel stressHistoryViewModel2 = this.stressViewModel;
            if (stressHistoryViewModel2 != null && (oLiveDataF = stressHistoryViewModel2.F()) != null) {
                value = oLiveDataF.getValue();
            }
            if (value == null) {
                StressHistoryViewModel stressHistoryViewModel3 = this.stressViewModel;
                Intrinsics.checkNotNull(stressHistoryViewModel3);
                stressHistoryViewModel3.F().observe(activity, this.mStressDayStatObserver);
                StressHistoryViewModel stressHistoryViewModel4 = this.stressViewModel;
                Intrinsics.checkNotNull(stressHistoryViewModel4);
                stressHistoryViewModel4.A(SlicePageUtil.CHART_DETAILS_START_TIME, System.currentTimeMillis());
            } else {
                processData(value);
            }
            setStressStoreViewModel((StressStoreViewModel) new ViewModelProvider(activity).get(StressStoreViewModel.class));
            String str2 = this.ssoid;
            if (str2 != null) {
                getStressStoreViewModel().y(str2);
            }
            getStressStoreViewModel().p(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        rnl.c(TAG, "hidden: " + hidden);
    }

    public final void setSelectDate(@Nullable LocalDate localDate) {
        this.selectDate = localDate;
    }

    public final void setStressStoreViewModel(@NotNull StressStoreViewModel stressStoreViewModel) {
        Intrinsics.checkNotNullParameter(stressStoreViewModel, "<set-?>");
        this.stressStoreViewModel = stressStoreViewModel;
    }

    public /* synthetic */ StressCalendarFragment(String str, LocalDate localDate, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : localDate, (i & 4) != 0 ? null : function1);
    }

    @Override // com.oplus.aiunit.vision.fra
    public void callBack(@Nullable Long firstDataTime, @Nullable Object object) {
        Intrinsics.checkNotNull(firstDataTime);
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(firstDataTime.longValue()), ZoneId.systemDefault()).toLocalDate();
        RecyclerView recyclerView = this.mRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.stress.ui.StressCalendarFragment.SimpleAdapter");
        final SimpleAdapter simpleAdapter = (SimpleAdapter) adapter;
        Intrinsics.checkNotNull(localDate);
        simpleAdapter.z(localDate);
        LocalDate localDate2 = this.selectDate;
        if (localDate2 != null && localDate2.isBefore(localDate)) {
            this.selectDate = localDate;
        }
        simpleAdapter.notifyDataSetChanged();
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.post(new Runnable() { // from class: com.oplus.aiunit.vision.ail
            @Override // java.lang.Runnable
            public final void run() {
                StressCalendarFragment.callBack$lambda$8(this.i, simpleAdapter);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StressCalendarFragment(@Nullable String str, @Nullable LocalDate localDate, @Nullable Function1<? super LocalDate, Unit> function1) {
        this.ssoid = str;
        this.selectDate = localDate;
        this.onClickDateCallBack = function1;
        this.minDate = LocalDate.of(2019, 1, 1);
        this.maxDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
        this.mStressDayStatObserver = new Observer() { // from class: com.oplus.aiunit.vision.yhl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.processData((List) obj);
            }
        };
    }
}
