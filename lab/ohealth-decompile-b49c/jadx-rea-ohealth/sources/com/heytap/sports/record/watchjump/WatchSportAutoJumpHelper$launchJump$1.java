package com.heytap.sports.record.watchjump;

import android.content.Context;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.AutoJumpRecord;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.watchjump.WatchSportAutoJumpHelper$launchJump$1", f = "WatchSportAutoJumpHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class WatchSportAutoJumpHelper$launchJump$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $ssoid;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchSportAutoJumpHelper$launchJump$1(String str, Context context, Continuation<? super WatchSportAutoJumpHelper$launchJump$1> continuation) {
        super(2, continuation);
        this.$ssoid = str;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(AutoJumpRecord autoJumpRecord, String str, int i, Context context) {
        WatchSportAutoJumpHelper watchSportAutoJumpHelper = WatchSportAutoJumpHelper.a;
        if (watchSportAutoJumpHelper.l(autoJumpRecord.getId())) {
            f2b.o("WatchSportAutoJump", "tryJump details already opening id=" + autoJumpRecord.getId() + ", skip");
            return;
        }
        AutoJumpRecord autoJumpRecordS = watchSportAutoJumpHelper.s(str);
        if (autoJumpRecordS == null || autoJumpRecordS.getStatus() != 0 || !Intrinsics.areEqual(autoJumpRecordS.getId(), autoJumpRecord.getId())) {
            f2b.c("WatchSportAutoJump", "tryJump SP changed before navigate, skip");
            return;
        }
        f2b.o("WatchSportAutoJump", "tryJump launching detail: id=" + autoJumpRecord.getId() + ", mode=" + i);
        u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", autoJumpRecord.getId()).withInt("EXTRA_KEY_MOVEMENT_TYPE", i).withBoolean("EXTRA_KEY_BACK_TO_MAIN", true).withBoolean("EXTRA_KEY_RECORD_IS_NEW", false).navigation(context);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WatchSportAutoJumpHelper$launchJump$1 watchSportAutoJumpHelper$launchJump$1 = new WatchSportAutoJumpHelper$launchJump$1(this.$ssoid, this.$context, continuation);
        watchSportAutoJumpHelper$launchJump$1.L$0 = obj;
        return watchSportAutoJumpHelper$launchJump$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WatchSportAutoJumpHelper watchSportAutoJumpHelper = WatchSportAutoJumpHelper.a;
        final AutoJumpRecord autoJumpRecordS = watchSportAutoJumpHelper.s(this.$ssoid);
        if (autoJumpRecordS == null) {
            f2b.c("WatchSportAutoJump", "tryJump SP empty, skip");
            return Unit.INSTANCE;
        }
        if (autoJumpRecordS.getStatus() != 0) {
            f2b.c("WatchSportAutoJump", "tryJump status=" + autoJumpRecordS.getStatus() + ", skip");
            return Unit.INSTANCE;
        }
        if (!watchSportAutoJumpHelper.m(autoJumpRecordS.getEnd())) {
            f2b.c("WatchSportAutoJump", "tryJump end=" + autoJumpRecordS.getEnd() + " out of 2h, skip");
            return Unit.INSTANCE;
        }
        if (StringsKt.isBlank(autoJumpRecordS.getId())) {
            f2b.c("WatchSportAutoJump", "tryJump id blank, skip");
            return Unit.INSTANCE;
        }
        final int sportMode = autoJumpRecordS.getSportMode();
        final String str = this.$ssoid;
        final Context context = this.$context;
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.heytap.sports.record.watchjump.a
            @Override // java.lang.Runnable
            public final void run() {
                WatchSportAutoJumpHelper$launchJump$1.invokeSuspend$lambda$1(autoJumpRecordS, str, sportMode, context);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchSportAutoJumpHelper$launchJump$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
