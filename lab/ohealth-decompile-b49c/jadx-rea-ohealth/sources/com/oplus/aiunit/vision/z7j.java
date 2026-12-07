package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/z7j;", "Lcom/oplus/aiunit/vision/oui;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "d", "()Z", "", "b", "()Ljava/lang/String;", "", "c", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class z7j extends oui {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public z7j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.oplus.aiunit.vision.oui
    @NotNull
    public String b() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.oui
    @NotNull
    public List<String> c() {
        ArrayList arrayList = new ArrayList();
        String string = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_null_desc_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        String string2 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_null_desc_2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(string2);
        String string3 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_null_desc_3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(string3);
        String string4 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_null_desc_4);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(string4);
        String string5 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_null_desc_5);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        arrayList.add(string5);
        String string6 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_null_desc_6);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        arrayList.add(string6);
        String string7 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_null_desc_7);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        arrayList.add(string7);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.oui
    public boolean d() {
        return true;
    }
}
