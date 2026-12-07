package com.heytap.health.settings.watch.sporthealthsettings.utils.research;

import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils$Companion", f = "ResearchProjectUtils.kt", i = {0}, l = {218}, m = "getAndSyncResearchProjectIsJoinFromCloud", n = {"code"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class ResearchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ResearchProjectUtils.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResearchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1(ResearchProjectUtils.Companion companion, Continuation<? super ResearchProjectUtils$Companion$getAndSyncResearchProjectIsJoinFromCloud$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(null, this);
    }
}
