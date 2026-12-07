package com.heytap.sports.track;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.weiget.JLinearLayoutManager;
import com.oplus.aiunit.vision.StyleData;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.StyleCheckDialog$show$2", f = "StyleCheckDialog.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class StyleCheckDialog$show$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OnViewClickListener<JViewBean> $clickListener;
    final /* synthetic */ AppCompatActivity $context;
    final /* synthetic */ RecyclerView $customStyleMap;
    final /* synthetic */ RecyclerView $customStyleTrace;
    final /* synthetic */ boolean $showTrace;
    final /* synthetic */ StateFlow<StyleData> $stateFlow;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements FlowCollector {
        public final /* synthetic */ RecyclerView i;
        public final /* synthetic */ AppCompatActivity j;
        public final /* synthetic */ OnViewClickListener<JViewBean> k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ RecyclerView m;

        public a(RecyclerView recyclerView, AppCompatActivity appCompatActivity, OnViewClickListener<JViewBean> onViewClickListener, boolean z, RecyclerView recyclerView2) {
            this.i = recyclerView;
            this.j = appCompatActivity;
            this.k = onViewClickListener;
            this.l = z;
            this.m = recyclerView2;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(StyleData styleData, Continuation<? super Unit> continuation) {
            this.i.setLayoutManager(new JLinearLayoutManager(this.j, 0, false));
            this.i.setAdapter(new JVBrecvAdapter(styleData.a(), this.k));
            if (this.l) {
                this.m.setLayoutManager(new JLinearLayoutManager(this.j, 0, false));
                this.m.setAdapter(new JVBrecvAdapter(styleData.b(), this.k));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleCheckDialog$show$2(StateFlow<StyleData> stateFlow, RecyclerView recyclerView, AppCompatActivity appCompatActivity, OnViewClickListener<JViewBean> onViewClickListener, boolean z, RecyclerView recyclerView2, Continuation<? super StyleCheckDialog$show$2> continuation) {
        super(2, continuation);
        this.$stateFlow = stateFlow;
        this.$customStyleMap = recyclerView;
        this.$context = appCompatActivity;
        this.$clickListener = onViewClickListener;
        this.$showTrace = z;
        this.$customStyleTrace = recyclerView2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StyleCheckDialog$show$2(this.$stateFlow, this.$customStyleMap, this.$context, this.$clickListener, this.$showTrace, this.$customStyleTrace, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<StyleData> stateFlow = this.$stateFlow;
            a aVar = new a(this.$customStyleMap, this.$context, this.$clickListener, this.$showTrace, this.$customStyleTrace);
            this.label = 1;
            if (stateFlow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StyleCheckDialog$show$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
