package com.heytap.webview.extension.fragment;

import android.util.Log;
import com.oplus.aiunit.vision.ufp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
final class SimpleCallback$invoke$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.ObjectRef<Object> $jsonData;
    final /* synthetic */ SimpleCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCallback$invoke$1(SimpleCallback simpleCallback, Ref.ObjectRef<Object> objectRef) {
        super(0);
        this.this$0 = simpleCallback;
        this.$jsonData = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (ufp.a.a()) {
            Log.d("JSAPI-Executor", "method: " + this.this$0.methodName + " \n code: invoke \n result: " + this.$jsonData.element);
        }
        this.this$0.webViewManager.h(this.this$0.instanceId, this.this$0.callbackId, this.$jsonData.element);
    }
}
