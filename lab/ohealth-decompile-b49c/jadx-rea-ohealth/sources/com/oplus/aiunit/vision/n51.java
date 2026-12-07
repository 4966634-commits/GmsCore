package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.aiedgekit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.b61;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.sc1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public abstract class n51<IP extends BaseInputSlot, OP extends sc1, D extends b61<IP, OP>> extends k1<IP, OP> {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public final String c;

    @NotNull
    public final Set<String> d;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Unknown type variable: T in type: T */
    public static final class b implements k1.a<a0f> {
        public final /* synthetic */ n51<IP, OP, D> a;
        public final /* synthetic */ T b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ IP d;
        public final /* synthetic */ OP e;

        /* JADX WARN: Unknown type variable: T in type: T */
        public b(n51<IP, OP, D> n51Var, T t, boolean z, IP ip, OP op) {
            this.a = n51Var;
            this.b = t;
            this.c = z;
            this.d = ip;
            this.e = op;
        }

        @Override // com.oplus.aiunit.vision.k1.a
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a0f failure(@NotNull ErrorCode code, @NotNull String msg) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(msg, "msg");
            o1.c(this.a.getTAG(), "failure code:" + code + ", msg: " + msg);
            return new a0f(code, null, null, 6, null);
        }

        @Override // com.oplus.aiunit.vision.k1.a
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a0f run() {
            n51<IP, OP, D> n51Var = this.a;
            T t = this.b;
            boolean z = this.c;
            IP iSlot = this.d;
            Intrinsics.checkNotNullExpressionValue(iSlot, "$iSlot");
            OP oSlot = this.e;
            Intrinsics.checkNotNullExpressionValue(oSlot, "$oSlot");
            return n51Var.e(t, z, iSlot, oSlot);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n51(@NotNull Context context, @NotNull String appTag, @NotNull b61<IP, OP> detector, @NotNull String logTag) {
        super(context, detector, logTag);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
        Intrinsics.checkNotNullParameter(detector, "detector");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.c = appTag;
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.d = setSynchronizedSet;
    }

    public final <T> a0f e(T t, boolean z, IP ip, OP op) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String tag;
        String str;
        o1.a(getTAG(), "handleInput bizKey:" + this.c);
        ip.setParamString("custom::biz_key", this.c);
        ip.a(t);
        if (z) {
            FrameUnit frameUnit = ip.getFrameUnit(0);
            if (frameUnit != null) {
                FrameUnit frameUnitApplyFrameUnit = getDetector().applyFrameUnit(frameUnit.getFrameSize());
                if (frameUnitApplyFrameUnit != null) {
                    frameUnitApplyFrameUnit.setFlag(1);
                    frameUnitApplyFrameUnit.setTag("result_img");
                    int iAddFrameUnit = op.addFrameUnit(frameUnitApplyFrameUnit);
                    if (iAddFrameUnit != 0) {
                        o1.c(getTAG(), "addFrameUnit fail, ret:" + iAddFrameUnit);
                    }
                } else {
                    tag = getTAG();
                    str = "applyFrameUnit fail";
                }
            } else {
                tag = getTAG();
                str = "getFrameUnit fail";
            }
            o1.c(tag, str);
        }
        ErrorCode errorCodeProcess = getDetector().process(ip, op);
        ErrorCode errorCode = ErrorCode.kErrorNone;
        if (errorCodeProcess != errorCode) {
            o1.c(getTAG(), "handleInput error:" + errorCodeProcess);
            return new a0f(errorCodeProcess, null, null, 6, null);
        }
        String jsonResult = op.getJsonResult();
        o1.a(getTAG(), "jsonString:" + jsonResult);
        return new a0f(errorCode, z ? f(op) : null, jsonResult);
    }

    public final Bitmap f(sc1 sc1Var) {
        try {
            FrameUnit frameUnit = sc1Var.getFrameUnit(0);
            if (frameUnit == null) {
                return null;
            }
            o1.a(getTAG(), "obtainBitmapFromOutputSlot: width=" + frameUnit.getWidth() + ", height=" + frameUnit.getHeight() + ", channel=" + frameUnit.getChannel() + ", format=" + frameUnit.getImageFormat());
            Bitmap bitmapCreateBitmap = frameUnit.createBitmap();
            if (bitmapCreateBitmap != null) {
                return bitmapCreateBitmap;
            }
            o1.n(getTAG(), "createBitmap returned null");
            return bitmapCreateBitmap;
        } catch (Exception e) {
            o1.c(getTAG(), "obtainBitmapFromOutputSlot failed: " + e.getMessage());
            return null;
        }
    }

    @NotNull
    public final <T> a0f g(@Nullable T t, boolean z) {
        a0f a0fVar = (a0f) runAction(new b(this, t, z, (BaseInputSlot) getDetector().createInputSlot(), (sc1) getDetector().createOutputSlot()));
        return a0fVar == null ? new a0f(null, null, null, 7, null) : a0fVar;
    }
}
