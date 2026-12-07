package com.oplus.usagecalculate;

import android.content.Context;
import android.util.ArrayMap;
import androidx.media3.exoplayer.RendererCapabilities;
import com.oplus.aiunit.vision.agn;
import com.oplus.aiunit.vision.e4e;
import com.oplus.aiunit.vision.i45;
import com.oplus.aiunit.vision.ll2;
import com.oplus.aiunit.vision.t4o;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Landroid/util/ArrayMap;", "", "", "Lcom/oplus/aiunit/vision/i45;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Landroid/util/ArrayMap;"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "com.oplus.usagecalculate.UsageCalculatorManager$transformDailyUsageData$2", f = "UsageCalculatorManager.kt", i = {0, 0, 0, 0, 0}, l = {RendererCapabilities.DECODER_SUPPORT_MASK}, m = "invokeSuspend", n = {"filterUsage", "dateArray", "$this$forEachIndexed$iv", "index$iv", "index"}, s = {"L$0", "L$1", "L$2", "I$0", "I$3"})
/* loaded from: classes12.dex */
final class UsageCalculatorManager$transformDailyUsageData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayMap<String, Map<String, ? extends Map<String, ? extends i45>>>>, Object> {
    final /* synthetic */ long $beginTime;
    final /* synthetic */ long $endTime;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ t4o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsageCalculatorManager$transformDailyUsageData$2(long j, long j2, t4o t4oVar, Continuation<? super UsageCalculatorManager$transformDailyUsageData$2> continuation) {
        super(2, continuation);
        this.$beginTime = j;
        this.$endTime = j2;
        this.this$0 = t4oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        UsageCalculatorManager$transformDailyUsageData$2 usageCalculatorManager$transformDailyUsageData$2 = new UsageCalculatorManager$transformDailyUsageData$2(this.$beginTime, this.$endTime, this.this$0, continuation);
        usageCalculatorManager$transformDailyUsageData$2.L$0 = obj;
        return usageCalculatorManager$transformDailyUsageData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayMap<String, Map<String, ? extends Map<String, ? extends i45>>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super ArrayMap<String, Map<String, Map<String, i45>>>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0162  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0117 -> B:39:0x0138). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0135 -> B:38:0x0136). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Map map;
        List<String> list;
        int i;
        Deferred[] deferredArr;
        int i2;
        int i3;
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayMap arrayMap = new ArrayMap();
            List<String> dateArray = agn.c(this.$beginTime, this.$endTime);
            int size = dateArray.size();
            Deferred[] deferredArr2 = new Deferred[size];
            for (int i5 = 0; i5 < size; i5++) {
                deferredArr2[i5] = null;
            }
            ll2.c("UsageCalculatorManager", "start async loading usage");
            Context context = this.this$0.applicationContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                context = null;
            }
            List<String> listE = e4e.e(context);
            Intrinsics.checkNotNullExpressionValue(dateArray, "dateArray");
            t4o t4oVar = this.this$0;
            long j = this.$beginTime;
            long j2 = this.$endTime;
            int i6 = 0;
            for (Object obj2 : dateArray) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String date = (String) obj2;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(date, "date");
                    objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxInt(Integer.parseInt(date)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Integer numBoxInt = Boxing.boxInt(0);
                if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                    objM4889constructorimpl = numBoxInt;
                }
                long jG = agn.g(((Number) objM4889constructorimpl).intValue());
                t4o t4oVar2 = t4oVar;
                long j3 = j;
                long j4 = j2;
                deferredArr2[i6] = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new UsageCalculatorManager$transformDailyUsageData$2$1$1(date, t4oVar2, jG, j3, jG + 86400000, j4, listE, null), 2, null);
                t4oVar = t4oVar2;
                j = j3;
                j2 = j4;
                i6 = i7;
            }
            ll2.a("UsageCalculatorManager", "start await() loading usage");
            map = arrayMap;
            list = dateArray;
            i = size;
            deferredArr = deferredArr2;
            i2 = 0;
            i3 = 0;
            if (i3 >= i) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.I$3;
            i = this.I$2;
            i3 = this.I$1;
            int i8 = this.I$0;
            map = (Map) this.L$4;
            Object obj3 = this.L$3;
            deferredArr = (Deferred[]) this.L$2;
            list = (List) this.L$1;
            Map map2 = (ArrayMap) this.L$0;
            ResultKt.throwOnFailure(obj);
            Object objAwait = obj;
            Map mapEmptyMap = (Map) objAwait;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            map.put(obj3, mapEmptyMap);
            ll2.a("UsageCalculatorManager", "date = " + ((Object) list.get(i2)) + " finished loading usage");
            i3++;
            i2 = i8;
            map = map2;
            if (i3 >= i) {
                Deferred deferred = deferredArr[i3];
                i8 = i2 + 1;
                obj3 = list.get(i2);
                if (deferred == null) {
                    map2 = map;
                    mapEmptyMap = null;
                    if (mapEmptyMap == null) {
                    }
                    map.put(obj3, mapEmptyMap);
                    ll2.a("UsageCalculatorManager", "date = " + ((Object) list.get(i2)) + " finished loading usage");
                    i3++;
                    i2 = i8;
                    map = map2;
                    if (i3 >= i) {
                        ll2.a("UsageCalculatorManager", "end await() loading usage");
                        return map;
                    }
                } else {
                    this.L$0 = map;
                    this.L$1 = list;
                    this.L$2 = deferredArr;
                    this.L$3 = obj3;
                    this.L$4 = map;
                    this.I$0 = i8;
                    this.I$1 = i3;
                    this.I$2 = i;
                    this.I$3 = i2;
                    this.label = 1;
                    objAwait = deferred.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map2 = map;
                    Map mapEmptyMap2 = (Map) objAwait;
                    if (mapEmptyMap2 == null) {
                    }
                    map.put(obj3, mapEmptyMap2);
                    ll2.a("UsageCalculatorManager", "date = " + ((Object) list.get(i2)) + " finished loading usage");
                    i3++;
                    i2 = i8;
                    map = map2;
                    if (i3 >= i) {
                    }
                }
            }
        }
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ArrayMap<String, Map<String, Map<String, i45>>>> continuation) {
        return ((UsageCalculatorManager$transformDailyUsageData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
