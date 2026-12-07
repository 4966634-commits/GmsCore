package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/ec2;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/util/DisplayMetrics;", "b", "(Landroid/content/Context;)Landroid/util/DisplayMetrics;", "", "dpValue", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "", UserInfo.SEX_FEMALE, "getDENSITY", "()F", "DENSITY", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ec2 {

    @NotNull
    public static final ec2 a = new ec2();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float DENSITY = Resources.getSystem().getDisplayMetrics().density;

    @JvmStatic
    public static final int a(int dpValue) {
        return (int) ((dpValue * DENSITY) + 0.5f);
    }

    @JvmStatic
    @NotNull
    public static final DisplayMetrics b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "context.resources.displayMetrics");
        return displayMetrics;
    }
}
