package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/irg;", "", "<init>", "()V", "", AcOpenGetTokenExecutor.COUNTRY_KEY, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "b", "()Z", "c", "Ljava/lang/String;", "accountCountry", "Z", "participatedInRefresh", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class irg {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public String accountCountry;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean participatedInRefresh;

    public final synchronized boolean a(@NotNull String country) {
        try {
            Intrinsics.checkNotNullParameter(country, "country");
            if (this.accountCountry == null) {
                this.accountCountry = country;
            }
        } catch (Throwable th) {
            throw th;
        }
        return Intrinsics.areEqual(this.accountCountry, country);
    }

    public final synchronized boolean b() {
        return this.participatedInRefresh;
    }

    public final synchronized boolean c() {
        if (this.participatedInRefresh) {
            return false;
        }
        this.participatedInRefresh = true;
        return true;
    }
}
