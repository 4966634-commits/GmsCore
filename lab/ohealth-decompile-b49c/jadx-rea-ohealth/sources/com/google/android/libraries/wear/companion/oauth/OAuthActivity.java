package com.google.android.libraries.wear.companion.oauth;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014J\b\u0010\u0011\u001a\u00020\fH\u0014J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\fH\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/wear/companion/oauth/OAuthActivity;", "Landroid/app/Activity;", "Lcom/google/android/libraries/wear/companion/oauth/OAuthPresenter$ViewClient;", "<init>", "()V", "presenter", "Lcom/google/android/libraries/wear/companion/oauth/OAuthPresenter;", "getPresenter", "()Lcom/google/android/libraries/wear/companion/oauth/OAuthPresenter;", "setPresenter", "(Lcom/google/android/libraries/wear/companion/oauth/OAuthPresenter;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", Constants.JS_ACTION_ON_RESUME, "onNewIntent", "intent", "Landroid/content/Intent;", "finishActivity", "openUrl", Constants.KEY_WEB_URL, "", "ActivitySubcomponent", "java.com.google.android.libraries.wear.companion.oauth_oauth"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OAuthActivity extends Activity implements zzg {
    public zzj zza;

    @Override // android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        zzdss zzdssVar;
        super.onCreate(savedInstanceState);
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(OAuthActivity.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        if (savedInstanceState != null) {
            zza().zzc(savedInstanceState);
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        setIntent(intent);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        zzj zzjVarZza = zza();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        zzjVarZza.zza(this, intent);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        zza().zzb(outState);
    }

    public final zzj zza() {
        zzj zzjVar = this.zza;
        if (zzjVar != null) {
            return zzjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.oauth.zzg
    public final void zzb() {
        finish();
    }

    @Override // com.google.android.libraries.wear.companion.oauth.zzg
    public final void zzc(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String str = zzc.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Opening URL", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
        customTabsIntentBuild.intent.addFlags(1073741824);
        Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "apply(...)");
        customTabsIntentBuild.launchUrl(this, Uri.parse(url));
    }
}
