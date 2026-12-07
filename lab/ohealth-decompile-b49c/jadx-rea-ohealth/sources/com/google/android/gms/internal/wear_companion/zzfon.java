package com.google.android.gms.internal.wear_companion;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.pay.PayClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.pay.GooglePayApi;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.tfd;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzfon implements GooglePayApi {
    private final Context zza;
    private final zzfop zzb;
    private final PayClient zzc;
    private final WatchApi zzd;
    private final zzbmi zze;

    public zzfon(Context context, zzfop googlePayController, PayClient payClient, WatchApi watchApi, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(googlePayController, "googlePayController");
        Intrinsics.checkNotNullParameter(payClient, "payClient");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = context;
        this.zzb = googlePayController;
        this.zzc = payClient;
        this.zzd = watchApi;
        this.zze = mainCoroutineDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzd(zzbpe zzbpeVar, PendingIntent pendingIntent) throws PendingIntent.CanceledException {
        String str = zzfoo.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Settings pending intent success", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (Build.VERSION.SDK_INT >= 34) {
            pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        } else {
            pendingIntent.send();
        }
        Unit unit = Unit.INSTANCE;
        zzbpeVar.zzb(Result.m4794boximpl(unit));
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zze(zzbpe zzbpeVar, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        String str = zzfoo.zza;
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked("An error occurred while setting up GPay.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), exception);
            }
        }
        zzbpeVar.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(exception instanceof UnsupportedApiCallException ? GooglePayApi.ErrorCode.zzb : ((exception instanceof ApiException) && ((ApiException) exception).getStatus().getStatusCode() == 4) ? GooglePayApi.ErrorCode.zzc : GooglePayApi.ErrorCode.zza)));
    }

    @Override // com.google.android.libraries.wear.companion.pay.GooglePayApi
    public final Drawable getIcon() {
        Drawable drawable = this.zza.getDrawable(isGoogleWallet() ? R.drawable.product_logo_wallet_color_24 : R.drawable.product_logo_pay_color_24);
        Intrinsics.checkNotNull(drawable);
        return drawable;
    }

    @Override // com.google.android.libraries.wear.companion.pay.GooglePayApi
    public final String getLabel() {
        String string = this.zza.getString(isGoogleWallet() ? R.string.google_wallet_brand_name : R.string.google_pay_brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.google.android.libraries.wear.companion.pay.GooglePayApi
    public final SingleValueStream<Boolean> isGooglePayAvailable(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzbpe zzbpeVar = new zzbpe(null);
        Watch watchByPeerId = this.zzd.getWatchByPeerId(peerId);
        if (watchByPeerId == null) {
            zzbpeVar.zzb(Boolean.FALSE);
            return zzbpeVar.zzc();
        }
        FlowKt.launchIn(FlowKt.onEach(watchByPeerId.getGoogleAccountsModel().getGoogleAccounts().map(zzfoh.zza).toFlow(), new zzfom(zzbpeVar, this, peerId, null)), CoroutineScopeKt.CoroutineScope(this.zze.zza()));
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.pay.GooglePayApi
    public final boolean isGoogleWallet() {
        return this.zzc.getProductName() == PayClient.ProductName.GOOGLE_WALLET;
    }

    @Override // com.google.android.libraries.wear.companion.pay.GooglePayApi
    public final void preparePaySetup(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        this.zzb.zza(peerId);
    }

    @Override // com.google.android.libraries.wear.companion.pay.GooglePayApi
    public final SingleValueStream<Result<Unit, GooglePayApi.ErrorCode>> startPaySetup(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        final zzbpe zzbpeVar = new zzbpe(null);
        nkm nkmVarZza = this.zzb.zza(peerId);
        final Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfoi
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzfon.zzd(zzbpeVar, (PendingIntent) obj);
            }
        };
        nkmVarZza.f(new qgd() { // from class: com.google.android.gms.internal.wear_companion.zzfof
            @Override // com.oplus.aiunit.vision.qgd
            public final /* synthetic */ void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).d(new tfd() { // from class: com.google.android.gms.internal.wear_companion.zzfog
            @Override // com.oplus.aiunit.vision.tfd
            public final /* synthetic */ void onFailure(Exception exc) {
                zzfon.zze(zzbpeVar, exc);
            }
        });
        return zzbpeVar.zzc();
    }
}
