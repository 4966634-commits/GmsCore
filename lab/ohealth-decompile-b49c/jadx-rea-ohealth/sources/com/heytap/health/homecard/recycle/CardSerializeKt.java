package com.heytap.health.homecard.recycle;

import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.heytap.health.main.card.common.HealthBaseCard;
import com.oplus.aiunit.vision.cw2;
import com.oplus.aiunit.vision.dw2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jln;
import com.oplus.aiunit.vision.jw2;
import com.oplus.aiunit.vision.kw2;
import com.oplus.aiunit.vision.sx2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u001d\u0010\u0016\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0016\u0010\tR\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/homecard/recycle/CardSerializeKt;", "", "<init>", "()V", "", "Lcom/heytap/health/main/card/common/HealthBaseCard;", "data", "", "e", "(Ljava/util/List;)V", "", "Lcom/heytap/health/homecard/recycle/CardMsg;", "cardMsgs", "", "needNotify", "needAnimate", "d", "(Ljava/util/List;ZZ)V", "c", "()Ljava/util/List;", "msgs", "g", "f", "Lcom/oplus/aiunit/vision/dw2;", "b", "Lcom/oplus/aiunit/vision/dw2;", "cardFilter", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "followedLiveData", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardSerializeKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardSerializeKt.kt\ncom/heytap/health/homecard/recycle/CardSerializeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,135:1\n1563#2:136\n1634#2,3:137\n1563#2:141\n1634#2,3:142\n1#3:140\n46#4,4:145\n*S KotlinDebug\n*F\n+ 1 CardSerializeKt.kt\ncom/heytap/health/homecard/recycle/CardSerializeKt\n*L\n70#1:136\n70#1:137,3\n121#1:141\n121#1:142,3\n42#1:145,4\n*E\n"})
/* loaded from: classes10.dex */
public final class CardSerializeKt {

    @NotNull
    public static final CardSerializeKt a = new CardSerializeKt();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final dw2 cardFilter = new dw2();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final MutableLiveData<List<CardMsg>> followedLiveData = new MutableLiveData<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineExceptionHandler exceptionHandler;
    public static final int e;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.homecard.recycle.CardSerializeKt$1", f = "CardSerializeKt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.homecard.recycle.CardSerializeKt$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f2b.o("CardSerializeKt", "update default cards");
            CardSerializeKt cardSerializeKt = CardSerializeKt.a;
            cardSerializeKt.f(cardSerializeKt.c());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 CardSerializeKt.kt\ncom/heytap/health/homecard/recycle/CardSerializeKt\n*L\n1#1,48:1\n43#2,2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.o("CardSerializeKt", "exception:" + exception);
        }
    }

    static {
        a aVar = new a(CoroutineExceptionHandler.INSTANCE);
        exceptionHandler = aVar;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), aVar, null, new AnonymousClass1(null), 2, null);
        e = 8;
    }

    public final List<CardMsg> c() {
        List<CardMsg> listF = CardSerializeHelper.f("all_home_card_key");
        if (listF == null || listF.size() <= 0) {
            listF = new jw2().e();
        }
        List<CardMsg> listB = new dw2().b(listF);
        f2b.c("CardSerializeKt", "getAllMsgsFromSp:" + new kw2().a(listB));
        Intrinsics.checkNotNullExpressionValue(listB, "apply(...)");
        return listB;
    }

    public final void d(@Nullable List<? extends CardMsg> cardMsgs, boolean needNotify, boolean needAnimate) {
        f2b.o("CardSerializeKt", "saveCardMsgInSp");
        dw2 dw2Var = new dw2();
        List<CardMsg> listB = dw2Var.b(cardMsgs);
        dw2Var.c(listB);
        List<CardMsg> listA = new cw2().a(listB);
        String json = new Gson().toJson(listA);
        boolean zA = CardSerializeHelper.a(listA);
        f2b.o("CardSerializeKt", "saveCardMsgInSp has changed:" + zA);
        hnh.m("card_save_sp").B("all_home_card_key", json);
        if (zA) {
            Intrinsics.checkNotNull(listB);
            f(listB);
        }
    }

    public final void e(@NotNull List<HealthBaseCard> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        f2b.o("CardSerializeKt", "saveHomeDataInSp");
        Gson gson = new Gson();
        List<HealthBaseCard> listC = CardSerializeHelper.c(data);
        List<CardMsg> listD = sx2.d(listC);
        Intrinsics.checkNotNull(listC);
        data.removeAll(listC);
        hnh.m("card_save_sp").B("all_home_text_msg", gson.toJson(listD));
        CardSerializeHelper.h(sx2.d(data), false);
    }

    public final void f(List<? extends CardMsg> msgs) {
        f2b.o("CardSerializeKt", "updateFollowedCard");
        g(msgs);
    }

    public final void g(List<? extends CardMsg> msgs) {
        List<CardMsg> listF = cardFilter.f(msgs, true);
        Intrinsics.checkNotNull(listF);
        List<CardMsg> list = listF;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CardMsg) it.next()).getDataType());
        }
        f2b.o("CardSerializeKt", "updateLiveDataFromSp, msg :" + arrayList + ", caller：" + jln.a());
        MutableLiveData<List<CardMsg>> mutableLiveData = followedLiveData;
        f2b.o("CardSerializeKt", "updateLiveDataFromSp observer:" + mutableLiveData.hasObservers());
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            mutableLiveData.setValue(listF);
        } else {
            mutableLiveData.postValue(listF);
        }
    }
}
