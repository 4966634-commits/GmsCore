package com.heytap.health.devicelog.feedback;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.devicelog.feedback.Feedback;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iha;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.Feedback$submitWithResult$2", f = "DeviceFeedBack.kt", i = {0}, l = {215}, m = "invokeSuspend", n = {"supportHistoryCache"}, s = {"I$0"})
@SourceDebugExtension({"SMAP\nDeviceFeedBack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFeedBack.kt\ncom/heytap/health/devicelog/feedback/Feedback$submitWithResult$2\n+ 2 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n51#2,10:314\n51#2,10:325\n1#3:324\n*S KotlinDebug\n*F\n+ 1 DeviceFeedBack.kt\ncom/heytap/health/devicelog/feedback/Feedback$submitWithResult$2\n*L\n218#1:314,10\n250#1:325,10\n*E\n"})
/* loaded from: classes10.dex */
public final class Feedback$submitWithResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super a>, Object> $action;
    final /* synthetic */ FeedbackOption $fbOption;
    int I$0;
    int label;
    final /* synthetic */ Feedback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Feedback$submitWithResult$2(FeedbackOption feedbackOption, Feedback feedback, Function1<? super Continuation<? super a>, ? extends Object> function1, Continuation<? super Feedback$submitWithResult$2> continuation) {
        super(2, continuation);
        this.$fbOption = feedbackOption;
        this.this$0 = feedback;
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Feedback$submitWithResult$2(this.$fbOption, this.this$0, this.$action, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0219  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String strB;
        List mutableList;
        Object objInvoke;
        List list;
        List arrayList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        List list2 = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i = (this.$fbOption.getCollectLog() && this.this$0.getIsRTOSDevice()) ? 1 : 0;
                Function1<Continuation<? super a>, Object> function1 = this.$action;
                this.I$0 = i;
                this.label = 1;
                objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
            }
            a aVar = (a) objInvoke;
            f2b.o(Feedback.INSTANCE.a(), "submit -> stage:" + aVar);
            if (i == 0 || !(aVar instanceof a.LogkitOk)) {
                this.this$0.r().postValue(aVar);
            } else {
                String strP = this.this$0.p();
                try {
                } catch (JsonSyntaxException e) {
                    iha.c("toListObj error " + e.getMessage() + " > " + strP);
                }
                if (strP.length() == 0) {
                    list = null;
                    if (this.$fbOption.getFeedbackTime() <= 0) {
                        if (list == null || (arrayList = CollectionsKt.toMutableList((Collection) list)) == null) {
                            arrayList = new ArrayList();
                        } else {
                            arrayList.remove(this.$fbOption);
                        }
                    } else if (list == null || (arrayList = CollectionsKt.toMutableList((Collection) list)) == null) {
                        arrayList = new ArrayList();
                    }
                    FeedbackOption feedbackOptionCopy$default = FeedbackOption.copy$default(this.$fbOption, null, null, null, System.currentTimeMillis(), null, null, null, null, null, false, null, ((a.LogkitOk) aVar).getFid(), 1655, null);
                    f2b.g(Feedback.INSTANCE.a(), "submit -> ok cacheOption:" + feedbackOptionCopy$default);
                    Feedback feedback = this.this$0;
                    arrayList.add(feedbackOptionCopy$default);
                    feedback.t(ExpandKt.b(arrayList));
                    this.this$0.r().postValue(new a.LogkitOk(feedbackOptionCopy$default, ((a.LogkitOk) aVar).getFid()));
                } else {
                    list = (List) new Gson().fromJson(strP, new TypeToken<List<? extends FeedbackOption>>() { // from class: com.heytap.health.devicelog.feedback.Feedback$submitWithResult$2$invokeSuspend$$inlined$toListObj$1
                    }.getType());
                    if (this.$fbOption.getFeedbackTime() <= 0) {
                    }
                    FeedbackOption feedbackOptionCopy$default2 = FeedbackOption.copy$default(this.$fbOption, null, null, null, System.currentTimeMillis(), null, null, null, null, null, false, null, ((a.LogkitOk) aVar).getFid(), 1655, null);
                    f2b.g(Feedback.INSTANCE.a(), "submit -> ok cacheOption:" + feedbackOptionCopy$default2);
                    Feedback feedback2 = this.this$0;
                    arrayList.add(feedbackOptionCopy$default2);
                    feedback2.t(ExpandKt.b(arrayList));
                    this.this$0.r().postValue(new a.LogkitOk(feedbackOptionCopy$default2, ((a.LogkitOk) aVar).getFid()));
                }
            }
        } catch (Exception e2) {
            int i2 = i;
            Feedback.Companion companion = Feedback.INSTANCE;
            String strA = companion.a();
            String message = e2.getMessage();
            if (message == null) {
                message = e2;
            }
            f2b.g(strA, "submit -> error:" + ((Object) message));
            iha.i(e2);
            if (i2 == 0 || !(e2 instanceof CacheErrorException)) {
                this.this$0.r().postValue(new a.Error(this.$fbOption, e2));
            } else {
                FeedbackOption fbOption = ((CacheErrorException) e2).getFbOption();
                if (fbOption.getFeedbackTime() == 0) {
                    FeedbackOption feedbackOptionCopy$default3 = FeedbackOption.copy$default(fbOption, null, null, null, System.currentTimeMillis(), null, null, null, null, null, false, null, null, 4087, null);
                    f2b.g(companion.a(), "submit -> error cacheOption:" + feedbackOptionCopy$default3);
                    String strP2 = this.this$0.p();
                    try {
                        if (strP2.length() != 0) {
                            list2 = (List) new Gson().fromJson(strP2, new TypeToken<List<? extends FeedbackOption>>() { // from class: com.heytap.health.devicelog.feedback.Feedback$submitWithResult$2$invokeSuspend$$inlined$toListObj$2
                            }.getType());
                        }
                    } catch (JsonSyntaxException e3) {
                        iha.c("toListObj error " + e3.getMessage() + " > " + strP2);
                    }
                    Feedback feedback3 = this.this$0;
                    if (list2 == null || (mutableList = CollectionsKt.toMutableList((Collection) list2)) == null) {
                        strB = ExpandKt.b(CollectionsKt.listOf(feedbackOptionCopy$default3));
                        feedback3.t(strB);
                        this.this$0.r().postValue(new a.Error(feedbackOptionCopy$default3, e2));
                    } else {
                        mutableList.add(feedbackOptionCopy$default3);
                        strB = ExpandKt.b(mutableList);
                        if (strB == null) {
                        }
                        feedback3.t(strB);
                        this.this$0.r().postValue(new a.Error(feedbackOptionCopy$default3, e2));
                    }
                } else {
                    this.this$0.r().postValue(new a.Error(fbOption, e2));
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Feedback$submitWithResult$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
