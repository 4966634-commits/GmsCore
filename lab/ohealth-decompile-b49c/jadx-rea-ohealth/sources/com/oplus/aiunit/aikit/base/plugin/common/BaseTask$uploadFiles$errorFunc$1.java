package com.oplus.aiunit.aikit.base.plugin.common;

import com.oplus.aiunit.aikit.base.plugin.common.a;
import com.oplus.aiunit.vision.od1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
final class BaseTask$uploadFiles$errorFunc$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Ref.IntRef $errCode;
    public final /* synthetic */ Ref.ObjectRef<String> $msg;
    public final /* synthetic */ a.b $uploadCallback;
    public final /* synthetic */ a<od1> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTask$uploadFiles$errorFunc$1(a<od1> aVar, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef, a.b bVar) {
        super(0);
        this.$errCode = intRef;
        this.$msg = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        int i = this.$errCode.element;
        String str = this.$msg.element;
        throw null;
    }
}
