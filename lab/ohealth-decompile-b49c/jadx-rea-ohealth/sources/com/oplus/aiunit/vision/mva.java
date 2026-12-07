package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/mva;", "", "<init>", "()V", "", "isLinkageTemplate", "alreadyInFavorites", "", "linkageCount", "limit", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZII)Z", "Lkotlin/Function0;", "b", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkageQuotaGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageQuotaGate.kt\ncom/heytap/health/watchface/business/creation/category/template/LinkageQuotaGate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes2.dex */
public final class mva {

    @NotNull
    public static final mva a = new mva();

    public static /* synthetic */ boolean c(mva mvaVar, boolean z, Function0 function0, Function0 function02, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 3;
        }
        return mvaVar.b(z, function0, function02, i);
    }

    public final boolean a(boolean isLinkageTemplate, boolean alreadyInFavorites, int linkageCount, int limit) {
        return isLinkageTemplate && !alreadyInFavorites && linkageCount >= limit;
    }

    public final boolean b(boolean isLinkageTemplate, @NotNull Function0<Boolean> alreadyInFavorites, @NotNull Function0<Integer> linkageCount, int limit) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkNotNullParameter(alreadyInFavorites, "alreadyInFavorites");
        Intrinsics.checkNotNullParameter(linkageCount, "linkageCount");
        if (!isLinkageTemplate) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(alreadyInFavorites.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null || ((Boolean) objM4889constructorimpl).booleanValue()) {
            return false;
        }
        try {
            objM4889constructorimpl2 = Result.m4889constructorimpl(linkageCount.invoke());
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl2) == null) {
            return a(true, false, ((Number) objM4889constructorimpl2).intValue(), limit);
        }
        return false;
    }
}
