package com.heytap.sports.tabEdit;

import androidx.media3.extractor.ts.TsExtractor;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iln;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.tabEdit.SportsTabEditViewModel$initTabItems$1", f = "SportsTabEditViewModel.kt", i = {}, l = {122, TsExtractor.TS_STREAM_TYPE_DTS_HD}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSportsTabEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsTabEditViewModel.kt\ncom/heytap/sports/tabEdit/SportsTabEditViewModel$initTabItems$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,379:1\n774#2:380\n865#2,2:381\n*S KotlinDebug\n*F\n+ 1 SportsTabEditViewModel.kt\ncom/heytap/sports/tabEdit/SportsTabEditViewModel$initTabItems$1\n*L\n104#1:380\n104#1:381,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsTabEditViewModel$initTabItems$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isHome;
    int label;
    final /* synthetic */ SportsTabEditViewModel this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.tabEdit.SportsTabEditViewModel$initTabItems$1$1", f = "SportsTabEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.tabEdit.SportsTabEditViewModel$initTabItems$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        int label;
        final /* synthetic */ SportsTabEditViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SportsTabEditViewModel sportsTabEditViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sportsTabEditViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM4889constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SportsTabEditViewModel sportsTabEditViewModel = this.this$0;
            try {
                Result.Companion companion = Result.INSTANCE;
                hnh.m("health_common_sp_name").B(sportsTabEditViewModel.spKey, CollectionsKt.joinToString$default(sportsTabEditViewModel.sportTabList, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null));
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                f2b.g("SportsEntranceViewModel", "initTabItems put cache exception:" + thM4892exceptionOrNullimpl.getMessage());
            }
            return Result.m4888boximpl(objM4889constructorimpl);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsTabEditViewModel$initTabItems$1(SportsTabEditViewModel sportsTabEditViewModel, boolean z, Continuation<? super SportsTabEditViewModel$initTabItems$1> continuation) {
        super(2, continuation);
        this.this$0 = sportsTabEditViewModel;
        this.$isHome = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsTabEditViewModel$initTabItems$1(this.this$0, this.$isHome, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x013d, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r4, r22) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0177, code lost:
    
        if (r2 == r1) goto L36;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objH;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.this$0.cacheItems;
            Intrinsics.checkNotNullExpressionValue(str, "access$getCacheItems$p(...)");
            if (str.length() == 0) {
                this.this$0.sportTabList = d3l.e();
            } else {
                SportsTabEditViewModel sportsTabEditViewModel = this.this$0;
                String str2 = sportsTabEditViewModel.cacheItems;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getCacheItems$p(...)");
                List listO = sportsTabEditViewModel.O(str2);
                this.this$0.sportTabList.clear();
                this.this$0.sportTabList.addAll(listO);
                List<Integer> listE = d3l.e();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listE) {
                    if (!listO.contains(Boxing.boxInt(((Number) obj2).intValue()))) {
                        arrayList.add(obj2);
                    }
                }
                boolean zIsEmpty = arrayList.isEmpty();
                String strJoinToString$default = CollectionsKt.joinToString$default(listO, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
                String strJoinToString$default2 = CollectionsKt.joinToString$default(d3l.e(), Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
                StringBuilder sb = new StringBuilder();
                sb.append("initTabItems: needToUpdate=");
                sb.append(!zIsEmpty);
                sb.append("; cacheList=");
                sb.append(strJoinToString$default);
                sb.append("; defaultList=");
                sb.append(strJoinToString$default2);
                f2b.c("SportsEntranceViewModel", sb.toString());
                if (!zIsEmpty) {
                    f2b.c("SportsEntranceViewModel", "initTabItems: addToList: " + CollectionsKt.joinToString$default(arrayList, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null));
                    this.this$0.sportTabList.addAll(arrayList);
                }
            }
            this.this$0.Q();
            if (iln.d()) {
                CoroutineContext coroutineContextB = fw8.a.b("SportsTabVM");
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
            } else {
                String str3 = this.this$0.cacheItems;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getCacheItems$p(...)");
                if (str3.length() == 0 || this.$isHome) {
                    SportsTabEditViewModel sportsTabEditViewModel2 = this.this$0;
                    this.label = 2;
                    objH = sportsTabEditViewModel2.H(this);
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            f2b.c("SportsEntranceViewModel", "initTabItems: tabList has been stored " + this.this$0.sportTabList);
            return Unit.INSTANCE;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        objH = obj;
        SportsTabEditViewModel sportsTabEditViewModel3 = this.this$0;
        List list = (List) objH;
        if (!list.isEmpty()) {
            sportsTabEditViewModel3.sportTabList = list;
        }
        if (!this.this$0.N()) {
            SportsTabEditViewModel sportsTabEditViewModel4 = this.this$0;
            sportsTabEditViewModel4.cacheItems = CollectionsKt.joinToString$default(sportsTabEditViewModel4.sportTabList, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
            f2b.c("SportsEntranceViewModel", "initTabItems: tabList has been stored " + this.this$0.cacheItems);
            hnh.m("health_common_sp_name").B(this.this$0.spKey, this.this$0.cacheItems);
            SportsTabEditViewModel.S(this.this$0, null, 1, null);
            this.this$0.Q();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsTabEditViewModel$initTabItems$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
