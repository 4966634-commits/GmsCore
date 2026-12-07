package com.oplus.aiunit.vision;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/json/JSONObject;", "", "key", "b", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "device_notification_impl2_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFluidManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FluidManager.kt\ncom/heytap/health/watch/notification/impl/fluid/FluidManagerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
/* loaded from: classes2.dex */
public final class j38 {
    public static final String b(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
            return null;
        }
        String string = objOpt.toString();
        if (Intrinsics.areEqual(string, AbstractJsonLexerKt.NULL)) {
            return null;
        }
        return string;
    }
}
