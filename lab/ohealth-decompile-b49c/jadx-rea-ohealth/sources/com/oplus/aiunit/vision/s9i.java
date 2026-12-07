package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0006R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/s9i;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "key", "", "c", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "cachedKey", "", "J", "cachedAt", "d", "cachedMac", "e", "cachedMacAt", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareAccountScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareAccountScope.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareAccountScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
/* loaded from: classes2.dex */
public final class s9i {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile String cachedKey;

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile long cachedAt;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static volatile String cachedMac;

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile long cachedMacAt;

    @NotNull
    public static final s9i a = new s9i();
    public static final int f = 8;

    @Nullable
    public final String a() {
        Object objM4889constructorimpl;
        String string;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (cachedMacAt != 0 && jElapsedRealtime - cachedMacAt < 1000) {
            return cachedMac;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String strD = rc8.a.d();
            if (strD == null || (string = StringsKt.trim((CharSequence) strD).toString()) == null || string.length() <= 0) {
                string = null;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        cachedMac = str;
        cachedMacAt = jElapsedRealtime;
        return str;
    }

    @NotNull
    public final String b() {
        Object objM4889constructorimpl;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = cachedKey;
        if (str != null && jElapsedRealtime - cachedAt < 1000) {
            return str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String ssoid = bm.a().getSsoid();
            String string = ssoid != null ? StringsKt.trim((CharSequence) ssoid).toString() : null;
            if (string == null) {
                string = "";
            }
            objM4889constructorimpl = Result.m4889constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("ShareAccountScope", "read ssoid failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            return "unknown";
        }
        CharSequence charSequence = (CharSequence) objM4889constructorimpl;
        if (StringsKt.isBlank(charSequence)) {
            charSequence = "guest";
        }
        String str2 = (String) charSequence;
        cachedKey = str2;
        cachedAt = jElapsedRealtime;
        return str2;
    }

    public final boolean c(@Nullable String key) {
        return (key == null || StringsKt.isBlank(key) || Intrinsics.areEqual(key, "unknown")) ? false : true;
    }
}
