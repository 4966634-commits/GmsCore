package com.heytap.health.homev4.cards.timeline;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.homev4.HomeCardAdapter;
import com.heytap.health.homev4.HomeCardVH;
import com.heytap.health.homev4.cards.timeline.TimelineCard;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.af9;
import com.oplus.aiunit.vision.ejm;
import com.oplus.aiunit.vision.gin;
import com.oplus.aiunit.vision.k48;
import com.platform.account.webview.constant.Constants;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102¨\u00064"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineCard;", "Lcom/oplus/aiunit/vision/af9;", "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "", "priority", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/heytap/health/homev4/HomeCardAdapter;", "adapter", "<init>", "(ILandroidx/fragment/app/Fragment;Lcom/heytap/health/homev4/HomeCardAdapter;)V", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "Landroid/view/ViewGroup;", "parent", "Lcom/heytap/health/homev4/HomeCardVH;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;)Lcom/heytap/health/homev4/HomeCardVH;", "", "onRefresh", "()V", "onCreate", "onStart", Constants.JS_ACTION_ON_RESUME, "", "hidden", "k", "(Z)V", "onDestroy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lcom/heytap/health/homev4/HomeCardAdapter;", "f", "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVM;", "vm", "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVH;", "g", "Lcom/heytap/health/homev4/cards/timeline/TimelineCardVH;", "getMVH", "()Lcom/heytap/health/homev4/cards/timeline/TimelineCardVH;", "setMVH", "(Lcom/heytap/health/homev4/cards/timeline/TimelineCardVH;)V", "mVH", "", CmcdData.STREAMING_FORMAT_HLS, "J", "lastFetchTime", "Lcom/heytap/health/homev4/cards/timeline/TimelineBroadcast;", "Lcom/heytap/health/homev4/cards/timeline/TimelineBroadcast;", "tlBroadcast", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineCard extends af9<TimelineCardVM> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HomeCardAdapter adapter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TimelineCardVM vm;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public TimelineCardVH mVH;

    /* renamed from: h, reason: from kotlin metadata */
    public long lastFetchTime;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TimelineBroadcast tlBroadcast;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineCard$1", f = "TimelineCard.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.homev4.cards.timeline.TimelineCard$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimelineCard.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TimelineCard timelineCard = TimelineCard.this;
                this.label = 1;
                if (timelineCard.j(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ejm.a.i();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineCard$onRefresh$1", f = "TimelineCard.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.homev4.cards.timeline.TimelineCard$onRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C11441(Continuation<? super C11441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimelineCard.this.new C11441(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TimelineCardVM timelineCardVM = TimelineCard.this.vm;
                this.label = 1;
                if (timelineCardVM.d(this) == coroutine_suspended) {
                    return coroutine_suspended;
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
            return ((C11441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineCard(int i, @NotNull Fragment fragment, @NotNull HomeCardAdapter adapter) {
        super(i);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        TimelineCardVM timelineCardVM = new TimelineCardVM(contextRequireContext);
        timelineCardVM.g().observe(fragment, new a(new Function1() { // from class: com.oplus.aiunit.vision.jgn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimelineCard.m(this.i, (TimelineData) obj);
            }
        }));
        this.vm = timelineCardVM;
        this.lastFetchTime = System.currentTimeMillis();
        this.tlBroadcast = new TimelineBroadcast();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragment), null, null, new AnonymousClass1(null), 3, null);
    }

    public static final Unit m(TimelineCard timelineCard, TimelineData timelineData) {
        HomeCardAdapter.D(timelineCard.adapter, timelineCard, null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.xx2
    @NotNull
    public HomeCardVH<TimelineCardVM> a(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.mVH == null) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.home_card_timeline, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            this.mVH = new TimelineCardVH(viewInflate);
        }
        TimelineCardVH timelineCardVH = this.mVH;
        Intrinsics.checkNotNull(timelineCardVH);
        ViewGroup viewGroup = (ViewGroup) timelineCardVH.itemView.getParent();
        if (viewGroup != null) {
            TimelineCardVH timelineCardVH2 = this.mVH;
            Intrinsics.checkNotNull(timelineCardVH2);
            viewGroup.removeView(timelineCardVH2.itemView);
        }
        TimelineCardVH timelineCardVH3 = this.mVH;
        Intrinsics.checkNotNull(timelineCardVH3);
        return timelineCardVH3;
    }

    public final void i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastFetchTime > 60000) {
            this.lastFetchTime = jCurrentTimeMillis;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new TimelineCard$autoFetchData$1(this, null), 3, null);
        }
    }

    public final Object j(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void k(boolean hidden) {
        super.k(hidden);
        if (hidden) {
            return;
        }
        gin.a.c("onHiddenChanged", "hidden=false");
        i();
    }

    @Override // com.oplus.aiunit.vision.xx2
    @NotNull
    /* renamed from: l, reason: from getter and merged with bridge method [inline-methods] */
    public TimelineCardVM b() {
        return this.vm;
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onCreate() {
        super.onCreate();
        this.tlBroadcast.a(this.vm);
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onDestroy() {
        super.onDestroy();
        this.tlBroadcast.b();
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onRefresh() {
        super.onRefresh();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C11441(null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onResume() {
        super.onResume();
        if (this.vm.getNeedNotifyItemChanged()) {
            this.vm.j(false);
            HomeCardAdapter.D(this.adapter, this, null, 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onStart() {
        super.onStart();
        if (k48.k().n()) {
            gin.a.c("onStart", "isGoBackFore");
            i();
        }
    }
}
