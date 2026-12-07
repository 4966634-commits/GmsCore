package com.heytap.health.device.ota.download;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.ota.IOTADownloadListener;
import com.heytap.health.device.ota.download.OTAFileDownloader;
import com.oplus.aiunit.vision.fw8;
import com.platform.account.webview.constant.Constants;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/device/ota/download/OTAFileDownloader;", "", "<init>", "()V", "", Constants.KEY_WEB_URL, "fileName", "expectedMd5", "Lcom/heytap/health/device/ota/IOTADownloadListener;", "listener", "", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/device/ota/IOTADownloadListener;)V", "Lokhttp3/OkHttpClient;", "b", "Lkotlin/Lazy;", "g", "()Lokhttp3/OkHttpClient;", "client", "Lkotlinx/coroutines/CoroutineScope;", "c", CmcdData.STREAMING_FORMAT_HLS, "()Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTAFileDownloader {

    @NotNull
    public static final OTAFileDownloader a = new OTAFileDownloader();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy client = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.z6d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OTAFileDownloader.d();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy coroutineScope = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.a7d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OTAFileDownloader.e();
        }
    });

    public static final OkHttpClient d() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).build();
    }

    public static final CoroutineScope e() {
        return CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("otaFileDownload")));
    }

    @JvmStatic
    public static final void f(@NotNull String url, @NotNull String fileName, @NotNull String expectedMd5, @NotNull IOTADownloadListener listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(expectedMd5, "expectedMd5");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(a.h(), null, null, new OTAFileDownloader$download$1(fileName, url, expectedMd5, listener, null), 3, null);
    }

    public final OkHttpClient g() {
        return (OkHttpClient) client.getValue();
    }

    public final CoroutineScope h() {
        return (CoroutineScope) coroutineScope.getValue();
    }
}
