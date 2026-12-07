package com.heytap.sports.record.details.map;

import android.graphics.Bitmap;
import com.google.android.gms.maps.a;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pm8;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.map.MapHelper$getMapScreenShot$2", f = "MapHelper.kt", i = {}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class MapHelper$getMapScreenShot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ MapHelper this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements a.z {
        public final /* synthetic */ Continuation<Bitmap> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super Bitmap> continuation) {
            this.a = continuation;
        }

        @Override // com.google.android.gms.maps.a.z
        public final void a(Bitmap bitmap) {
            f2b.c("Details/Map", "GoogleMapPresenter shareShortMap onSnapshotReady.");
            this.a.resumeWith(Result.m4889constructorimpl(bitmap));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapHelper$getMapScreenShot$2(MapHelper mapHelper, Continuation<? super MapHelper$getMapScreenShot$2> continuation) {
        super(2, continuation);
        this.this$0 = mapHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapHelper$getMapScreenShot$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.c("Details/Map", "GoogleMapPresenter shareShortMap.");
            pm8 pm8Var = this.this$0.mHMapDrawer;
            if (pm8Var != null && pm8Var.h()) {
                this.label = 1;
                if (DelayKt.delay(150L, this) != coroutine_suspended) {
                }
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        MapHelper mapHelper = this.this$0;
        this.L$0 = mapHelper;
        this.label = 2;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
        f2b.c("Details/Map", "GoogleMapPresenter shareShortMap.(" + (mapHelper.mGoogleMap == null) + ")");
        com.google.android.gms.maps.a aVar = mapHelper.mGoogleMap;
        if (aVar != null) {
            aVar.t(new a(safeContinuation));
        } else {
            safeContinuation.resumeWith(Result.m4889constructorimpl(null));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((MapHelper$getMapScreenShot$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
