package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/vnd;", "", "<init>", "()V", "", "b", "()Z", "c", "", "key", "", "expectValue", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;I)Z", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class vnd {

    @NotNull
    public static final vnd a = new vnd();

    public final boolean a(String key, int expectValue) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            int iC = AppFeatureProviderUtils.c(jf8.a().getContentResolver(), key, 0);
            f2b.c("OplusFeatureUtils", "get feature key:" + key + " result:" + iC);
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(iC == expectValue));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("OplusFeatureUtils", "get feature key:" + key + " fail," + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boolean.FALSE;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final boolean b() {
        return a("com.oplus.interconnect.aw.support", 1);
    }

    public final boolean c() {
        return a("com.oplus.interconnect.aw.phonetransfer.support", 0);
    }
}
