package com.heytap.sports.record.details.cards;

import com.google.android.gms.maps.model.LatLng;
import com.heytap.sports.map.base.utils.SportRecordDataFormatUtils;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.zs9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.HeaderMapCard$prepareTrackVideoData$2", f = "HeaderMapCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHeaderMapCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderMapCard.kt\ncom/heytap/sports/record/details/cards/HeaderMapCard$prepareTrackVideoData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,583:1\n1869#2,2:584\n*S KotlinDebug\n*F\n+ 1 HeaderMapCard.kt\ncom/heytap/sports/record/details/cards/HeaderMapCard$prepareTrackVideoData$2\n*L\n316#1:584,2\n*E\n"})
/* loaded from: classes7.dex */
public final class HeaderMapCard$prepareTrackVideoData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HeaderMapCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderMapCard$prepareTrackVideoData$2(HeaderMapCard headerMapCard, Continuation<? super HeaderMapCard$prepareTrackVideoData$2> continuation) {
        super(2, continuation);
        this.this$0 = headerMapCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HeaderMapCard$prepareTrackVideoData$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        zs9 zs9Var = this.this$0.mMapHelper;
        List<TrackPoint> listF = SportRecordDataFormatUtils.f(this.this$0.getMOneTimeSport());
        Intrinsics.checkNotNullExpressionValue(listF, "getTrackListFromData(...)");
        TrackPoint trackPoint = null;
        boolean z = false;
        for (TrackPoint trackPoint2 : zs9Var.h(listF)) {
            if (trackPoint2.isPause()) {
                z = true;
            } else if (trackPoint == null || !Intrinsics.areEqual(trackPoint2.getLocation(), trackPoint.getLocation())) {
                LatLng location = trackPoint2.getLocation();
                Intrinsics.checkNotNullExpressionValue(location, "getLocation(...)");
                arrayList.add(location);
                arrayList2.add(Boxing.boxBoolean(z));
                z = false;
                trackPoint = trackPoint2;
            } else {
                f2b.c("track_diy", "find the same point " + trackPoint2.getLocation());
            }
        }
        this.this$0.trackAniData.F(arrayList2);
        this.this$0.trackAniData.y(arrayList);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HeaderMapCard$prepareTrackVideoData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
