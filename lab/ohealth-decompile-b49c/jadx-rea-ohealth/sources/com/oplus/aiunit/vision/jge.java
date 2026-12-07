package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/jge;", "", "<init>", "()V", "Lkotlin/Function0;", "", "refresher", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function0;)V", "c", "", "b", "()Z", "Lkotlin/jvm/functions/Function0;", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class jge {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile Function0<Unit> refresher;

    @NotNull
    public static final jge a = new jge();
    public static final int c = 8;

    public final void a(@NotNull Function0<Unit> refresher2) {
        Intrinsics.checkNotNullParameter(refresher2, "refresher");
        refresher = refresher2;
    }

    public final boolean b() {
        Object objM4889constructorimpl;
        Function0<Unit> function0 = refresher;
        if (function0 == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            function0.invoke();
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final void c(@NotNull Function0<Unit> refresher2) {
        Intrinsics.checkNotNullParameter(refresher2, "refresher");
        if (refresher == refresher2) {
            refresher = null;
        }
    }
}
