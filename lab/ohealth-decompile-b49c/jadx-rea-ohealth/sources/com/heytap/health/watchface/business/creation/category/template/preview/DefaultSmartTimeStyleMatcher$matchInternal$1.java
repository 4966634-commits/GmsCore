package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.DefaultSmartTimeStyleMatcher", f = "TemplateSmartTimeStyleCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {103, 117}, m = "matchInternal", n = {"request", "nonSmartStyles", "defaultStyleId", "workspaceRoot", "matched", "imageUpdates", "deviceInfo", "staticChain", "videoChain", "$this$forEachIndexed$iv", "item$iv", "item", "imageKey", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-DefaultSmartTimeStyleMatcher$matchInternal$4", "request", "nonSmartStyles", "defaultStyleId", "workspaceRoot", "matched", "imageUpdates", "deviceInfo", "staticChain", "videoChain", "$this$forEachIndexed$iv", "item$iv", "item", "imageKey", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-DefaultSmartTimeStyleMatcher$matchInternal$4"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes2.dex */
public final class DefaultSmartTimeStyleMatcher$matchInternal$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultSmartTimeStyleMatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSmartTimeStyleMatcher$matchInternal$1(DefaultSmartTimeStyleMatcher defaultSmartTimeStyleMatcher, Continuation<? super DefaultSmartTimeStyleMatcher$matchInternal$1> continuation) {
        super(continuation);
        this.this$0 = defaultSmartTimeStyleMatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, this);
    }
}
