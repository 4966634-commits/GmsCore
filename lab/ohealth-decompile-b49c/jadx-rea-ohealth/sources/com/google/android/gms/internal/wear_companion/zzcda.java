package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.calendar.AccountCalendars;
import com.google.android.libraries.wear.companion.calendar.Calendar;
import com.google.android.libraries.wear.companion.calendar.CalendarFetchError;
import com.google.android.libraries.wear.companion.calendar.CalendarSyncModel;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzcda implements CalendarSyncModel {
    private final Context zza;
    private final zzbmh zzb;
    private final a zzc;
    private final SendChannel zzd;
    private final zzccp zze;

    public zzcda(Context context, zzccp calendarFetcher, zzbmh ioCoroutineDispatcher, a settingManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(calendarFetcher, "calendarFetcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zza = context;
        this.zze = calendarFetcher;
        this.zzb = ioCoroutineDispatcher;
        this.zzc = settingManager;
        this.zzd = ActorKt.actor$default(CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher.zza()), null, 0, null, null, new zzccz(this, null), 15, null);
    }

    @Override // com.google.android.libraries.wear.companion.calendar.CalendarSyncModel
    public final SingleValueStream<SuccessOrFailure> disable(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzccv(this, calendar, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.calendar.CalendarSyncModel
    public final SingleValueStream<SuccessOrFailure> enable(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzccw(this, calendar, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.calendar.CalendarSyncModel
    public final SingleValueStream<Result<List<AccountCalendars>, CalendarFetchError>> getCalendars() {
        zzbpe zzbpeVar = new zzbpe(null);
        if (this.zza.checkSelfPermission("android.permission.READ_CALENDAR") != 0) {
            String str = zzcdb.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Need CALENDAR permission to access list of available calendars.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            zzbpeVar.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(CalendarFetchError.PERMISSION_ERROR)));
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzccu(this, zzbpeVar, null), 3, null);
        }
        return zzbpeVar.zzc();
    }
}
