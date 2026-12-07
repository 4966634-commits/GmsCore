package com.heytap.sports.home.util;

import android.graphics.Bitmap;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.sports.map.base.utils.SportRecordDataFormatUtils;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.a9b;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.w0h;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.util.RecordDataRepository$getTrackBitmap$2", f = "RecordDataRepository.kt", i = {0}, l = {35}, m = "invokeSuspend", n = {"option"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class RecordDataRepository$getTrackBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ String $clientId;
    final /* synthetic */ boolean $isFatMode;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDataRepository$getTrackBitmap$2(String str, boolean z, Continuation<? super RecordDataRepository$getTrackBitmap$2> continuation) {
        super(2, continuation);
        this.$clientId = str;
        this.$isFatMode = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordDataRepository$getTrackBitmap$2(this.$clientId, this.$isFatMode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1004);
            dataReadOption.setDataId(this.$clientId);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            this.label = 1;
            obj = qeh.c(sportHealthData, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
        try {
            Object obj2 = ((CommonBackBean) obj).getObj();
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Object obj3 = ((List) obj2).get(0);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.heytap.databaseengine.model.OneTimeSport");
            List<TrackPoint> listF = SportRecordDataFormatUtils.f((OneTimeSport) obj3);
            f2b.o("RecordDataRepository", "start create bitmap");
            a9b a9bVar = new a9b();
            boolean z = this.$isFatMode;
            Intrinsics.checkNotNull(listF);
            if (!a9bVar.d(listF)) {
                return null;
            }
            int iA = oth.a(w0h.d(), 72.0f);
            return a9bVar.c(iA, iA, oth.a(w0h.d(), 3.0f), z ? -26368 : -7487971);
        } catch (Exception e) {
            f2b.g("RecordDataRepository", e.toString());
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((RecordDataRepository$getTrackBitmap$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
