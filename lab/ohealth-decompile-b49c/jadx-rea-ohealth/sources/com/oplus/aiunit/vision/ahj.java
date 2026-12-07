package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.smartlayout.data.SmartLayoutRspData;
import com.oplus.aiunit.smartlayout.request.SmartLayoutRequest;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ahj extends n51<dhj, ehj, bhj> {

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.kErrorNone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ahj(@NotNull Context context, @NotNull String appTag) {
        this(context, appTag, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
    }

    @NotNull
    public final SmartLayoutRspData h(@NotNull SmartLayoutRequest inputData) {
        int i;
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        a0f a0fVarG = g(inputData, false);
        SmartLayoutRspData smartLayoutRspData = new SmartLayoutRspData(0, null, 0, null, 0, null, 0, null, 255, null);
        if (a0fVarG.a() != ErrorCode.kErrorNone || a0fVarG.a() == null) {
            i = i(a0fVarG.a());
        } else {
            String strB = a0fVarG.b();
            Log.d("SmartLayoutClient", "json: " + strB);
            if (strB == null || StringsKt.isBlank(strB)) {
                i = 800009;
            } else {
                SmartLayoutRspData smartLayoutRspData2 = (SmartLayoutRspData) b9e.a(strB, SmartLayoutRspData.class);
                if (smartLayoutRspData2 != null) {
                    smartLayoutRspData2.setCode(0);
                    return smartLayoutRspData2;
                }
                i = 800001;
            }
        }
        smartLayoutRspData.setCode(i);
        return smartLayoutRspData;
    }

    public final int i(ErrorCode errorCode) {
        int i = errorCode == null ? -1 : b.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i == -1) {
            return -1;
        }
        if (i != 1) {
            return errorCode.value();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ahj(@NotNull Context context, @NotNull String appTag, @NotNull bhj detector) {
        super(context, appTag, detector, "SmartLayoutClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
        Intrinsics.checkNotNullParameter(detector, "detector");
    }

    public /* synthetic */ ahj(Context context, String str, bhj bhjVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? new bhj(context, str, "smart_layout") : bhjVar);
    }
}
