package com.oplus.aiunit.aikit.base.aisdk.common;

import android.content.Context;
import android.os.Looper;
import com.google.gson.Gson;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseClient;
import com.oplus.aiunit.aikit.base.data.BaseExpendRequestData;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.c61;
import com.oplus.aiunit.vision.f7a;
import com.oplus.aiunit.vision.ga1;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.od1;
import com.oplus.aiunit.vision.rc1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class BaseClient<IP extends ga1, OP extends rc1, D extends c61<IP, OP>> extends k1<IP, OP> {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public final String c;

    @NotNull
    public final Lazy d;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public interface b {
        void a(@NotNull ErrorCode errorCode, @NotNull String str);
    }

    public static final class c implements b {
        public final /* synthetic */ BaseClient<IP, OP, D> a;
        public final /* synthetic */ f7a b;

        public c(BaseClient<IP, OP, D> baseClient, f7a f7aVar) {
            this.a = baseClient;
            this.b = f7aVar;
        }

        @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.b
        public void a(@NotNull ErrorCode code, @NotNull String msg) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(msg, "msg");
            o1.c(this.a.getTAG(), "processAsyn errorCode:" + code.value() + ",msg:" + msg);
            this.b.g(code.value(), msg, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseClient(@NotNull Context context, @NotNull String appTag, @NotNull c61<IP, OP> detector, @NotNull String logTag) {
        super(context, detector, logTag);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
        Intrinsics.checkNotNullParameter(detector, "detector");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.c = appTag;
        this.d = LazyKt.lazy(new Function0<Set<String>>() { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$cancelRequestSet$2
            @Override // kotlin.jvm.functions.Function0
            public final Set<String> invoke() {
                return Collections.synchronizedSet(new HashSet());
            }
        });
    }

    public static final void l(BaseClient this$0, Object obj, f7a f7aVar, String methods, Ref.ObjectRef listener) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(methods, "$methods");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        this$0.m(obj, f7aVar, methods, (b) listener.element);
    }

    public final Set<String> e() {
        return (Set) this.d.getValue();
    }

    public final void f(@Nullable final FramePackage framePackage, @Nullable final f7a f7aVar) {
        g(framePackage, new Function2<String, String, Unit>(this) { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$handleCallback$1
            public final /* synthetic */ BaseClient<IP, OP, D> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String callbackType, @NotNull String jsonString) {
                f7a f7aVar2;
                Intrinsics.checkNotNullParameter(callbackType, "callbackType");
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                try {
                    o1.a(this.this$0.getTAG(), "handleCallback: callbackType = " + callbackType);
                    if (!Intrinsics.areEqual(callbackType, "callback_method_on_error")) {
                        FramePackage framePackage2 = framePackage;
                        if (framePackage2 == null || (f7aVar2 = f7aVar) == null) {
                            return;
                        }
                        f7aVar2.c(jsonString, callbackType, framePackage2);
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(jsonString);
                        BaseClient<IP, OP, D> baseClient = this.this$0;
                        f7a f7aVar3 = f7aVar;
                        int iOptInt = jSONObject.optInt("errorCode");
                        String strOptString = jSONObject.optString("errorMsg");
                        String strOptString2 = jSONObject.optString("expends");
                        o1.a(baseClient.getTAG(), "handleCallback errorCode： " + iOptInt + "，errorMsg：" + strOptString + ",expends:" + strOptString2);
                        if (f7aVar3 != null) {
                            f7aVar3.g(iOptInt, strOptString, strOptString2);
                        }
                    } catch (Exception unused) {
                        o1.c(this.this$0.getTAG(), "handleOSlotResult failed");
                    }
                } catch (Exception unused2) {
                }
            }
        });
    }

    public final void g(FramePackage framePackage, Function2<? super String, ? super String, Unit> function2) {
        if (framePackage != null) {
            String paramStr = framePackage.getParamStr("custom::callback_type");
            try {
                String paramStr2 = framePackage.getParamStr(FramePackage.JSON_RESULT_NAME);
                Intrinsics.checkNotNull(paramStr);
                Intrinsics.checkNotNull(paramStr2);
                function2.invoke(paramStr, paramStr2);
            } catch (Exception e) {
                o1.c(getTAG(), ExceptionsKt.stackTraceToString(e));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final <T> String h(@Nullable T t, @Nullable f7a f7aVar, @NotNull String methods, @NotNull IAIMessenger messenger) {
        String strN;
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(messenger, "messenger");
        ga1 ga1Var = (ga1) getDetector().createInputSlot();
        ga1Var.setMessenger(messenger);
        ga1Var.setParamString("custom::method_name", methods);
        o1.a(getTAG(), "handleInput bizKey:" + this.c);
        ga1Var.setParamString("custom::biz_key", this.c);
        rc1 rc1Var = (rc1) getDetector().createOutputSlot();
        if (t != 0) {
            BaseExpendRequestData baseExpendRequestData = t instanceof BaseExpendRequestData ? (BaseExpendRequestData) t : null;
            if (baseExpendRequestData != null) {
                o1.a(getTAG(), "expendRequestData != null");
                Object request = baseExpendRequestData.getRequest();
                if (request != null) {
                    strN = n(request);
                }
            } else {
                strN = n(t);
            }
            ga1Var.setJsonSource(strN);
        }
        ga1Var.a(t, methods);
        ErrorCode errorCodeProcess = getDetector().process(ga1Var, rc1Var);
        if (errorCodeProcess == ErrorCode.kErrorNone) {
            String jsonResult = rc1Var.getJsonResult();
            o1.a(getTAG(), "jsonString:" + jsonResult);
            return jsonResult;
        }
        o1.c(getTAG(), "handleInput error:" + errorCodeProcess);
        if (f7aVar == null) {
            return "";
        }
        f7aVar.g(errorCodeProcess.value(), "process error code:" + errorCodeProcess.name(), null);
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void i(@Nullable T t, @Nullable FramePackage framePackage, @Nullable f7a f7aVar, @NotNull String originMethods) {
        Intrinsics.checkNotNullParameter(originMethods, "originMethods");
        od1 od1Var = t instanceof od1 ? (od1) t : null;
        if (od1Var == null || !j(od1Var.getRequestId())) {
            f(framePackage, f7aVar);
        }
    }

    public final boolean j(String str) {
        return e().contains(str);
    }

    public final <T> void k(@Nullable final T t, @Nullable final f7a f7aVar, @NotNull final String methods) {
        String tag;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(methods, "methods");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (f7aVar != null) {
            objectRef.element = (T) new c(this, f7aVar);
        }
        if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.m51
                @Override // java.lang.Runnable
                public final void run() {
                    BaseClient.l(this.i, t, f7aVar, methods, objectRef);
                }
            }).start();
            tag = getTAG();
            sb = new StringBuilder();
            sb.append("BaseClient asyn process()....0 method:");
            sb.append(methods);
        } else {
            m(t, f7aVar, methods, (b) objectRef.element);
            tag = getTAG();
            sb = new StringBuilder();
            sb.append("BaseClient asyn process()....1 method:");
            sb.append(methods);
            sb.append(" ");
        }
        o1.f(tag, sb.toString());
    }

    public final <T> void m(final T t, final f7a f7aVar, final String str, final b bVar) {
        runAction(new k1.a<String>(this) { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1
            public final /* synthetic */ BaseClient<IP, OP, D> a;

            {
                this.a = this;
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String failure(@NotNull ErrorCode code, @NotNull String msg) {
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter(msg, "msg");
                o1.c(this.a.getTAG(), "failure code:" + code + ", msg: " + msg);
                BaseClient.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(code, msg);
                }
                return String.valueOf(code.value());
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public String run() {
                final BaseClient<IP, OP, D> baseClient = this.a;
                final T t2 = t;
                final f7a f7aVar2 = f7aVar;
                final String str2 = str;
                return this.a.h(t, f7aVar, str, new IAIMessenger.Stub() { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1$run$messenger$1
                    @Override // com.oplus.aiunit.core.callback.IAIMessenger
                    public int send(@Nullable FramePackage framePackage) {
                        Unit unit;
                        if (framePackage != null) {
                            baseClient.i(t2, framePackage, f7aVar2, str2);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        if (unit != null) {
                            return ErrorCode.kErrorNone.value();
                        }
                        o1.c(baseClient.getTAG(), "IAIMessenger framePackage null");
                        throw new IllegalStateException("IAIMessenger framePackage null");
                    }
                });
            }
        });
    }

    @NotNull
    public final <T> String n(T t) {
        String json = new Gson().toJson(t);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
