package com.heytap.health.settings.watch.calendar;

import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.zza;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.calendar.AccountCalendars;
import com.google.android.libraries.wear.companion.calendar.Calendar;
import com.google.android.libraries.wear.companion.calendar.CalendarFetchError;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.oplus.aiunit.vision.CalendarSyncData;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.calendar.CalendarSyncActivity$onCreate$1$2", f = "CalendarSyncActivity.kt", i = {1, 2, 2}, l = {53, 54, 56}, m = "invokeSuspend", n = {"syncSwitch", "syncSwitch", "dataResult"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes11.dex */
public final class CalendarSyncActivity$onCreate$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CalendarSyncAdapter $adapter;
    final /* synthetic */ Watch $it;
    Object L$0;
    Object L$1;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.settings.watch.calendar.CalendarSyncActivity$onCreate$1$2$1", f = "CalendarSyncActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCalendarSyncActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarSyncActivity.kt\ncom/heytap/health/settings/watch/calendar/CalendarSyncActivity$onCreate$1$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1869#2:85\n1869#2,2:86\n1870#2:88\n*S KotlinDebug\n*F\n+ 1 CalendarSyncActivity.kt\ncom/heytap/health/settings/watch/calendar/CalendarSyncActivity$onCreate$1$2$1\n*L\n63#1:85\n69#1:86,2\n63#1:88\n*E\n"})
    /* renamed from: com.heytap.health.settings.watch.calendar.CalendarSyncActivity$onCreate$1$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CalendarSyncAdapter $adapter;
        final /* synthetic */ Object $dataResult;
        final /* synthetic */ SettingResult<Boolean> $syncSwitch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SettingResult<Boolean> settingResult, Object obj, CalendarSyncAdapter calendarSyncAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$syncSwitch = settingResult;
            this.$dataResult = obj;
            this.$adapter = calendarSyncAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$syncSwitch, this.$dataResult, this.$adapter, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CalendarSyncData(true, Intrinsics.areEqual(this.$syncSwitch.getValue(), Boxing.boxBoolean(true)), false, null, null, false, 60, null));
            Object obj2 = this.$dataResult;
            if (obj2 instanceof zza) {
                obj2 = null;
            }
            List<AccountCalendars> list = (List) obj2;
            if (list != null) {
                for (AccountCalendars accountCalendars : list) {
                    arrayList.add(new CalendarSyncData(false, false, true, accountCalendars.getAccountName(), null, false, 51, null));
                    for (Calendar calendar : accountCalendars.getCalendars()) {
                        arrayList.add(new CalendarSyncData(false, false, false, null, calendar, calendar.isEnabled(), 15, null));
                    }
                }
            }
            this.$adapter.z(arrayList);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarSyncActivity$onCreate$1$2(Watch watch, CalendarSyncAdapter calendarSyncAdapter, Continuation<? super CalendarSyncActivity$onCreate$1$2> continuation) {
        super(2, continuation);
        this.$it = watch;
        this.$adapter = calendarSyncAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarSyncActivity$onCreate$1$2(this.$it, this.$adapter, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ad, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r4, r7) != r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SettingResult settingResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WatchSettingsModel watchSettingsModel = this.$it.getSettingsModel().getWatchSettingsModel();
            SharedSetting<Boolean> SETTING_CALENDAR_SYNC = SyncApi.SETTING_CALENDAR_SYNC;
            Intrinsics.checkNotNullExpressionValue(SETTING_CALENDAR_SYNC, "SETTING_CALENDAR_SYNC");
            SingleValueStream singleValueStream = watchSettingsModel.get(SETTING_CALENDAR_SYNC);
            this.label = 1;
            obj = singleValueStream.await(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            settingResult = (SettingResult) this.L$0;
            ResultKt.throwOnFailure(obj);
            Object zza = ((Result) obj).getZza();
            f2b.c("CalendarSyncActivity", "syncSwitch " + settingResult + " dataResult " + Result.m4810toStringimpl(zza));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(settingResult, zza, this.$adapter, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(settingResult);
            this.L$1 = SpillingKt.nullOutSpilledVariable(zza);
            this.label = 3;
        }
        settingResult = (SettingResult) obj;
        SingleValueStream<Result<List<AccountCalendars>, CalendarFetchError>> calendars = this.$it.getCalendarSyncModel().getCalendars();
        this.L$0 = settingResult;
        this.label = 2;
        obj = calendars.await(this);
        if (obj != coroutine_suspended) {
            Object zza2 = ((Result) obj).getZza();
            f2b.c("CalendarSyncActivity", "syncSwitch " + settingResult + " dataResult " + Result.m4810toStringimpl(zza2));
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(settingResult, zza2, this.$adapter, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(settingResult);
            this.L$1 = SpillingKt.nullOutSpilledVariable(zza2);
            this.label = 3;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalendarSyncActivity$onCreate$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
