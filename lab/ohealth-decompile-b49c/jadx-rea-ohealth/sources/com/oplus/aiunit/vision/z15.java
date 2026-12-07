package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/z15;", "", "<init>", "()V", "", "isLinkage", "", "optionCount", "c", "(ZI)Z", "", "resolvedName", "categoryId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "incomingId", "currentId", "b", "(Ljava/lang/String;Ljava/lang/String;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataSourceCapsuleRules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSourceCapsuleRules.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/DataSourceCapsuleRules\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
/* loaded from: classes2.dex */
public final class z15 {

    @NotNull
    public static final z15 a = new z15();

    @NotNull
    public final String a(@Nullable String resolvedName, @NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        if (resolvedName != null) {
            if (StringsKt.isBlank(resolvedName)) {
                resolvedName = null;
            }
            if (resolvedName != null) {
                return resolvedName;
            }
        }
        return categoryId;
    }

    public final boolean b(@NotNull String incomingId, @Nullable String currentId) {
        Intrinsics.checkNotNullParameter(incomingId, "incomingId");
        return (StringsKt.isBlank(incomingId) || Intrinsics.areEqual(incomingId, currentId)) ? false : true;
    }

    public final boolean c(boolean isLinkage, int optionCount) {
        return isLinkage && optionCount > 0;
    }
}
