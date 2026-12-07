package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.oplus.aiunit.vision.jse;

/* loaded from: classes3.dex */
public class zzbhh extends WebViewClient {
    private static final zziqo zza = zziqo.zzf("SaferWebViewClient");
    private final zzbhk zzb;
    private final zzbhk zzc;

    public zzbhh(@NonNull zzbhk zzbhkVar, @NonNull zzbhk zzbhkVar2) {
        this.zzb = (zzbhk) jse.s(zzbhkVar);
        this.zzc = (zzbhk) jse.s(zzbhkVar2);
    }

    private static boolean zze(@NonNull WebView webView, boolean z, boolean z2) {
        if (z2) {
            return true;
        }
        if (z) {
            return false;
        }
        webView.loadUrl("about:invalid#zSaferWebViewz");
        return true;
    }

    private final boolean zzf(@NonNull Uri uri) {
        boolean z = true;
        if (!zzbhj.zza(uri) && !this.zzc.zzb(uri)) {
            z = false;
        }
        if (!z) {
            ((zziqk) ((zziqk) zza.zze()).zzn("com/google/android/libraries/saferwebview/AbstractSaferWebViewClient", "isResourceAllowlisted", 290, "AbstractSaferWebViewClient.java")).zzo("Uri '%s' is not allowed as resource", zzbhj.zzb(uri));
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    @RequiresApi(21)
    public final WebResourceResponse shouldInterceptRequest(@NonNull WebView webView, @NonNull WebResourceRequest webResourceRequest) {
        webResourceRequest.getUrl();
        if (zzf(webResourceRequest.getUrl())) {
            return null;
        }
        return new WebResourceResponse(FileSyncModel.TextMime, "UTF-8", 403, "Resource not allowlisted", null, null);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(24)
    public final boolean shouldOverrideUrlLoading(@NonNull WebView webView, @NonNull WebResourceRequest webResourceRequest) {
        boolean zZzb = this.zzb.zzb(webResourceRequest.getUrl());
        return zze(webView, zZzb, zZzb ? zzb(webView, webResourceRequest) : zzd(webView, webResourceRequest));
    }

    @Deprecated
    public boolean zza(@NonNull WebView webView, @NonNull String str) {
        return false;
    }

    @RequiresApi(24)
    public boolean zzb(@NonNull WebView webView, @NonNull WebResourceRequest webResourceRequest) {
        webResourceRequest.getUrl().toString();
        return false;
    }

    @Deprecated
    public boolean zzc(@NonNull WebView webView, @NonNull String str) {
        return false;
    }

    @RequiresApi(24)
    public boolean zzd(@NonNull WebView webView, @NonNull WebResourceRequest webResourceRequest) {
        webResourceRequest.getUrl().toString();
        return false;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(@NonNull WebView webView, @NonNull String str) {
        Uri.parse(str);
        if (zzf(Uri.parse(str))) {
            return null;
        }
        return new WebResourceResponse(FileSyncModel.TextMime, "UTF-8", 403, "Resource not allowlisted", null, null);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(@NonNull WebView webView, @NonNull String str) {
        boolean zZzb = this.zzb.zzb(Uri.parse(str));
        return zze(webView, zZzb, zZzb ? zza(webView, str) : zzc(webView, str));
    }
}
