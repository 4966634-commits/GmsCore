package com.heytap.health.step.detail.ui.stephistory2.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.StepTrentView;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.c;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.i;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.j;
import com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hkc;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.zcl;
import com.oplus.aiunit.vision.zde;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001DB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fJ)\u0010+\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010%¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010\fJ\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b2\u00103JL\u0010=\u001a\u00020\n2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u00107\u001a\u0002042\u0006\u00108\u001a\u0002042\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020:09H\u0086@¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\n¢\u0006\u0004\b?\u0010\fJ\u0015\u0010B\u001a\u00020\n2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010P\u001a\u0004\b\u0007\u0010\u0014R$\u0010W\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010^\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010f\u001a\b\u0012\u0004\u0012\u00020`0_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0014\u0010i\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010h¨\u0006j"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "cardMode", "", "isFromFamily", "<init>", "(Landroid/content/Context;Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;Z)V", "", "x", "()V", "n", "mode", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c;", "k", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c;", "u", CmcdData.STREAMING_FORMAT_SS, "()Z", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/i;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/i;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepTrentView;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepTrentView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/b;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/b;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/d;", "j", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/d;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lkotlin/Function0;", "explainViewHasRemoved", "q", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function0;)V", "c", "onAgreePerm", "v", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "d", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/a;", "g", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/a;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView;", "f", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView;", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "Lcom/oplus/aiunit/vision/zdl;", "beforeData", "afterData", "t", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "detailViewModel", "o", "(Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "e", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "b", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "getCardMode", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "setCardMode", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "Z", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "getMultiLayoutAdapter", "()Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "setMultiLayoutAdapter", "(Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)V", "multiLayoutAdapter", "Lcom/oplus/aiunit/vision/zde;", "Lcom/oplus/aiunit/vision/zde;", "getDialog", "()Lcom/oplus/aiunit/vision/zde;", "setDialog", "(Lcom/oplus/aiunit/vision/zde;)V", "dialog", "", "Lcom/oplus/aiunit/vision/hkc;", "Ljava/util/List;", "getViewList", "()Ljava/util/List;", "setViewList", "(Ljava/util/List;)V", "viewList", "", "Ljava/lang/String;", "spShowInstructionKey", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepRecycleAttrHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepRecycleAttrHelper.kt\ncom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,344:1\n808#2,11:345\n808#2,11:356\n808#2,11:367\n808#2,11:378\n808#2,11:389\n808#2,11:400\n808#2,11:411\n808#2,11:422\n*S KotlinDebug\n*F\n+ 1 StepRecycleAttrHelper.kt\ncom/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper\n*L\n232#1:345,11\n242#1:356,11\n252#1:367,11\n262#1:378,11\n272#1:389,11\n282#1:400,11\n292#1:411,11\n325#1:422,11\n*E\n"})
/* loaded from: classes11.dex */
public final class StepRecycleAttrHelper {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public BaseItemView.CARD_MODE cardMode;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isFromFamily;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public MultiLayoutAdapter multiLayoutAdapter;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public zde dialog;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public List<hkc> viewList;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String spShowInstructionKey;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper$b", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c$b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements c.b {
        public b() {
        }

        @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.c.b
        public boolean a() {
            f2b.o("StepDetailRecycleAttrHelper", "onClickKnowMore");
            StepRecycleAttrHelper stepRecycleAttrHelper = StepRecycleAttrHelper.this;
            StepRecycleAttrHelper.w(stepRecycleAttrHelper, stepRecycleAttrHelper.getContext(), null, 2, null);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/step/detail/ui/stephistory2/view/StepRecycleAttrHelper$c", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements zde.f {
        public final /* synthetic */ Function0<Unit> b;

        public c(Function0<Unit> function0) {
            this.b = function0;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            StepRecycleAttrHelper.this.u();
            Function0<Unit> function0 = this.b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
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

    public StepRecycleAttrHelper(@Nullable Context context, @NotNull BaseItemView.CARD_MODE cardMode, boolean z) {
        Intrinsics.checkNotNullParameter(cardMode, "cardMode");
        this.context = context;
        this.cardMode = cardMode;
        this.isFromFamily = z;
        this.viewList = !z ? cardMode == BaseItemView.CARD_MODE.DAY ? CollectionsKt.mutableListOf(new a(this.cardMode), new i(this.cardMode)) : CollectionsKt.mutableListOf(new StepTrentView(this.cardMode), new StepReachGoalView(this.cardMode), new com.heytap.health.step.detail.ui.stephistory2.detailitem.b(this.cardMode), new com.heytap.health.step.detail.ui.stephistory2.detailitem.d(this.cardMode)) : cardMode == BaseItemView.CARD_MODE.DAY ? CollectionsKt.mutableListOf(new i(this.cardMode)) : CollectionsKt.mutableListOf(new StepTrentView(this.cardMode), new StepReachGoalView(this.cardMode), new com.heytap.health.step.detail.ui.stephistory2.detailitem.b(this.cardMode), new com.heytap.health.step.detail.ui.stephistory2.detailitem.d(this.cardMode));
        this.spShowInstructionKey = "step_detail_show_instruction" + hnh.l().u("user_ssoid", "");
    }

    public static final Unit p(StepRecycleAttrHelper stepRecycleAttrHelper, StepDetailViewModel stepDetailViewModel, StepStat stepStat) {
        zcl.c("StepDetailRecycleAttrHelper", "curDayStatChanged:" + stepStat);
        i iVarL = stepRecycleAttrHelper.l();
        if (iVarL != null) {
            Intrinsics.checkNotNull(stepStat);
            iVarL.z(stepStat);
        }
        a aVarG = stepRecycleAttrHelper.g();
        if (aVarG != null) {
            Intrinsics.checkNotNull(stepStat);
            LocalDate value = stepDetailViewModel.j0().getValue();
            Intrinsics.checkNotNull(value);
            aVarG.v(stepStat, value);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r(StepRecycleAttrHelper stepRecycleAttrHelper, RecyclerView recyclerView, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        stepRecycleAttrHelper.q(recyclerView, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void w(StepRecycleAttrHelper stepRecycleAttrHelper, Context context, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        stepRecycleAttrHelper.v(context, function0);
    }

    public final void c() {
        f2b.o("StepDetailRecycleAttrHelper", "checkForPermission");
        if (s()) {
            return;
        }
        u();
    }

    public final void d() {
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final StepReachGoalView f() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof StepReachGoalView) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (StepReachGoalView) arrayList.get(0);
    }

    @Nullable
    public final a g() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof a) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (a) arrayList.get(0);
    }

    public final com.heytap.health.step.detail.ui.stephistory2.detailitem.b h() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof com.heytap.health.step.detail.ui.stephistory2.detailitem.b) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (com.heytap.health.step.detail.ui.stephistory2.detailitem.b) arrayList.get(0);
    }

    public final com.heytap.health.step.detail.ui.stephistory2.detailitem.c i() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof com.heytap.health.step.detail.ui.stephistory2.detailitem.c) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (com.heytap.health.step.detail.ui.stephistory2.detailitem.c) arrayList.get(0);
    }

    public final com.heytap.health.step.detail.ui.stephistory2.detailitem.d j() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof com.heytap.health.step.detail.ui.stephistory2.detailitem.d) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (com.heytap.health.step.detail.ui.stephistory2.detailitem.d) arrayList.get(0);
    }

    public final com.heytap.health.step.detail.ui.stephistory2.detailitem.c k(BaseItemView.CARD_MODE mode) {
        com.heytap.health.step.detail.ui.stephistory2.detailitem.c cVar = new com.heytap.health.step.detail.ui.stephistory2.detailitem.c(mode);
        String string = jf8.a().getString(R$string.step_start_step_record);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        cVar.u(string);
        String string2 = jf8.a().getString(R$string.step_start_step_record_content);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        cVar.s(string2);
        String string3 = jf8.a().getString(com.heytap.health.base.R$string.lib_base_sports_permission_notice_pb);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        cVar.t(string3);
        return cVar;
    }

    public final i l() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof i) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (i) arrayList.get(0);
    }

    public final StepTrentView m() {
        List<? extends hkc> listS;
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof StepTrentView) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (StepTrentView) arrayList.get(0);
    }

    public final void n() {
        if (s()) {
            com.heytap.health.step.detail.ui.stephistory2.detailitem.c cVarK = k(this.cardMode);
            cVarK.setOnClickListener(new b());
            this.viewList.add(0, cVarK);
        }
    }

    public final void o(@NotNull final StepDetailViewModel detailViewModel) {
        Intrinsics.checkNotNullParameter(detailViewModel, "detailViewModel");
        if (this.context == null) {
            return;
        }
        LiveData<StepStat> liveDataK0 = detailViewModel.k0();
        Object obj = this.context;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataK0.observe((LifecycleOwner) obj, new d(new Function1() { // from class: com.oplus.aiunit.vision.xdl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return StepRecycleAttrHelper.p(this.i, detailViewModel, (StepStat) obj2);
            }
        }));
    }

    public final void q(@NotNull RecyclerView recyclerView, @Nullable Function0<Unit> explainViewHasRemoved) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Context context = this.context;
        if (context != null) {
            this.multiLayoutAdapter = new MultiLayoutAdapter(context, this.viewList);
            if (this.cardMode == BaseItemView.CARD_MODE.DAY) {
                if (!this.isFromFamily) {
                    x();
                }
                n();
            }
            recyclerView.setAdapter(this.multiLayoutAdapter);
            final Context context2 = recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(context2) { // from class: com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper$initRecycleView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            });
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper$initRecycleView$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    outRect.top = oth.a(view.getContext(), 12.0f);
                    outRect.left = oth.a(view.getContext(), 16.0f);
                    outRect.right = oth.a(view.getContext(), 16.0f);
                }
            });
        }
    }

    public final boolean s() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull LocalDate localDate3, @NotNull LocalDate localDate4, @NotNull List<StepStat> list, @NotNull List<StepStat> list2, @NotNull Continuation<? super Unit> continuation) {
        StepRecycleAttrHelper$refreshWeekStatView$1 stepRecycleAttrHelper$refreshWeekStatView$1;
        LocalDate localDate5;
        List<StepStat> list3;
        List<StepStat> list4;
        LocalDate localDate6;
        LocalDate localDate7;
        LocalDate localDate8;
        LocalDate localDate9;
        List<StepStat> list5;
        List<StepStat> list6;
        StepReachGoalView stepReachGoalViewF;
        List<StepStat> list7;
        List<StepStat> list8;
        LocalDate localDate10;
        LocalDate localDate11;
        LocalDate localDate12;
        LocalDate localDate13;
        LocalDate localDate14;
        LocalDate localDate15;
        List<StepStat> list9;
        List<StepStat> list10;
        com.heytap.health.step.detail.ui.stephistory2.detailitem.b bVarH;
        com.heytap.health.step.detail.ui.stephistory2.detailitem.d dVarJ;
        if (continuation instanceof StepRecycleAttrHelper$refreshWeekStatView$1) {
            stepRecycleAttrHelper$refreshWeekStatView$1 = (StepRecycleAttrHelper$refreshWeekStatView$1) continuation;
            int i = stepRecycleAttrHelper$refreshWeekStatView$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stepRecycleAttrHelper$refreshWeekStatView$1.label = i - Integer.MIN_VALUE;
            } else {
                stepRecycleAttrHelper$refreshWeekStatView$1 = new StepRecycleAttrHelper$refreshWeekStatView$1(this, continuation);
            }
        }
        StepRecycleAttrHelper$refreshWeekStatView$1 stepRecycleAttrHelper$refreshWeekStatView$12 = stepRecycleAttrHelper$refreshWeekStatView$1;
        Object obj = stepRecycleAttrHelper$refreshWeekStatView$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stepRecycleAttrHelper$refreshWeekStatView$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("StepDetailRecycleAttrHelper", "refreshStepTrentView");
            StepTrentView stepTrentViewM = m();
            if (stepTrentViewM != null) {
                stepRecycleAttrHelper$refreshWeekStatView$12.L$0 = localDate;
                stepRecycleAttrHelper$refreshWeekStatView$12.L$1 = localDate2;
                stepRecycleAttrHelper$refreshWeekStatView$12.L$2 = localDate3;
                stepRecycleAttrHelper$refreshWeekStatView$12.L$3 = localDate4;
                stepRecycleAttrHelper$refreshWeekStatView$12.L$4 = list;
                stepRecycleAttrHelper$refreshWeekStatView$12.L$5 = list2;
                stepRecycleAttrHelper$refreshWeekStatView$12.label = 1;
                if (stepTrentViewM.z(localDate, localDate2, localDate3, localDate4, list, list2, stepRecycleAttrHelper$refreshWeekStatView$12) != coroutine_suspended) {
                    localDate9 = localDate4;
                    list5 = list;
                    list6 = list2;
                }
                return coroutine_suspended;
            }
            localDate5 = localDate4;
            list3 = list;
            list4 = list2;
            localDate6 = localDate;
            localDate7 = localDate2;
            localDate8 = localDate3;
            stepReachGoalViewF = f();
            if (stepReachGoalViewF != null) {
                list7 = list3;
                list8 = list4;
                localDate10 = localDate8;
                localDate11 = localDate5;
                localDate12 = localDate7;
                LocalDate localDate16 = localDate6;
                bVarH = h();
                if (bVarH != null) {
                }
                dVarJ = j();
                if (dVarJ != null) {
                }
                y();
                return Unit.INSTANCE;
            }
            stepRecycleAttrHelper$refreshWeekStatView$12.L$0 = localDate6;
            stepRecycleAttrHelper$refreshWeekStatView$12.L$1 = localDate7;
            stepRecycleAttrHelper$refreshWeekStatView$12.L$2 = localDate8;
            stepRecycleAttrHelper$refreshWeekStatView$12.L$3 = localDate5;
            stepRecycleAttrHelper$refreshWeekStatView$12.L$4 = list3;
            stepRecycleAttrHelper$refreshWeekStatView$12.L$5 = list4;
            stepRecycleAttrHelper$refreshWeekStatView$12.label = 2;
            if (stepReachGoalViewF.O(localDate6, localDate7, localDate8, localDate5, list3, list4, stepRecycleAttrHelper$refreshWeekStatView$12) != coroutine_suspended) {
                localDate13 = localDate7;
                localDate14 = localDate8;
                localDate15 = localDate5;
                list9 = list3;
                list10 = list4;
                list8 = list10;
                list7 = list9;
                localDate11 = localDate15;
                localDate10 = localDate14;
                localDate12 = localDate13;
                LocalDate localDate162 = localDate6;
                bVarH = h();
                if (bVarH != null) {
                }
                dVarJ = j();
                if (dVarJ != null) {
                }
                y();
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list10 = (List) stepRecycleAttrHelper$refreshWeekStatView$12.L$5;
            list9 = (List) stepRecycleAttrHelper$refreshWeekStatView$12.L$4;
            localDate15 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$3;
            localDate14 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$2;
            localDate13 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$1;
            localDate6 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$0;
            ResultKt.throwOnFailure(obj);
            list8 = list10;
            list7 = list9;
            localDate11 = localDate15;
            localDate10 = localDate14;
            localDate12 = localDate13;
            LocalDate localDate1622 = localDate6;
            bVarH = h();
            if (bVarH != null) {
                bVarH.t(localDate1622, localDate12, localDate10, localDate11, list7, list8);
            }
            dVarJ = j();
            if (dVarJ != null) {
                dVarJ.r(localDate1622, localDate12, localDate10, localDate11, list7, list8);
            }
            y();
            return Unit.INSTANCE;
        }
        List<StepStat> list11 = (List) stepRecycleAttrHelper$refreshWeekStatView$12.L$5;
        List<StepStat> list12 = (List) stepRecycleAttrHelper$refreshWeekStatView$12.L$4;
        LocalDate localDate17 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$3;
        LocalDate localDate18 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$2;
        LocalDate localDate19 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$1;
        LocalDate localDate20 = (LocalDate) stepRecycleAttrHelper$refreshWeekStatView$12.L$0;
        ResultKt.throwOnFailure(obj);
        localDate9 = localDate17;
        localDate3 = localDate18;
        list5 = list12;
        localDate2 = localDate19;
        list6 = list11;
        localDate = localDate20;
        localDate5 = localDate9;
        list3 = list5;
        list4 = list6;
        localDate7 = localDate2;
        localDate8 = localDate3;
        localDate6 = localDate;
        stepReachGoalViewF = f();
        if (stepReachGoalViewF != null) {
        }
    }

    public final void u() {
        f2b.o("StepDetailRecycleAttrHelper", "removeStepPermView");
        com.heytap.health.step.detail.ui.stephistory2.detailitem.c cVarI = i();
        if (cVarI != null) {
            int iIndexOf = this.viewList.indexOf(cVarI);
            this.viewList.remove(iIndexOf);
            MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
            if (multiLayoutAdapter != null) {
                multiLayoutAdapter.notifyItemRemoved(iIndexOf);
            }
        }
    }

    public final void v(@Nullable Context context, @Nullable Function0<Unit> onAgreePerm) {
        f2b.o("StepDetailRecycleAttrHelper", "requestPermission");
        if (context == null) {
            return;
        }
        zde zdeVarT = new zde.d((AppCompatActivity) context, 5).o(new String[]{"android.permission.ACTIVITY_RECOGNITION"}).n(new c(onAgreePerm)).t();
        this.dialog = zdeVarT;
        f2b.o("StepDetailRecycleAttrHelper", "requestPermission:" + zdeVarT);
    }

    public final void x() {
        List<hkc> list = this.viewList;
        Context context = this.context;
        Intrinsics.checkNotNull(context);
        list.add(0, new j(context, this.cardMode));
    }

    public final void y() {
        List<? extends hkc> listS;
        f2b.o("StepDetailRecycleAttrHelper", "stepRecycler startAnimator");
        MultiLayoutAdapter multiLayoutAdapter = this.multiLayoutAdapter;
        if (multiLayoutAdapter == null || (listS = multiLayoutAdapter.s()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (obj instanceof BaseItemView) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BaseItemView) it.next()).m();
        }
    }
}
